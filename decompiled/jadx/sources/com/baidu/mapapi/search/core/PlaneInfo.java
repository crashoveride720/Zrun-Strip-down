package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class PlaneInfo extends TransitBaseInfo {
    public static final Parcelable.Creator<PlaneInfo> CREATOR = new C3853a();

    /* JADX INFO: renamed from: f */
    private double f19345f;

    /* JADX INFO: renamed from: g */
    private String f19346g;

    /* JADX INFO: renamed from: h */
    private double f19347h;

    /* JADX INFO: renamed from: i */
    private String f19348i;

    public PlaneInfo(Parcel parcel) {
        super(parcel);
        this.f19345f = parcel.readDouble();
        this.f19346g = parcel.readString();
        this.f19347h = parcel.readDouble();
        this.f19348i = parcel.readString();
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAirlines() {
        return this.f19346g;
    }

    public String getBooking() {
        return this.f19348i;
    }

    public double getDiscount() {
        return this.f19345f;
    }

    public double getPrice() {
        return this.f19347h;
    }

    public void setAirlines(String str) {
        this.f19346g = str;
    }

    public void setBooking(String str) {
        this.f19348i = str;
    }

    public void setDiscount(double d10) {
        this.f19345f = d10;
    }

    public void setPrice(double d10) {
        this.f19347h = d10;
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeDouble(this.f19345f);
        parcel.writeString(this.f19346g);
        parcel.writeDouble(this.f19347h);
        parcel.writeString(this.f19348i);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.PlaneInfo$a */
    public static class C3853a implements Parcelable.Creator<PlaneInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaneInfo createFromParcel(Parcel parcel) {
            return new PlaneInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaneInfo[] newArray(int i10) {
            return new PlaneInfo[i10];
        }
    }

    public PlaneInfo() {
    }
}
