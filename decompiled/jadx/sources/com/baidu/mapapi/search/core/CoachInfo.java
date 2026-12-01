package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class CoachInfo extends TransitBaseInfo {
    public static final Parcelable.Creator<CoachInfo> CREATOR = new C3852a();

    /* JADX INFO: renamed from: f */
    private double f19341f;

    /* JADX INFO: renamed from: g */
    private String f19342g;

    /* JADX INFO: renamed from: h */
    private String f19343h;

    /* JADX INFO: renamed from: i */
    private String f19344i;

    public CoachInfo(Parcel parcel) {
        super(parcel);
        this.f19341f = parcel.readDouble();
        this.f19342g = parcel.readString();
        this.f19343h = parcel.readString();
        this.f19344i = parcel.readString();
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBooking() {
        return this.f19342g;
    }

    public double getPrice() {
        return this.f19341f;
    }

    public String getProviderName() {
        return this.f19343h;
    }

    public String getProviderUrl() {
        return this.f19344i;
    }

    public void setBooking(String str) {
        this.f19342g = str;
    }

    public void setPrice(double d10) {
        this.f19341f = d10;
    }

    public void setProviderName(String str) {
        this.f19343h = str;
    }

    public void setProviderUrl(String str) {
        this.f19344i = str;
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeDouble(this.f19341f);
        parcel.writeString(this.f19342g);
        parcel.writeString(this.f19343h);
        parcel.writeString(this.f19344i);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.CoachInfo$a */
    public static class C3852a implements Parcelable.Creator<CoachInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CoachInfo createFromParcel(Parcel parcel) {
            return new CoachInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CoachInfo[] newArray(int i10) {
            return new CoachInfo[i10];
        }
    }

    public CoachInfo() {
    }
}
