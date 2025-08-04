/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.bean.diagram;

import com.gacelaenvironment.undoredo.UndoRedoable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public class UndoRedoDiagramElementTranferBean extends UndoRedoDiagramBean{


    private List<DiagramConf> listDiagramConf = new ArrayList<>();
    
    
    public UndoRedoDiagramElementTranferBean(UndoRedoable undoRedoable) {
        super(undoRedoable);
    } 
    
    public void addDiagramInfo(String modelId, String diagramParentId, String diagramId) {
      listDiagramConf.add(new DiagramConf(modelId, diagramParentId, diagramId));
    }

    public List<DiagramConf> getListDiagramConf() {
        return listDiagramConf;
    }

    public void setListDiagramConf(List<DiagramConf> listDiagramConf) {
        this.listDiagramConf = listDiagramConf;
    }
    
    
    public class DiagramConf {

        public String modelId;
        public String diagramId;
        public String diagramElementId;


        public DiagramConf(String modelId, String diagramId, String diagramElementId) {
            this.modelId = modelId;
            this.diagramId = diagramId;
            this.diagramElementId = diagramElementId;
        }
    
    
    }
    
}
