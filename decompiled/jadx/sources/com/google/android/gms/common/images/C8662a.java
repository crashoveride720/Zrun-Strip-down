package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.images.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8662a implements Parcelable.Creator<WebImage> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ WebImage createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        Uri uri = null;
        int iM85337B3 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                uri = (Uri) C17455a.m85359o(parcel, iM85370z, Uri.CREATOR);
            } else if (iM85366v == 3) {
                iM85337B3 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 4) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new WebImage(iM85337B, uri, iM85337B3, iM85337B2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WebImage[] newArray(int i10) {
        return new WebImage[i10];
    }
}
