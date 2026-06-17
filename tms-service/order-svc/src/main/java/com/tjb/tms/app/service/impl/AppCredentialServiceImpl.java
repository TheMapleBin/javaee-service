package com.tjb.tms.app.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.NullNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tjb.tms.app.entity.AppCredential;
import com.tjb.tms.app.mapper.AppCredentialMapper;
import com.tjb.tms.app.service.AppCredentialService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.tjb.tms.app.entity.table.AppCredentialTableDef.APP_CREDENTIAL;

/**
 * @author tjb
 * @since 2026-04-05
 */
@Service
public class AppCredentialServiceImpl extends ServiceImpl<AppCredentialMapper, AppCredential> implements AppCredentialService {
    private final ObjectMapper objectMapper;

    @Value("${app.secret:}")
    private String fallbackSecret;

    public AppCredentialServiceImpl(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public AppCredential requireActiveByAppKey(String appKey) {
        if (!StringUtils.hasText(appKey)) {
            throw new IllegalArgumentException("appKey不能为空");
        }
        AppCredential credential = getOne(QueryWrapper.create()
                .where(APP_CREDENTIAL.APP_KEY.eq(appKey))
                .and(APP_CREDENTIAL.STATUS.eq(true)));
        if (credential == null && StringUtils.hasText(fallbackSecret)) {
            return AppCredential.builder().appKey(appKey).appSecret(fallbackSecret).status(true).build();
        }
        if (credential == null) {
            throw new IllegalArgumentException("appKey无效");
        }
        return credential;
    }

    @Override
    public void verifySignature(String appKey, String signature, JsonNode payload) {
        if (!StringUtils.hasText(signature)) {
            throw new IllegalArgumentException("signature不能为空");
        }
        AppCredential credential = requireActiveByAppKey(appKey);
        String source = appKey + canonicalize(payload) + credential.getAppSecret();
        String expected = DigestUtils.md5DigestAsHex(source.getBytes(StandardCharsets.UTF_8));
        if (!expected.equalsIgnoreCase(signature)) {
            throw new IllegalArgumentException("签名校验失败");
        }
    }

    private String canonicalize(JsonNode payload) {
        try {
            return objectMapper.writeValueAsString(sortNode(payload));
        } catch (JsonProcessingException ex) {
            throw new IllegalArgumentException("请求体规范化失败", ex);
        }
    }

    private JsonNode sortNode(JsonNode node) {
        if (node == null || node.isNull()) {
            return NullNode.instance;
        }
        if (node.isObject()) {
            ObjectNode result = objectMapper.createObjectNode();
            List<String> fields = new ArrayList<>();
            node.fieldNames().forEachRemaining(fields::add);
            Collections.sort(fields);
            for (String field : fields) {
                result.set(field, sortNode(node.get(field)));
            }
            return result;
        }
        if (node.isArray()) {
            ArrayNode result = objectMapper.createArrayNode();
            for (JsonNode item : node) {
                result.add(sortNode(item));
            }
            return result;
        }
        return node.deepCopy();
    }
}