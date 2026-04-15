package com.helppet.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class APIResponse {
    private int id;
    private String name;
    private String temperament;
    private String origin;

    @JsonProperty("life_span")
    private String lifeSpan;

    @JsonProperty("bred_for")
    private String bredFor;

    @JsonProperty("breed_group")
    private String breedGroup;

    @JsonProperty("reference_image_id")
    private String referenceImageId;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTemperament() { return temperament; }
    public void setTemperament(String temperament) { this.temperament = temperament; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getLifeSpan() { return lifeSpan; }
    public void setLifeSpan(String lifeSpan) { this.lifeSpan = lifeSpan; }

    public String getBredFor() { return bredFor; }
    public void setBredFor(String bredFor) { this.bredFor = bredFor; }

    public String getBreedGroup() { return breedGroup; }
    public void setBreedGroup(String breedGroup) { this.breedGroup = breedGroup; }

    public String getReferenceImageId() { return referenceImageId; }
    public void setReferenceImageId(String referenceImageId) { this.referenceImageId = referenceImageId; }
}