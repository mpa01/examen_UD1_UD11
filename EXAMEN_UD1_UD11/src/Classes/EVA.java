/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

/**
 *
 * @author Mark
 */
public class EVA implements Comparable<EVA>{
    private int id;
    private String countryId;
    private String vehicleId;
    private LocalDate  date;
    private LocalTime duration;
    private String purpose;
    private Set<String> crew;
    
    public EVA(int id, String countryId, String vehicleId, LocalDate date, LocalTime duration, String purpose){
        setId(id);
        setCountryId(countryId);
        setVehicleId(vehicleId);
        setDate(date);
        setDuration(duration);
        setPurpose(purpose);
    }
    @Override
    public int compareTo(EVA e){
        if (this.id > e.id) return 1;
        else if (this.id < e.id) return -1;
        else return 0;
    }

    public Set<String> getCrew() {
        return crew;
    }

    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setDuration(LocalTime duration) {
        this.duration = duration;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public void setCrew(Set<String> crew) {
        this.crew = crew;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + this.id;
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
        final EVA other = (EVA) obj;
        return this.id == other.id;
    }

    @Override
    public String toString() {
        return "EVA{" + "id=" + id + ", countryId=" + countryId + ", vehicleId=" + vehicleId + ", date=" + date + ", duration=" + duration + ", purpose=" + purpose + ", crew=" + crew + '}';
    }
    
    
}
