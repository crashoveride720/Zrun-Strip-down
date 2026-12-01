package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class VehicleInfo implements Parcelable {
    public static final Parcelable.Creator<VehicleInfo> CREATOR = new C3866a();

    /* JADX INFO: renamed from: a */
    private String f19414a;

    /* JADX INFO: renamed from: b */
    private int f19415b;

    /* JADX INFO: renamed from: c */
    private String f19416c;

    /* JADX INFO: renamed from: d */
    private int f19417d;

    /* JADX INFO: renamed from: e */
    private int f19418e;

    /* JADX INFO: renamed from: f */
    private String f19419f;

    /* JADX INFO: renamed from: g */
    private String f19420g;

    /* JADX INFO: renamed from: h */
    private String f19421h;

    /* JADX INFO: renamed from: i */
    private String f19422i;

    public VehicleInfo(Parcel parcel) {
        this.f19414a = parcel.readString();
        this.f19415b = parcel.readInt();
        this.f19416c = parcel.readString();
        this.f19417d = parcel.readInt();
        this.f19418e = parcel.readInt();
        this.f19419f = parcel.readString();
        this.f19420g = parcel.readString();
        this.f19421h = parcel.readString();
        this.f19422i = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDirectText() {
        return this.f19422i;
    }

    public String getEndTime() {
        return this.f19420g;
    }

    public String getHeadWay() {
        return this.f19421h;
    }

    public int getPassStationNum() {
        return this.f19415b;
    }

    public String getStartTime() {
        return this.f19419f;
    }

    public String getTitle() {
        return this.f19416c;
    }

    public int getTotalPrice() {
        return this.f19418e;
    }

    public String getUid() {
        return this.f19414a;
    }

    public int getZonePrice() {
        return this.f19417d;
    }

    public void setDirectText(String str) {
        this.f19422i = str;
    }

    public void setEndTime(String str) {
        this.f19420g = str;
    }

    public void setHeadWay(String str) {
        this.f19421h = str;
    }

    public void setPassStationNum(int i10) {
        this.f19415b = i10;
    }

    public void setStartTime(String str) {
        this.f19419f = str;
    }

    public void setTitle(String str) {
        this.f19416c = str;
    }

    public void setTotalPrice(int i10) {
        this.f19418e = i10;
    }

    public void setUid(String str) {
        this.f19414a = str;
    }

    public void setZonePrice(int i10) {
        this.f19417d = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19414a);
        parcel.writeInt(this.f19415b);
        parcel.writeString(this.f19416c);
        parcel.writeInt(this.f19417d);
        parcel.writeInt(this.f19418e);
        parcel.writeString(this.f19419f);
        parcel.writeString(this.f19420g);
        parcel.writeString(this.f19421h);
        parcel.writeString(this.f19422i);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.VehicleInfo$a */
    public static class C3866a implements Parcelable.Creator<VehicleInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleInfo createFromParcel(Parcel parcel) {
            return new VehicleInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleInfo[] newArray(int i10) {
            return new VehicleInfo[i10];
        }
    }

    public VehicleInfo() {
    }
}
