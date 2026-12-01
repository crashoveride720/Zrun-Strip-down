package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p680vd.C19327a0;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfof extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfof> CREATOR = new r73();
    public final Context zza;
    public final o73 zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final String zzf;
    public final int zzg;
    private final o73[] zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int[] zzl;
    private final int[] zzm;

    private zzfof(Context context, o73 o73Var, int i10, int i11, int i12, String str, String str2, String str3) {
        this.zzh = o73.values();
        this.zzl = p73.m54133a();
        this.zzm = q73.m54620a();
        this.zza = context;
        this.zzi = o73Var.ordinal();
        this.zzb = o73Var;
        this.zzc = i10;
        this.zzd = i11;
        this.zze = i12;
        this.zzf = str;
        int i13 = "oldest".equals(str2) ? 1 : (!"lru".equals(str2) && "lfu".equals(str2)) ? 3 : 2;
        this.zzg = i13;
        this.zzj = i13 - 1;
        this.zzk = 0;
    }

    public static zzfof zza(o73 o73Var, Context context) {
        if (o73Var == o73.Rewarded) {
            return new zzfof(context, o73Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43374B7)).intValue(), ((Integer) C19327a0.m93451c().m58502d(b40.f43477H7)).intValue(), ((Integer) C19327a0.m93451c().m58502d(b40.f43511J7)).intValue(), (String) C19327a0.m93451c().m58502d(b40.f43545L7), (String) C19327a0.m93451c().m58502d(b40.f43409D7), (String) C19327a0.m93451c().m58502d(b40.f43443F7));
        }
        if (o73Var == o73.Interstitial) {
            return new zzfof(context, o73Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43392C7)).intValue(), ((Integer) C19327a0.m93451c().m58502d(b40.f43494I7)).intValue(), ((Integer) C19327a0.m93451c().m58502d(b40.f43528K7)).intValue(), (String) C19327a0.m93451c().m58502d(b40.f43562M7), (String) C19327a0.m93451c().m58502d(b40.f43426E7), (String) C19327a0.m93451c().m58502d(b40.f43460G7));
        }
        if (o73Var != o73.AppOpen) {
            return null;
        }
        return new zzfof(context, o73Var, ((Integer) C19327a0.m93451c().m58502d(b40.f43613P7)).intValue(), ((Integer) C19327a0.m93451c().m58502d(b40.f43647R7)).intValue(), ((Integer) C19327a0.m93451c().m58502d(b40.f43664S7)).intValue(), (String) C19327a0.m93451c().m58502d(b40.f43579N7), (String) C19327a0.m93451c().m58502d(b40.f43596O7), (String) C19327a0.m93451c().m58502d(b40.f43630Q7));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zzi;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85393p(parcel, 2, this.zzc);
        C17456b.m85393p(parcel, 3, this.zzd);
        C17456b.m85393p(parcel, 4, this.zze);
        C17456b.m85402y(parcel, 5, this.zzf, false);
        C17456b.m85393p(parcel, 6, this.zzj);
        C17456b.m85393p(parcel, 7, this.zzk);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzfof(int i10, int i11, int i12, int i13, String str, int i14, int i15) {
        o73[] o73VarArrValues = o73.values();
        this.zzh = o73VarArrValues;
        int[] iArrM54133a = p73.m54133a();
        this.zzl = iArrM54133a;
        int[] iArrM54620a = q73.m54620a();
        this.zzm = iArrM54620a;
        this.zza = null;
        this.zzi = i10;
        this.zzb = o73VarArrValues[i10];
        this.zzc = i11;
        this.zzd = i12;
        this.zze = i13;
        this.zzf = str;
        this.zzj = i14;
        this.zzg = iArrM54133a[i14];
        this.zzk = i15;
        int i16 = iArrM54620a[i15];
    }
}
