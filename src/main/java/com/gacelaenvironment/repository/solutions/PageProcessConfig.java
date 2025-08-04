//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2017.01.03 a las 06:22:54 PM COT 
//


package com.gacelaenvironment.repository.solutions;

import java.util.ArrayList;
import java.util.List;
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
 *         &lt;element ref="{}pageComponentGeneratorClass"/>
 *         &lt;element ref="{}DeteailDesign" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ProcessType" maxOccurs="unbounded"/>
 *         &lt;element ref="{}PageConfig" maxOccurs="unbounded"/>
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
    "pageComponentGeneratorClass",
    "deteailDesign",
    "processType",
    "pageConfig"
})
@XmlRootElement(name = "PageProcessConfig")
public class PageProcessConfig {

    @XmlElement(required = true)
    protected String pageComponentGeneratorClass;
    @XmlElement(name = "DeteailDesign", required = true)
    protected List<DeteailDesign> deteailDesign;
    @XmlElement(name = "ProcessType", required = true)
    protected List<ProcessType> processType;
    @XmlElement(name = "PageConfig", required = true)
    protected List<PageConfig> pageConfig;

    /**
     * Obtiene el valor de la propiedad pageComponentGeneratorClass.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPageComponentGeneratorClass() {
        return pageComponentGeneratorClass;
    }

    /**
     * Define el valor de la propiedad pageComponentGeneratorClass.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPageComponentGeneratorClass(String value) {
        this.pageComponentGeneratorClass = value;
    }

    /**
     * Gets the value of the deteailDesign property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the deteailDesign property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDeteailDesign().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DeteailDesign }
     * 
     * 
     */
    public List<DeteailDesign> getDeteailDesign() {
        if (deteailDesign == null) {
            deteailDesign = new ArrayList<DeteailDesign>();
        }
        return this.deteailDesign;
    }

    /**
     * Gets the value of the processType property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the processType property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProcessType().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProcessType }
     * 
     * 
     */
    public List<ProcessType> getProcessType() {
        if (processType == null) {
            processType = new ArrayList<ProcessType>();
        }
        return this.processType;
    }

    /**
     * Gets the value of the pageConfig property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the pageConfig property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPageConfig().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PageConfig }
     * 
     * 
     */
    public List<PageConfig> getPageConfig() {
        if (pageConfig == null) {
            pageConfig = new ArrayList<PageConfig>();
        }
        return this.pageConfig;
    }

}
