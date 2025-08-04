package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;


 
public class LayoutFieldVO extends NameVO{
  
    protected String comment; //comentario
    protected String parentId;// parent id, just like Page, View, Search Page
    protected String type; // HTML Tag Type, input, select
    protected String objectId; //el objeto de base de datos correspondiente
    protected String comboConstanstListId;//identificador de la tabla valtab
    protected ComboScriptVO comboScript; //script que para devolver informacion al combo
    protected OnChangeActionVO onChangeAction; //operacion cdo cambia el valor el control 
    protected boolean visible;//oculta el campo para el layout
    private String label;//etiqueta a mostrar en el layout
    
    public LayoutFieldVO() {
        
        getListAttributesName().add("comment"); 
        getListAttributesName().add("parentId"); 
        getListAttributesName().add("type"); 
        getListAttributesName().add("objectId"); 
        getListAttributesName().add("comboConstanstListId"); 
        getListAttributesName().add("visible"); 
        getListAttributesName().add("label"); 
        
        addObjectMethodToProcess("comboScript",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false); 
        addObjectMethodToProcess("onChangeAction",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false); 
        
    }

    
     

    /**
     * Gets the value of the comment property.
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
     * Sets the value of the comment property.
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
     * Gets the value of the parentId property.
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
     * Sets the value of the parentId property.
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
     * Gets the value of the type property.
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
     * Sets the value of the type property.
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
     * Gets the value of the objectId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getObjectId() {
        return objectId;
    }

    /**
     * Sets the value of the objectId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setObjectId(String value) {
        this.objectId = value;
    }

    /**
     * Gets the value of the comboScript property.
     * 
     * @return
     *     possible object is
     *     {@link ComboScript }
     *     
     */
    public ComboScriptVO getComboScript() {
        return comboScript;
    }

    /**
     * Sets the value of the comboScript property.
     * 
     * @param value
     *     allowed object is
     *     {@link ComboScript }
     *     
     */
    public void setComboScript(ComboScriptVO value) {
        this.comboScript = value;
    }

    /**
     * Gets the value of the onChangeAction property.
     * 
     * @return
     *     possible object is
     *     {@link OnChangeAction }
     *     
     */
    public OnChangeActionVO getOnChangeAction() {
        return onChangeAction;
    }

    /**
     * Sets the value of the onChangeAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link OnChangeAction }
     *     
     */
    public void setOnChangeAction(OnChangeActionVO value) {
        this.onChangeAction = value;
    }

    /**
     * Gets the value of the comboConstanstListId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComboConstanstListId() {
        return comboConstanstListId;
    }

    /**
     * Sets the value of the comboConstanstListId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComboConstanstListId(String value) {
        this.comboConstanstListId = value;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void setLabel(String txt) {
        this.label = txt;
    }

    public String getLabel() {
        return this.label;
    }
    
    

}
