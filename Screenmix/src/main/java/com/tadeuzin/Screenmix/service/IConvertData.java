package com.tadeuzin.Screenmix.service;

public interface IConvertData {
    <T> T obterDados(String json, Class<T> clazz);
}
