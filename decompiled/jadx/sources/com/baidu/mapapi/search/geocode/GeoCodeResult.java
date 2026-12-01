package com.baidu.mapapi.search.geocode;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.SearchResult;

/* JADX INFO: loaded from: classes2.dex */
public class GeoCodeResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<GeoCodeResult> CREATOR = new C3870a();

    /* JADX INFO: renamed from: a */
    private LatLng f19427a;

    /* JADX INFO: renamed from: b */
    private String f19428b;

    /* JADX INFO: renamed from: c */
    private int f19429c;

    /* JADX INFO: renamed from: d */
    private int f19430d;

    /* JADX INFO: renamed from: e */
    private String f19431e;

    public GeoCodeResult(Parcel parcel) {
        this.f19427a = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f19428b = parcel.readString();
        this.f19429c = parcel.readInt();
        this.f19430d = parcel.readInt();
        this.f19431e = parcel.readString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Deprecated
    public String getAddress() {
        return this.f19428b;
    }

    public int getConfidence() {
        return this.f19430d;
    }

    public String getLevel() {
        return this.f19431e;
    }

    public LatLng getLocation() {
        return this.f19427a;
    }

    public int getPrecise() {
        return this.f19429c;
    }

    @Deprecated
    public void setAddress(String str) {
        this.f19428b = str;
    }

    public void setConfidence(int i10) {
        this.f19430d = i10;
    }

    public void setLevel(String str) {
        this.f19431e = str;
    }

    public void setLocation(LatLng latLng) {
        this.f19427a = latLng;
    }

    public void setPrecise(int i10) {
        this.f19429c = i10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("GeoCodeResult: \nlocation = ");
        stringBuffer.append(this.f19427a);
        stringBuffer.append("; precise = ");
        stringBuffer.append(this.f19429c);
        stringBuffer.append("; confidence = ");
        stringBuffer.append(this.f19430d);
        stringBuffer.append("; level = ");
        stringBuffer.append(this.f19431e);
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.f19427a);
        parcel.writeString(this.f19428b);
        parcel.writeInt(this.f19429c);
        parcel.writeInt(this.f19430d);
        parcel.writeString(this.f19431e);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.geocode.GeoCodeResult$a */
    public static class C3870a implements Parcelable.Creator<GeoCodeResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeoCodeResult createFromParcel(Parcel parcel) {
            return new GeoCodeResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeoCodeResult[] newArray(int i10) {
            return new GeoCodeResult[i10];
        }
    }

    public GeoCodeResult() {
    }
}
