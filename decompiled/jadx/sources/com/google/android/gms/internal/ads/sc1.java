package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import p370he.C14268f0;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class sc1 implements ai1, sn1 {

    /* JADX INFO: renamed from: a */
    public final Context f56364a;

    /* JADX INFO: renamed from: b */
    public final t53 f56365b;

    /* JADX INFO: renamed from: c */
    public final VersionInfoParcel f56366c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21190o1 f56367d;

    /* JADX INFO: renamed from: e */
    public final x42 f56368e;

    /* JADX INFO: renamed from: f */
    public final kb3 f56369f;

    /* JADX INFO: renamed from: g */
    public final t52 f56370g;

    public sc1(Context context, t53 t53Var, VersionInfoParcel versionInfoParcel, InterfaceC21190o1 interfaceC21190o1, x42 x42Var, kb3 kb3Var, t52 t52Var) {
        this.f56364a = context;
        this.f56365b = t53Var;
        this.f56366c = versionInfoParcel;
        this.f56367d = interfaceC21190o1;
        this.f56368e = x42Var;
        this.f56369f = kb3Var;
        this.f56370g = t52Var;
    }

    /* JADX INFO: renamed from: b */
    private final void m55616b() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43942i5)).booleanValue()) {
            InterfaceC21190o1 interfaceC21190o1 = this.f56367d;
            Context context = this.f56364a;
            VersionInfoParcel versionInfoParcel = this.f56366c;
            t53 t53Var = this.f56365b;
            kb3 kb3Var = this.f56369f;
            t52 t52Var = this.f56370g;
            C19070s.m92450p().m92404b(context, versionInfoParcel, t53Var.f56830g, interfaceC21190o1.mo98911L0(), kb3Var, t52Var.m56009t());
        }
        this.f56368e.m57701c();
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
        m55616b();
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(l53 l53Var) {
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: a */
    public final void mo50627a(C14268f0 c14268f0) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43959j5)).booleanValue()) {
            m55616b();
        }
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: s */
    public final void mo50630s(String str) {
    }
}
