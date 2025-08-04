//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.13 a las 12:04:01 PM COT 
//


package com.gacelaenvironment.repository.solutions.pagecomponent;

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
 *         &lt;element ref="{}comment"/>
 *         &lt;element ref="{}url"/>
 *         &lt;element ref="{}type"/>
 *         &lt;element name="pageFileName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="backingClassName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element ref="{}parentId"/>
 *         &lt;element ref="{}stereotypeIds" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ComponentVisualProperty" maxOccurs="unbounded"/>
 *         &lt;element ref="{}TaggedValueData" maxOccurs="unbounded"/>
 *         &lt;element ref="{}NodeComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}TextAreaComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}TableComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}TabComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}RadioButtonComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ObjectComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}MenuBarComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ListSelectionComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ComboSearchComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ListComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ComboBoxComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}LinkComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}LabelComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}OutPutLabelComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}InputComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ImageComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}CheckBoxComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ButtonComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ButtonFileComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}ContainerComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}FileTableComponent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}Rectangle"/>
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
    "comment",
    "url",
    "type",
    "pageFileName",
    "backingClassName",
    "parentId",
    "stereotypeIds",
    "componentVisualProperty",
    "taggedValueData",
    "nodeComponent",
    "textAreaComponent",
    "tableComponent",
    "tabComponent",
    "radioButtonComponent",
    "objectComponent",
    "menuBarComponent",
    "listSelectionComponent",
    "comboSearchComponent",
    "listComponent",
    "comboBoxComponent",
    "linkComponent",
    "labelComponent",
    "outPutLabelComponent",
    "inputComponent",
    "imageComponent",
    "checkBoxComponent",
    "buttonComponent",
    "buttonFileComponent",
    "containerComponent",
    "fileTableComponent",
    "rectangle"
})
@XmlRootElement(name = "PageComponent")
public class PageComponent {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String comment;
    @XmlElement(required = true)
    protected String url;
    @XmlElement(required = true)
    protected String type;
    @XmlElement(required = true)
    protected String pageFileName;
    @XmlElement(required = true)
    protected String backingClassName;
    @XmlElement(required = true)
    protected String parentId;
    @XmlElement(required = true)
    protected List<String> stereotypeIds;
    @XmlElement(name = "ComponentVisualProperty", required = true)
    protected List<ComponentVisualProperty> componentVisualProperty;
    @XmlElement(name = "TaggedValueData", required = true)
    protected List<TaggedValueData> taggedValueData;
    @XmlElement(name = "NodeComponent", required = true)
    protected List<NodeComponent> nodeComponent;
    @XmlElement(name = "TextAreaComponent", required = true)
    protected List<TextAreaComponent> textAreaComponent;
    @XmlElement(name = "TableComponent", required = true)
    protected List<TableComponent> tableComponent;
    @XmlElement(name = "TabComponent", required = true)
    protected List<TabComponent> tabComponent;
    @XmlElement(name = "RadioButtonComponent", required = true)
    protected List<RadioButtonComponent> radioButtonComponent;
    @XmlElement(name = "ObjectComponent", required = true)
    protected List<ObjectComponent> objectComponent;
    @XmlElement(name = "MenuBarComponent", required = true)
    protected List<MenuBarComponent> menuBarComponent;
    @XmlElement(name = "ListSelectionComponent", required = true)
    protected List<ListSelectionComponent> listSelectionComponent;
    @XmlElement(name = "ComboSearchComponent", required = true)
    protected List<ComboSearchComponent> comboSearchComponent;
    @XmlElement(name = "ListComponent", required = true)
    protected List<ListComponent> listComponent;
    @XmlElement(name = "ComboBoxComponent", required = true)
    protected List<ComboBoxComponent> comboBoxComponent;
    @XmlElement(name = "LinkComponent", required = true)
    protected List<LinkComponent> linkComponent;
    @XmlElement(name = "LabelComponent", required = true)
    protected List<LabelComponent> labelComponent;
    @XmlElement(name = "OutPutLabelComponent", required = true)
    protected List<OutPutLabelComponent> outPutLabelComponent;
    @XmlElement(name = "InputComponent", required = true)
    protected List<InputComponent> inputComponent;
    @XmlElement(name = "ImageComponent", required = true)
    protected List<ImageComponent> imageComponent;
    @XmlElement(name = "CheckBoxComponent", required = true)
    protected List<CheckBoxComponent> checkBoxComponent;
    @XmlElement(name = "ButtonComponent", required = true)
    protected List<ButtonComponent> buttonComponent;
    @XmlElement(name = "ButtonFileComponent", required = true)
    protected List<ButtonFileComponent> buttonFileComponent;
    @XmlElement(name = "ContainerComponent", required = true)
    protected List<ContainerComponent> containerComponent;
    @XmlElement(name = "FileTableComponent", required = true)
    protected List<FileTableComponent> fileTableComponent;
    @XmlElement(name = "Rectangle", required = true)
    protected Rectangle rectangle;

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
     * Obtiene el valor de la propiedad comment.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComment() {
        return comment;
    }

    /**
     * Define el valor de la propiedad comment.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComment(String value) {
        this.comment = value;
    }

    /**
     * Obtiene el valor de la propiedad url.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUrl() {
        return url;
    }

    /**
     * Define el valor de la propiedad url.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUrl(String value) {
        this.url = value;
    }

    /**
     * Obtiene el valor de la propiedad type.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Define el valor de la propiedad type.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * Obtiene el valor de la propiedad pageFileName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPageFileName() {
        return pageFileName;
    }

    /**
     * Define el valor de la propiedad pageFileName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPageFileName(String value) {
        this.pageFileName = value;
    }

    /**
     * Obtiene el valor de la propiedad backingClassName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBackingClassName() {
        return backingClassName;
    }

    /**
     * Define el valor de la propiedad backingClassName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBackingClassName(String value) {
        this.backingClassName = value;
    }

    /**
     * Obtiene el valor de la propiedad parentId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentId() {
        return parentId;
    }

    /**
     * Define el valor de la propiedad parentId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentId(String value) {
        this.parentId = value;
    }

    /**
     * Gets the value of the stereotypeIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the stereotypeIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStereotypeIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getStereotypeIds() {
        if (stereotypeIds == null) {
            stereotypeIds = new ArrayList<String>();
        }
        return this.stereotypeIds;
    }

    /**
     * Gets the value of the componentVisualProperty property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the componentVisualProperty property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponentVisualProperty().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ComponentVisualProperty }
     * 
     * 
     */
    public List<ComponentVisualProperty> getComponentVisualProperty() {
        if (componentVisualProperty == null) {
            componentVisualProperty = new ArrayList<ComponentVisualProperty>();
        }
        return this.componentVisualProperty;
    }

    /**
     * Gets the value of the taggedValueData property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the taggedValueData property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTaggedValueData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TaggedValueData }
     * 
     * 
     */
    public List<TaggedValueData> getTaggedValueData() {
        if (taggedValueData == null) {
            taggedValueData = new ArrayList<TaggedValueData>();
        }
        return this.taggedValueData;
    }

    /**
     * Gets the value of the nodeComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the nodeComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getNodeComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link NodeComponent }
     * 
     * 
     */
    public List<NodeComponent> getNodeComponent() {
        if (nodeComponent == null) {
            nodeComponent = new ArrayList<NodeComponent>();
        }
        return this.nodeComponent;
    }

    /**
     * Gets the value of the textAreaComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the textAreaComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTextAreaComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TextAreaComponent }
     * 
     * 
     */
    public List<TextAreaComponent> getTextAreaComponent() {
        if (textAreaComponent == null) {
            textAreaComponent = new ArrayList<TextAreaComponent>();
        }
        return this.textAreaComponent;
    }

    /**
     * Gets the value of the tableComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the tableComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTableComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TableComponent }
     * 
     * 
     */
    public List<TableComponent> getTableComponent() {
        if (tableComponent == null) {
            tableComponent = new ArrayList<TableComponent>();
        }
        return this.tableComponent;
    }

    /**
     * Gets the value of the tabComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the tabComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTabComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TabComponent }
     * 
     * 
     */
    public List<TabComponent> getTabComponent() {
        if (tabComponent == null) {
            tabComponent = new ArrayList<TabComponent>();
        }
        return this.tabComponent;
    }

    /**
     * Gets the value of the radioButtonComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the radioButtonComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRadioButtonComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RadioButtonComponent }
     * 
     * 
     */
    public List<RadioButtonComponent> getRadioButtonComponent() {
        if (radioButtonComponent == null) {
            radioButtonComponent = new ArrayList<RadioButtonComponent>();
        }
        return this.radioButtonComponent;
    }

    /**
     * Gets the value of the objectComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the objectComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getObjectComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ObjectComponent }
     * 
     * 
     */
    public List<ObjectComponent> getObjectComponent() {
        if (objectComponent == null) {
            objectComponent = new ArrayList<ObjectComponent>();
        }
        return this.objectComponent;
    }

    /**
     * Gets the value of the menuBarComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the menuBarComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMenuBarComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link MenuBarComponent }
     * 
     * 
     */
    public List<MenuBarComponent> getMenuBarComponent() {
        if (menuBarComponent == null) {
            menuBarComponent = new ArrayList<MenuBarComponent>();
        }
        return this.menuBarComponent;
    }

    /**
     * Gets the value of the listSelectionComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the listSelectionComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getListSelectionComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ListSelectionComponent }
     * 
     * 
     */
    public List<ListSelectionComponent> getListSelectionComponent() {
        if (listSelectionComponent == null) {
            listSelectionComponent = new ArrayList<ListSelectionComponent>();
        }
        return this.listSelectionComponent;
    }

    /**
     * Gets the value of the comboSearchComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the comboSearchComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComboSearchComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ComboSearchComponent }
     * 
     * 
     */
    public List<ComboSearchComponent> getComboSearchComponent() {
        if (comboSearchComponent == null) {
            comboSearchComponent = new ArrayList<ComboSearchComponent>();
        }
        return this.comboSearchComponent;
    }

    /**
     * Gets the value of the listComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the listComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getListComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ListComponent }
     * 
     * 
     */
    public List<ListComponent> getListComponent() {
        if (listComponent == null) {
            listComponent = new ArrayList<ListComponent>();
        }
        return this.listComponent;
    }

    /**
     * Gets the value of the comboBoxComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the comboBoxComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComboBoxComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ComboBoxComponent }
     * 
     * 
     */
    public List<ComboBoxComponent> getComboBoxComponent() {
        if (comboBoxComponent == null) {
            comboBoxComponent = new ArrayList<ComboBoxComponent>();
        }
        return this.comboBoxComponent;
    }

    /**
     * Gets the value of the linkComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the linkComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLinkComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LinkComponent }
     * 
     * 
     */
    public List<LinkComponent> getLinkComponent() {
        if (linkComponent == null) {
            linkComponent = new ArrayList<LinkComponent>();
        }
        return this.linkComponent;
    }

    /**
     * Gets the value of the labelComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the labelComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLabelComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LabelComponent }
     * 
     * 
     */
    public List<LabelComponent> getLabelComponent() {
        if (labelComponent == null) {
            labelComponent = new ArrayList<LabelComponent>();
        }
        return this.labelComponent;
    }

    /**
     * Gets the value of the outPutLabelComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the outPutLabelComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOutPutLabelComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link OutPutLabelComponent }
     * 
     * 
     */
    public List<OutPutLabelComponent> getOutPutLabelComponent() {
        if (outPutLabelComponent == null) {
            outPutLabelComponent = new ArrayList<OutPutLabelComponent>();
        }
        return this.outPutLabelComponent;
    }

    /**
     * Gets the value of the inputComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the inputComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInputComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link InputComponent }
     * 
     * 
     */
    public List<InputComponent> getInputComponent() {
        if (inputComponent == null) {
            inputComponent = new ArrayList<InputComponent>();
        }
        return this.inputComponent;
    }

    /**
     * Gets the value of the imageComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the imageComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getImageComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ImageComponent }
     * 
     * 
     */
    public List<ImageComponent> getImageComponent() {
        if (imageComponent == null) {
            imageComponent = new ArrayList<ImageComponent>();
        }
        return this.imageComponent;
    }

    /**
     * Gets the value of the checkBoxComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the checkBoxComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCheckBoxComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CheckBoxComponent }
     * 
     * 
     */
    public List<CheckBoxComponent> getCheckBoxComponent() {
        if (checkBoxComponent == null) {
            checkBoxComponent = new ArrayList<CheckBoxComponent>();
        }
        return this.checkBoxComponent;
    }

    /**
     * Gets the value of the buttonComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the buttonComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getButtonComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ButtonComponent }
     * 
     * 
     */
    public List<ButtonComponent> getButtonComponent() {
        if (buttonComponent == null) {
            buttonComponent = new ArrayList<ButtonComponent>();
        }
        return this.buttonComponent;
    }

    /**
     * Gets the value of the buttonFileComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the buttonFileComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getButtonFileComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ButtonFileComponent }
     * 
     * 
     */
    public List<ButtonFileComponent> getButtonFileComponent() {
        if (buttonFileComponent == null) {
            buttonFileComponent = new ArrayList<ButtonFileComponent>();
        }
        return this.buttonFileComponent;
    }

    /**
     * Gets the value of the containerComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the containerComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getContainerComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContainerComponent }
     * 
     * 
     */
    public List<ContainerComponent> getContainerComponent() {
        if (containerComponent == null) {
            containerComponent = new ArrayList<ContainerComponent>();
        }
        return this.containerComponent;
    }

    /**
     * Gets the value of the fileTableComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the fileTableComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFileTableComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FileTableComponent }
     * 
     * 
     */
    public List<FileTableComponent> getFileTableComponent() {
        if (fileTableComponent == null) {
            fileTableComponent = new ArrayList<FileTableComponent>();
        }
        return this.fileTableComponent;
    }

    /**
     * Obtiene el valor de la propiedad rectangle.
     * 
     * @return
     *     possible object is
     *     {@link Rectangle }
     *     
     */
    public Rectangle getRectangle() {
        return rectangle;
    }

    /**
     * Define el valor de la propiedad rectangle.
     * 
     * @param value
     *     allowed object is
     *     {@link Rectangle }
     *     
     */
    public void setRectangle(Rectangle value) {
        this.rectangle = value;
    }

}
