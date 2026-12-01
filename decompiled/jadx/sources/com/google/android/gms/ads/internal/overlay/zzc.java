package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p756yd.C20643l;
import p756yd.InterfaceC20623b;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new C20643l();
    public final String zza;
    public final String zzb;
    public final String zzc;
    public final String zzd;
    public final String zze;
    public final String zzf;
    public final String zzg;
    public final Intent zzh;
    public final InterfaceC20623b zzi;
    public final boolean zzj;
    public final Bundle zzk;

    public zzc(String str, String str2, String str3, String str4, String str5, String str6, String str7, Intent intent, IBinder iBinder, boolean z10, Bundle bundle) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = str6;
        this.zzg = str7;
        this.zzh = intent;
        this.zzi = (InterfaceC20623b) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder));
        this.zzj = z10;
        this.zzk = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 2, str, false);
        C17456b.m85402y(parcel, 3, this.zzb, false);
        C17456b.m85402y(parcel, 4, this.zzc, false);
        C17456b.m85402y(parcel, 5, this.zzd, false);
        C17456b.m85402y(parcel, 6, this.zze, false);
        C17456b.m85402y(parcel, 7, this.zzf, false);
        C17456b.m85402y(parcel, 8, this.zzg, false);
        C17456b.m85401x(parcel, 9, this.zzh, i10, false);
        C17456b.m85392o(parcel, 10, BinderC19072b.m92462n1(this.zzi).asBinder(), false);
        C17456b.m85384g(parcel, 11, this.zzj);
        C17456b.m85386i(parcel, 12, this.zzk, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzc(Intent intent, InterfaceC20623b interfaceC20623b) {
        this(null, null, null, null, null, null, null, intent, BinderC19072b.m92462n1(interfaceC20623b).asBinder(), false, new Bundle());
    }

    public zzc(String str, String str2, String str3, String str4, String str5, String str6, String str7, InterfaceC20623b interfaceC20623b) {
        this(str, str2, str3, str4, str5, str6, str7, null, BinderC19072b.m92462n1(interfaceC20623b).asBinder(), false, new Bundle());
    }
}
