package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import p604rd.C18095d;
import p680vd.C19327a0;
import p680vd.C19408n1;
import p680vd.InterfaceC19384j1;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class t53 {

    /* JADX INFO: renamed from: a */
    public final zzfw f56824a;

    /* JADX INFO: renamed from: b */
    public final zzbtf f56825b;

    /* JADX INFO: renamed from: c */
    public final vm2 f56826c;

    /* JADX INFO: renamed from: d */
    public final zzm f56827d;

    /* JADX INFO: renamed from: e */
    public final Bundle f56828e;

    /* JADX INFO: renamed from: f */
    public final zzr f56829f;

    /* JADX INFO: renamed from: g */
    public final String f56830g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f56831h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f56832i;

    /* JADX INFO: renamed from: j */
    public final zzbmv f56833j;

    /* JADX INFO: renamed from: k */
    public final zzx f56834k;

    /* JADX INFO: renamed from: l */
    public final int f56835l;

    /* JADX INFO: renamed from: m */
    public final AdManagerAdViewOptions f56836m;

    /* JADX INFO: renamed from: n */
    public final PublisherAdViewOptions f56837n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC19384j1 f56838o;

    /* JADX INFO: renamed from: p */
    public final g53 f56839p;

    /* JADX INFO: renamed from: q */
    public final boolean f56840q;

    /* JADX INFO: renamed from: r */
    public final boolean f56841r;

    /* JADX INFO: renamed from: s */
    public final boolean f56842s;

    /* JADX INFO: renamed from: t */
    public final Bundle f56843t;

    /* JADX INFO: renamed from: u */
    public final AtomicLong f56844u;

    /* JADX INFO: renamed from: v */
    public final boolean f56845v;

    /* JADX INFO: renamed from: w */
    public final JSONArray f56846w;

    /* JADX INFO: renamed from: x */
    public final C19408n1 f56847x;

    public /* synthetic */ t53(s53 s53Var, byte[] bArr) {
        this.f56829f = s53Var.m55484f();
        this.f56830g = s53Var.m55485g();
        this.f56847x = s53Var.m55453D();
        this.f56828e = s53Var.m55483e().zzC;
        zzm zzmVarM55483e = s53Var.m55483e();
        zzm zzmVarM55483e2 = s53Var.m55483e();
        zzm zzmVarM55483e3 = s53Var.m55483e();
        zzm zzmVarM55483e4 = s53Var.m55483e();
        zzm zzmVarM55483e5 = s53Var.m55483e();
        zzm zzmVarM55483e6 = s53Var.m55483e();
        zzm zzmVarM55483e7 = s53Var.m55483e();
        int i10 = s53Var.m55483e().zza;
        long j10 = zzmVarM55483e7.zzb;
        Bundle bundle = zzmVarM55483e6.zzc;
        int i11 = zzmVarM55483e5.zzd;
        List list = zzmVarM55483e4.zze;
        boolean z10 = zzmVarM55483e3.zzf;
        int i12 = zzmVarM55483e2.zzg;
        boolean z11 = true;
        if (!zzmVarM55483e.zzh && !s53Var.m55487i()) {
            z11 = false;
        }
        zzm zzmVar = new zzm(i10, j10, bundle, i11, list, z10, i12, z11, s53Var.m55483e().zzi, s53Var.m55483e().zzj, s53Var.m55483e().zzk, s53Var.m55483e().zzl, s53Var.m55483e().zzm, s53Var.m55483e().zzn, s53Var.m55483e().zzo, s53Var.m55483e().zzp, s53Var.m55483e().zzq, s53Var.m55483e().zzr, s53Var.m55483e().zzs, s53Var.m55483e().zzt, s53Var.m55483e().zzu, s53Var.m55483e().zzv, C21148d2.m98797A(s53Var.m55483e().zzw), s53Var.m55483e().zzx, s53Var.m55483e().zzy, s53Var.m55483e().zzz, s53Var.m55483e().zzA, s53Var.m55483e().zzB);
        this.f56827d = zzmVar;
        this.f56824a = s53Var.m55486h() != null ? s53Var.m55486h() : s53Var.m55490l() != null ? s53Var.m55490l().zzf : null;
        this.f56831h = s53Var.m55488j();
        this.f56832i = s53Var.m55489k();
        this.f56833j = s53Var.m55488j() == null ? null : s53Var.m55490l() == null ? new zzbmv(new C18095d.a().m88256a()) : s53Var.m55490l();
        this.f56834k = s53Var.m55491m();
        this.f56835l = s53Var.m55495q();
        this.f56836m = s53Var.m55492n();
        this.f56837n = s53Var.m55493o();
        this.f56838o = s53Var.m55494p();
        this.f56825b = s53Var.m55496r();
        this.f56839p = new g53(s53Var.m55497s(), null);
        this.f56840q = s53Var.m55498t();
        this.f56841r = s53Var.m55499u();
        this.f56826c = s53Var.m55500v();
        this.f56842s = s53Var.m55501w();
        this.f56843t = s53Var.m55502x();
        this.f56844u = zzmVar.zzA != 0 ? new AtomicLong(zzmVar.zzA) : s53Var.m55503y();
        this.f56845v = s53Var.m55504z();
        this.f56846w = s53Var.m55451B();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56016a() {
        return this.f56830g.matches((String) C19327a0.m93451c().m58502d(b40.f44102r4));
    }
}
