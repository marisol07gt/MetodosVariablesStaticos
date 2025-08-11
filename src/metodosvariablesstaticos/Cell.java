/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metodosvariablesstaticos;

/**
 *
 * @author tovar
 */
public class Cell {
    private String name;
    private boolean isOpen;
    public static final String QUALITY = "regular";

    public Cell(String name, boolean isOpen) {
        this.name = name;
        this.isOpen = isOpen;
    }
    
   
    public String getQuality(){
        return Cell.QUALITY;
        
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isIsOpen() {
        return isOpen;
    }

    public void setIsOpen(boolean isOpen) {
        this.isOpen = isOpen;
    }
   
    
}
