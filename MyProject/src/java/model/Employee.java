/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nhat ANh
 */
public class Employee extends BaseModel{
    private String name;
    private Department dept;
    private Employee Supervisor;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Department getDept() {
        return dept;
    }

    public void setDept(Department dept) {
        this.dept = dept;
    }

    public Employee getSupervisor() {
        return Supervisor;
    }

    public void setSupervisor(Employee Supervisor) {
        this.Supervisor = Supervisor;
    }
    
    
}
