package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class kc2 implements gg1, ue1 {

    /* JADX INFO: renamed from: c */
    public static final Object f51315c = new Object();

    /* JADX INFO: renamed from: d */
    public static int f51316d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f51317a;

    /* JADX INFO: renamed from: b */
    public final uc2 f51318b;

    public kc2(uc2 uc2Var, InterfaceC21190o1 interfaceC21190o1) {
        this.f51318b = uc2Var;
        this.f51317a = interfaceC21190o1;
    }

    /* JADX INFO: renamed from: a */
    public final void m51769a(boolean z10) {
        int i10;
        int iIntValue;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue() && !this.f51317a.mo98918R0()) {
            Object obj = f51315c;
            synchronized (obj) {
                i10 = f51316d;
                iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f44177v7)).intValue();
            }
            if (i10 < iIntValue) {
                this.f51318b.m56515b(z10);
                synchronized (obj) {
                    f51316d++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        m51769a(true);
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final void mo47630q(zze zzeVar) {
        m51769a(false);
    }
}
