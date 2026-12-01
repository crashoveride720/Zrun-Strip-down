package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.j0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8689j0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        int iM85337B2 = 0;
        int iM85337B3 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            } else if (iM85366v == 3) {
                zM85367w2 = C17455a.m85367w(parcel, iM85370z);
            } else if (iM85366v == 4) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 5) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                iM85337B3 = C17455a.m85337B(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new RootTelemetryConfiguration(iM85337B, zM85367w, zM85367w2, iM85337B2, iM85337B3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new RootTelemetryConfiguration[i10];
    }
}
