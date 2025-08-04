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
 *         &lt;element ref="{}x"/>
 *         &lt;element ref="{}y"/>
 *         &lt;element ref="{}width"/>
 *         &lt;element ref="{}height"/>
 *         &lt;element ref="{}DiagramLineColor"/>
 *         &lt;element ref="{}DiagramBackGroundColor"/>
 *         &lt;element ref="{}DiagramFont"/>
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
    "x",
    "y",
    "width",
    "height",
    "diagramLineColor",
    "diagramBackGroundColor",
    "diagramFont"
})
@XmlRootElement(name = "Rectangle")
public class Rectangle {

    protected double x;
    protected double y;
    protected double width;
    protected double height;
    @XmlElement(name = "DiagramLineColor", required = true)
    protected DiagramLineColor diagramLineColor;
    @XmlElement(name = "DiagramBackGroundColor", required = true)
    protected DiagramBackGroundColor diagramBackGroundColor;
    @XmlElement(name = "DiagramFont", required = true)
    protected DiagramFont diagramFont;

    /**
     * Obtiene el valor de la propiedad x.
     * 
     */
    public double getX() {
        return x;
    }

    /**
     * Define el valor de la propiedad x.
     * 
     */
    public void setX(double value) {
        this.x = value;
    }

    /**
     * Obtiene el valor de la propiedad y.
     * 
     */
    public double getY() {
        return y;
    }

    /**
     * Define el valor de la propiedad y.
     * 
     */
    public void setY(double value) {
        this.y = value;
    }

    /**
     * Obtiene el valor de la propiedad width.
     * 
     */
    public double getWidth() {
        return width;
    }

    /**
     * Define el valor de la propiedad width.
     * 
     */
    public void setWidth(double value) {
        this.width = value;
    }

    /**
     * Obtiene el valor de la propiedad height.
     * 
     */
    public double getHeight() {
        return height;
    }

    /**
     * Define el valor de la propiedad height.
     * 
     */
    public void setHeight(double value) {
        this.height = value;
    }

    /**
     * Obtiene el valor de la propiedad diagramLineColor.
     * 
     * @return
     *     possible object is
     *     {@link DiagramLineColor }
     *     
     */
    public DiagramLineColor getDiagramLineColor() {
        return diagramLineColor;
    }

    /**
     * Define el valor de la propiedad diagramLineColor.
     * 
     * @param value
     *     allowed object is
     *     {@link DiagramLineColor }
     *     
     */
    public void setDiagramLineColor(DiagramLineColor value) {
        this.diagramLineColor = value;
    }

    /**
     * Obtiene el valor de la propiedad diagramBackGroundColor.
     * 
     * @return
     *     possible object is
     *     {@link DiagramBackGroundColor }
     *     
     */
    public DiagramBackGroundColor getDiagramBackGroundColor() {
        return diagramBackGroundColor;
    }

    /**
     * Define el valor de la propiedad diagramBackGroundColor.
     * 
     * @param value
     *     allowed object is
     *     {@link DiagramBackGroundColor }
     *     
     */
    public void setDiagramBackGroundColor(DiagramBackGroundColor value) {
        this.diagramBackGroundColor = value;
    }

    /**
     * Obtiene el valor de la propiedad diagramFont.
     * 
     * @return
     *     possible object is
     *     {@link DiagramFont }
     *     
     */
    public DiagramFont getDiagramFont() {
        return diagramFont;
    }

    /**
     * Define el valor de la propiedad diagramFont.
     * 
     * @param value
     *     allowed object is
     *     {@link DiagramFont }
     *     
     */
    public void setDiagramFont(DiagramFont value) {
        this.diagramFont = value;
    }

}
