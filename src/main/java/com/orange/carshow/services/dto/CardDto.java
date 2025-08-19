package com.orange.carshow.services.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

import lombok.Data;
import lombok.Getter;

@Data
public class CardDto {
    private String thumbnail;
    private long makeId;
    private long modelId;

    private Details make;

    private Details model;

    private long year;
    private long price;
    private long carStatus;

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public long getMakeId() {
        return makeId;
    }

    public void setMakeId(long makeId) {
        this.makeId = makeId;
    }

    public long getModelId() {
        return modelId;
    }

    public void setModelId(long modelId) {
        this.modelId = modelId;
    }

    public Details getMake() {
        return make;
    }

    public void setMake(Details make) {
        this.make = make;
    }

    public Details getModel() {
        return model;
    }

    public void setModel(Details model) {
        this.model = model;
    }

    public long getYear() {
        return year;
    }

    public void setYear(long year) {
        this.year = year;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public long getCarStatus() {
        return carStatus;
    }

    public void setCarStatus(long carStatus) {
        this.carStatus = carStatus;
    }
}


//private long carStatus;
//}
