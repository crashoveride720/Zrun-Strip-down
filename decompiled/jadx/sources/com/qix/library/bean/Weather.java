package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class Weather {
    private int highTemp;
    private int lowTemp;
    private int pollution;
    private int state;
    private int temp;

    public int getHighTemp() {
        return this.highTemp;
    }

    public int getLowTemp() {
        return this.lowTemp;
    }

    public int getPollution() {
        return this.pollution;
    }

    public int getState() {
        return this.state;
    }

    public int getTemp() {
        return this.temp;
    }

    public void setHighTemp(int i10) {
        this.highTemp = i10;
    }

    public void setLowTemp(int i10) {
        this.lowTemp = i10;
    }

    public void setPollution(int i10) {
        this.pollution = i10;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    public void setTemp(int i10) {
        this.temp = i10;
    }

    public String toString() {
        return "Weather{state=" + this.state + ", pollution=" + this.pollution + ", temp=" + this.temp + ", lowTemp=" + this.lowTemp + ", highTemp=" + this.highTemp + '}';
    }
}
