package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class TrainInfo extends TransitBaseInfo {
    public static final Parcelable.Creator<TrainInfo> CREATOR = new C3863a();

    /* JADX INFO: renamed from: f */
    private double f19403f;

    /* JADX INFO: renamed from: g */
    private String f19404g;

    public TrainInfo(Parcel parcel) {
        super(parcel);
        this.f19403f = parcel.readDouble();
        this.f19404g = parcel.readString();
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBooking() {
        return this.f19404g;
    }

    public double getPrice() {
        return this.f19403f;
    }

    public void setBooking(String str) {
        this.f19404g = str;
    }

    public void setPrice(double d10) {
        this.f19403f = d10;
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeDouble(this.f19403f);
        parcel.writeString(this.f19404g);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.TrainInfo$a */
    public static class C3863a implements Parcelable.Creator<TrainInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TrainInfo createFromParcel(Parcel parcel) {
            return new TrainInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TrainInfo[] newArray(int i10) {
            return new TrainInfo[i10];
        }
    }

    public TrainInfo() {
    }
}
