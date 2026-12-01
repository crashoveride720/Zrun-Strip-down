package com.baidu.navisdk.adapter.struct;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.navisdk.util.common.C7283p0;

/* JADX INFO: loaded from: classes2.dex */
public class BNRoutePlanItem implements Parcelable {
    public static final Parcelable.Creator<BNRoutePlanItem> CREATOR = new Parcelable.Creator<BNRoutePlanItem>() { // from class: com.baidu.navisdk.adapter.struct.BNRoutePlanItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BNRoutePlanItem createFromParcel(Parcel parcel) {
            return new BNRoutePlanItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BNRoutePlanItem[] newArray(int i10) {
            return new BNRoutePlanItem[i10];
        }
    };
    private double mLength;
    private int mLights;
    private double mPassTime;
    private int mToll;
    private String pusLabelName;

    public BNRoutePlanItem(Parcel parcel) {
        this.mLength = parcel.readDouble();
        this.mPassTime = parcel.readDouble();
        this.mToll = parcel.readInt();
        this.mLights = parcel.readInt();
        this.pusLabelName = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getLength() {
        return this.mLength;
    }

    public String getLengthStr() {
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a((int) this.mLength, C7283p0.a.ZH, sb2);
        return sb2.toString();
    }

    public int getLights() {
        return this.mLights;
    }

    public double getPassTime() {
        return this.mPassTime;
    }

    public String getPassTimeStr() {
        return C7283p0.m38210a((int) this.mPassTime, 2);
    }

    public String getPusLabelName() {
        return this.pusLabelName;
    }

    public int getToll() {
        return this.mToll;
    }

    public void setLength(double d10) {
        this.mLength = d10;
    }

    public void setLights(int i10) {
        this.mLights = i10;
    }

    public void setPassTime(double d10) {
        this.mPassTime = d10;
    }

    public void setPusLabelName(String str) {
        this.pusLabelName = str;
    }

    public void setToll(int i10) {
        this.mToll = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeDouble(this.mLength);
        parcel.writeDouble(this.mPassTime);
        parcel.writeInt(this.mToll);
        parcel.writeInt(this.mLights);
        parcel.writeString(this.pusLabelName);
    }

    public BNRoutePlanItem() {
    }
}
