package org.example.altgraybox;

import org.example.library.LibraryController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = LibraryController.class)
public class LibraryGrayBoxTest {

    @Autowired
    MockMvc mvc;

    @Test
    void reservarLivroDisponivel() throws Exception {
        mvc.perform(post("/api/library/reserve").param("id","book1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.remaining").value(1));
    }

    @Test
    void naoPermiteReservarIndisponivel() throws Exception {
        mvc.perform(post("/api/library/reserve").param("id","book2"))
                .andExpect(status().isOk());
        mvc.perform(post("/api/library/reserve").param("id","book2"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("unavailable"));
    }
}
