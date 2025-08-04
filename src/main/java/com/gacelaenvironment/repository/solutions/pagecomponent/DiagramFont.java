//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.13 a las 12:04:01 PM COT 
//


package com.gacelaenvironment.repository.solutions.pagecomponent;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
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
 *         &lt;element ref="{}name"/>
 *         &lt;element ref="{}style"/>
 *         &lt;element ref="{}size"/>
 *         &lt;element ref="{}DiagramFontColor"/>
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
    "name",
    "style",
    "size",
    "diagramFontColor"
})
@XmlRootElement(name = "DiagramFont")
public class DiagramFont {

    @XmlElement(required = true)
    protected String name;
    protected int style;
    protected int size;
    @XmlElement(name = "DiagramFontColor", required = true)
    protected DiagramFontColor diagramFontColor;

    /**
     * Obtiene el valor de la propiedad name.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getName() {
        return name;
    }

    /**
     * Define el valor de la propiedad name.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Obtiene el valor de la propiedad style.
     * 
     */
    public int getStyle() {
        return style;
    }

    /**
     * Define el valor de la propiedad style.
     * 
     */
    public void setStyle(int value) {
        this.style = value;
    }

    /**
     * Obtiene el valor de la propiedad size.
     * 
     */
    public int getSize() {
        return size;
    }

    /**
     * Define el valor de la propiedad size.
     * 
     */
    public void setSize(int value) {
        this.size = value;
    }

    /**
     * Obtiene el valor de la propiedad diagramFontColor.
     * 
     * @return
     *     possible object is
     *     {@link DiagramFontColor }
     *     
     */
    public DiagramFontColor getDiagramFontColor() {
        return diagramFontColor;
    }

    /**
     * Define el valor de la propiedad diagramFontColor.
     * 
     * @param value
     *     allowed object is
     *     {@link DiagramFontColor }
     *     
     */
    public void setDiagramFontColor(DiagramFontColor value) {
        this.diagramFontColor = value;
    }

}
