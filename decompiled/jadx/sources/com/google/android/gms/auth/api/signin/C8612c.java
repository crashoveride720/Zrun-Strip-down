package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.auth.api.signin.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8612c implements Parcelable.Creator<GoogleSignInAccount> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GoogleSignInAccount createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        String strM85360p = null;
        String strM85360p2 = null;
        String strM85360p3 = null;
        String strM85360p4 = null;
        Uri uri = null;
        String strM85360p5 = null;
        String strM85360p6 = null;
        ArrayList arrayListM85364t = null;
        String strM85360p7 = null;
        String strM85360p8 = null;
        long jM85339D = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 2:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 3:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 4:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 5:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 6:
                    uri = (Uri) C17455a.m85359o(parcel, iM85370z, Uri.CREATOR);
                    break;
                case 7:
                    strM85360p5 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 8:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 9:
                    strM85360p6 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 10:
                    arrayListM85364t = C17455a.m85364t(parcel, iM85370z, Scope.CREATOR);
                    break;
                case 11:
                    strM85360p7 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 12:
                    strM85360p8 = C17455a.m85360p(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new GoogleSignInAccount(iM85337B, strM85360p, strM85360p2, strM85360p3, strM85360p4, uri, strM85360p5, jM85339D, strM85360p6, arrayListM85364t, strM85360p7, strM85360p8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInAccount[] newArray(int i10) {
        return new GoogleSignInAccount[i10];
    }
}
