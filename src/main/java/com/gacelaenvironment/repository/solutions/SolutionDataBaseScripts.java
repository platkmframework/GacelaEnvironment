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
 *         &lt;element ref="{}databaseId"/>
 *         &lt;element ref="{}SolutionDataBaseScriptsFileInfo" maxOccurs="unbounded"/>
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
    "databaseId",
    "solutionDataBaseScriptsFileInfo"
})
@XmlRootElement(name = "SolutionDataBaseScripts")
public class SolutionDataBaseScripts {

    @XmlElement(required = true)
    protected String databaseId;
    @XmlElement(name = "SolutionDataBaseScriptsFileInfo", required = true)
    protected List<SolutionDataBaseScriptsFileInfo> solutionDataBaseScriptsFileInfo;

    /**
     * Obtiene el valor de la propiedad databaseId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDatabaseId() {
        return databaseId;
    }

    /**
     * Define el valor de la propiedad databaseId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDatabaseId(String value) {
        this.databaseId = value;
    }

    /**
     * Gets the value of the solutionDataBaseScriptsFileInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the solutionDataBaseScriptsFileInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSolutionDataBaseScriptsFileInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SolutionDataBaseScriptsFileInfo }
     * 
     * 
     */
    public List<SolutionDataBaseScriptsFileInfo> getSolutionDataBaseScriptsFileInfo() {
        if (solutionDataBaseScriptsFileInfo == null) {
            solutionDataBaseScriptsFileInfo = new ArrayList<SolutionDataBaseScriptsFileInfo>();
        }
        return this.solutionDataBaseScriptsFileInfo;
    }

}
