package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.common.api.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C8639p implements Parcelable.Creator {

    /* JADX INFO: renamed from: b */
    public static final C8639p f42241b = new C8639p(new C8640q());

    /* JADX INFO: renamed from: a */
    public final Parcelable.Creator f42242a;

    public C8639p(Parcelable.Creator creator) {
        this.f42242a = creator;
    }

    /* JADX INFO: renamed from: a */
    public static C8639p m45641a() {
        return f42241b;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        if (parcel.readInt() == -204102970) {
            return C8640q.m45642a(parcel);
        }
        parcel.setDataPosition(iDataPosition - 4);
        return ApiMetadata.getEmptyInstance();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new ApiMetadata[i10];
    }
}
