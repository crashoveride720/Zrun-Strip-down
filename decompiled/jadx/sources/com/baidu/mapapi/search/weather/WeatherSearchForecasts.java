package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherSearchForecasts implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchForecasts> CREATOR = new C3910a();

    /* JADX INFO: renamed from: a */
    private String f19664a;

    /* JADX INFO: renamed from: b */
    private String f19665b;

    /* JADX INFO: renamed from: c */
    private int f19666c;

    /* JADX INFO: renamed from: d */
    private int f19667d;

    /* JADX INFO: renamed from: e */
    private String f19668e;

    /* JADX INFO: renamed from: f */
    private String f19669f;

    /* JADX INFO: renamed from: g */
    private String f19670g;

    /* JADX INFO: renamed from: h */
    private String f19671h;

    /* JADX INFO: renamed from: i */
    private String f19672i;

    /* JADX INFO: renamed from: j */
    private String f19673j;

    /* JADX INFO: renamed from: k */
    private int f19674k;

    public WeatherSearchForecasts(Parcel parcel) {
        this.f19664a = parcel.readString();
        this.f19665b = parcel.readString();
        this.f19666c = parcel.readInt();
        this.f19667d = parcel.readInt();
        this.f19668e = parcel.readString();
        this.f19669f = parcel.readString();
        this.f19670g = parcel.readString();
        this.f19671h = parcel.readString();
        this.f19672i = parcel.readString();
        this.f19673j = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAirQualityIndex() {
        return this.f19674k;
    }

    public String getDate() {
        return this.f19664a;
    }

    public int getHighestTemp() {
        return this.f19667d;
    }

    public int getLowestTemp() {
        return this.f19666c;
    }

    public String getPhenomenonDay() {
        return this.f19672i;
    }

    public String getPhenomenonNight() {
        return this.f19673j;
    }

    public String getWeek() {
        return this.f19665b;
    }

    public String getWindDirectionDay() {
        return this.f19670g;
    }

    public String getWindDirectionNight() {
        return this.f19671h;
    }

    public String getWindPowerDay() {
        return this.f19668e;
    }

    public String getWindPowerNight() {
        return this.f19669f;
    }

    public void setAirQualityIndex(int i10) {
        this.f19674k = i10;
    }

    public void setDate(String str) {
        this.f19664a = str;
    }

    public void setHighestTemp(int i10) {
        this.f19667d = i10;
    }

    public void setLowestTemp(int i10) {
        this.f19666c = i10;
    }

    public void setPhenomenonDay(String str) {
        this.f19672i = str;
    }

    public void setPhenomenonNight(String str) {
        this.f19673j = str;
    }

    public void setWeek(String str) {
        this.f19665b = str;
    }

    public void setWindDirectionDay(String str) {
        this.f19670g = str;
    }

    public void setWindDirectionNight(String str) {
        this.f19671h = str;
    }

    public void setWindPowerDay(String str) {
        this.f19668e = str;
    }

    public void setWindPowerNight(String str) {
        this.f19669f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19664a);
        parcel.writeString(this.f19665b);
        parcel.writeInt(this.f19666c);
        parcel.writeInt(this.f19667d);
        parcel.writeString(this.f19668e);
        parcel.writeString(this.f19669f);
        parcel.writeString(this.f19670g);
        parcel.writeString(this.f19671h);
        parcel.writeString(this.f19672i);
        parcel.writeString(this.f19673j);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.weather.WeatherSearchForecasts$a */
    public static class C3910a implements Parcelable.Creator<WeatherSearchForecasts> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecasts createFromParcel(Parcel parcel) {
            return new WeatherSearchForecasts(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecasts[] newArray(int i10) {
            return new WeatherSearchForecasts[i10];
        }
    }

    public WeatherSearchForecasts() {
    }
}
