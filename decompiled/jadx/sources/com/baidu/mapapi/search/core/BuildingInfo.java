package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class BuildingInfo implements Parcelable {
    public static final Parcelable.Creator<BuildingInfo> CREATOR = new C3849a();
    private int accuracy;
    private LatLng center;
    private String geom;
    private float height;
    private int label;
    private String structId;

    public BuildingInfo(Parcel parcel) {
        this.height = parcel.readFloat();
        this.accuracy = parcel.readInt();
        this.geom = parcel.readString();
        this.center = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAccuracy() {
        return this.accuracy;
    }

    public LatLng getCenter() {
        return this.center;
    }

    public String getGeom() {
        return this.geom;
    }

    public float getHeight() {
        return this.height;
    }

    public int getLabel() {
        return this.label;
    }

    public String getStructID() {
        return this.structId;
    }

    public void setAccuracy(int i10) {
        this.accuracy = i10;
    }

    public void setCenter(LatLng latLng) {
        this.center = latLng;
    }

    public void setGeom(String str) {
        this.geom = str;
    }

    public void setHeight(float f10) {
        this.height = f10;
    }

    public void setLabel(int i10) {
        this.label = i10;
    }

    public void setStructID(String str) {
        this.structId = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("BuidingInfo: \n; height = ");
        stringBuffer.append(this.height);
        stringBuffer.append("; accuracy = ");
        stringBuffer.append(this.accuracy);
        stringBuffer.append("; geom = ");
        stringBuffer.append(this.geom);
        stringBuffer.append("; center = ");
        stringBuffer.append(this.center);
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.height);
        parcel.writeInt(this.accuracy);
        parcel.writeString(this.geom);
        parcel.writeValue(this.center);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.BuildingInfo$a */
    public static class C3849a implements Parcelable.Creator<BuildingInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuildingInfo createFromParcel(Parcel parcel) {
            return new BuildingInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuildingInfo[] newArray(int i10) {
            return new BuildingInfo[i10];
        }
    }

    public BuildingInfo() {
    }
}
