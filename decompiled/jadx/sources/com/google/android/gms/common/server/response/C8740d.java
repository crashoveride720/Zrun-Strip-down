package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.server.response.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8740d implements Parcelable.Creator<zal> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zal createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        String strM85360p = null;
        ArrayList arrayListM85364t = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v != 3) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                arrayListM85364t = C17455a.m85364t(parcel, iM85370z, zam.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zal(iM85337B, strM85360p, arrayListM85364t);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zal[] newArray(int i10) {
        return new zal[i10];
    }
}
