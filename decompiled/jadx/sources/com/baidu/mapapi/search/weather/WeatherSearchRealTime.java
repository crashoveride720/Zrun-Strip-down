package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherSearchRealTime implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchRealTime> CREATOR = new C3912a();

    /* JADX INFO: renamed from: a */
    private int f19685a;

    /* JADX INFO: renamed from: b */
    private int f19686b;

    /* JADX INFO: renamed from: c */
    private String f19687c;

    /* JADX INFO: renamed from: d */
    private String f19688d;

    /* JADX INFO: renamed from: e */
    private String f19689e;

    /* JADX INFO: renamed from: f */
    private int f19690f;

    /* JADX INFO: renamed from: g */
    private String f19691g;

    /* JADX INFO: renamed from: h */
    private int f19692h;

    /* JADX INFO: renamed from: i */
    private float f19693i;

    /* JADX INFO: renamed from: j */
    private int f19694j;

    /* JADX INFO: renamed from: k */
    private int f19695k;

    /* JADX INFO: renamed from: l */
    private int f19696l;

    /* JADX INFO: renamed from: m */
    private int f19697m;

    /* JADX INFO: renamed from: n */
    private int f19698n;

    /* JADX INFO: renamed from: o */
    private int f19699o;

    /* JADX INFO: renamed from: p */
    private int f19700p;

    /* JADX INFO: renamed from: q */
    private float f19701q;

    public WeatherSearchRealTime(Parcel parcel) {
        this.f19685a = parcel.readInt();
        this.f19686b = parcel.readInt();
        this.f19687c = parcel.readString();
        this.f19688d = parcel.readString();
        this.f19689e = parcel.readString();
        this.f19690f = parcel.readInt();
        this.f19691g = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAirQualityIndex() {
        return this.f19699o;
    }

    public float getCO() {
        return this.f19701q;
    }

    public int getClouds() {
        return this.f19692h;
    }

    public float getHourlyPrecipitation() {
        return this.f19693i;
    }

    public int getNO2() {
        return this.f19697m;
    }

    public int getO3() {
        return this.f19695k;
    }

    public int getPM10() {
        return this.f19700p;
    }

    public int getPM2_5() {
        return this.f19696l;
    }

    public String getPhenomenon() {
        return this.f19687c;
    }

    public int getRelativeHumidity() {
        return this.f19685a;
    }

    public int getSO2() {
        return this.f19698n;
    }

    public int getSensoryTemp() {
        return this.f19686b;
    }

    public int getTemperature() {
        return this.f19690f;
    }

    public String getUpdateTime() {
        return this.f19689e;
    }

    public int getVisibility() {
        return this.f19694j;
    }

    public String getWindDirection() {
        return this.f19688d;
    }

    public String getWindPower() {
        return this.f19691g;
    }

    public void setAirQualityIndex(int i10) {
        this.f19699o = i10;
    }

    public void setCO(float f10) {
        this.f19701q = f10;
    }

    public void setClouds(int i10) {
        this.f19692h = i10;
    }

    public void setHourlyPrecipitation(float f10) {
        this.f19693i = f10;
    }

    public void setNO2(int i10) {
        this.f19697m = i10;
    }

    public void setO3(int i10) {
        this.f19695k = i10;
    }

    public void setPM10(int i10) {
        this.f19700p = i10;
    }

    public void setPM2_5(int i10) {
        this.f19696l = i10;
    }

    public void setPhenomenon(String str) {
        this.f19687c = str;
    }

    public void setRelativeHumidity(int i10) {
        this.f19685a = i10;
    }

    public void setSO2(int i10) {
        this.f19698n = i10;
    }

    public void setSensoryTemp(int i10) {
        this.f19686b = i10;
    }

    public void setTemperature(int i10) {
        this.f19690f = i10;
    }

    public void setUpdateTime(String str) {
        this.f19689e = str;
    }

    public void setVisibility(int i10) {
        this.f19694j = i10;
    }

    public void setWindDirection(String str) {
        this.f19688d = str;
    }

    public void setWindPower(String str) {
        this.f19691g = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19685a);
        parcel.writeInt(this.f19686b);
        parcel.writeString(this.f19687c);
        parcel.writeString(this.f19688d);
        parcel.writeString(this.f19689e);
        parcel.writeInt(this.f19690f);
        parcel.writeString(this.f19691g);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.weather.WeatherSearchRealTime$a */
    public static class C3912a implements Parcelable.Creator<WeatherSearchRealTime> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchRealTime createFromParcel(Parcel parcel) {
            return new WeatherSearchRealTime(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchRealTime[] newArray(int i10) {
            return new WeatherSearchRealTime[i10];
        }
    }

    public WeatherSearchRealTime() {
    }
}
