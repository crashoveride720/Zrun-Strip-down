package com.baidu.navisdk.lightnavi.asr;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.asr.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4832c {

    /* JADX INFO: renamed from: d */
    private static C4832c f22797d;

    /* JADX INFO: renamed from: a */
    private boolean f22798a = true;

    /* JADX INFO: renamed from: b */
    private boolean f22799b = true;

    /* JADX INFO: renamed from: c */
    private boolean f22800c = true;

    /* JADX INFO: renamed from: a */
    private void m21742a(boolean z10, boolean z11, boolean z12) {
        EnumC7268i.ASR.m38128g("XDVoice", "setWakeUpEnableInner : tempEnable = " + z10 + " powerEnable = " + z11 + " calRouteEnable = " + z12 + " isWakeUpEnable = " + m21745a());
        C4342i.m19276d();
        this.f22798a = z10;
        this.f22799b = z11;
        this.f22800c = z12;
        boolean z13 = z11 && z10 && z12;
        if (m21745a() == z13) {
            return;
        }
        C4338e.m19198E().m19240c(z13);
    }

    /* JADX INFO: renamed from: b */
    public static C4832c m21743b() {
        if (f22797d == null) {
            f22797d = new C4832c();
        }
        return f22797d;
    }

    /* JADX INFO: renamed from: c */
    public void m21747c(boolean z10) {
        m21742a(z10, this.f22799b, this.f22800c);
    }

    /* JADX INFO: renamed from: b */
    public void m21746b(boolean z10) {
        m21742a(this.f22798a, z10, this.f22800c);
    }

    /* JADX INFO: renamed from: a */
    public boolean m21745a() {
        return C4338e.m19198E().m19258s();
    }

    /* JADX INFO: renamed from: a */
    public void m21744a(boolean z10) {
        m21742a(this.f22798a, this.f22799b, z10);
    }
}
