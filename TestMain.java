/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jframes;

import com.databaseManager.DatabaseManager;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author MUKHTIAR ALI CHANDIO
 */
public class TestMain {
    
    public static void main(String args[]){
        
        try {
            DatabaseManager db=new DatabaseManager();
            db.getProductCategory();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        
    }
    
    
}
