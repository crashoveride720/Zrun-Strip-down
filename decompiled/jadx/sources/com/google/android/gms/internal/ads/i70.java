package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzfw;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class i70 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        boolean zM85367w = false;
        int iM85337B2 = 0;
        boolean zM85367w2 = false;
        int iM85337B3 = 0;
        boolean zM85367w3 = false;
        int iM85337B4 = 0;
        int iM85337B5 = 0;
        boolean zM85367w4 = false;
        int iM85337B6 = 0;
        zzfw zzfwVar = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 2:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 3:
                    iM85337B2 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 4:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 5:
                    iM85337B3 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 6:
                    zzfwVar = (zzfw) C17455a.m85359o(parcel, iM85370z, zzfw.CREATOR);
                    break;
                case 7:
                    zM85367w3 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 8:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 9:
                    iM85337B5 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 10:
                    zM85367w4 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 11:
                    iM85337B6 = C17455a.m85337B(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzbmv(iM85337B, zM85367w, iM85337B2, zM85367w2, iM85337B3, zzfwVar, zM85367w3, iM85337B4, iM85337B5, zM85367w4, iM85337B6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbmv[i10];
    }
}
