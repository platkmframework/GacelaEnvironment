//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.13 a las 12:04:01 PM COT 
//


package com.gacelaenvironment.repository.solutions.pagecomponent;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element ref="{}red"/>
 *         &lt;element ref="{}green"/>
 *         &lt;element ref="{}blue"/>
 *         &lt;element ref="{}alpha"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "red",
    "green",
    "blue",
    "alpha"
})
@XmlRootElement(name = "DiagramBackGroundColor")
public class DiagramBackGroundColor {

    protected int red;
    protected int green;
    protected int blue;
    protected int alpha;

    /**
     * Obtiene el valor de la propiedad red.
     * 
     */
    public int getRed() {
        return red;
    }

    /**
     * Define el valor de la propiedad red.
     * 
     */
    public void setRed(int value) {
        this.red = value;
    }

    /**
     * Obtiene el valor de la propiedad green.
     * 
     */
    public int getGreen() {
        return green;
    }

    /**
     * Define el valor de la propiedad green.
     * 
     */
    public void setGreen(int value) {
        this.green = value;
    }

    /**
     * Obtiene el valor de la propiedad blue.
     * 
     */
    public int getBlue() {
        return blue;
    }

    /**
     * Define el valor de la propiedad blue.
     * 
     */
    public void setBlue(int value) {
        this.blue = value;
    }

    /**
     * Obtiene el valor de la propiedad alpha.
     * 
     */
    public int getAlpha() {
        return alpha;
    }

    /**
     * Define el valor de la propiedad alpha.
     * 
     */
    public void setAlpha(int value) {
        this.alpha = value;
    }

}
