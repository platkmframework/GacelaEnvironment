package com.gacelaenvironment.model.vo;
 
public class DiagramFontVO {
 
    protected String name;
    protected int style;
    protected int size; 
    protected DiagramFontColorVO diagramFontColor;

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
     * Obtiene el valor de la propiedad style.
     * 
     */
    public int getStyle() {
        return style;
    }

    /**
     * Define el valor de la propiedad style.
     * 
     */
    public void setStyle(int value) {
        this.style = value;
    }

    /**
     * Obtiene el valor de la propiedad size.
     * 
     */
    public int getSize() {
        return size;
    }

    /**
     * Define el valor de la propiedad size.
     * 
     */
    public void setSize(int value) {
        this.size = value;
    }

    /**
     * Obtiene el valor de la propiedad diagramFontColor.
     * 
     * @return
     *     possible object is
     *     {@link DiagramFontColor }
     *     
     */
    public DiagramFontColorVO getDiagramFontColor() {
        return diagramFontColor;
    }

    /**
     * Define el valor de la propiedad diagramFontColor.
     * 
     * @param value
     *     allowed object is
     *     {@link DiagramFontColor }
     *     
     */
    public void setDiagramFontColor(DiagramFontColorVO value) {
        this.diagramFontColor = value;
    }

}
