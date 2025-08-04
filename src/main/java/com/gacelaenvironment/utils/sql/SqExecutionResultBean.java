/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.sql;

/**
 *
 * @author Eduardo IT
 */
public class SqExecutionResultBean  {
    
    private String errors;
    private String warnnings;
    private SqlResultTable sqlResultTable;

    public SqExecutionResultBean() {
        super();
        
        this.errors = "";
        this.warnnings = "";
        this.sqlResultTable = null;
        
    }

    public String getErrors() {
        return errors;
    }

    public void setErrors(String errors) {
        this.errors = errors;
    }

    public String getWarnnings() {
        return warnnings;
    }

    public void setWarnnings(String warnnings) {
        this.warnnings = warnnings;
    }

    public SqlResultTable getSqlResultTable() {
        return sqlResultTable;
    }

    public void setSqlResultTable(SqlResultTable sqlResultTable) {
        this.sqlResultTable = sqlResultTable;
    }
    
    
}
