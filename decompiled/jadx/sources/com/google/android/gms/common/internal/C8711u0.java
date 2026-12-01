package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.u0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8711u0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrM85354j = null;
        int[] iArrM85354j2 = null;
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        int iM85337B = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) C17455a.m85359o(parcel, iM85370z, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 3:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 4:
                    iArrM85354j = C17455a.m85354j(parcel, iM85370z);
                    break;
                case 5:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 6:
                    iArrM85354j2 = C17455a.m85354j(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zM85367w, zM85367w2, iArrM85354j, iM85337B, iArrM85354j2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ConnectionTelemetryConfiguration[i10];
    }
}
