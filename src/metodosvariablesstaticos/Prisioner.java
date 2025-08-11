/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metodosvariablesstaticos;

/**
 *
 * @author tovar
 */
public class Prisioner {
    private String Name;
    private double Height;
    private int Sentence;
    private Cell cell;
    
    public Prisioner(){
        System.out.println("Llego al constructor");
    }
    public Prisioner(String Name){
        this.Name = Name;   
    }
    public Prisioner(String Name, double Height){
        this.Name = Name;
        this.Height=Height;
        
    }
    public Prisioner(String Name, double Height, int Sentence, Cell cell){
        this.Name=Name;
        this.Height=Height;
        this.Sentence=Sentence;
        this.cell=cell;
    }
    public String toString(){
        return String.valueOf(cell.isIsOpen());
    }
    
    
    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public double getHeight() {
        return Height;
    }

    public void setHeight(double Height) {
        this.Height = Height;
    }

    public int getSentence() {
        return Sentence;
    }

    public void setSentence(int Sentence) {
        this.Sentence = Sentence;
    }   

    Object getCell() {
        throw new UnsupportedOperationException("Not supported yet."); //
    }
}

   

    

