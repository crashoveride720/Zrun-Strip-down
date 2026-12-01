package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class PoiChildrenInfo implements Parcelable {
    public static final Parcelable.Creator<PoiChildrenInfo> CREATOR = new C3854a();

    /* JADX INFO: renamed from: a */
    private String f19349a;

    /* JADX INFO: renamed from: b */
    private String f19350b;

    /* JADX INFO: renamed from: c */
    private String f19351c;

    /* JADX INFO: renamed from: d */
    private String f19352d;

    /* JADX INFO: renamed from: e */
    private LatLng f19353e;

    /* JADX INFO: renamed from: f */
    private String f19354f;

    public PoiChildrenInfo(Parcel parcel) {
        this.f19349a = parcel.readString();
        this.f19350b = parcel.readString();
        this.f19351c = parcel.readString();
        this.f19352d = parcel.readString();
        this.f19353e = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.f19354f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.f19354f;
    }

    public LatLng getLocation() {
        return this.f19353e;
    }

    public String getName() {
        return this.f19350b;
    }

    public String getShowName() {
        return this.f19351c;
    }

    public String getTag() {
        return this.f19352d;
    }

    public String getUid() {
        return this.f19349a;
    }

    public void setAddress(String str) {
        this.f19354f = str;
    }

    public void setLocation(LatLng latLng) {
        this.f19353e = latLng;
    }

    public void setName(String str) {
        this.f19350b = str;
    }

    public void setShowName(String str) {
        this.f19351c = str;
    }

    public void setTag(String str) {
        this.f19352d = str;
    }

    public void setUid(String str) {
        this.f19349a = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PoiChildrenInfo: uid = ");
        stringBuffer.append(this.f19349a);
        stringBuffer.append("; name = ");
        stringBuffer.append(this.f19350b);
        stringBuffer.append("; showName = ");
        stringBuffer.append(this.f19351c);
        stringBuffer.append("; tag = ");
        stringBuffer.append(this.f19352d);
        stringBuffer.append("; location = ");
        LatLng latLng = this.f19353e;
        if (latLng != null) {
            stringBuffer.append(latLng.toString());
        } else {
            stringBuffer.append("null");
        }
        stringBuffer.append("; address = ");
        stringBuffer.append(this.f19354f);
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19349a);
        parcel.writeString(this.f19350b);
        parcel.writeString(this.f19351c);
        parcel.writeString(this.f19352d);
        parcel.writeParcelable(this.f19353e, i10);
        parcel.writeString(this.f19354f);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.PoiChildrenInfo$a */
    public static class C3854a implements Parcelable.Creator<PoiChildrenInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiChildrenInfo createFromParcel(Parcel parcel) {
            return new PoiChildrenInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiChildrenInfo[] newArray(int i10) {
            return new PoiChildrenInfo[i10];
        }
    }

    public PoiChildrenInfo() {
    }
}
