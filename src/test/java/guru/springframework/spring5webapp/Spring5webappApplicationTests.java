package guru.springframework.spring5webapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Spring5webappApplicationTests {
    @Autowired
    private MockMvc mvc;

    @Test
    void rendersTheCatalogAndFilteredResults() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(content().string(containsString("Little Women")));
        mvc.perform(get("/").param("q", "Austen")).andExpect(status().isOk())
                .andExpect(content().string(containsString("Persuasion")))
                .andExpect(content().string(org.hamcrest.Matchers.not(containsString("Little Women"))));
    }

    @Test
    void escapesQueriesAndExplainsTheLimit() throws Exception {
        mvc.perform(get("/").param("q", "<b>")).andExpect(status().isOk())
                .andExpect(content().string(containsString("&lt;b&gt;")))
                .andExpect(content().string(containsString("No matches")));
        mvc.perform(get("/").param("q", "x".repeat(81))).andExpect(status().isOk())
                .andExpect(content().string(containsString("Use up to 80 characters")));
    }
}
