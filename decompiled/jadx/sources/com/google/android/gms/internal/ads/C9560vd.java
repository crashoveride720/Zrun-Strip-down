package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vd */
/* JADX INFO: loaded from: classes4.dex */
public final class C9560vd {
    /* JADX INFO: renamed from: a */
    public static void m56931a(InterfaceC9598wd interfaceC9598wd, C8779ae c8779ae, ev1 ev1Var) {
        for (int i10 = 0; i10 < interfaceC9598wd.mo49706k(); i10++) {
            long jMo49705b = interfaceC9598wd.mo49705b(i10);
            List listMo49704a = interfaceC9598wd.mo49704a(jMo49705b);
            if (!listMo49704a.isEmpty()) {
                if (i10 == interfaceC9598wd.mo49706k() - 1) {
                    C11759a0.m64510a();
                    return;
                } else {
                    long jMo49705b2 = interfaceC9598wd.mo49705b(i10 + 1) - interfaceC9598wd.mo49705b(i10);
                    if (jMo49705b2 > 0) {
                        ev1Var.mo48188a(new C9448sd(listMo49704a, jMo49705b, jMo49705b2));
                    }
                }
            }
        }
    }
}
