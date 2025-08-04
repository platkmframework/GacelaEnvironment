//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2016.11.09 a las 07:16:28 PM COT 
//


package com.gacelaenvironment.repository.solutions.layout;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.gacelaenvironment.repository.solutions.layout package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _DetailFieldLayoutIds_QNAME = new QName("", "detailFieldLayoutIds");
    private final static QName _ControlType_QNAME = new QName("", "controlType");
    private final static QName _Id_QNAME = new QName("", "id");
    private final static QName _Label_QNAME = new QName("", "label");
    private final static QName _ComboDescriptionFieldsLayout_QNAME = new QName("", "comboDescriptionFieldsLayout");
    private final static QName _Title_QNAME = new QName("", "title");
    private final static QName _ObjectId_QNAME = new QName("", "objectId");
    private final static QName _FieldId_QNAME = new QName("", "fieldId");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.gacelaenvironment.repository.solutions.layout
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FieldLayout }
     * 
     */
    public FieldLayout createFieldLayout() {
        return new FieldLayout();
    }

    /**
     * Create an instance of {@link DetailFieldLayout }
     * 
     */
    public DetailFieldLayout createDetailFieldLayout() {
        return new DetailFieldLayout();
    }

    /**
     * Create an instance of {@link PageLayout }
     * 
     */
    public PageLayout createPageLayout() {
        return new PageLayout();
    }

    /**
     * Create an instance of {@link DetailLayout }
     * 
     */
    public DetailLayout createDetailLayout() {
        return new DetailLayout();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "detailFieldLayoutIds")
    public JAXBElement<String> createDetailFieldLayoutIds(String value) {
        return new JAXBElement<String>(_DetailFieldLayoutIds_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "controlType")
    public JAXBElement<String> createControlType(String value) {
        return new JAXBElement<String>(_ControlType_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "id")
    public JAXBElement<String> createId(String value) {
        return new JAXBElement<String>(_Id_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "label")
    public JAXBElement<String> createLabel(String value) {
        return new JAXBElement<String>(_Label_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "comboDescriptionFieldsLayout")
    public JAXBElement<String> createComboDescriptionFieldsLayout(String value) {
        return new JAXBElement<String>(_ComboDescriptionFieldsLayout_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "title")
    public JAXBElement<String> createTitle(String value) {
        return new JAXBElement<String>(_Title_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "objectId")
    public JAXBElement<String> createObjectId(String value) {
        return new JAXBElement<String>(_ObjectId_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "fieldId")
    public JAXBElement<String> createFieldId(String value) {
        return new JAXBElement<String>(_FieldId_QNAME, String.class, null, value);
    }

}
