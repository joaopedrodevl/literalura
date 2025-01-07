package br.com.alura.literalura.service;

public interface IConvertDataJson {
    <T> T convertDataJson(String dataJson, Class<T> classToConvert);
}
