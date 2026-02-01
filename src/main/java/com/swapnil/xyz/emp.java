package com.swapnil.xyz;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class emp {

    @Id
    private int aid;
    private String name;
    private String tech;

    @OneToMany(fetch = FetchType.EAGER)  // Changed from @OneToOne
    private List<laptop> laptops;  // Changed to List<laptop> and plural name

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    // Changed to plural methods accepting/returning List
    public List<laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<laptop> laptops) {
        this.laptops = laptops;
    }

    @Override
    public String toString() {
        return "emp{" +
                "aid=" + aid +
                ", name='" + name + '\'' +
                ", tech='" + tech + '\'' +
                ", laptops=" + laptops +  // Changed to laptops
                '}';
    }
}
