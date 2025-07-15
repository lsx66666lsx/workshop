package com.mjoys.workshop.core.config.redis;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.io.IOException;

public class GrantedAuthorityDeserializer extends JsonDeserializer<GrantedAuthority> {

    @Override
    public GrantedAuthority deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException {
        // 处理两种格式：
        // 1. 字符串格式: "USER"
        // 2. 对象格式: {"authority":"USER"}
        
        if (jp.currentToken() == JsonToken.START_OBJECT) {
            String authority = null;
            while (jp.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = jp.getCurrentName();
                jp.nextToken(); // 移动到值
                if ("authority".equals(fieldName)) {
                    authority = jp.getText();
                }
            }
            return authority != null ? new SimpleGrantedAuthority(authority) : null;
        } 
        else if (jp.currentToken() == JsonToken.VALUE_STRING) {
            return new SimpleGrantedAuthority(jp.getText());
        }
        
        throw new IOException("Cannot deserialize GrantedAuthority from token: " + jp.currentToken());
    }
}