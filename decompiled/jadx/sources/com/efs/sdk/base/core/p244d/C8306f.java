package com.efs.sdk.base.core.p244d;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* JADX INFO: renamed from: com.efs.sdk.base.core.d.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8306f {

    /* JADX INFO: renamed from: a */
    public C8303c f40201a;

    /* JADX INFO: renamed from: b */
    public ControllerCenter f40202b;

    /* JADX INFO: renamed from: c */
    public HandlerC8304d f40203c;

    /* JADX INFO: renamed from: d */
    public HandlerC8307g f40204d;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.d.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8306f f40205a = new C8306f(0);
    }

    private C8306f() {
        this.f40201a = new C8303c();
        this.f40203c = new HandlerC8304d();
        this.f40204d = new HandlerC8307g();
    }

    /* JADX INFO: renamed from: a */
    public final void m44015a(int i10, String str) {
        if (this.f40202b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            C8302b c8302bM44013a = m44013a("flow_limit_type", i10);
            c8302bM44013a.put("code", str);
            this.f40202b.send(c8302bM44013a);
        }
    }

    public /* synthetic */ C8306f(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m44014a(int i10) {
        ControllerCenter controllerCenter = this.f40202b;
        if (controllerCenter != null) {
            controllerCenter.send(m44013a("flow_limit", i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m44016a(String str, String str2, String str3) {
        this.f40204d.m44018a(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public final C8302b m44013a(String str, int i10) {
        C8302b c8302b = new C8302b("efs_core", str, this.f40201a.f40195c);
        c8302b.put("cver", Integer.valueOf(i10));
        return c8302b;
    }
}
