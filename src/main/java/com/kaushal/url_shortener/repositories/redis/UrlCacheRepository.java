package com.kaushal.url_shortener.repositories.redis;


import com.kaushal.url_shortener.shared.schemas.UrlCacheSchema;
import org.springframework.data.repository.CrudRepository;

public interface UrlCacheRepository extends CrudRepository<UrlCacheSchema, String> {}
