package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class AoiInfo implements Parcelable {
    public static final Parcelable.Creator<AoiInfo> CREATOR = new C3848a();

    /* JADX INFO: renamed from: a */
    private String f19325a;

    /* JADX INFO: renamed from: b */
    private String f19326b;

    /* JADX INFO: renamed from: c */
    private String f19327c;

    /* JADX INFO: renamed from: d */
    private AoiType f19328d;

    /* JADX INFO: renamed from: e */
    private int f19329e;

    /* JADX INFO: renamed from: f */
    private int f19330f;

    /* JADX INFO: renamed from: g */
    private int f19331g;

    public enum AoiType {
        AOI_TYPE_UNKNOWN(0),
        AOI_TYPE_AIRPORT(1),
        AOI_TYPE_RAILWAT_STATION(2),
        AOI_TYPE_SHOPPINGMALL(3),
        AOI_TYPE_GAS_STATION(4),
        AOI_TYPE_SCHOOL(5),
        AOI_TYPE_HOSPITAL(6),
        AOI_TYPE_RESIDENTIAL_DISTRICT(7),
        AOI_TYPE_SCENIC_AREA(8),
        AOI_TYPE_PARK(9),
        AOI_TYPE_FREEWAY_SERVICE(10),
        AOI_TYPE_WATER(11);


        /* JADX INFO: renamed from: b */
        private final int f19333b;

        AoiType(int i10) {
            this.f19333b = i10;
        }

        public static AoiType valueOf(int i10) {
            switch (i10) {
                case 1:
                    return AOI_TYPE_AIRPORT;
                case 2:
                    return AOI_TYPE_RAILWAT_STATION;
                case 3:
                    return AOI_TYPE_SHOPPINGMALL;
                case 4:
                    return AOI_TYPE_GAS_STATION;
                case 5:
                    return AOI_TYPE_SCHOOL;
                case 6:
                    return AOI_TYPE_HOSPITAL;
                case 7:
                    return AOI_TYPE_RESIDENTIAL_DISTRICT;
                case 8:
                    return AOI_TYPE_SCENIC_AREA;
                case 9:
                    return AOI_TYPE_PARK;
                case 10:
                    return AOI_TYPE_FREEWAY_SERVICE;
                case 11:
                    return AOI_TYPE_WATER;
                default:
                    return AOI_TYPE_UNKNOWN;
            }
        }

        public int toInt() {
            return this.f19333b;
        }
    }

    public AoiInfo(Parcel parcel) {
        this.f19327c = parcel.readString();
        this.f19326b = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAoiName() {
        return this.f19326b;
    }

    public AoiType getAoiType() {
        return this.f19328d;
    }

    public int getNearestDistance() {
        return this.f19329e;
    }

    public int getOrder() {
        return this.f19330f;
    }

    public String getPolygon() {
        return this.f19327c;
    }

    public int getRelation() {
        return this.f19331g;
    }

    public String getUid() {
        return this.f19325a;
    }

    public void setAoiName(String str) {
        this.f19326b = str;
    }

    public void setAoiType(AoiType aoiType) {
        this.f19328d = aoiType;
    }

    public void setNearestDistance(int i10) {
        this.f19329e = i10;
    }

    public void setOrder(int i10) {
        this.f19330f = i10;
    }

    public void setPolygon(String str) {
        this.f19327c = str;
    }

    public void setRelation(int i10) {
        this.f19331g = i10;
    }

    public void setUid(String str) {
        this.f19325a = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("AoiInfo: \n; uid = ");
        stringBuffer.append(this.f19325a);
        stringBuffer.append("; polygon = ");
        stringBuffer.append(this.f19327c);
        stringBuffer.append("; aoiName = ");
        stringBuffer.append(this.f19326b);
        stringBuffer.append("; aoiType = ");
        stringBuffer.append(this.f19328d);
        stringBuffer.append("; nearestDistance= ");
        stringBuffer.append(this.f19329e);
        stringBuffer.append("; order= ");
        stringBuffer.append(this.f19330f);
        stringBuffer.append("; relation= ");
        stringBuffer.append(this.f19331g);
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19325a);
        parcel.writeString(this.f19327c);
        parcel.writeString(this.f19326b);
        parcel.writeInt(this.f19328d.ordinal());
        parcel.writeInt(this.f19329e);
        parcel.writeInt(this.f19330f);
        parcel.writeInt(this.f19331g);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.AoiInfo$a */
    public static class C3848a implements Parcelable.Creator<AoiInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AoiInfo createFromParcel(Parcel parcel) {
            return new AoiInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AoiInfo[] newArray(int i10) {
            return new AoiInfo[i10];
        }
    }

    public AoiInfo() {
    }
}
