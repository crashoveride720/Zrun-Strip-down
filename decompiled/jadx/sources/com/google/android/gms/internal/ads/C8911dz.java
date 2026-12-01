package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dz */
/* JADX INFO: loaded from: classes4.dex */
public final class C8911dz implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        boolean zM85367w = false;
        int iM85337B = 0;
        String strM85360p = null;
        String strM85360p2 = null;
        String strM85360p3 = null;
        String strM85360p4 = null;
        Bundle bundleM85350f = null;
        String strM85360p5 = null;
        long jM85339D = 0;
        long jM85339D2 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 2:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 3:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 4:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 5:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 6:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 7:
                    bundleM85350f = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 8:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 9:
                    jM85339D2 = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 10:
                    strM85360p5 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 11:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzbic(strM85360p, jM85339D, strM85360p2, strM85360p3, strM85360p4, bundleM85350f, zM85367w, jM85339D2, strM85360p5, iM85337B);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbic[i10];
    }
}
