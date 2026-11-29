package ro.uvt.fashion.controllers;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SummaryEndpointsTest {

    @Autowired
    private MockMvc mockMvc;

    private Integer postAndGetId(String url, String json) throws Exception {
        String response = mockMvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(response, "$.id");
    }

    @Test
    void returnsCollectionSummary() throws Exception {
        Integer collectionId = postAndGetId("/collections", "{\"name\":\"Collection A\"}");
        Integer lookA = postAndGetId("/collections/" + collectionId + "/looks", "{\"name\":\"Look A\"}");
        Integer lookB = postAndGetId("/collections/" + collectionId + "/looks", "{\"name\":\"Look B\"}");
        Integer garmentA = postAndGetId("/looks/" + lookA + "/garments", "{\"name\":\"Garment A\"}");
        Integer garmentB = postAndGetId("/looks/" + lookB + "/garments", "{\"name\":\"Garment B\"}");

        postAndGetId("/garments/" + garmentA + "/details", "{\"type\":\"fabric\",\"material\":\"Material A\",\"meters\":2}");
        postAndGetId("/garments/" + garmentA + "/details", "{\"type\":\"cost\",\"amount\":40}");
        postAndGetId("/garments/" + garmentB + "/details", "{\"type\":\"fabric\",\"material\":\"Material A\",\"meters\":1.5}");
        postAndGetId("/garments/" + garmentB + "/details", "{\"type\":\"time\",\"hours\":3}");

        mockMvc.perform(get("/collections/" + collectionId + "/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Collection A"))
                .andExpect(jsonPath("$.looks").value(2))
                .andExpect(jsonPath("$.garments").value(2))
                .andExpect(jsonPath("$.fabricMeters").value(3.5))
                .andExpect(jsonPath("$.productionCost").value(40.0))
                .andExpect(jsonPath("$.sewingHours").value(3.0))
                .andExpect(jsonPath("$.fabricByMaterial['Material A']").value(3.5))
                .andExpect(jsonPath("$.perLook.length()").value(2))
                .andExpect(jsonPath("$.perLook[1].name").value("Look B"))
                .andExpect(jsonPath("$.perLook[1].sewingHours").value(3.0));
    }

    @Test
    void returnsLookSummary() throws Exception {
        Integer collectionId = postAndGetId("/collections", "{\"name\":\"Collection A\"}");
        Integer lookId = postAndGetId("/collections/" + collectionId + "/looks", "{\"name\":\"Look A\"}");
        Integer garmentId = postAndGetId("/looks/" + lookId + "/garments", "{\"name\":\"Garment A\"}");
        postAndGetId("/garments/" + garmentId + "/details", "{\"type\":\"cost\",\"amount\":25}");

        mockMvc.perform(get("/looks/" + lookId + "/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Look A"))
                .andExpect(jsonPath("$.garments").value(1))
                .andExpect(jsonPath("$.productionCost").value(25.0))
                .andExpect(jsonPath("$.perLook").doesNotExist());
    }

    @Test
    void returnsNotFoundForMissingCollection() throws Exception {
        mockMvc.perform(get("/collections/99999/summary"))
                .andExpect(status().isNotFound());
    }
}
