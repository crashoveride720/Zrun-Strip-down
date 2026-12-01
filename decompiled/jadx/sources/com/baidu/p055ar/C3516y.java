package com.baidu.p055ar;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.baidu.ar.y */
/* JADX INFO: loaded from: classes.dex */
public class C3516y implements Parcelable {
    public static final Parcelable.Creator<C3516y> CREATOR = new Parcelable.Creator() { // from class: com.baidu.ar.y.1
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            C3516y c3516y = new C3516y();
            c3516y.setId(parcel.readString());
            c3516y.setPose(parcel.createFloatArray());
            return c3516y;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C3516y[] newArray(int i10) {
            return new C3516y[i10];
        }
    };

    /* JADX INFO: renamed from: id */
    public String f16264id;
    public float[] pose;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float[] getPose() {
        return this.pose;
    }

    public void setId(String str) {
        this.f16264id = str;
    }

    public void setPose(float[] fArr) {
        this.pose = fArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f16264id);
        parcel.writeFloatArray(this.pose);
    }
}
