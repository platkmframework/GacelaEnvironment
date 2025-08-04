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
 *         &lt;element ref="{}id"/>
 *         &lt;element ref="{}name"/>
 *         &lt;element ref="{}description"/>
 *         &lt;element ref="{}languageId"/>
 *         &lt;element ref="{}architectureId"/>
 *         &lt;element ref="{}solutionManagerControllerClass"/>
 *         &lt;element ref="{}PageProcessConfig"/>
 *         &lt;element ref="{}applicationCreateFolder" maxOccurs="unbounded"/>
 *         &lt;element ref="{}applicationMoveFolder" maxOccurs="unbounded"/>
 *         &lt;element ref="{}TreeContextMenuClass"/>
 *         &lt;element ref="{}MenuActionListenerClass"/>
 *         &lt;element ref="{}TemplateFileNameClass"/>
 *         &lt;element ref="{}databaseIds" maxOccurs="unbounded"/>
 *         &lt;element ref="{}HiddenExtension" maxOccurs="unbounded"/>
 *         &lt;element ref="{}FileGenerationTemplate" maxOccurs="unbounded"/>
 *         &lt;element ref="{}SolutionDataBaseScripts" maxOccurs="unbounded"/>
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
    "name",
    "description",
    "languageId",
    "architectureId",
    "solutionManagerControllerClass",
    "pageProcessConfig",
    "applicationCreateFolder",
    "applicationMoveFolder",
    "treeContextMenuClass",
    "menuActionListenerClass",
    "templateFileNameClass",
    "databaseIds",
    "hiddenExtension",
    "fileGenerationTemplate",
    "solutionDataBaseScripts"
})
@XmlRootElement(name = "SolutionConfig")
public class SolutionConfig {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String description;
    @XmlElement(required = true)
    protected String languageId;
    @XmlElement(required = true)
    protected String architectureId;
    @XmlElement(required = true)
    protected String solutionManagerControllerClass;
    @XmlElement(name = "PageProcessConfig", required = true)
    protected PageProcessConfig pageProcessConfig;
    @XmlElement(required = true)
    protected List<ApplicationCreateFolder> applicationCreateFolder;
    @XmlElement(required = true)
    protected List<ApplicationMoveFolder> applicationMoveFolder;
    @XmlElement(name = "TreeContextMenuClass", required = true)
    protected String treeContextMenuClass;
    @XmlElement(name = "MenuActionListenerClass", required = true)
    protected String menuActionListenerClass;
    @XmlElement(name = "TemplateFileNameClass", required = true)
    protected String templateFileNameClass;
    @XmlElement(required = true)
    protected List<String> databaseIds;
    @XmlElement(name = "HiddenExtension", required = true)
    protected List<String> hiddenExtension;
    @XmlElement(name = "FileGenerationTemplate", required = true)
    protected List<FileGenerationTemplate> fileGenerationTemplate;
    @XmlElement(name = "SolutionDataBaseScripts", required = true)
    protected List<SolutionDataBaseScripts> solutionDataBaseScripts;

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
     * Obtiene el valor de la propiedad description.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Define el valor de la propiedad description.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Obtiene el valor de la propiedad languageId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLanguageId() {
        return languageId;
    }

    /**
     * Define el valor de la propiedad languageId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLanguageId(String value) {
        this.languageId = value;
    }

    /**
     * Obtiene el valor de la propiedad architectureId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getArchitectureId() {
        return architectureId;
    }

    /**
     * Define el valor de la propiedad architectureId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setArchitectureId(String value) {
        this.architectureId = value;
    }

    /**
     * Obtiene el valor de la propiedad solutionManagerControllerClass.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSolutionManagerControllerClass() {
        return solutionManagerControllerClass;
    }

    /**
     * Define el valor de la propiedad solutionManagerControllerClass.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSolutionManagerControllerClass(String value) {
        this.solutionManagerControllerClass = value;
    }

    /**
     * Obtiene el valor de la propiedad pageProcessConfig.
     * 
     * @return
     *     possible object is
     *     {@link PageProcessConfig }
     *     
     */
    public PageProcessConfig getPageProcessConfig() {
        return pageProcessConfig;
    }

    /**
     * Define el valor de la propiedad pageProcessConfig.
     * 
     * @param value
     *     allowed object is
     *     {@link PageProcessConfig }
     *     
     */
    public void setPageProcessConfig(PageProcessConfig value) {
        this.pageProcessConfig = value;
    }

    /**
     * Gets the value of the applicationCreateFolder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the applicationCreateFolder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getApplicationCreateFolder().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ApplicationCreateFolder }
     * 
     * 
     */
    public List<ApplicationCreateFolder> getApplicationCreateFolder() {
        if (applicationCreateFolder == null) {
            applicationCreateFolder = new ArrayList<ApplicationCreateFolder>();
        }
        return this.applicationCreateFolder;
    }

    /**
     * Gets the value of the applicationMoveFolder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the applicationMoveFolder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getApplicationMoveFolder().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ApplicationMoveFolder }
     * 
     * 
     */
    public List<ApplicationMoveFolder> getApplicationMoveFolder() {
        if (applicationMoveFolder == null) {
            applicationMoveFolder = new ArrayList<ApplicationMoveFolder>();
        }
        return this.applicationMoveFolder;
    }

    /**
     * Obtiene el valor de la propiedad treeContextMenuClass.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTreeContextMenuClass() {
        return treeContextMenuClass;
    }

    /**
     * Define el valor de la propiedad treeContextMenuClass.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTreeContextMenuClass(String value) {
        this.treeContextMenuClass = value;
    }

    /**
     * Obtiene el valor de la propiedad menuActionListenerClass.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMenuActionListenerClass() {
        return menuActionListenerClass;
    }

    /**
     * Define el valor de la propiedad menuActionListenerClass.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMenuActionListenerClass(String value) {
        this.menuActionListenerClass = value;
    }

    /**
     * Obtiene el valor de la propiedad templateFileNameClass.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTemplateFileNameClass() {
        return templateFileNameClass;
    }

    /**
     * Define el valor de la propiedad templateFileNameClass.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTemplateFileNameClass(String value) {
        this.templateFileNameClass = value;
    }

    /**
     * Gets the value of the databaseIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the databaseIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDatabaseIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getDatabaseIds() {
        if (databaseIds == null) {
            databaseIds = new ArrayList<String>();
        }
        return this.databaseIds;
    }

    /**
     * Gets the value of the hiddenExtension property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the hiddenExtension property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHiddenExtension().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getHiddenExtension() {
        if (hiddenExtension == null) {
            hiddenExtension = new ArrayList<String>();
        }
        return this.hiddenExtension;
    }

    /**
     * Gets the value of the fileGenerationTemplate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the fileGenerationTemplate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFileGenerationTemplate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FileGenerationTemplate }
     * 
     * 
     */
    public List<FileGenerationTemplate> getFileGenerationTemplate() {
        if (fileGenerationTemplate == null) {
            fileGenerationTemplate = new ArrayList<FileGenerationTemplate>();
        }
        return this.fileGenerationTemplate;
    }

    /**
     * Gets the value of the solutionDataBaseScripts property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the solutionDataBaseScripts property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSolutionDataBaseScripts().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SolutionDataBaseScripts }
     * 
     * 
     */
    public List<SolutionDataBaseScripts> getSolutionDataBaseScripts() {
        if (solutionDataBaseScripts == null) {
            solutionDataBaseScripts = new ArrayList<SolutionDataBaseScripts>();
        }
        return this.solutionDataBaseScripts;
    }

}
