/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.sql;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eduado IT
 */
public class SqlResultRow {
    
    private List<String> listRowValue;
 
    public SqlResultRow() {
        listRowValue = new ArrayList<>();
    }
    
    public void addColumnValue(Object object) {
        if(object==null){
            listRowValue.add("");
        }else{
            listRowValue.add(object.toString());
        }
    }
    
    public List<String> getListRowValue() {
        return listRowValue;
    }

    public void setListRowValue(List<String> listRowValue) {
        this.listRowValue = listRowValue;
    }


    
    
    
}
