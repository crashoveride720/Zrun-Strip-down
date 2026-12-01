package com.baidu.p055ar.marker.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class TranslationPrior {
    private String buildingId;
    private float confidence;
    private long time;
    private int type;

    /* JADX INFO: renamed from: uq */
    private String f15703uq;

    /* JADX INFO: renamed from: ur */
    private float[] f15704ur;

    /* JADX INFO: renamed from: us */
    private float f15705us;

    public TranslationPrior(TranslationPrior translationPrior) {
        this.f15705us = 1.0f;
        this.confidence = 1.0f;
        if (translationPrior == null) {
            return;
        }
        this.f15703uq = translationPrior.getFloorID();
        this.type = translationPrior.getType();
        this.buildingId = translationPrior.getBuildingId();
        this.f15704ur = Arrays.copyOf(translationPrior.getCoordinate(), translationPrior.getCoordinate().length);
        this.f15705us = translationPrior.getPrecision();
        this.confidence = translationPrior.getConfidence();
        this.time = translationPrior.getTime();
    }

    public String getBuildingId() {
        return this.buildingId;
    }

    public float getConfidence() {
        return this.confidence;
    }

    public float[] getCoordinate() {
        return this.f15704ur;
    }

    public String getFloorID() {
        return this.f15703uq;
    }

    public float getPrecision() {
        return this.f15705us;
    }

    public long getTime() {
        return this.time;
    }

    public int getType() {
        return this.type;
    }

    public void setBuildingId(String str) {
        this.buildingId = str;
    }

    public void setConfidence(float f10) {
        this.confidence = f10;
    }

    public void setCoordinate(float[] fArr) {
        this.f15704ur = fArr;
    }

    public void setFloorID(String str) {
        this.f15703uq = str;
    }

    public void setPrecision(float f10) {
        this.f15705us = f10;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public String toString() {
        return "TranslationPrior{type=" + this.type + ", floor_id='" + this.f15703uq + "', building_id='" + this.buildingId + "', prior=" + Arrays.toString(this.f15704ur) + ", prior_accuracy=" + this.f15705us + ", prior_confidence=" + this.confidence + '}';
    }

    public TranslationPrior() {
        this.f15705us = 1.0f;
        this.confidence = 1.0f;
    }
}
