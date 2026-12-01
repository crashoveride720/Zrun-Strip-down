package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.zaa;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.server.response.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8737a implements Parcelable.Creator<FastJsonResponse.Field> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ FastJsonResponse.Field createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        boolean zM85367w = false;
        int iM85337B3 = 0;
        boolean zM85367w2 = false;
        int iM85337B4 = 0;
        String strM85360p = null;
        String strM85360p2 = null;
        zaa zaaVar = null;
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
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 4:
                    iM85337B3 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 5:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 6:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 7:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 8:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 9:
                    zaaVar = (zaa) C17455a.m85359o(parcel, iM85370z, zaa.CREATOR);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new FastJsonResponse.Field(iM85337B, iM85337B2, zM85367w, iM85337B3, zM85367w2, strM85360p, iM85337B4, strM85360p2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ FastJsonResponse.Field[] newArray(int i10) {
        return new FastJsonResponse.Field[i10];
    }
}
