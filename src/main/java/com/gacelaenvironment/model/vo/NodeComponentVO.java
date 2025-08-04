package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.ComponentVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;
 
public class NodeComponentVO extends ComponentVO {
  
    protected String modelId; 
    protected List<NodeComponentVO> nodeComponent;

    public NodeComponentVO() {
        getListAttributesName().add("modelId" ); 
        addObjectMethodToProcess("nodeComponent",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
    }

    public String getModelId() {
        return modelId;
    }

 
    public void setModelId(String value) {
        this.modelId = value;
    }
 
    public List<NodeComponentVO> getNodeComponent() {
        if (nodeComponent == null) {
            nodeComponent = new ArrayList<>();
        }
        return this.nodeComponent;
    }

}
