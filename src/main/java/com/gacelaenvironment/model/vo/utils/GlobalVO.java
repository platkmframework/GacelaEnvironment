/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.model.vo.utils;

import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.model.vo.ReferenceVO;
import com.gacelaenvironment.model.vo.RestrictionsVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

/**
 *
 * @author Eduardo IT
 */
public abstract class GlobalVO extends ObjectVO {

    protected LogicRemoveList<ReferenceVO> reference ; 
    protected LogicRemoveList<RestrictionsVO> restrictions ;
    
    public GlobalVO() {
        super();
         addObjectMethodToProcess("reference",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
         addObjectMethodToProcess("restrictions",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);        
    }
    
    
    public LogicRemoveList<ReferenceVO> getReference() {
        if (reference == null) {
            reference = new LogicRemoveList<>();
        }
        return this.reference;
    }


    public LogicRemoveList<RestrictionsVO> getRestrictions() {
        if (restrictions == null) {
            restrictions = new LogicRemoveList<RestrictionsVO>();
        }
        return this.restrictions;
    }    
    
    
}
