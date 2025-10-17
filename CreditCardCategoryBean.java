/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.beans;

/**
 *
 * @author MUKHTIAR ALI CHANDIO
 */
public class CreditCardCategoryBean {
    
    
    private int typeId;
    private String cardName;
    private String remarks;
    
    
   public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public int getTypeId() {
        return typeId;
    }
    
    public void setTypeId(int typeId){
        this.typeId=typeId;
    }
    
    
    
    
    public String toString(){
        
        return cardName;
        
    }

    
    
    
    
    
    
    
    
    
    
}//end of 