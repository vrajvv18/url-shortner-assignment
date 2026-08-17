package com.example.urlshortener;

import com.example.urlshortener.util.ShortCodeGenerator;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class ShortCodeGeneratorTest {
    @Test void generatesEightCharacterCodes() {
        ShortCodeGenerator generator = new ShortCodeGenerator();
        String code = generator.generate();
        assertEquals(8, code.length());
        assertTrue(code.matches("[A-Za-z0-9]{8}"));
    }

    @Test void generatesDifferentCodes() {
        ShortCodeGenerator generator = new ShortCodeGenerator();
        Set<String> codes = new HashSet<>();
        for (int i = 0; i < 1000; i++) codes.add(generator.generate());
        assertTrue(codes.size() > 990);
    }
}
