package com.gacelaenvironment.model.vo;
  
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

public class MethodActionVO   extends NameVO{
   
    protected LogicRemoveList<MethodParametersVO> methodParameters;

    public MethodActionVO()
    {
        super();
        addObjectMethodToProcess("methodParameters",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);        
        
    }

    
       
    public LogicRemoveList<MethodParametersVO> getMethodParameters() {
        if (methodParameters == null) {
            methodParameters = new LogicRemoveList<>();
        }
        return this.methodParameters;
    }

}
