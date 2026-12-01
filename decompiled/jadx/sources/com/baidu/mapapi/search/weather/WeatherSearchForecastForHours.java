package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherSearchForecastForHours implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchForecastForHours> CREATOR = new C3909a();

    /* JADX INFO: renamed from: a */
    private int f19656a;

    /* JADX INFO: renamed from: b */
    private String f19657b;

    /* JADX INFO: renamed from: c */
    private String f19658c;

    /* JADX INFO: renamed from: d */
    private String f19659d;

    /* JADX INFO: renamed from: e */
    private int f19660e;

    /* JADX INFO: renamed from: f */
    private int f19661f;

    /* JADX INFO: renamed from: g */
    private String f19662g;

    /* JADX INFO: renamed from: h */
    private int f19663h;

    public WeatherSearchForecastForHours(Parcel parcel) {
        this.f19656a = parcel.readInt();
        this.f19657b = parcel.readString();
        this.f19658c = parcel.readString();
        this.f19659d = parcel.readString();
        this.f19660e = parcel.readInt();
        this.f19661f = parcel.readInt();
        this.f19662g = parcel.readString();
        this.f19663h = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getClouds() {
        return this.f19661f;
    }

    public String getDataTime() {
        return this.f19657b;
    }

    public int getHourlyPrecipitation() {
        return this.f19663h;
    }

    public String getPhenomenon() {
        return this.f19662g;
    }

    public int getRelativeHumidity() {
        return this.f19656a;
    }

    public int getTemperature() {
        return this.f19660e;
    }

    public String getWindDirection() {
        return this.f19658c;
    }

    public String getWindPower() {
        return this.f19659d;
    }

    public void setClouds(int i10) {
        this.f19661f = i10;
    }

    public void setDataTime(String str) {
        this.f19657b = str;
    }

    public void setHourlyPrecipitation(int i10) {
        this.f19663h = i10;
    }

    public void setPhenomenon(String str) {
        this.f19662g = str;
    }

    public void setRelativeHumidity(int i10) {
        this.f19656a = i10;
    }

    public void setTemperature(int i10) {
        this.f19660e = i10;
    }

    public void setWindDirection(String str) {
        this.f19658c = str;
    }

    public void setWindPower(String str) {
        this.f19659d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19656a);
        parcel.writeString(this.f19657b);
        parcel.writeString(this.f19658c);
        parcel.writeString(this.f19659d);
        parcel.writeInt(this.f19660e);
        parcel.writeInt(this.f19661f);
        parcel.writeString(this.f19662g);
        parcel.writeInt(this.f19663h);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.weather.WeatherSearchForecastForHours$a */
    public static class C3909a implements Parcelable.Creator<WeatherSearchForecastForHours> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecastForHours createFromParcel(Parcel parcel) {
            return new WeatherSearchForecastForHours(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecastForHours[] newArray(int i10) {
            return new WeatherSearchForecastForHours[i10];
        }
    }

    public WeatherSearchForecastForHours() {
    }
}
