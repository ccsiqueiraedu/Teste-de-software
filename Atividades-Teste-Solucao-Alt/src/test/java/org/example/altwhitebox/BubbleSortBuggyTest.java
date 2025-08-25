package org.example.altwhitebox;

import org.example.sortalt.BubbleSortBuggy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BubbleSortBuggyTest {

    @Test
    void deveOrdenarCrescente() {
        int[] entrada = {3,1,2};
        int[] esperado = {1,2,3};
        assertArrayEquals(esperado, new BubbleSortBuggy().sort(entrada));
    }

    @Test
    void aceitaArrayVazio() {
        assertArrayEquals(new int[]{}, new BubbleSortBuggy().sort(new int[]{}));
    }

    @Test
    void nuloRetornaNulo() {
        assertNull(new BubbleSortBuggy().sort(null));
    }
}
