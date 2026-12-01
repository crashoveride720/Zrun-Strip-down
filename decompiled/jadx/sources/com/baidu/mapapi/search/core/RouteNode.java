package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class RouteNode implements Parcelable {
    public static final Parcelable.Creator<RouteNode> CREATOR = new C3860a();

    /* JADX INFO: renamed from: a */
    private String f19390a;

    /* JADX INFO: renamed from: b */
    private LatLng f19391b;

    /* JADX INFO: renamed from: c */
    private String f19392c;

    public RouteNode(Parcel parcel) {
        this.f19390a = parcel.readString();
        this.f19391b = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f19392c = parcel.readString();
    }

    public static RouteNode location(LatLng latLng) {
        RouteNode routeNode = new RouteNode();
        routeNode.setLocation(latLng);
        return routeNode;
    }

    public static RouteNode titleAndLocation(String str, LatLng latLng) {
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(str);
        routeNode.setLocation(latLng);
        return routeNode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLng getLocation() {
        return this.f19391b;
    }

    public String getTitle() {
        return this.f19390a;
    }

    public String getUid() {
        return this.f19392c;
    }

    public void setLocation(LatLng latLng) {
        this.f19391b = latLng;
    }

    public void setTitle(String str) {
        this.f19390a = str;
    }

    public void setUid(String str) {
        this.f19392c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19390a);
        parcel.writeValue(this.f19391b);
        parcel.writeString(this.f19392c);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.RouteNode$a */
    public static class C3860a implements Parcelable.Creator<RouteNode> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteNode createFromParcel(Parcel parcel) {
            return new RouteNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteNode[] newArray(int i10) {
            return new RouteNode[i10];
        }
    }

    public RouteNode() {
    }
}
