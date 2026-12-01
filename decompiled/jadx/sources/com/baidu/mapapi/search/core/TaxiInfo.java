package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class TaxiInfo implements Parcelable {
    public static final Parcelable.Creator<TaxiInfo> CREATOR = new C3862a();

    /* JADX INFO: renamed from: a */
    private float f19397a;

    /* JADX INFO: renamed from: b */
    private String f19398b;

    /* JADX INFO: renamed from: c */
    private int f19399c;

    /* JADX INFO: renamed from: d */
    private int f19400d;

    /* JADX INFO: renamed from: e */
    private float f19401e;

    /* JADX INFO: renamed from: f */
    private float f19402f;

    public TaxiInfo(Parcel parcel) {
        this.f19397a = parcel.readFloat();
        this.f19398b = parcel.readString();
        this.f19399c = parcel.readInt();
        this.f19400d = parcel.readInt();
        this.f19401e = parcel.readFloat();
        this.f19402f = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDesc() {
        return this.f19398b;
    }

    public int getDistance() {
        return this.f19399c;
    }

    public int getDuration() {
        return this.f19400d;
    }

    public float getPerKMPrice() {
        return this.f19401e;
    }

    public float getStartPrice() {
        return this.f19402f;
    }

    public float getTotalPrice() {
        return this.f19397a;
    }

    public void setDesc(String str) {
        this.f19398b = str;
    }

    public void setDistance(int i10) {
        this.f19399c = i10;
    }

    public void setDuration(int i10) {
        this.f19400d = i10;
    }

    public void setPerKMPrice(float f10) {
        this.f19401e = f10;
    }

    public void setStartPrice(float f10) {
        this.f19402f = f10;
    }

    public void setTotalPrice(float f10) {
        this.f19397a = f10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f19397a);
        parcel.writeString(this.f19398b);
        parcel.writeInt(this.f19399c);
        parcel.writeInt(this.f19400d);
        parcel.writeFloat(this.f19401e);
        parcel.writeFloat(this.f19402f);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.TaxiInfo$a */
    public static class C3862a implements Parcelable.Creator<TaxiInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TaxiInfo createFromParcel(Parcel parcel) {
            return new TaxiInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TaxiInfo[] newArray(int i10) {
            return new TaxiInfo[i10];
        }
    }

    public TaxiInfo() {
    }
}
