package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.stats.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8744c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        int iM85337B3 = 0;
        int iM85337B4 = 0;
        boolean zM85367w = false;
        String strM85360p = null;
        ArrayList<String> arrayListM85362r = null;
        String strM85360p2 = null;
        String strM85360p3 = null;
        String strM85360p4 = null;
        String strM85360p5 = null;
        long jM85339D = 0;
        long jM85339D2 = 0;
        long jM85339D3 = 0;
        float fM85369y = 0.0f;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 2:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
                case 4:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 5:
                    iM85337B3 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 6:
                    arrayListM85362r = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 8:
                    jM85339D2 = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 10:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 11:
                    iM85337B2 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 12:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 13:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 14:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 15:
                    fM85369y = C17455a.m85369y(parcel, iM85370z);
                    break;
                case 16:
                    jM85339D3 = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 17:
                    strM85360p5 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 18:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new WakeLockEvent(iM85337B, jM85339D, iM85337B2, strM85360p, iM85337B3, arrayListM85362r, strM85360p2, jM85339D2, iM85337B4, strM85360p3, strM85360p4, fM85369y, jM85339D3, strM85360p5, zM85367w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new WakeLockEvent[i10];
    }
}
