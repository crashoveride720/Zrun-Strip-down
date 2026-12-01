package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new C10528a();

    /* JADX INFO: renamed from: a */
    public final C10535b f63896a;

    /* JADX INFO: renamed from: b */
    public final C10535b f63897b;

    /* JADX INFO: renamed from: c */
    public final int f63898c;

    /* JADX INFO: renamed from: d */
    public int f63899d;

    /* JADX INFO: renamed from: e */
    public int f63900e;

    /* JADX INFO: renamed from: f */
    public int f63901f;

    /* JADX INFO: renamed from: g */
    public int f63902g;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimeModel$a */
    public class C10528a implements Parcelable.Creator<TimeModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i10) {
            return new TimeModel[i10];
        }
    }

    public TimeModel(int i10, int i11, int i12, int i13) {
        this.f63899d = i10;
        this.f63900e = i11;
        this.f63901f = i12;
        this.f63898c = i13;
        this.f63902g = m61536e(i10);
        this.f63896a = new C10535b(59);
        this.f63897b = new C10535b(i13 == 1 ? 23 : 12);
    }

    /* JADX INFO: renamed from: a */
    public static String m61534a(Resources resources, CharSequence charSequence) {
        return m61535b(resources, charSequence, "%02d");
    }

    /* JADX INFO: renamed from: b */
    public static String m61535b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m61536e(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f63899d == timeModel.f63899d && this.f63900e == timeModel.f63900e && this.f63898c == timeModel.f63898c && this.f63901f == timeModel.f63901f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f63898c), Integer.valueOf(this.f63899d), Integer.valueOf(this.f63900e), Integer.valueOf(this.f63901f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f63899d);
        parcel.writeInt(this.f63900e);
        parcel.writeInt(this.f63901f);
        parcel.writeInt(this.f63898c);
    }

    public TimeModel(int i10) {
        this(0, 0, 10, i10);
    }

    public TimeModel() {
        this(0);
    }

    public TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
