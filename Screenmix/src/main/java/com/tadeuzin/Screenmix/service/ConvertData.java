package com.tadeuzin.Screenmix.service;

import tools.jackson.databind.ObjectMapper;

public class ConvertData implements IConvertData {

    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obterDados(String json, Class<T> clazz) {
        return mapper.readValue(json, clazz);
    }
}
