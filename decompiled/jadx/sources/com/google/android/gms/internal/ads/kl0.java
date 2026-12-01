package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class kl0 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static final zzcbm m51857a(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        Bundle bundleM85350f = null;
        zzm zzmVar = null;
        zzr zzrVar = null;
        String strM85360p = null;
        ApplicationInfo applicationInfo = null;
        PackageInfo packageInfo = null;
        String strM85360p2 = null;
        String strM85360p3 = null;
        String strM85360p4 = null;
        VersionInfoParcel versionInfoParcel = null;
        Bundle bundleM85350f2 = null;
        ArrayList<String> arrayListM85362r = null;
        Bundle bundleM85350f3 = null;
        String strM85360p5 = null;
        String strM85360p6 = null;
        ArrayList<String> arrayListM85362r2 = null;
        String strM85360p7 = null;
        zzbmv zzbmvVar = null;
        ArrayList<String> arrayListM85362r3 = null;
        String strM85360p8 = null;
        String strM85360p9 = null;
        String strM85360p10 = null;
        Bundle bundleM85350f4 = null;
        String strM85360p11 = null;
        zzee zzeeVar = null;
        Bundle bundleM85350f5 = null;
        String strM85360p12 = null;
        String strM85360p13 = null;
        String strM85360p14 = null;
        ArrayList<Integer> arrayListM85355k = null;
        String strM85360p15 = null;
        ArrayList<String> arrayListM85362r4 = null;
        ArrayList<String> arrayListM85362r5 = null;
        String strM85360p16 = null;
        zzbtf zzbtfVar = null;
        String strM85360p17 = null;
        Bundle bundleM85350f6 = null;
        int iM85337B = 0;
        int iM85337B2 = 0;
        boolean zM85367w = false;
        int iM85337B3 = 0;
        int iM85337B4 = 0;
        boolean zM85367w2 = false;
        int iM85337B5 = 0;
        int iM85337B6 = 0;
        boolean zM85367w3 = false;
        boolean zM85367w4 = false;
        int iM85337B7 = 0;
        boolean zM85367w5 = false;
        boolean zM85367w6 = false;
        int iM85337B8 = 0;
        boolean zM85367w7 = false;
        boolean zM85367w8 = false;
        boolean zM85367w9 = false;
        float fM85369y = 0.0f;
        float fM85369y2 = 0.0f;
        long jM85339D = 0;
        long jM85339D2 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 2:
                    bundleM85350f = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 3:
                    zzmVar = (zzm) C17455a.m85359o(parcel, iM85370z, zzm.CREATOR);
                    break;
                case 4:
                    zzrVar = (zzr) C17455a.m85359o(parcel, iM85370z, zzr.CREATOR);
                    break;
                case 5:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 6:
                    applicationInfo = (ApplicationInfo) C17455a.m85359o(parcel, iM85370z, ApplicationInfo.CREATOR);
                    break;
                case 7:
                    packageInfo = (PackageInfo) C17455a.m85359o(parcel, iM85370z, PackageInfo.CREATOR);
                    break;
                case 8:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 9:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 10:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 11:
                    versionInfoParcel = (VersionInfoParcel) C17455a.m85359o(parcel, iM85370z, VersionInfoParcel.CREATOR);
                    break;
                case 12:
                    bundleM85350f2 = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 13:
                    iM85337B2 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 14:
                    arrayListM85362r = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 15:
                    bundleM85350f3 = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 16:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 17:
                case 22:
                case 23:
                case 24:
                case 32:
                case 38:
                case 62:
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
                case 18:
                    iM85337B3 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 19:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 20:
                    fM85369y = C17455a.m85369y(parcel, iM85370z);
                    break;
                case 21:
                    strM85360p5 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 25:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 26:
                    strM85360p6 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 27:
                    arrayListM85362r2 = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 28:
                    strM85360p7 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 29:
                    zzbmvVar = (zzbmv) C17455a.m85359o(parcel, iM85370z, zzbmv.CREATOR);
                    break;
                case 30:
                    arrayListM85362r3 = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 31:
                    jM85339D2 = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 33:
                    strM85360p8 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 34:
                    fM85369y2 = C17455a.m85369y(parcel, iM85370z);
                    break;
                case 35:
                    iM85337B5 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 36:
                    iM85337B6 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 37:
                    zM85367w3 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 39:
                    strM85360p9 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 40:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 41:
                    strM85360p10 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 42:
                    zM85367w4 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 43:
                    iM85337B7 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 44:
                    bundleM85350f4 = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 45:
                    strM85360p11 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 46:
                    zzeeVar = (zzee) C17455a.m85359o(parcel, iM85370z, zzee.CREATOR);
                    break;
                case 47:
                    zM85367w5 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 48:
                    bundleM85350f5 = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 49:
                    strM85360p12 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 50:
                    strM85360p13 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 51:
                    strM85360p14 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 52:
                    zM85367w6 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 53:
                    arrayListM85355k = C17455a.m85355k(parcel, iM85370z);
                    break;
                case 54:
                    strM85360p15 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 55:
                    arrayListM85362r4 = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 56:
                    iM85337B8 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 57:
                    zM85367w7 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 58:
                    zM85367w8 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 59:
                    zM85367w9 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 60:
                    arrayListM85362r5 = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 61:
                    strM85360p16 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 63:
                    zzbtfVar = (zzbtf) C17455a.m85359o(parcel, iM85370z, zzbtf.CREATOR);
                    break;
                case 64:
                    strM85360p17 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 65:
                    bundleM85350f6 = C17455a.m85350f(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzcbm(iM85337B, bundleM85350f, zzmVar, zzrVar, strM85360p, applicationInfo, packageInfo, strM85360p2, strM85360p3, strM85360p4, versionInfoParcel, bundleM85350f2, iM85337B2, arrayListM85362r, bundleM85350f3, zM85367w, iM85337B3, iM85337B4, fM85369y, strM85360p5, jM85339D, strM85360p6, arrayListM85362r2, strM85360p7, zzbmvVar, arrayListM85362r3, jM85339D2, strM85360p8, fM85369y2, zM85367w2, iM85337B5, iM85337B6, zM85367w3, strM85360p9, strM85360p10, zM85367w4, iM85337B7, bundleM85350f4, strM85360p11, zzeeVar, zM85367w5, bundleM85350f5, strM85360p12, strM85360p13, strM85360p14, zM85367w6, arrayListM85355k, strM85360p15, arrayListM85362r4, iM85337B8, zM85367w7, zM85367w8, zM85367w9, arrayListM85362r5, strM85360p16, zzbtfVar, strM85360p17, bundleM85350f6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return m51857a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzcbm[i10];
    }
}
