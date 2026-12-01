package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.data.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8656f implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DataHolder createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        String[] strArrM85361q = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleM85350f = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                strArrM85361q = C17455a.m85361q(parcel, iM85370z);
            } else if (iM85366v == 2) {
                cursorWindowArr = (CursorWindow[]) C17455a.m85363s(parcel, iM85370z, CursorWindow.CREATOR);
            } else if (iM85366v == 3) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 4) {
                bundleM85350f = C17455a.m85350f(parcel, iM85370z);
            } else if (iM85366v != 1000) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        DataHolder dataHolder = new DataHolder(iM85337B, strArrM85361q, cursorWindowArr, iM85337B2, bundleM85350f);
        dataHolder.zad();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i10) {
        return new DataHolder[i10];
    }
}
