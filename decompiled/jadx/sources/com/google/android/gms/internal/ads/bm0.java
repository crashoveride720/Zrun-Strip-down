package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: loaded from: classes4.dex */
public final class bm0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        Bundle bundleM85350f = null;
        VersionInfoParcel versionInfoParcel = null;
        ApplicationInfo applicationInfo = null;
        String strM85360p = null;
        ArrayList<String> arrayListM85362r = null;
        PackageInfo packageInfo = null;
        String strM85360p2 = null;
        String strM85360p3 = null;
        zzfof zzfofVar = null;
        String strM85360p4 = null;
        Bundle bundleM85350f2 = null;
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    bundleM85350f = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 2:
                    versionInfoParcel = (VersionInfoParcel) C17455a.m85359o(parcel, iM85370z, VersionInfoParcel.CREATOR);
                    break;
                case 3:
                    applicationInfo = (ApplicationInfo) C17455a.m85359o(parcel, iM85370z, ApplicationInfo.CREATOR);
                    break;
                case 4:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 5:
                    arrayListM85362r = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 6:
                    packageInfo = (PackageInfo) C17455a.m85359o(parcel, iM85370z, PackageInfo.CREATOR);
                    break;
                case 7:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 8:
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
                case 9:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 10:
                    zzfofVar = (zzfof) C17455a.m85359o(parcel, iM85370z, zzfof.CREATOR);
                    break;
                case 11:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 12:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 13:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 14:
                    bundleM85350f2 = C17455a.m85350f(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzcch(bundleM85350f, versionInfoParcel, applicationInfo, strM85360p, arrayListM85362r, packageInfo, strM85360p2, strM85360p3, zzfofVar, strM85360p4, zM85367w, zM85367w2, bundleM85350f2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzcch[i10];
    }
}
