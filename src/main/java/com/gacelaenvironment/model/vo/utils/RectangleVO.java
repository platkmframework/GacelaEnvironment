package com.gacelaenvironment.model.vo.utils;
  
import com.gacelaenvironment.model.vo.DiagramBackGroundColorVO;
import com.gacelaenvironment.model.vo.DiagramFontVO;
import com.gacelaenvironment.model.vo.DiagramLineColorVO;
import com.gacelaenvironment.utils.list.NameVO;

public class RectangleVO extends NameVO{

    protected double x;
    protected double y;
    protected double witdh;
    protected double height; 
    protected DiagramLineColorVO diagramLineColor; 
    protected DiagramBackGroundColorVO diagramBackGroundColor; 
    protected DiagramFontVO diagramFont;

    public RectangleVO() {
        
        getListAttributesName().add("x"); 
        getListAttributesName().add("y"); 
        getListAttributesName().add("witdh"); 
        getListAttributesName().add("height"); 
        
        
    }

    
    
    /**
     * Gets the value of the x property.
     * 
     * @return 
     */
    public double getX() {
        return x;
    }

    /**
     * Sets the value of the x property.
     * 
     * @param value
     */
    public void setX(double value) {
        this.x = value;
    }

    /**
     * Gets the value of the y property.
     * 
     * @return 
     */
    public double getY() {
        return y;
    }

    /**
     * Sets the value of the y property.
     * 
     * @param value
     */
    public void setY(double value) {
        this.y = value;
    }

    /**
     * Gets the value of the witdh property.
     * 
     * @return 
     */
    public double getWitdh() {
        return witdh;
    }

    /**
     * Sets the value of the witdh property.
     * 
     * @param value
     */
    public void setWitdh(double value) {
        this.witdh = value;
    }

    /**
     * Gets the value of the height property.
     * 
     * @return 
     */
    public double getHeight() {
        return height;
    }

    /**
     * Sets the value of the height property.
     * 
     * @param value
     */
    public void setHeight(double value) {
        this.height = value;
    }

    /**
     * Gets the value of the diagramLineColor property.
     * 
     * @return
     *     possible object is
     *     {@link DiagramLineColor }
     *     
     */
    public DiagramLineColorVO getDiagramLineColor() {
        return diagramLineColor;
    }

    /**
     * Sets the value of the diagramLineColor property.
     * 
     * @param value
     *     allowed object is
     *     {@link DiagramLineColor }
     *     
     */
    public void setDiagramLineColor(DiagramLineColorVO value) {
        this.diagramLineColor = value;
    }

    /**
     * Gets the value of the diagramBackGroundColor property.
     * 
     * @return
     *     possible object is
     *     {@link DiagramBackGroundColorVO }
     *     
     */
    public DiagramBackGroundColorVO getDiagramBackGroundColor() {
        return diagramBackGroundColor;
    }

    /**
     * Sets the value of the diagramBackGroundColor property.
     * 
     * @param value
     *     allowed object is
     *     {@link DiagramBackGroundColorVO }
     *     
     */
    public void setDiagramBackGroundColor(DiagramBackGroundColorVO value) {
        this.diagramBackGroundColor = value;
    }

    /**
     * Gets the value of the diagramFont property.
     * 
     * @return
     *     possible object is
     *     {@link DiagramFont }
     *     
     */
    public DiagramFontVO getDiagramFont() {
        return diagramFont;
    }

    /**
     * Sets the value of the diagramFont property.
     * 
     * @param value
     *     allowed object is
     *     {@link DiagramFont }
     *     
     */
    public void setDiagramFont(DiagramFontVO value) {
        this.diagramFont = value;
    }

}
