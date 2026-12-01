package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class fo0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        String strM85360p2 = null;
        ArrayList<String> arrayListM85362r = null;
        ArrayList<String> arrayListM85362r2 = null;
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        boolean zM85367w3 = false;
        boolean zM85367w4 = false;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 2:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 3:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 4:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 5:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 6:
                    arrayListM85362r = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 7:
                    zM85367w3 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 8:
                    zM85367w4 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 9:
                    arrayListM85362r2 = C17455a.m85362r(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzceo(strM85360p, strM85360p2, zM85367w, zM85367w2, arrayListM85362r, zM85367w3, zM85367w4, arrayListM85362r2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzceo[i10];
    }
}
