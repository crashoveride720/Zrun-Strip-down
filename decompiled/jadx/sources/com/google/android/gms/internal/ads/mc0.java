package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class mc0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        String[] strArrM85361q = null;
        String[] strArrM85361q2 = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 2) {
                strArrM85361q = C17455a.m85361q(parcel, iM85370z);
            } else if (iM85366v != 3) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                strArrM85361q2 = C17455a.m85361q(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzbsg(strM85360p, strArrM85361q, strArrM85361q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbsg[i10];
    }
}
