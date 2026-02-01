package com.swapnil.xyz;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class students {


    @Override
    public String toString() {
        return "students{" +
                "id=" + id +
                ", sname='" + sname + '\'' +
                ", age=" + age +
                '}';
    }

    @Id
    private int id;
    private String sname;
    private Integer age;

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }



    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }


}
