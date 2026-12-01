package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherLifeIndexes implements Parcelable {
    public static final Parcelable.Creator<WeatherLifeIndexes> CREATOR = new C3906a();

    /* JADX INFO: renamed from: a */
    private String f19642a;

    /* JADX INFO: renamed from: b */
    private String f19643b;

    /* JADX INFO: renamed from: c */
    private String f19644c;

    public WeatherLifeIndexes(Parcel parcel) {
        setName(parcel.readString());
        setBrief(parcel.readString());
        setDetail(parcel.readString());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBrief() {
        return this.f19643b;
    }

    public String getDetail() {
        return this.f19644c;
    }

    public String getName() {
        return this.f19642a;
    }

    public void setBrief(String str) {
        this.f19643b = str;
    }

    public void setDetail(String str) {
        this.f19644c = str;
    }

    public void setName(String str) {
        this.f19642a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(getName());
        parcel.writeString(getBrief());
        parcel.writeString(getDetail());
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.weather.WeatherLifeIndexes$a */
    public static class C3906a implements Parcelable.Creator<WeatherLifeIndexes> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherLifeIndexes createFromParcel(Parcel parcel) {
            return new WeatherLifeIndexes(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherLifeIndexes[] newArray(int i10) {
            return new WeatherLifeIndexes[i10];
        }
    }

    public WeatherLifeIndexes() {
    }
}
