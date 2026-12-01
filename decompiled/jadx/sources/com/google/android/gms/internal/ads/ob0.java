package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11807bt;
import java.util.Map;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;

/* JADX INFO: loaded from: classes4.dex */
public final class ob0 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map f53763a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC19326a f53764b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f53765c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ tb0 f53766d;

    public ob0(tb0 tb0Var, Map map, InterfaceC19326a interfaceC19326a, String str) {
        this.f53763a = map;
        this.f53764b = interfaceC19326a;
        this.f53765c = str;
        Objects.requireNonNull(tb0Var);
        this.f53766d = tb0Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        C19070s.m92446l().m57511l(th2, "OpenGmsgHandler.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        String str = (String) obj;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43634Qb)).booleanValue()) {
            this.f53763a.put(C11807bt.f67030aN, str);
        }
        this.f53766d.m56072f(str, this.f53764b, this.f53763a, this.f53765c);
    }
}
