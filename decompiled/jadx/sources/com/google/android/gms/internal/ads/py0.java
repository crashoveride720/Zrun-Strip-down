package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class py0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54700a;

    /* JADX INFO: renamed from: b */
    public final bi5 f54701b;

    /* JADX INFO: renamed from: c */
    public final bi5 f54702c;

    /* JADX INFO: renamed from: d */
    public final bi5 f54703d;

    public py0(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f54700a = bi5Var;
        this.f54701b = bi5Var2;
        this.f54702c = bi5Var3;
        this.f54703d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static py0 m54481a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new py0(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        InterfaceC21190o1 interfaceC21190o1Mo45900p = ((oy0) this.f54700a).mo45900p();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f54701b.mo45900p();
        pe3 pe3VarMo45900p = ((qe3) this.f54702c).mo45900p();
        InterfaceC18466e interfaceC18466e = (InterfaceC18466e) this.f54703d.mo45900p();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43639R)).booleanValue()) {
            return new zd3(interfaceC21190o1Mo45900p, scheduledExecutorService, pe3VarMo45900p, interfaceC18466e);
        }
        return null;
    }
}
