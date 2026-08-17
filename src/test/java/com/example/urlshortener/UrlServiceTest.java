package com.example.urlshortener;

import com.example.urlshortener.domain.Url;
import com.example.urlshortener.dto.CreateUrlRequest;
import com.example.urlshortener.repository.*;
import com.example.urlshortener.service.UrlService;
import com.example.urlshortener.util.ShortCodeGenerator;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UrlServiceTest {
    @Test void rejectsInvalidScheme() {
        UrlRepository urls = mock(UrlRepository.class);
        ClickEventRepository clicks = mock(ClickEventRepository.class);
        UrlService service = new UrlService(urls, clicks, new ShortCodeGenerator());

        assertThrows(RuntimeException.class,
                () -> service.create(new CreateUrlRequest("javascript:alert(1)", null),
                        "http://localhost:8080"));
        verifyNoInteractions(urls);
    }

    @Test void createsValidUrl() {
        UrlRepository urls = mock(UrlRepository.class);
        ClickEventRepository clicks = mock(ClickEventRepository.class);
        ShortCodeGenerator generator = mock(ShortCodeGenerator.class);
        when(generator.generate()).thenReturn("AbCd1234");
        when(urls.saveAndFlush(any(Url.class))).thenAnswer(inv -> inv.getArgument(0));

        UrlService service = new UrlService(urls, clicks, generator);
        var response = service.create(
                new CreateUrlRequest("https://example.com/test", Instant.now().plusSeconds(3600)),
                "http://localhost:8080");

        assertEquals("AbCd1234", response.shortCode());
        assertEquals("http://localhost:8080/AbCd1234", response.shortUrl());
    }
}
