/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.graphics.ui.diagram.stereotype;

import org.apache.commons.collections.Predicate;
 
/**
 *Se usa cuando se esta llenando el arbol de tagged values de una ventana
 * de clase, operador etc.
 * El Listado en el cual se usa es un listado de tagged values seleccionados porel usuario
 * El campo taggedValueId, es el del tagged value configurado en el paquete de performances.
 * Si coinciden significa que el usuario tiene valores asociados a ese tagged value
 * @author Eduardo IT
 */
public class TaggedValuePredicate implements Predicate {

    public String taggedValueId;

    public boolean evaluate(Object o) {
         return false; //((TaggedValueSelected)o).getTaggedValueId().equals(taggedValueId);
    }

}
