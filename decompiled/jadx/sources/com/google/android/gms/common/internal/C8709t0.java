package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.t0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8709t0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        Bundle bundleM85350f = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int iM85337B = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                bundleM85350f = C17455a.m85350f(parcel, iM85370z);
            } else if (iM85366v == 2) {
                featureArr = (Feature[]) C17455a.m85363s(parcel, iM85370z, Feature.CREATOR);
            } else if (iM85366v == 3) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 4) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) C17455a.m85359o(parcel, iM85370z, ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzj(bundleM85350f, featureArr, iM85337B, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzj[i10];
    }
}
