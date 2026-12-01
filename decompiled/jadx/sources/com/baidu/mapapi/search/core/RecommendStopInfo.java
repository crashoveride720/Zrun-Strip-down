package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class RecommendStopInfo implements Parcelable {
    public static final Parcelable.Creator<RecommendStopInfo> CREATOR = new C3859a();

    /* JADX INFO: renamed from: a */
    private String f19375a;

    /* JADX INFO: renamed from: b */
    private LatLng f19376b;

    /* JADX INFO: renamed from: c */
    private double f19377c;

    /* JADX INFO: renamed from: d */
    private String f19378d;

    /* JADX INFO: renamed from: e */
    private String f19379e;

    public RecommendStopInfo(Parcel parcel) {
        this.f19375a = parcel.readString();
        this.f19376b = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.f19377c = parcel.readDouble();
        this.f19379e = parcel.readString();
        this.f19378d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.f19379e;
    }

    public double getDistance() {
        return this.f19377c;
    }

    public String getId() {
        return this.f19378d;
    }

    public LatLng getLocation() {
        return this.f19376b;
    }

    public String getName() {
        return this.f19375a;
    }

    public void setAddress(String str) {
        this.f19379e = str;
    }

    public void setDistance(double d10) {
        this.f19377c = d10;
    }

    public void setId(String str) {
        this.f19378d = str;
    }

    public void setLocation(LatLng latLng) {
        this.f19376b = latLng;
    }

    public void setName(String str) {
        this.f19375a = str;
    }

    public String toString() {
        return "RecommendStopInfo{mName='" + this.f19375a + "', mLocation=" + this.f19376b + ", mDistance=" + this.f19377c + ", mId='" + this.f19378d + "', mAddress='" + this.f19379e + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19375a);
        parcel.writeParcelable(this.f19376b, i10);
        parcel.writeDouble(this.f19377c);
        parcel.writeString(this.f19379e);
        parcel.writeString(this.f19378d);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.RecommendStopInfo$a */
    public static class C3859a implements Parcelable.Creator<RecommendStopInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopInfo createFromParcel(Parcel parcel) {
            return new RecommendStopInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopInfo[] newArray(int i10) {
            return new RecommendStopInfo[i10];
        }
    }

    public RecommendStopInfo() {
    }
}
