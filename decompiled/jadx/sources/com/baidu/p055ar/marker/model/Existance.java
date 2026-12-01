package com.baidu.p055ar.marker.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Existance {
    private String type;

    /* JADX INFO: renamed from: uc */
    private double[] f15697uc;

    /* JADX INFO: renamed from: ud */
    private String f15698ud;

    /* JADX INFO: renamed from: ue */
    private String f15699ue;

    public String getDirectionType() {
        return this.f15699ue;
    }

    public double[] getLatlng() {
        return this.f15697uc;
    }

    public String getStreetName() {
        return this.f15698ud;
    }

    public String getType() {
        return this.type;
    }

    public void setDirectionType(String str) {
        this.f15699ue = str;
    }

    public void setLatlng(double[] dArr) {
        this.f15697uc = dArr;
    }

    public void setStreetName(String str) {
        this.f15698ud = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "Existance{type='" + this.type + "', latlng=" + Arrays.toString(this.f15697uc) + ", streetName='" + this.f15698ud + "', directionType='" + this.f15699ue + "'}";
    }
}
