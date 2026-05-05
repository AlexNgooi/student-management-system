package com.example.studentms.entity;

import jakarta.persistence.*;

@Entity
@Table(name= "class_groups")
public class ClassGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String groupName;
    private String semester;
    private Integer intakeYear;

    @ManyToOne
    @JoinColumn(name="department_id")
    private Department department;

    public ClassGroup() {
    }

    public ClassGroup(String groupName, String semester, Integer intakeYear, Department department) {
        this.groupName = groupName;
        this.semester = semester;
        this.intakeYear = intakeYear;
        this.department = department;
    }
    // unique key
    public Long getId() {
        return id;
    }
    //groupName
    public String getGroupName() {
        return groupName;
    }
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }
    //intakeYear
    public Integer getIntakeYear() {
        return intakeYear;
    }
    public void setIntakeYear(Integer intakeYear) {
        this.intakeYear = intakeYear;
    }
    //semester
    public String getSemester(){
        return semester;
    }
    public void setSemester(String semester){
        this.semester = semester;
    }
    //department
    public Department getDepartment() {
        return department;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }
}
