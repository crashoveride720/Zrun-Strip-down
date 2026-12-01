package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.api.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C8640q implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static final ApiMetadata m45642a(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        boolean zM85367w = false;
        ComplianceOptions complianceOptions = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                complianceOptions = (ComplianceOptions) C17455a.m85359o(parcel, iM85370z, ComplianceOptions.CREATOR);
            } else if (iM85366v != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new ApiMetadata(complianceOptions, zM85367w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return m45642a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ApiMetadata[i10];
    }
}
