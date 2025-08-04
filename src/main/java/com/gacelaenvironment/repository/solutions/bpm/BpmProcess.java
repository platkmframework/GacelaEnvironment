//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.09.13 a las 07:12:32 PM COT 
//


package com.gacelaenvironment.repository.solutions.bpm;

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
 *         &lt;element ref="{}parentId"/>
 *         &lt;element ref="{}active"/>
 *         &lt;element name="navigatorClassFilePathName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="navigatorHTMLFilePathName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="searchClassFilePathName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="searchHTMLFilePathName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element ref="{}BpmStartEvent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmFase" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmSubProcessDefinition" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmLane" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmGatewayEvent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmGatewayComplex" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmGatewayInclusive" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmGatewayParallel" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmGatewayExclusive" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmEndEvent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmIntermediateEvent" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmScriptTask" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmServiceTask" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmSendTask" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmReciveTask" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmHandTask" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmUserTask" maxOccurs="unbounded"/>
 *         &lt;element ref="{}BpmProcessTransaction" maxOccurs="unbounded"/>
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
    "parentId",
    "active",
    "navigatorClassFilePathName",
    "navigatorHTMLFilePathName",
    "searchClassFilePathName",
    "searchHTMLFilePathName",
    "bpmStartEvent",
    "bpmFase",
    "bpmSubProcessDefinition",
    "bpmLane",
    "bpmGatewayEvent",
    "bpmGatewayComplex",
    "bpmGatewayInclusive",
    "bpmGatewayParallel",
    "bpmGatewayExclusive",
    "bpmEndEvent",
    "bpmIntermediateEvent",
    "bpmScriptTask",
    "bpmServiceTask",
    "bpmSendTask",
    "bpmReciveTask",
    "bpmHandTask",
    "bpmUserTask",
    "bpmProcessTransaction"
})
@XmlRootElement(name = "BpmProcess")
public class BpmProcess {

    @XmlElement(required = true)
    protected String id;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String parentId;
    protected boolean active;
    @XmlElement(required = true)
    protected String navigatorClassFilePathName;
    @XmlElement(required = true)
    protected String navigatorHTMLFilePathName;
    @XmlElement(required = true)
    protected String searchClassFilePathName;
    @XmlElement(required = true)
    protected String searchHTMLFilePathName;
    @XmlElement(name = "BpmStartEvent", required = true)
    protected List<BpmStartEvent> bpmStartEvent;
    @XmlElement(name = "BpmFase", required = true)
    protected List<BpmFase> bpmFase;
    @XmlElement(name = "BpmSubProcessDefinition", required = true)
    protected List<BpmSubProcessDefinition> bpmSubProcessDefinition;
    @XmlElement(name = "BpmLane", required = true)
    protected List<BpmLane> bpmLane;
    @XmlElement(name = "BpmGatewayEvent", required = true)
    protected List<BpmGatewayEvent> bpmGatewayEvent;
    @XmlElement(name = "BpmGatewayComplex", required = true)
    protected List<BpmGatewayComplex> bpmGatewayComplex;
    @XmlElement(name = "BpmGatewayInclusive", required = true)
    protected List<BpmGatewayInclusive> bpmGatewayInclusive;
    @XmlElement(name = "BpmGatewayParallel", required = true)
    protected List<BpmGatewayParallel> bpmGatewayParallel;
    @XmlElement(name = "BpmGatewayExclusive", required = true)
    protected List<BpmGatewayExclusive> bpmGatewayExclusive;
    @XmlElement(name = "BpmEndEvent", required = true)
    protected List<BpmEndEvent> bpmEndEvent;
    @XmlElement(name = "BpmIntermediateEvent", required = true)
    protected List<BpmIntermediateEvent> bpmIntermediateEvent;
    @XmlElement(name = "BpmScriptTask", required = true)
    protected List<BpmScriptTask> bpmScriptTask;
    @XmlElement(name = "BpmServiceTask", required = true)
    protected List<BpmServiceTask> bpmServiceTask;
    @XmlElement(name = "BpmSendTask", required = true)
    protected List<BpmSendTask> bpmSendTask;
    @XmlElement(name = "BpmReciveTask", required = true)
    protected List<BpmReciveTask> bpmReciveTask;
    @XmlElement(name = "BpmHandTask", required = true)
    protected List<BpmHandTask> bpmHandTask;
    @XmlElement(name = "BpmUserTask", required = true)
    protected List<BpmUserTask> bpmUserTask;
    @XmlElement(name = "BpmProcessTransaction", required = true)
    protected List<BpmProcessTransaction> bpmProcessTransaction;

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
     * Obtiene el valor de la propiedad active.
     * 
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Define el valor de la propiedad active.
     * 
     */
    public void setActive(boolean value) {
        this.active = value;
    }

    /**
     * Obtiene el valor de la propiedad navigatorClassFilePathName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNavigatorClassFilePathName() {
        return navigatorClassFilePathName;
    }

    /**
     * Define el valor de la propiedad navigatorClassFilePathName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNavigatorClassFilePathName(String value) {
        this.navigatorClassFilePathName = value;
    }

    /**
     * Obtiene el valor de la propiedad navigatorHTMLFilePathName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNavigatorHTMLFilePathName() {
        return navigatorHTMLFilePathName;
    }

    /**
     * Define el valor de la propiedad navigatorHTMLFilePathName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNavigatorHTMLFilePathName(String value) {
        this.navigatorHTMLFilePathName = value;
    }

    /**
     * Obtiene el valor de la propiedad searchClassFilePathName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSearchClassFilePathName() {
        return searchClassFilePathName;
    }

    /**
     * Define el valor de la propiedad searchClassFilePathName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSearchClassFilePathName(String value) {
        this.searchClassFilePathName = value;
    }

    /**
     * Obtiene el valor de la propiedad searchHTMLFilePathName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSearchHTMLFilePathName() {
        return searchHTMLFilePathName;
    }

    /**
     * Define el valor de la propiedad searchHTMLFilePathName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSearchHTMLFilePathName(String value) {
        this.searchHTMLFilePathName = value;
    }

    /**
     * Gets the value of the bpmStartEvent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmStartEvent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmStartEvent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmStartEvent }
     * 
     * 
     */
    public List<BpmStartEvent> getBpmStartEvent() {
        if (bpmStartEvent == null) {
            bpmStartEvent = new ArrayList<BpmStartEvent>();
        }
        return this.bpmStartEvent;
    }

    /**
     * Gets the value of the bpmFase property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmFase property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmFase().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmFase }
     * 
     * 
     */
    public List<BpmFase> getBpmFase() {
        if (bpmFase == null) {
            bpmFase = new ArrayList<BpmFase>();
        }
        return this.bpmFase;
    }

    /**
     * Gets the value of the bpmSubProcessDefinition property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmSubProcessDefinition property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmSubProcessDefinition().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmSubProcessDefinition }
     * 
     * 
     */
    public List<BpmSubProcessDefinition> getBpmSubProcessDefinition() {
        if (bpmSubProcessDefinition == null) {
            bpmSubProcessDefinition = new ArrayList<BpmSubProcessDefinition>();
        }
        return this.bpmSubProcessDefinition;
    }

    /**
     * Gets the value of the bpmLane property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmLane property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmLane().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmLane }
     * 
     * 
     */
    public List<BpmLane> getBpmLane() {
        if (bpmLane == null) {
            bpmLane = new ArrayList<BpmLane>();
        }
        return this.bpmLane;
    }

    /**
     * Gets the value of the bpmGatewayEvent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmGatewayEvent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmGatewayEvent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmGatewayEvent }
     * 
     * 
     */
    public List<BpmGatewayEvent> getBpmGatewayEvent() {
        if (bpmGatewayEvent == null) {
            bpmGatewayEvent = new ArrayList<BpmGatewayEvent>();
        }
        return this.bpmGatewayEvent;
    }

    /**
     * Gets the value of the bpmGatewayComplex property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmGatewayComplex property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmGatewayComplex().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmGatewayComplex }
     * 
     * 
     */
    public List<BpmGatewayComplex> getBpmGatewayComplex() {
        if (bpmGatewayComplex == null) {
            bpmGatewayComplex = new ArrayList<BpmGatewayComplex>();
        }
        return this.bpmGatewayComplex;
    }

    /**
     * Gets the value of the bpmGatewayInclusive property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmGatewayInclusive property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmGatewayInclusive().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmGatewayInclusive }
     * 
     * 
     */
    public List<BpmGatewayInclusive> getBpmGatewayInclusive() {
        if (bpmGatewayInclusive == null) {
            bpmGatewayInclusive = new ArrayList<BpmGatewayInclusive>();
        }
        return this.bpmGatewayInclusive;
    }

    /**
     * Gets the value of the bpmGatewayParallel property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmGatewayParallel property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmGatewayParallel().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmGatewayParallel }
     * 
     * 
     */
    public List<BpmGatewayParallel> getBpmGatewayParallel() {
        if (bpmGatewayParallel == null) {
            bpmGatewayParallel = new ArrayList<BpmGatewayParallel>();
        }
        return this.bpmGatewayParallel;
    }

    /**
     * Gets the value of the bpmGatewayExclusive property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmGatewayExclusive property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmGatewayExclusive().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmGatewayExclusive }
     * 
     * 
     */
    public List<BpmGatewayExclusive> getBpmGatewayExclusive() {
        if (bpmGatewayExclusive == null) {
            bpmGatewayExclusive = new ArrayList<BpmGatewayExclusive>();
        }
        return this.bpmGatewayExclusive;
    }

    /**
     * Gets the value of the bpmEndEvent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmEndEvent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmEndEvent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmEndEvent }
     * 
     * 
     */
    public List<BpmEndEvent> getBpmEndEvent() {
        if (bpmEndEvent == null) {
            bpmEndEvent = new ArrayList<BpmEndEvent>();
        }
        return this.bpmEndEvent;
    }

    /**
     * Gets the value of the bpmIntermediateEvent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmIntermediateEvent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmIntermediateEvent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmIntermediateEvent }
     * 
     * 
     */
    public List<BpmIntermediateEvent> getBpmIntermediateEvent() {
        if (bpmIntermediateEvent == null) {
            bpmIntermediateEvent = new ArrayList<BpmIntermediateEvent>();
        }
        return this.bpmIntermediateEvent;
    }

    /**
     * Gets the value of the bpmScriptTask property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmScriptTask property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmScriptTask().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmScriptTask }
     * 
     * 
     */
    public List<BpmScriptTask> getBpmScriptTask() {
        if (bpmScriptTask == null) {
            bpmScriptTask = new ArrayList<BpmScriptTask>();
        }
        return this.bpmScriptTask;
    }

    /**
     * Gets the value of the bpmServiceTask property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmServiceTask property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmServiceTask().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmServiceTask }
     * 
     * 
     */
    public List<BpmServiceTask> getBpmServiceTask() {
        if (bpmServiceTask == null) {
            bpmServiceTask = new ArrayList<BpmServiceTask>();
        }
        return this.bpmServiceTask;
    }

    /**
     * Gets the value of the bpmSendTask property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmSendTask property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmSendTask().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmSendTask }
     * 
     * 
     */
    public List<BpmSendTask> getBpmSendTask() {
        if (bpmSendTask == null) {
            bpmSendTask = new ArrayList<BpmSendTask>();
        }
        return this.bpmSendTask;
    }

    /**
     * Gets the value of the bpmReciveTask property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmReciveTask property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmReciveTask().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmReciveTask }
     * 
     * 
     */
    public List<BpmReciveTask> getBpmReciveTask() {
        if (bpmReciveTask == null) {
            bpmReciveTask = new ArrayList<BpmReciveTask>();
        }
        return this.bpmReciveTask;
    }

    /**
     * Gets the value of the bpmHandTask property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmHandTask property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmHandTask().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmHandTask }
     * 
     * 
     */
    public List<BpmHandTask> getBpmHandTask() {
        if (bpmHandTask == null) {
            bpmHandTask = new ArrayList<BpmHandTask>();
        }
        return this.bpmHandTask;
    }

    /**
     * Gets the value of the bpmUserTask property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmUserTask property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmUserTask().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmUserTask }
     * 
     * 
     */
    public List<BpmUserTask> getBpmUserTask() {
        if (bpmUserTask == null) {
            bpmUserTask = new ArrayList<BpmUserTask>();
        }
        return this.bpmUserTask;
    }

    /**
     * Gets the value of the bpmProcessTransaction property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the bpmProcessTransaction property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBpmProcessTransaction().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BpmProcessTransaction }
     * 
     * 
     */
    public List<BpmProcessTransaction> getBpmProcessTransaction() {
        if (bpmProcessTransaction == null) {
            bpmProcessTransaction = new ArrayList<BpmProcessTransaction>();
        }
        return this.bpmProcessTransaction;
    }

}
