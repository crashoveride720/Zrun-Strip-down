package com.luck.picture.lib.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.yalantis.ucrop.C12158b;

/* JADX INFO: loaded from: classes2.dex */
public class UCropOptions extends C12158b.a implements Parcelable {
    public static final Parcelable.Creator<UCropOptions> CREATOR = new C11598a();

    /* JADX INFO: renamed from: com.luck.picture.lib.config.UCropOptions$a */
    public class C11598a implements Parcelable.Creator<UCropOptions> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UCropOptions createFromParcel(Parcel parcel) {
            return new UCropOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UCropOptions[] newArray(int i10) {
            return new UCropOptions[i10];
        }
    }

    public UCropOptions() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
    }

    public UCropOptions(Parcel parcel) {
    }
}
