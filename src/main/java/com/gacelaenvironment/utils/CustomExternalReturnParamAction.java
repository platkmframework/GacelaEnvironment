/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils;

/**
 * 
 * @author Eduardo IT
 * @param <E>
 * @param <O>
 * @param <F> 
 */
public interface CustomExternalReturnParamAction<E, O, F> {

    public F execute(E object, O object1);
    
}
