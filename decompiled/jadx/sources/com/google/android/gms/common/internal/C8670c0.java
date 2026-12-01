package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import pe.C17455a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8670c0 implements Parcelable.Creator<zat> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zat createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iM85337B2 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                account = (Account) C17455a.m85359o(parcel, iM85370z, Account.CREATOR);
            } else if (iM85366v == 3) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 4) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                googleSignInAccount = (GoogleSignInAccount) C17455a.m85359o(parcel, iM85370z, GoogleSignInAccount.CREATOR);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zat(iM85337B, account, iM85337B2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zat[] newArray(int i10) {
        return new zat[i10];
    }
}
