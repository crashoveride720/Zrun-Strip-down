package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.p057b.C3582i;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ef1;
import com.google.android.gms.internal.ads.gn1;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.sv0;
import com.google.android.gms.internal.ads.t90;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.ads.v90;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p566q1.C17533c;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p756yd.C20622a0;
import p756yd.C20657z;
import p756yd.CallableC20624b0;
import p756yd.InterfaceC20626c0;
import p756yd.InterfaceC20629e;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class AdOverlayInfoParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new C20657z();
    private static final AtomicLong zzy = new AtomicLong(0);
    private static final ConcurrentHashMap zzz = new ConcurrentHashMap();
    public final zzc zza;
    public final InterfaceC19326a zzb;
    public final InterfaceC20626c0 zzc;
    public final sv0 zzd;
    public final v90 zze;
    public final String zzf;
    public final boolean zzg;
    public final String zzh;
    public final InterfaceC20629e zzi;
    public final int zzj;
    public final int zzk;
    public final String zzl;
    public final VersionInfoParcel zzm;
    public final String zzn;
    public final zzl zzo;
    public final t90 zzp;
    public final String zzq;
    public final String zzr;
    public final String zzs;
    public final ef1 zzt;
    public final gn1 zzu;
    public final uj0 zzv;
    public final boolean zzw;
    public final long zzx;

    public AdOverlayInfoParcel(zzc zzcVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z10, String str2, IBinder iBinder5, int i10, int i11, String str3, VersionInfoParcel versionInfoParcel, String str4, zzl zzlVar, IBinder iBinder6, String str5, String str6, String str7, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, boolean z11, long j10) {
        this.zza = zzcVar;
        this.zzf = str;
        this.zzg = z10;
        this.zzh = str2;
        this.zzj = i10;
        this.zzk = i11;
        this.zzl = str3;
        this.zzm = versionInfoParcel;
        this.zzn = str4;
        this.zzo = zzlVar;
        this.zzq = str5;
        this.zzr = str6;
        this.zzs = str7;
        this.zzw = z11;
        this.zzx = j10;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43790Ze)).booleanValue()) {
            this.zzb = (InterfaceC19326a) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder));
            this.zzc = (InterfaceC20626c0) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder2));
            this.zzd = (sv0) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder3));
            this.zzp = (t90) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder6));
            this.zze = (v90) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder4));
            this.zzi = (InterfaceC20629e) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder5));
            this.zzt = (ef1) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder7));
            this.zzu = (gn1) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder8));
            this.zzv = (uj0) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder9));
            return;
        }
        C20622a0 c20622a0 = (C20622a0) zzz.remove(Long.valueOf(j10));
        if (c20622a0 == null) {
            C3582i.m15514a("AdOverlayObjects is null");
            throw null;
        }
        this.zzb = c20622a0.m97207a();
        this.zzc = c20622a0.m97208b();
        this.zzd = c20622a0.m97209c();
        this.zzp = c20622a0.m97210d();
        this.zze = c20622a0.m97211e();
        this.zzt = c20622a0.m97213g();
        this.zzu = c20622a0.m97214h();
        this.zzv = c20622a0.m97215i();
        this.zzi = c20622a0.m97212f();
        c20622a0.m97216j().cancel(false);
    }

    public static AdOverlayInfoParcel zza(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) C17533c.m85569a(bundleExtra, "com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", AdOverlayInfoParcel.class);
        } catch (Exception e10) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43790Ze)).booleanValue()) {
                return null;
            }
            C19070s.m92446l().m57511l(e10, "AdOverlayInfoParcel.getFromIntent");
            return null;
        }
    }

    private static final IBinder zzc(Object obj) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43790Ze)).booleanValue()) {
            return null;
        }
        return BinderC19072b.m92462n1(obj).asBinder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85401x(parcel, 2, this.zza, i10, false);
        InterfaceC19326a interfaceC19326a = this.zzb;
        C17456b.m85392o(parcel, 3, zzc(interfaceC19326a), false);
        InterfaceC20626c0 interfaceC20626c0 = this.zzc;
        C17456b.m85392o(parcel, 4, zzc(interfaceC20626c0), false);
        sv0 sv0Var = this.zzd;
        C17456b.m85392o(parcel, 5, zzc(sv0Var), false);
        v90 v90Var = this.zze;
        C17456b.m85392o(parcel, 6, zzc(v90Var), false);
        C17456b.m85402y(parcel, 7, this.zzf, false);
        C17456b.m85384g(parcel, 8, this.zzg);
        C17456b.m85402y(parcel, 9, this.zzh, false);
        InterfaceC20629e interfaceC20629e = this.zzi;
        C17456b.m85392o(parcel, 10, zzc(interfaceC20629e), false);
        C17456b.m85393p(parcel, 11, this.zzj);
        C17456b.m85393p(parcel, 12, this.zzk);
        C17456b.m85402y(parcel, 13, this.zzl, false);
        C17456b.m85401x(parcel, 14, this.zzm, i10, false);
        C17456b.m85402y(parcel, 16, this.zzn, false);
        C17456b.m85401x(parcel, 17, this.zzo, i10, false);
        t90 t90Var = this.zzp;
        C17456b.m85392o(parcel, 18, zzc(t90Var), false);
        C17456b.m85402y(parcel, 19, this.zzq, false);
        C17456b.m85402y(parcel, 24, this.zzr, false);
        C17456b.m85402y(parcel, 25, this.zzs, false);
        ef1 ef1Var = this.zzt;
        C17456b.m85392o(parcel, 26, zzc(ef1Var), false);
        gn1 gn1Var = this.zzu;
        C17456b.m85392o(parcel, 27, zzc(gn1Var), false);
        uj0 uj0Var = this.zzv;
        C17456b.m85392o(parcel, 28, zzc(uj0Var), false);
        C17456b.m85384g(parcel, 29, this.zzw);
        long j10 = this.zzx;
        C17456b.m85397t(parcel, 30, j10);
        C17456b.m85379b(parcel, iM85378a);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43790Ze)).booleanValue()) {
            zzz.put(Long.valueOf(j10), new C20622a0(interfaceC19326a, interfaceC20626c0, sv0Var, t90Var, v90Var, interfaceC20629e, ef1Var, gn1Var, uj0Var, kq0.f51520d.schedule(new CallableC20624b0(j10), ((Integer) C19327a0.m93451c().m58502d(b40.f43826bf)).intValue(), TimeUnit.SECONDS)));
        }
    }

    public AdOverlayInfoParcel(InterfaceC19326a interfaceC19326a, InterfaceC20626c0 interfaceC20626c0, t90 t90Var, v90 v90Var, InterfaceC20629e interfaceC20629e, sv0 sv0Var, boolean z10, int i10, String str, String str2, VersionInfoParcel versionInfoParcel, gn1 gn1Var, uj0 uj0Var) {
        this.zza = null;
        this.zzb = interfaceC19326a;
        this.zzc = interfaceC20626c0;
        this.zzd = sv0Var;
        this.zzp = t90Var;
        this.zze = v90Var;
        this.zzf = str2;
        this.zzg = z10;
        this.zzh = str;
        this.zzi = interfaceC20629e;
        this.zzj = i10;
        this.zzk = 3;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = gn1Var;
        this.zzv = uj0Var;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(InterfaceC19326a interfaceC19326a, InterfaceC20626c0 interfaceC20626c0, InterfaceC20629e interfaceC20629e, sv0 sv0Var, int i10, VersionInfoParcel versionInfoParcel, String str, zzl zzlVar, String str2, String str3, String str4, ef1 ef1Var, uj0 uj0Var, String str5) {
        this.zza = null;
        this.zzb = null;
        this.zzc = interfaceC20626c0;
        this.zzd = sv0Var;
        this.zzp = null;
        this.zze = null;
        this.zzg = false;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43368B1)).booleanValue()) {
            this.zzf = null;
            this.zzh = null;
        } else {
            this.zzf = str2;
            this.zzh = str3;
        }
        this.zzi = null;
        this.zzj = i10;
        this.zzk = 1;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = str;
        this.zzo = zzlVar;
        this.zzq = str5;
        this.zzr = null;
        this.zzs = str4;
        this.zzt = ef1Var;
        this.zzu = null;
        this.zzv = uj0Var;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(InterfaceC19326a interfaceC19326a, InterfaceC20626c0 interfaceC20626c0, InterfaceC20629e interfaceC20629e, sv0 sv0Var, boolean z10, int i10, VersionInfoParcel versionInfoParcel, gn1 gn1Var, uj0 uj0Var) {
        this.zza = null;
        this.zzb = interfaceC19326a;
        this.zzc = interfaceC20626c0;
        this.zzd = sv0Var;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = z10;
        this.zzh = null;
        this.zzi = interfaceC20629e;
        this.zzj = i10;
        this.zzk = 2;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = gn1Var;
        this.zzv = uj0Var;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(InterfaceC19326a interfaceC19326a, InterfaceC20626c0 interfaceC20626c0, t90 t90Var, v90 v90Var, InterfaceC20629e interfaceC20629e, sv0 sv0Var, boolean z10, int i10, String str, VersionInfoParcel versionInfoParcel, gn1 gn1Var, uj0 uj0Var, boolean z11) {
        this.zza = null;
        this.zzb = interfaceC19326a;
        this.zzc = interfaceC20626c0;
        this.zzd = sv0Var;
        this.zzp = t90Var;
        this.zze = v90Var;
        this.zzf = null;
        this.zzg = z10;
        this.zzh = null;
        this.zzi = interfaceC20629e;
        this.zzj = i10;
        this.zzk = 3;
        this.zzl = str;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = gn1Var;
        this.zzv = uj0Var;
        this.zzw = z11;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzc zzcVar, InterfaceC19326a interfaceC19326a, InterfaceC20626c0 interfaceC20626c0, InterfaceC20629e interfaceC20629e, VersionInfoParcel versionInfoParcel, sv0 sv0Var, gn1 gn1Var, String str) {
        this.zza = zzcVar;
        this.zzb = interfaceC19326a;
        this.zzc = interfaceC20626c0;
        this.zzd = sv0Var;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = interfaceC20629e;
        this.zzj = -1;
        this.zzk = 4;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = str;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = gn1Var;
        this.zzv = null;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(InterfaceC20626c0 interfaceC20626c0, sv0 sv0Var, int i10, VersionInfoParcel versionInfoParcel) {
        this.zzc = interfaceC20626c0;
        this.zzd = sv0Var;
        this.zzj = 1;
        this.zzm = versionInfoParcel;
        this.zza = null;
        this.zzb = null;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = null;
        this.zzk = 1;
        this.zzl = null;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = null;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(sv0 sv0Var, VersionInfoParcel versionInfoParcel, String str, String str2, int i10, uj0 uj0Var) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = sv0Var;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = null;
        this.zzj = 14;
        this.zzk = 5;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = str;
        this.zzr = str2;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = uj0Var;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }
}
