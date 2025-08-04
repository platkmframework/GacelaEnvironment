/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.model.vo.utils;

import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.model.vo.TaggedValueDataVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public abstract class ObjectVO extends NameVO{
      
    protected LogicRemoveList<TaggedValueDataVO> taggedValueData ; 
    protected List<String> stereotypeIds;
    

    public ObjectVO() {
       super();
        init();
    }

    private void init(){
        addObjectMethodToProcess("stereotypeIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
        addObjectMethodToProcess("taggedValueData",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);  
    }
    

     
    
    

    
    //para saber si se procesa como elemento del modelo con referencias
    //y demas informacion o como un objeto con informacion importante
    //a comparar para la actualizacion
    public boolean isModelObject(){
        return modelObject;
    }
    
  
    
    
    public LogicRemoveList<TaggedValueDataVO> getTaggedValueData() {
        if (taggedValueData == null) {
            taggedValueData = new LogicRemoveList<>();
        }
        return this.taggedValueData;
    }

    
    
    public List<String> getStereotypeIds() {
        if (stereotypeIds == null) {
            stereotypeIds = new ArrayList<>();
        }         
        return stereotypeIds;
    }
    



    
    

    
}
