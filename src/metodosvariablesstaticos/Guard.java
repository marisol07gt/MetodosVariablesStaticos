/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metodosvariablesstaticos;

/**
 *
 * @author tovar
 */
public class Guard {
    private String name;
    private int age;
    private Prisioner prisioner;
    private Cell cell;
    
    
    public Guard(){
        
    }
    public Guard(String name){
        
      this.name=name;
    }
    public Guard(String name, int age){
        this.name=name;
        this.age=age;
    }
     public Guard(String name, int age, Prisioner prisioner){
        this.name=name;
        this.age=age;
        this.prisioner=prisioner;
    }
     public Guard(String name, int age, Prisioner prisioner, Cell cell){
        this.name=name;
        this.age=age;
        this.prisioner=prisioner;
        this.cell=cell;
    }
            
            
    public void setCellStatus(){//set es public void
        this.cell.setIsOpen(!this.cell.isIsOpen());
    }
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Prisioner getPrisioner() {
        return prisioner;
    }

    public void setPrisioner(Prisioner prisioner) {
        this.prisioner = prisioner;
    }

    public Cell getCell() {
        return cell;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
    }
    
}

   
