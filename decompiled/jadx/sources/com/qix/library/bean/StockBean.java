package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class StockBean {
    private double Increase;
    private String code;
    private double currentPrice;
    private String name;
    public long time;
    public double todayHighPrice;
    public double todayLowPrice;

    public String getCode() {
        return this.code;
    }

    public double getCurrentPrice() {
        return this.currentPrice;
    }

    public double getIncrease() {
        return this.Increase;
    }

    public String getName() {
        return this.name;
    }

    public long getTime() {
        return this.time;
    }

    public double getTodayHighPrice() {
        return this.todayHighPrice;
    }

    public double getTodayLowPrice() {
        return this.todayLowPrice;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setCurrentPrice(double d10) {
        this.currentPrice = d10;
    }

    public void setIncrease(double d10) {
        this.Increase = d10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setTodayHighPrice(double d10) {
        this.todayHighPrice = d10;
    }

    public void setTodayLowPrice(double d10) {
        this.todayLowPrice = d10;
    }

    public String toString() {
        return "StockBean{code='" + this.code + "', name='" + this.name + "', Increase=" + this.Increase + ", currentPrice=" + this.currentPrice + ", todayHighPrice=" + this.todayHighPrice + ", todayLowPrice=" + this.todayLowPrice + ", time=" + this.time + '}';
    }
}
