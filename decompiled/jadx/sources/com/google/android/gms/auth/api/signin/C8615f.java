package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.auth.api.signin.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8615f implements Parcelable.Creator<GoogleSignInOptions> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GoogleSignInOptions createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        boolean zM85367w3 = false;
        ArrayList arrayListM85364t = null;
        Account account = null;
        String strM85360p = null;
        String strM85360p2 = null;
        ArrayList arrayListM85364t2 = null;
        String strM85360p3 = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 2:
                    arrayListM85364t = C17455a.m85364t(parcel, iM85370z, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) C17455a.m85359o(parcel, iM85370z, Account.CREATOR);
                    break;
                case 4:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 5:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 6:
                    zM85367w3 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 7:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 8:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 9:
                    arrayListM85364t2 = C17455a.m85364t(parcel, iM85370z, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new GoogleSignInOptions(iM85337B, (ArrayList<Scope>) arrayListM85364t, account, zM85367w, zM85367w2, zM85367w3, strM85360p, strM85360p2, (ArrayList<GoogleSignInOptionsExtensionParcelable>) arrayListM85364t2, strM85360p3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInOptions[] newArray(int i10) {
        return new GoogleSignInOptions[i10];
    }
}
