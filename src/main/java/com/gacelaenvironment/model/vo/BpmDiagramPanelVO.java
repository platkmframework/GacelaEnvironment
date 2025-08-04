package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.model.vo.utils.PanelVO;
import java.util.List;


 
public class BpmDiagramPanelVO extends PanelVO {

    private List listSelectedRoles;
     
    public BpmDiagramPanelVO() {
        super();
    }
 
    
   public List getListSelectedRoles() {
        if (listSelectedRoles == null) {
            listSelectedRoles = new java.util.ArrayList<>();
        }       
        return listSelectedRoles;
    }    

}
