package com.tjb.tms.app.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.mybatisflex.core.service.IService;
import com.tjb.tms.app.entity.AppCredential;

/**
 * @author tjb
 * @since 2026-04-05
 */
public interface AppCredentialService extends IService<AppCredential> {
    AppCredential requireActiveByAppKey(String appKey);

    void verifySignature(String appKey, String signature, JsonNode payload);
}