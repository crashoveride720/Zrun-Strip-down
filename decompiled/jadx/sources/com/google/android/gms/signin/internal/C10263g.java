package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.signin.internal.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C10263g implements Parcelable.Creator<zag> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zag createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        ArrayList<String> arrayListM85362r = null;
        String strM85360p = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                arrayListM85362r = C17455a.m85362r(parcel, iM85370z);
            } else if (iM85366v != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zag(arrayListM85362r, strM85360p);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zag[] newArray(int i10) {
        return new zag[i10];
    }
}
