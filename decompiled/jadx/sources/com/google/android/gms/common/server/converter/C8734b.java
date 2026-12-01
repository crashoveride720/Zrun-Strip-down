package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.server.converter.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8734b implements Parcelable.Creator<StringToIntConverter> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ StringToIntConverter createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        ArrayList arrayListM85364t = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                arrayListM85364t = C17455a.m85364t(parcel, iM85370z, zac.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new StringToIntConverter(iM85337B, arrayListM85364t);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StringToIntConverter[] newArray(int i10) {
        return new StringToIntConverter[i10];
    }
}
