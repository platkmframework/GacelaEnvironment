/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.model.reader;

import com.gacelaenvironment.utils.contained.ReferencedInformation;


/** 
     * usada para guardar informacion de los objetos que tienen valores
     * de referencia en los campos que lleva. Sirve para saber si
     * la referencia es de algun objeto que tambien fue duplicado, para
     * entonces cambiar la referencia al nuevo id
     * Se usa cuando el objeto aun no esta puesto en el mapa de objetos del modelo
     * Util:en el copiar y pegar cuando en el proceso existe referencia
     * hacia un objeto q tambien se duplico
     
 * @author Eduardo IT
 */
public class ObjectReference {
 
        public Object modelObject;
        public ReferencedInformation referencedInformation;
        
}
