package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherSearchLocation implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchLocation> CREATOR = new C3911a();

    /* JADX INFO: renamed from: a */
    private String f19675a;

    /* JADX INFO: renamed from: b */
    private String f19676b;

    /* JADX INFO: renamed from: c */
    private String f19677c;

    /* JADX INFO: renamed from: d */
    private String f19678d;

    /* JADX INFO: renamed from: e */
    private String f19679e;

    public WeatherSearchLocation(Parcel parcel) {
        this.f19675a = parcel.readString();
        this.f19676b = parcel.readString();
        this.f19677c = parcel.readString();
        this.f19678d = parcel.readString();
        this.f19679e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCity() {
        return this.f19677c;
    }

    public String getCountry() {
        return this.f19675a;
    }

    public String getDistrictID() {
        return this.f19679e;
    }

    public String getDistrictName() {
        return this.f19678d;
    }

    public String getProvince() {
        return this.f19676b;
    }

    public void setCity(String str) {
        this.f19677c = str;
    }

    public void setCountry(String str) {
        this.f19675a = str;
    }

    public void setDistrictID(String str) {
        this.f19679e = str;
    }

    public void setDistrictName(String str) {
        this.f19678d = str;
    }

    public void setProvince(String str) {
        this.f19676b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19675a);
        parcel.writeString(this.f19676b);
        parcel.writeString(this.f19677c);
        parcel.writeString(this.f19678d);
        parcel.writeString(this.f19679e);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.weather.WeatherSearchLocation$a */
    public static class C3911a implements Parcelable.Creator<WeatherSearchLocation> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchLocation createFromParcel(Parcel parcel) {
            return new WeatherSearchLocation(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchLocation[] newArray(int i10) {
            return new WeatherSearchLocation[i10];
        }
    }

    public WeatherSearchLocation() {
    }
}
