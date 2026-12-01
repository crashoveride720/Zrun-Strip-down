package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class TransitBaseInfo implements Parcelable {
    public static final Parcelable.Creator<TransitBaseInfo> CREATOR = new C3864a();

    /* JADX INFO: renamed from: a */
    private String f19405a;

    /* JADX INFO: renamed from: b */
    private String f19406b;

    /* JADX INFO: renamed from: c */
    private String f19407c;

    /* JADX INFO: renamed from: d */
    private String f19408d;

    /* JADX INFO: renamed from: e */
    private String f19409e;

    public TransitBaseInfo(Parcel parcel) {
        this.f19405a = parcel.readString();
        this.f19406b = parcel.readString();
        this.f19407c = parcel.readString();
        this.f19408d = parcel.readString();
        this.f19409e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getArriveStation() {
        return this.f19407c;
    }

    public String getArriveTime() {
        return this.f19409e;
    }

    public String getDepartureStation() {
        return this.f19406b;
    }

    public String getDepartureTime() {
        return this.f19408d;
    }

    public String getName() {
        return this.f19405a;
    }

    public void setArriveStation(String str) {
        this.f19407c = str;
    }

    public void setArriveTime(String str) {
        this.f19409e = str;
    }

    public void setDepartureStation(String str) {
        this.f19406b = str;
    }

    public void setDepartureTime(String str) {
        this.f19408d = str;
    }

    public void setName(String str) {
        this.f19405a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19405a);
        parcel.writeString(this.f19406b);
        parcel.writeString(this.f19407c);
        parcel.writeString(this.f19408d);
        parcel.writeString(this.f19409e);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.TransitBaseInfo$a */
    public static class C3864a implements Parcelable.Creator<TransitBaseInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitBaseInfo createFromParcel(Parcel parcel) {
            return new TransitBaseInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitBaseInfo[] newArray(int i10) {
            return new TransitBaseInfo[i10];
        }
    }

    public TransitBaseInfo() {
    }
}
