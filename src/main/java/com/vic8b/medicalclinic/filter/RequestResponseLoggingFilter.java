package com.vic8b.medicalclinic.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

@Component
@Slf4j
public class RequestResponseLoggingFilter extends OncePerRequestFilter {
    private static final int CACHE_LIMIT = 10 * 1024;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(request, CACHE_LIMIT);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);
        log.info("Incoming request: method={}, uri={}", wrappedRequest.getMethod(), wrappedRequest.getRequestURI());
        try {
            filterChain.doFilter(wrappedRequest, wrappedResponse);
        } finally {
            log.info("Request body={}", wrappedRequest.getContentAsString());
            String responseBody = new String(wrappedResponse.getContentAsByteArray(), wrappedResponse.getCharacterEncoding());
            log.info("Outgoing response: status={}, body={}", wrappedResponse.getStatus(), responseBody);
            wrappedResponse.copyBodyToResponse();
        }
    }
}
