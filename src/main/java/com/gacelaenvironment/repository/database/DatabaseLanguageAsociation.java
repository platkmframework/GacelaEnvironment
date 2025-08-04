//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2018.11.26 a las 11:57:18 PM CST 
//


package com.gacelaenvironment.repository.database;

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
 *         &lt;element name="id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element ref="{}defaultLanguageTranformer"/>
 *         &lt;element name="databaseMappingId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="lenguageMappingIds" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded"/>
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
    "id",
    "defaultLanguageTranformer",
    "databaseMappingId",
    "lenguageMappingIds"
})
@XmlRootElement(name = "databaseLanguageAsociation")
public class DatabaseLanguageAsociation {

    @XmlElement(required = true)
    protected String id;
    protected boolean defaultLanguageTranformer;
    @XmlElement(required = true)
    protected String databaseMappingId;
    @XmlElement(required = true)
    protected List<String> lenguageMappingIds;

    /**
     * Obtiene el valor de la propiedad id.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getId() {
        return id;
    }

    /**
     * Define el valor de la propiedad id.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setId(String value) {
        this.id = value;
    }

    /**
     * Obtiene el valor de la propiedad defaultLanguageTranformer.
     * 
     */
    public boolean isDefaultLanguageTranformer() {
        return defaultLanguageTranformer;
    }

    /**
     * Define el valor de la propiedad defaultLanguageTranformer.
     * 
     */
    public void setDefaultLanguageTranformer(boolean value) {
        this.defaultLanguageTranformer = value;
    }

    /**
     * Obtiene el valor de la propiedad databaseMappingId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDatabaseMappingId() {
        return databaseMappingId;
    }

    /**
     * Define el valor de la propiedad databaseMappingId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDatabaseMappingId(String value) {
        this.databaseMappingId = value;
    }

    /**
     * Gets the value of the lenguageMappingIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the lenguageMappingIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLenguageMappingIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getLenguageMappingIds() {
        if (lenguageMappingIds == null) {
            lenguageMappingIds = new ArrayList<String>();
        }
        return this.lenguageMappingIds;
    }

}
