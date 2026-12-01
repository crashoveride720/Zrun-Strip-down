package com.google.android.gms.internal.ads;

import p680vd.C19327a0;
import p781zd.C21183m1;
import p781zd.InterfaceC21190o1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class ko0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f51498a;

    public ko0(InterfaceC18466e interfaceC18466e, InterfaceC21190o1 interfaceC21190o1, to0 to0Var) {
        this.f51498a = interfaceC21190o1;
    }

    /* JADX INFO: renamed from: a */
    public final void m51872a(int i10, long j10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43991l1)).booleanValue()) {
            return;
        }
        InterfaceC21190o1 interfaceC21190o1 = this.f51498a;
        if (j10 - interfaceC21190o1.mo98945v() < 0) {
            C21183m1.m98902k("Receiving npa decision in the past, ignoring.");
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44009m1)).booleanValue()) {
            interfaceC21190o1.mo98942s(i10);
            interfaceC21190o1.mo98939p(j10);
        } else {
            interfaceC21190o1.mo98942s(-1);
            interfaceC21190o1.mo98939p(j10);
        }
    }
}
