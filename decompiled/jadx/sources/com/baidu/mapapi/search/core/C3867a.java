package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.baidu.mapapi.search.core.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3867a implements Parcelable {
    public static final Parcelable.Creator<C3867a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private int f19423a;

    /* JADX INFO: renamed from: b */
    private int f19424b;

    public C3867a(Parcel parcel) {
        this.f19423a = -1;
        this.f19424b = -1;
        this.f19423a = parcel.readInt();
        this.f19424b = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public int m17024a() {
        return this.f19423a;
    }

    /* JADX INFO: renamed from: b */
    public int m17026b() {
        return this.f19424b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19423a);
        parcel.writeInt(this.f19424b);
    }

    /* JADX INFO: renamed from: a */
    public void m17025a(int i10) {
        this.f19423a = i10;
    }

    /* JADX INFO: renamed from: b */
    public void m17027b(int i10) {
        this.f19424b = i10;
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.a$a */
    public static class a implements Parcelable.Creator<C3867a> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3867a createFromParcel(Parcel parcel) {
            return new C3867a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3867a[] newArray(int i10) {
            return new C3867a[i10];
        }
    }

    public C3867a() {
        this.f19423a = -1;
        this.f19424b = -1;
    }
}
