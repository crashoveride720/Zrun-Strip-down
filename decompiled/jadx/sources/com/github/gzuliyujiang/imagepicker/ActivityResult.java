package com.github.gzuliyujiang.imagepicker;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityResult extends CropImageView.C8501b implements Parcelable {
    public static final Parcelable.Creator<ActivityResult> CREATOR = new C8498a();

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.ActivityResult$a */
    public class C8498a implements Parcelable.Creator<ActivityResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResult createFromParcel(Parcel parcel) {
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult[] newArray(int i10) {
            return new ActivityResult[i10];
        }
    }

    public ActivityResult(Parcel parcel) {
        super(null, (Uri) parcel.readParcelable(Uri.class.getClassLoader()), (Exception) parcel.readSerializable(), parcel.createFloatArray(), (Rect) parcel.readParcelable(Rect.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(getUri(), i10);
        parcel.writeSerializable(getError());
        parcel.writeFloatArray(getCropPoints());
        parcel.writeParcelable(getCropRect(), i10);
        parcel.writeInt(getRotation());
        parcel.writeInt(getSampleSize());
    }

    public ActivityResult(Bitmap bitmap, Uri uri, Exception exc, float[] fArr, Rect rect, int i10, int i11) {
        super(bitmap, uri, exc, fArr, rect, i10, i11);
    }
}
