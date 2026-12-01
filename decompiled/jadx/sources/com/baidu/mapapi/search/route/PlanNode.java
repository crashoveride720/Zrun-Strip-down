package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class PlanNode implements Parcelable {
    public static final Parcelable.Creator<PlanNode> CREATOR = new C3895a();

    /* JADX INFO: renamed from: a */
    private LatLng f19592a;

    /* JADX INFO: renamed from: b */
    private String f19593b;

    /* JADX INFO: renamed from: c */
    private String f19594c;

    /* JADX INFO: renamed from: d */
    private String f19595d;

    /* JADX INFO: renamed from: e */
    private String f19596e;

    /* JADX INFO: renamed from: f */
    private String f19597f;

    /* JADX INFO: renamed from: g */
    private String f19598g;

    /* JADX INFO: renamed from: h */
    private String f19599h;

    public PlanNode(Parcel parcel) {
        this.f19592a = null;
        this.f19593b = null;
        this.f19594c = null;
        this.f19595d = null;
        this.f19596e = null;
        this.f19597f = null;
        this.f19598g = null;
        this.f19599h = null;
        this.f19592a = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f19593b = parcel.readString();
        this.f19596e = parcel.readString();
    }

    public static PlanNode withCityCodeAndLocation(String str, LatLng latLng) {
        return new PlanNode(latLng, null, str, null);
    }

    public static PlanNode withCityCodeAndPlaceName(int i10, String str) {
        return new PlanNode(null, null, String.valueOf(i10), str);
    }

    public static PlanNode withCityCodeAndPlaceNameAndPoiId(int i10, String str, String str2) {
        return new PlanNode(null, null, String.valueOf(i10), str, str2);
    }

    public static PlanNode withCityNameAndPlaceName(String str, String str2) {
        return new PlanNode(null, str, null, str2);
    }

    public static PlanNode withCityNameAndPlaceNameAndPoiId(String str, String str2, String str3) {
        return new PlanNode(null, str, null, str2, str3);
    }

    public static PlanNode withLocation(LatLng latLng) {
        return new PlanNode(latLng, null, null, null);
    }

    public static PlanNode withLocationAndFloorAndBid(LatLng latLng, String str, String str2) {
        return new PlanNode(latLng, null, null, null, str, str2);
    }

    public static PlanNode withLocationAndPoiId(LatLng latLng, String str) {
        return new PlanNode(latLng, null, null, null, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBid() {
        return this.f19598g;
    }

    public String getCity() {
        return this.f19593b;
    }

    public String getCityCode() {
        return this.f19594c;
    }

    public String getCityName() {
        return this.f19595d;
    }

    public String getFloor() {
        return this.f19599h;
    }

    public LatLng getLocation() {
        return this.f19592a;
    }

    public String getName() {
        return this.f19596e;
    }

    public String getPoiId() {
        return this.f19597f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.f19592a);
        parcel.writeString(this.f19593b);
        parcel.writeString(this.f19596e);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.PlanNode$a */
    public static class C3895a implements Parcelable.Creator<PlanNode> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlanNode createFromParcel(Parcel parcel) {
            return new PlanNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlanNode[] newArray(int i10) {
            return new PlanNode[i10];
        }
    }

    public PlanNode(LatLng latLng, String str, String str2, String str3, String str4, String str5) {
        this.f19593b = null;
        this.f19596e = null;
        this.f19597f = null;
        this.f19598g = null;
        this.f19599h = null;
        this.f19592a = latLng;
        this.f19595d = str;
        this.f19594c = str2;
        if (str2 != null) {
            this.f19593b = str2;
        }
        if (str != null) {
            this.f19593b = str;
        }
        this.f19596e = str3;
        this.f19599h = str4;
        this.f19598g = str5;
    }

    public PlanNode(LatLng latLng, String str, String str2, String str3, String str4) {
        this.f19593b = null;
        this.f19596e = null;
        this.f19597f = null;
        this.f19598g = null;
        this.f19599h = null;
        this.f19592a = latLng;
        this.f19595d = str;
        this.f19594c = str2;
        if (str2 != null) {
            this.f19593b = str2;
        }
        if (str != null) {
            this.f19593b = str;
        }
        this.f19596e = str3;
        this.f19597f = str4;
    }

    public PlanNode(LatLng latLng, String str, String str2, String str3) {
        this.f19593b = null;
        this.f19596e = null;
        this.f19597f = null;
        this.f19598g = null;
        this.f19599h = null;
        this.f19592a = latLng;
        this.f19595d = str;
        this.f19594c = str2;
        if (str2 != null) {
            this.f19593b = str2;
        }
        if (str != null) {
            this.f19593b = str;
        }
        this.f19596e = str3;
    }
}
