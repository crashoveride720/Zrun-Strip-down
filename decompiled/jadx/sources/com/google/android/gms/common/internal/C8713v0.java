package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import pe.C17455a;
import pe.C17456b;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.v0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8713v0 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m45827a(GetServiceRequest getServiceRequest, Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, getServiceRequest.zzc);
        C17456b.m85393p(parcel, 2, getServiceRequest.zzd);
        C17456b.m85393p(parcel, 3, getServiceRequest.zze);
        C17456b.m85402y(parcel, 4, getServiceRequest.zzf, false);
        C17456b.m85392o(parcel, 5, getServiceRequest.zzg, false);
        C17456b.m85372B(parcel, 6, getServiceRequest.zzh, i10, false);
        C17456b.m85386i(parcel, 7, getServiceRequest.zzi, false);
        C17456b.m85401x(parcel, 8, getServiceRequest.zzj, i10, false);
        C17456b.m85372B(parcel, 10, getServiceRequest.zzk, i10, false);
        C17456b.m85372B(parcel, 11, getServiceRequest.zzl, i10, false);
        C17456b.m85384g(parcel, 12, getServiceRequest.zzm);
        C17456b.m85393p(parcel, 13, getServiceRequest.zzn);
        C17456b.m85384g(parcel, 14, getServiceRequest.zzo);
        C17456b.m85402y(parcel, 15, getServiceRequest.getAttributionTag(), false);
        C17456b.m85379b(parcel, iM85378a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        Scope[] scopeArr = GetServiceRequest.zza;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.zzb;
        Feature[] featureArr2 = featureArr;
        String strM85360p = null;
        IBinder iBinderM85336A = null;
        Account account = null;
        String strM85360p2 = null;
        int iM85337B = 0;
        int iM85337B2 = 0;
        int iM85337B3 = 0;
        boolean zM85367w = false;
        int iM85337B4 = 0;
        boolean zM85367w2 = false;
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
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 5:
                    iBinderM85336A = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 6:
                    scopeArr = (Scope[]) C17455a.m85363s(parcel, iM85370z, Scope.CREATOR);
                    break;
                case 7:
                    bundle = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 8:
                    account = (Account) C17455a.m85359o(parcel, iM85370z, Account.CREATOR);
                    break;
                case 9:
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
                case 10:
                    featureArr = (Feature[]) C17455a.m85363s(parcel, iM85370z, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) C17455a.m85363s(parcel, iM85370z, Feature.CREATOR);
                    break;
                case 12:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 13:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 14:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 15:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new GetServiceRequest(iM85337B, iM85337B2, iM85337B3, strM85360p, iBinderM85336A, scopeArr, bundle, account, featureArr, featureArr2, zM85367w, iM85337B4, zM85367w2, strM85360p2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GetServiceRequest[i10];
    }
}
