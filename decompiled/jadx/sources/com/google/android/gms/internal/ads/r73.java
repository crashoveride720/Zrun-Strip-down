package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class r73 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        int iM85337B3 = 0;
        int iM85337B4 = 0;
        int iM85337B5 = 0;
        int iM85337B6 = 0;
        String strM85360p = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 2:
                    iM85337B2 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 3:
                    iM85337B3 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 4:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 5:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 6:
                    iM85337B5 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 7:
                    iM85337B6 = C17455a.m85337B(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzfof(iM85337B, iM85337B2, iM85337B3, iM85337B4, strM85360p, iM85337B5, iM85337B6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzfof[i10];
    }
}
