package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bz */
/* JADX INFO: loaded from: classes4.dex */
public final class C8837bz implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        boolean zM85367w3 = false;
        long jM85339D = 0;
        ParcelFileDescriptor parcelFileDescriptor = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) C17455a.m85359o(parcel, iM85370z, ParcelFileDescriptor.CREATOR);
            } else if (iM85366v == 3) {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            } else if (iM85366v == 4) {
                zM85367w2 = C17455a.m85367w(parcel, iM85370z);
            } else if (iM85366v == 5) {
                jM85339D = C17455a.m85339D(parcel, iM85370z);
            } else if (iM85366v != 6) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                zM85367w3 = C17455a.m85367w(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzbhz(parcelFileDescriptor, zM85367w, zM85367w2, jM85339D, zM85367w3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbhz[i10];
    }
}
