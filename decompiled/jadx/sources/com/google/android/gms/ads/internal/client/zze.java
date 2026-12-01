package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p515od.C16746b;
import p515od.C16761n;
import p515od.C16766s;
import p680vd.C19445t2;
import p680vd.C19446t3;
import p680vd.InterfaceC19457v2;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new C19446t3();
    public final int zza;
    public final String zzb;
    public final String zzc;
    public zze zzd;
    public IBinder zze;

    public zze(int i10, String str, String str2, zze zzeVar, IBinder iBinder) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzeVar;
        this.zze = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85402y(parcel, 2, this.zzb, false);
        C17456b.m85402y(parcel, 3, this.zzc, false);
        C17456b.m85401x(parcel, 4, this.zzd, i10, false);
        C17456b.m85392o(parcel, 5, this.zze, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final C16746b zza() {
        C16746b c16746b;
        zze zzeVar = this.zzd;
        if (zzeVar == null) {
            c16746b = null;
        } else {
            String str = zzeVar.zzc;
            c16746b = new C16746b(zzeVar.zza, zzeVar.zzb, str);
        }
        return new C16746b(this.zza, this.zzb, this.zzc, c16746b);
    }

    public final C16761n zzb() {
        C16746b c16746b;
        zze zzeVar = this.zzd;
        InterfaceC19457v2 c19445t2 = null;
        if (zzeVar == null) {
            c16746b = null;
        } else {
            c16746b = new C16746b(zzeVar.zza, zzeVar.zzb, zzeVar.zzc);
        }
        int i10 = this.zza;
        String str = this.zzb;
        String str2 = this.zzc;
        IBinder iBinder = this.zze;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            c19445t2 = iInterfaceQueryLocalInterface instanceof InterfaceC19457v2 ? (InterfaceC19457v2) iInterfaceQueryLocalInterface : new C19445t2(iBinder);
        }
        return new C16761n(i10, str, str2, c16746b, C16766s.m83928e(c19445t2));
    }
}
