package ro.uvt.fashion.controllers;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ViewEndpointsTest {

    @Autowired
    private MockMvc mockMvc;

    private Integer postAndGetId(String url, String json) throws Exception {
        String response = mockMvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(response, "$.id");
    }

    @Test
    void returnsWholeTree() throws Exception {
        Integer collectionId = postAndGetId("/collections", "{\"name\":\"Collection A\"}");
        Integer lookId = postAndGetId("/collections/" + collectionId + "/looks", "{\"name\":\"Look A\"}");
        Integer garmentId = postAndGetId("/looks/" + lookId + "/garments", "{\"name\":\"Garment A\"}");
        postAndGetId("/garments/" + garmentId + "/details", "{\"type\":\"fabric\",\"material\":\"Material A\",\"meters\":2}");

        mockMvc.perform(get("/collections/" + collectionId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("collection"))
                .andExpect(jsonPath("$.children[0].type").value("look"))
                .andExpect(jsonPath("$.children[0].children[0].type").value("garment"))
                .andExpect(jsonPath("$.children[0].children[0].children[0].type").value("fabric"))
                .andExpect(jsonPath("$.children[0].children[0].children[0].meters").value(2.0));
    }

    @Test
    void listsAllCollections() throws Exception {
        postAndGetId("/collections", "{\"name\":\"Collection A\"}");
        postAndGetId("/collections", "{\"name\":\"Collection B\"}");

        mockMvc.perform(get("/collections"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].name").value(hasItem("Collection A")))
                .andExpect(jsonPath("$[*].name").value(hasItem("Collection B")));
    }

    @Test
    void returnsNotFoundForMissingCollection() throws Exception {
        mockMvc.perform(get("/collections/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }
}
