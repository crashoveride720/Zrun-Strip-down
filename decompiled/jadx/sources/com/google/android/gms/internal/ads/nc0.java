package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class nc0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        long jM85339D = 0;
        boolean zM85367w = false;
        int iM85337B = 0;
        boolean zM85367w2 = false;
        String strM85360p = null;
        byte[] bArrM85351g = null;
        String[] strArrM85361q = null;
        String[] strArrM85361q2 = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 2:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 3:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 4:
                    bArrM85351g = C17455a.m85351g(parcel, iM85370z);
                    break;
                case 5:
                    strArrM85361q = C17455a.m85361q(parcel, iM85370z);
                    break;
                case 6:
                    strArrM85361q2 = C17455a.m85361q(parcel, iM85370z);
                    break;
                case 7:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 8:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzbsi(zM85367w, strM85360p, iM85337B, bArrM85351g, strArrM85361q, strArrM85361q2, zM85367w2, jM85339D);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbsi[i10];
    }
}
