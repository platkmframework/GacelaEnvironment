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
 * @author Eduardo IT
 */
public class SqlResultTable {
    
    List<String> columNames;
    List<SqlResultRow> listSqlResultRows;

    public SqlResultTable() {
        columNames = new ArrayList<>();
        listSqlResultRows = new ArrayList<>();
    }
 
    public void addColumnName(String columnName) {
        columNames.add(columnName);
    }

    public void addRow(SqlResultRow sqlResultRow) {
        listSqlResultRows.add(sqlResultRow);
    }
    
    
    
    public List<String> getColumNames() {
        return columNames;
    }

    public void setColumNames(List<String> columNames) {
        this.columNames = columNames;
    }

    public List<SqlResultRow> getListSqlResultRows() {
        return listSqlResultRows;
    }

    public void setListSqlResultRows(List<SqlResultRow> listSqlResultRows) {
        this.listSqlResultRows = listSqlResultRows;
    }


    
    
}
