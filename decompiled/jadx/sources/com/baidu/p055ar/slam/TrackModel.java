package com.baidu.p055ar.slam;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class TrackModel implements Parcelable {
    public static final Parcelable.Creator<TrackModel> CREATOR = new Parcelable.Creator() { // from class: com.baidu.ar.slam.TrackModel.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public TrackModel[] newArray(int i10) {
            return new TrackModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            TrackModel trackModel = new TrackModel();
            trackModel.setId(parcel.readString());
            trackModel.setPose(parcel.createFloatArray());
            return trackModel;
        }
    };

    /* JADX INFO: renamed from: id */
    public String f16118id;
    public float[] pose;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.f16118id;
    }

    public float[] getPose() {
        return this.pose;
    }

    public void setId(String str) {
        this.f16118id = str;
    }

    public void setPose(float[] fArr) {
        this.pose = fArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f16118id);
        parcel.writeFloatArray(this.pose);
    }
}
