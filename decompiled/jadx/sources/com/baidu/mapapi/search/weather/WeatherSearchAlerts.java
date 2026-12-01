package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherSearchAlerts implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchAlerts> CREATOR = new C3908a();

    /* JADX INFO: renamed from: a */
    private String f19652a;

    /* JADX INFO: renamed from: b */
    private String f19653b;

    /* JADX INFO: renamed from: c */
    private String f19654c;

    /* JADX INFO: renamed from: d */
    private String f19655d;

    public WeatherSearchAlerts(Parcel parcel) {
        this.f19652a = parcel.readString();
        this.f19653b = parcel.readString();
        this.f19654c = parcel.readString();
        this.f19655d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDesc() {
        return this.f19655d;
    }

    public String getLevel() {
        return this.f19653b;
    }

    public String getTitle() {
        return this.f19654c;
    }

    public String getType() {
        return this.f19652a;
    }

    public void setDesc(String str) {
        this.f19655d = str;
    }

    public void setLevel(String str) {
        this.f19653b = str;
    }

    public void setTitle(String str) {
        this.f19654c = str;
    }

    public void setType(String str) {
        this.f19652a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19652a);
        parcel.writeString(this.f19653b);
        parcel.writeString(this.f19654c);
        parcel.writeString(this.f19655d);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.weather.WeatherSearchAlerts$a */
    public static class C3908a implements Parcelable.Creator<WeatherSearchAlerts> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchAlerts createFromParcel(Parcel parcel) {
            return new WeatherSearchAlerts(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchAlerts[] newArray(int i10) {
            return new WeatherSearchAlerts[i10];
        }
    }

    public WeatherSearchAlerts() {
    }
}
