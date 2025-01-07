package br.com.alura.literalura.service;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvertDataJson implements IConvertDataJson {
    private final ObjectMapper objectMapper;

    public ConvertDataJson(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public <T> T convertDataJson(String dataJson, Class<T> classToConvert) {
        try {
            return objectMapper.readValue(dataJson, classToConvert);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao converter JSON", e);
        }
    }
}
