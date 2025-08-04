/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.repository.database.util;

import com.gacelaenvironment.repository.database.vo.DataBaseConfigVO;
import com.gacelaenvironment.repository.database.vo.DbMappingVO;

/**
 *
 * @author Eduardo IT
 */
public class DataBaseUtil {
    
    
    public static DbMappingVO  dataBaseMapping(DataBaseConfigVO dataBaseConfigVO, String dataBaseMappingId){
    
       DbMappingVO mappingVO = null;
        
        for (int i = 0; i < dataBaseConfigVO.getDbMapping().size(); i++) {

            DbMappingVO mappingVO1 = dataBaseConfigVO.getDbMapping().get(i);
            if(mappingVO1.getId().equals(dataBaseMappingId)){
                mappingVO = mappingVO1;
                break;
            }
        }
        
        return mappingVO;
    }    
    
}
