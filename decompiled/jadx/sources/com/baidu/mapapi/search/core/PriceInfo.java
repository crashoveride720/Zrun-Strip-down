package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class PriceInfo implements Parcelable {
    public static final Parcelable.Creator<PriceInfo> CREATOR = new C3858a();

    /* JADX INFO: renamed from: a */
    private int f19371a;

    /* JADX INFO: renamed from: b */
    private double f19372b;

    public PriceInfo(Parcel parcel) {
        this.f19371a = parcel.readInt();
        this.f19372b = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getTicketPrice() {
        return this.f19372b;
    }

    public int getTicketType() {
        return this.f19371a;
    }

    public void setTicketPrice(double d10) {
        this.f19372b = d10;
    }

    public void setTicketType(int i10) {
        this.f19371a = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19371a);
        parcel.writeDouble(this.f19372b);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.PriceInfo$a */
    public static class C3858a implements Parcelable.Creator<PriceInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PriceInfo createFromParcel(Parcel parcel) {
            return new PriceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PriceInfo[] newArray(int i10) {
            return new PriceInfo[i10];
        }
    }

    public PriceInfo() {
    }
}
