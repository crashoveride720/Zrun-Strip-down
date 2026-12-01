package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.b0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8667b0 implements Parcelable.Creator<MethodInvocation> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MethodInvocation createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        int iM85337B3 = 0;
        int iM85337B4 = 0;
        long jM85339D = 0;
        long jM85339D2 = 0;
        String strM85360p = null;
        String strM85360p2 = null;
        int iM85337B5 = -1;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 2:
                    iM85337B2 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 3:
                    iM85337B3 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 4:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 5:
                    jM85339D2 = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 6:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 7:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 8:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 9:
                    iM85337B5 = C17455a.m85337B(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new MethodInvocation(iM85337B, iM85337B2, iM85337B3, jM85339D, jM85339D2, strM85360p, strM85360p2, iM85337B4, iM85337B5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MethodInvocation[] newArray(int i10) {
        return new MethodInvocation[i10];
    }
}
