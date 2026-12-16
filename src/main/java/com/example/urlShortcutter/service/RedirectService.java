package com.example.urlShortcutter.service;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.urlShortcutter.entity.ShortUrl;
import com.example.urlShortcutter.repository.ShortUrlRepository;

@Service
public class RedirectService {

    private final ShortUrlRepository shortUrlRepository;

    public RedirectService(ShortUrlRepository shortUrlRepository) {
        this.shortUrlRepository = shortUrlRepository;
    }

    @Transactional
    public URI resolveAndCountClick(long githubId, String slug) {
        ShortUrl shortUrl = shortUrlRepository.findByGithubIdAndSlug(githubId, slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        long shortUrlId = shortUrl.getId();
        URI targetUri = parseRedirectUri(shortUrl.getOriginalUrl());

        int updatedRows = shortUrlRepository.incrementCountToClick(shortUrlId);
        if (updatedRows == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return targetUri;
    }

    private URI parseRedirectUri(String rawUrl) {
        try {
            URI uri = URI.create(rawUrl);
            String scheme = uri.getScheme();
            if (scheme == null || (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https"))) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
            return uri;
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid redirect URL", ex);
        }
    }
}