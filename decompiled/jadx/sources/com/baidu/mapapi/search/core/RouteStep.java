package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RouteStep implements Parcelable {
    public static final Parcelable.Creator<RouteStep> CREATOR = new C3861a();

    /* JADX INFO: renamed from: a */
    int f19393a;

    /* JADX INFO: renamed from: b */
    int f19394b;

    /* JADX INFO: renamed from: c */
    String f19395c;

    /* JADX INFO: renamed from: d */
    int f19396d;
    protected List<LatLng> mWayPoints;

    public RouteStep(Parcel parcel) {
        this.f19393a = parcel.readInt();
        this.f19394b = parcel.readInt();
        this.f19396d = parcel.readInt();
        this.f19395c = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.mWayPoints = arrayList;
        parcel.readList(arrayList, LatLng.class.getClassLoader());
        if (this.mWayPoints.size() == 0) {
            this.mWayPoints = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDistance() {
        return this.f19393a;
    }

    public int getDuration() {
        return this.f19394b;
    }

    public String getName() {
        return this.f19395c;
    }

    public int getTransType() {
        return this.f19396d;
    }

    public List<LatLng> getWayPoints() {
        return this.mWayPoints;
    }

    public void setDistance(int i10) {
        this.f19393a = i10;
    }

    public void setDuration(int i10) {
        this.f19394b = i10;
    }

    public void setName(String str) {
        this.f19395c = str;
    }

    public void setTransType(int i10) {
        this.f19396d = i10;
    }

    public void setWayPoints(List<LatLng> list) {
        this.mWayPoints = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19393a);
        parcel.writeInt(this.f19394b);
        parcel.writeInt(this.f19396d);
        parcel.writeString(this.f19395c);
        parcel.writeList(this.mWayPoints);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.RouteStep$a */
    public static class C3861a implements Parcelable.Creator<RouteStep> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteStep createFromParcel(Parcel parcel) {
            return new RouteStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteStep[] newArray(int i10) {
            return new RouteStep[i10];
        }
    }

    public RouteStep() {
    }
}
