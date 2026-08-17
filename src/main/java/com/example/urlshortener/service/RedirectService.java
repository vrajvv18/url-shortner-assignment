package com.example.urlshortener.service;

import com.example.urlshortener.domain.Url;
import com.example.urlshortener.exception.ApiException;
import com.example.urlshortener.repository.ClickEventRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;

@Service
public class RedirectService {
    private final UrlService urlService;
    private final ClickEventRepository clickEvents;

    public RedirectService(UrlService urlService, ClickEventRepository clickEvents) {
        this.urlService = urlService;
        this.clickEvents = clickEvents;
    }

    @Transactional
    public URI redirect(String code, String ip, String userAgent, String referrer) {
        Url url = urlService.get(code);
        if (url.getStatus() != com.example.urlshortener.domain.UrlStatus.ACTIVE) {
            throw new ApiException(HttpStatus.GONE, "Short URL is disabled");
        }
        if (url.isExpired()) {
            throw new ApiException(HttpStatus.GONE, "Short URL has expired");
        }

        // Analytics failure is deliberately isolated from redirect success.
        try {
            String hash = ip == null ? null : Integer.toHexString(ip.hashCode());
            clickEvents.save(new com.example.urlshortener.domain.ClickEvent(
                    url.getId(), hash, userAgent, referrer));
        } catch (RuntimeException ignored) {
            // Production version should emit a metric/log and may use async durable analytics.
        }

        return URI.create(url.getLongUrl());
    }
}
