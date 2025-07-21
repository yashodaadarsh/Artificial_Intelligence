package org.adarsh.ChangeTableAndColumnName;

import jakarta.persistence.*;

@Entity(name = "alien_table") // changing the entity name
@Table(name = "alien_table") // changes the table name
// TableName -> EntityName -> Class Name
public class Alien {
    @Id
    private int aid;
    @Column(name = "alien_name") // changes the column name to alien name instead of aname
    private String aname;
    @Transient // The tech column doesn't saves to the database
    private String tech;

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                ", tech='" + tech + '\'' +
                '}';
    }
}
