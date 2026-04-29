/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.util.Objects;

/**
 *
 * @author Mark
 */
public class Astronaut implements Comparable<Astronaut>{
    private String id;
    
    public Astronaut(String id){
        setId(id);
    }

    @Override
    public int compareTo(Astronaut e){
        if (this.id.equals(e.id)) return 1;
        else if (!this.id.equals(e.id)) return -1;
        else return -1;
    }
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 71 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Astronaut other = (Astronaut) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Astronaut{" + "id=" + id + '}';
    }
    
    
    
}
