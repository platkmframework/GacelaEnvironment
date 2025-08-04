package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess; 

 
public class ExtensionSructureVO extends NameVO {
 
    protected LogicRemoveList<DiagramElementVO> diagramElement; 
    protected LogicRemoveList<StereotypeVO> stereotype; 
    protected LogicRemoveList<TaggedValueVO> taggedValue;
    
    
    public ExtensionSructureVO()
    {
        addObjectMethodToProcess("diagramElement",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
        addObjectMethodToProcess("stereotype",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
        addObjectMethodToProcess("taggedValue",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
    }

    /**
     * Gets the value of the diagramElement property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the diagramElement property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDiagramElement().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DiagramElement }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<DiagramElementVO> getDiagramElement() {
        if (diagramElement == null) {
            diagramElement = new LogicRemoveList<>();
        }
        return this.diagramElement;
    }

    /**
     * Gets the value of the stereotype property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the stereotype property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStereotype().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Stereotype }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<StereotypeVO> getStereotype() {
        if (stereotype == null) {
            stereotype = new LogicRemoveList<>();
        }
        return this.stereotype;
    }

    /**
     * Gets the value of the taggedValue property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the taggedValue property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTaggedValue().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TaggedValue }
     * 
     * 
     */
    public LogicRemoveList<TaggedValueVO> getTaggedValue() {
        if (taggedValue == null) {
            taggedValue = new LogicRemoveList<>();
        }
        return this.taggedValue;
    }

}
