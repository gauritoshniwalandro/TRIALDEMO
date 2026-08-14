package com.example.art_gallery.pojo;

public class AllArtistsPojoClass {

    String id,image,name,country,yearsactive,famouswork;

    public AllArtistsPojoClass(String id, String image, String name, String country, String yearsactive, String famouswork) {
        this.id = id;
        this.image = image;
        this.name = name;
        this.country = country;
        this.yearsactive = yearsactive;
        this.famouswork = famouswork;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getYearsactive() {
        return yearsactive;
    }

    public void setYearsactive(String yearsactive) {
        this.yearsactive = yearsactive;
    }

    public String getFamouswork() {
        return famouswork;
    }

    public void setFamouswork(String famouswork) {
        this.famouswork = famouswork;
    }
}
