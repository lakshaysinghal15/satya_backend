package com.satyakirah.backend;

public class Volunteer {

    private int id;
    private String name;
    private String phone;
    private String email;
    private String city;
    private String state;
    private Integer age;
    private String areas;         // stored as a comma-separated string, e.g. "Education,Environment"
    private String availability;
    private String policy;
    private String freedomOfSpeech;
    private String hinduRashtra;
    private String restrictions;
    private String nationOrReligion;
    private String why;
    private String referral;
    private String submittedAt;

    public Volunteer() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getAreas() {
        return areas;
    }

    public void setAreas(String areas) {
        this.areas = areas;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getPolicy() {
        return policy;
    }

    public void setPolicy(String policy) {
        this.policy = policy;
    }

    public String getFreedomOfSpeech() {
        return freedomOfSpeech;
    }

    public void setFreedomOfSpeech(String freedomOfSpeech) {
        this.freedomOfSpeech = freedomOfSpeech;
    }

    public String getHinduRashtra() {
        return hinduRashtra;
    }

    public void setHinduRashtra(String hinduRashtra) {
        this.hinduRashtra = hinduRashtra;
    }

    public String getRestrictions() {
        return restrictions;
    }

    public void setRestrictions(String restrictions) {
        this.restrictions = restrictions;
    }

    public String getNationOrReligion() {
        return nationOrReligion;
    }

    public void setNationOrReligion(String nationOrReligion) {
        this.nationOrReligion = nationOrReligion;
    }

    public String getWhy() {
        return why;
    }

    public void setWhy(String why) {
        this.why = why;
    }

    public String getReferral() {
        return referral;
    }

    public void setReferral(String referral) {
        this.referral = referral;
    }

    public String getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(String submittedAt) {
        this.submittedAt = submittedAt;
    }
}
