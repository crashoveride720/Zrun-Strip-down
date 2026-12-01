package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusInfo extends TransitBaseInfo {
    public static final Parcelable.Creator<BusInfo> CREATOR = new C3850a();

    /* JADX INFO: renamed from: f */
    private int f19334f;

    /* JADX INFO: renamed from: g */
    private int f19335g;

    /* JADX INFO: renamed from: h */
    private List<RouteNode> f19336h;

    /* JADX INFO: renamed from: i */
    private String f19337i;

    /* JADX INFO: renamed from: j */
    private String f19338j;

    /* JADX INFO: renamed from: k */
    private String f19339k;

    /* JADX INFO: renamed from: l */
    private String f19340l;

    public BusInfo(Parcel parcel) {
        super(parcel);
        this.f19334f = parcel.readInt();
        this.f19335g = parcel.readInt();
        this.f19336h = parcel.createTypedArrayList(RouteNode.CREATOR);
        this.f19337i = parcel.readString();
        this.f19338j = parcel.readString();
        this.f19339k = parcel.readString();
        this.f19340l = parcel.readString();
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDirectText() {
        return this.f19340l;
    }

    public String getEndUid() {
        return this.f19338j;
    }

    public String getLineUid() {
        return this.f19339k;
    }

    public List<RouteNode> getPassStopInfoList() {
        return this.f19336h;
    }

    public String getStartUid() {
        return this.f19337i;
    }

    public int getStopNum() {
        return this.f19335g;
    }

    public int getType() {
        return this.f19334f;
    }

    public void setDirectText(String str) {
        this.f19340l = str;
    }

    public void setEndUid(String str) {
        this.f19338j = str;
    }

    public void setLineUid(String str) {
        this.f19339k = str;
    }

    public void setPassStopInfoList(List<RouteNode> list) {
        this.f19336h = list;
    }

    public void setStartUid(String str) {
        this.f19337i = str;
    }

    public void setStopNum(int i10) {
        this.f19335g = i10;
    }

    public void setType(int i10) {
        this.f19334f = i10;
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.f19334f);
        parcel.writeInt(this.f19335g);
        parcel.writeTypedList(this.f19336h);
        parcel.writeString(this.f19337i);
        parcel.writeString(this.f19338j);
        parcel.writeString(this.f19339k);
        parcel.writeString(this.f19340l);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.BusInfo$a */
    public static class C3850a implements Parcelable.Creator<BusInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusInfo createFromParcel(Parcel parcel) {
            return new BusInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusInfo[] newArray(int i10) {
            return new BusInfo[i10];
        }
    }

    public BusInfo() {
    }
}
