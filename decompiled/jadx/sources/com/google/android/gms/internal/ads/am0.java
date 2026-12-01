package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class am0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        ParcelFileDescriptor parcelFileDescriptor = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            if (C17455a.m85366v(iM85370z) != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                parcelFileDescriptor = (ParcelFileDescriptor) C17455a.m85359o(parcel, iM85370z, ParcelFileDescriptor.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzccf(parcelFileDescriptor);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzccf[i10];
    }
}
