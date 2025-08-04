//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.09 a las 07:16:15 PM COT 
//


package com.gacelaenvironment.repository.solutions.dbmodel;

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
 *         &lt;element ref="{}DbTable" maxOccurs="unbounded"/>
 *         &lt;element ref="{}DbRelation" maxOccurs="unbounded"/>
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
    "dbTable",
    "dbRelation"
})
@XmlRootElement(name = "DBGacelaModel")
public class DBGacelaModel {

    @XmlElement(name = "DbTable", required = true)
    protected List<DbTable> dbTable;
    @XmlElement(name = "DbRelation", required = true)
    protected List<DbRelation> dbRelation;

    /**
     * Gets the value of the dbTable property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the dbTable property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDbTable().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DbTable }
     * 
     * 
     */
    public List<DbTable> getDbTable() {
        if (dbTable == null) {
            dbTable = new ArrayList<DbTable>();
        }
        return this.dbTable;
    }

    /**
     * Gets the value of the dbRelation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the dbRelation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDbRelation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DbRelation }
     * 
     * 
     */
    public List<DbRelation> getDbRelation() {
        if (dbRelation == null) {
            dbRelation = new ArrayList<DbRelation>();
        }
        return this.dbRelation;
    }

}
