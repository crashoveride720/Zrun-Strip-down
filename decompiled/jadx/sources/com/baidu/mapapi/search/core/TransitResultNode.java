package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class TransitResultNode implements Parcelable {
    public static final Parcelable.Creator<TransitResultNode> CREATOR = new C3865a();

    /* JADX INFO: renamed from: a */
    private int f19410a;

    /* JADX INFO: renamed from: b */
    private String f19411b;

    /* JADX INFO: renamed from: c */
    private LatLng f19412c;

    /* JADX INFO: renamed from: d */
    private String f19413d;

    public TransitResultNode(Parcel parcel) {
        this.f19411b = null;
        this.f19412c = null;
        this.f19413d = null;
        this.f19410a = parcel.readInt();
        this.f19411b = parcel.readString();
        this.f19412c = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f19413d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCityId() {
        return this.f19410a;
    }

    public String getCityName() {
        return this.f19411b;
    }

    public LatLng getLocation() {
        return this.f19412c;
    }

    public String getSearchWord() {
        return this.f19413d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19410a);
        parcel.writeString(this.f19411b);
        parcel.writeValue(this.f19412c);
        parcel.writeString(this.f19413d);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.TransitResultNode$a */
    public static class C3865a implements Parcelable.Creator<TransitResultNode> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitResultNode createFromParcel(Parcel parcel) {
            return new TransitResultNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitResultNode[] newArray(int i10) {
            return new TransitResultNode[i10];
        }
    }

    public TransitResultNode(int i10, String str, LatLng latLng, String str2) {
        this.f19410a = i10;
        this.f19411b = str;
        this.f19412c = latLng;
        this.f19413d = str2;
    }
}
