package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8620a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        boolean zM85367w3 = false;
        boolean zM85367w4 = false;
        boolean zM85367w5 = false;
        String strM85360p = null;
        IBinder iBinderM85336A = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 2:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 3:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 4:
                    iBinderM85336A = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 5:
                    zM85367w3 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 6:
                    zM85367w4 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 7:
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
                case 8:
                    zM85367w5 = C17455a.m85367w(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzp(strM85360p, zM85367w, zM85367w2, iBinderM85336A, zM85367w3, zM85367w4, zM85367w5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzp[i10];
    }
}
