package com.brunosouza.loginmvcbruno.controller;

import java.util.List;

public interface iCrud<T> {

    boolean incluir(T obj);
    boolean alterar(T obj);
    boolean deletar(T obj);
    List<T> listar();
}