package com.baidu.navisdk.ugc.utils;

import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4692h;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C6620k {

    /* JADX INFO: renamed from: a */
    public static final C6620k f31313a = new C6620k();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC4692h f31314b;

    /* JADX INFO: renamed from: c */
    private static final AbstractC4714b f31315c;

    static {
        InterfaceC4692h interfaceC4692hM21153c = C4678c.m21147p().m21153c();
        interfaceC4692hM21153c.getClass();
        f31314b = interfaceC4692hM21153c;
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        abstractC4714bM21157g.getClass();
        f31315c = abstractC4714bM21157g;
    }

    private C6620k() {
    }

    /* JADX INFO: renamed from: a */
    public final int m33290a() {
        InterfaceC4692h interfaceC4692h = f31314b;
        if (interfaceC4692h.mo21184e()) {
            return interfaceC4692h.mo21185h();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final String m33291b() {
        InterfaceC4692h interfaceC4692h = f31314b;
        if (!interfaceC4692h.mo21184e()) {
            return "";
        }
        String strMo21182R = interfaceC4692h.mo21182R();
        strMo21182R.getClass();
        return strMo21182R;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33292c() {
        return f31315c.mo21251y0();
    }
}
