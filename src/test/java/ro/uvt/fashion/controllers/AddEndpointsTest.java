package ro.uvt.fashion.controllers;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.models.Garment;
import ro.uvt.fashion.persistence.FashionCollectionRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AddEndpointsTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FashionCollectionRepository collectionRepository;

    private Integer postAndGetId(String url, String json) throws Exception {
        String response = mockMvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(response, "$.id");
    }

    @Test
    void createsCollection() throws Exception {
        mockMvc.perform(post("/collections").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Collection A\",\"season\":\"Season A\",\"designer\":\"Designer A\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.type").value("collection"))
                .andExpect(jsonPath("$.name").value("Collection A"))
                .andExpect(jsonPath("$.id").isNumber());
    }

    @Test
    void addsWholeTree() throws Exception {
        Integer collectionId = postAndGetId("/collections", "{\"name\":\"Collection A\"}");
        Integer lookId = postAndGetId("/collections/" + collectionId + "/looks",
                "{\"name\":\"Look A\",\"theme\":\"Theme A\"}");
        Integer garmentId = postAndGetId("/looks/" + lookId + "/garments",
                "{\"name\":\"Garment A\",\"category\":\"Category A\"}");

        mockMvc.perform(post("/garments/" + garmentId + "/details").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"type\":\"fabric\",\"material\":\"Material A\",\"meters\":2.5}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.type").value("fabric"))
                .andExpect(jsonPath("$.meters").value(2.5));
        postAndGetId("/garments/" + garmentId + "/details", "{\"type\":\"cost\",\"amount\":45}");

        FashionCollection collection = collectionRepository.findById(collectionId).orElseThrow();
        Garment garment = (Garment) collection.get(0).get(0);
        assertEquals(2, garment.getChildren().size());
    }

    @Test
    void rejectsUnknownDetailType() throws Exception {
        Integer collectionId = postAndGetId("/collections", "{\"name\":\"Collection A\"}");
        Integer lookId = postAndGetId("/collections/" + collectionId + "/looks", "{\"name\":\"Look A\"}");
        Integer garmentId = postAndGetId("/looks/" + lookId + "/garments", "{\"name\":\"Garment A\"}");

        mockMvc.perform(post("/garments/" + garmentId + "/details").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"type\":\"unknown\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void rejectsMissingName() throws Exception {
        mockMvc.perform(post("/collections").contentType(MediaType.APPLICATION_JSON).content("{\"season\":\"Season A\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsNotFoundForMissingParent() throws Exception {
        mockMvc.perform(post("/looks/99999/garments").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Garment A\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void cannotAddDetailToLook() throws Exception {
        Integer collectionId = postAndGetId("/collections", "{\"name\":\"Collection A\"}");
        Integer lookId = postAndGetId("/collections/" + collectionId + "/looks", "{\"name\":\"Look A\"}");

        // a look is not a garment, so it can't receive details directly
        mockMvc.perform(post("/garments/" + lookId + "/details").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"type\":\"note\",\"text\":\"test\"}"))
                .andExpect(status().isNotFound());
    }
}
