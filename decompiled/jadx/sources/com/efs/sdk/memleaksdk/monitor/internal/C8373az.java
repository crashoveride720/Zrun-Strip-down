package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Set;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.az */
/* JADX INFO: loaded from: classes3.dex */
public final class C8373az {

    /* JADX INFO: renamed from: a */
    public static final a f40647a = new a(0);

    /* JADX INFO: renamed from: b */
    private final InterfaceC8397bv f40648b;

    /* JADX INFO: renamed from: c */
    private final C8371ax f40649c;

    /* JADX INFO: renamed from: d */
    private final C8412cj f40650d;

    private C8373az(InterfaceC8397bv interfaceC8397bv, C8371ax c8371ax, C8412cj c8412cj) {
        this.f40648b = interfaceC8397bv;
        this.f40649c = c8371ax;
        this.f40650d = c8412cj;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8360am m44336a() {
        return new C8372ay(this.f40649c, C8395bt.f40858a.m44424a(this.f40648b, this.f40649c), this.f40650d);
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.az$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C8373az m44337a(InterfaceC8361an interfaceC8361an, C8371ax c8371ax, C8394bs c8394bs, Set<? extends EnumC8378bc> set) {
            interfaceC8361an.getClass();
            c8371ax.getClass();
            set.getClass();
            return new C8373az(interfaceC8361an, c8371ax, C8412cj.f40931e.m44487a(C8401bz.f40875a.m44426a(interfaceC8361an, c8371ax), c8371ax, c8394bs, set), (byte) 0);
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    public /* synthetic */ C8373az(InterfaceC8397bv interfaceC8397bv, C8371ax c8371ax, C8412cj c8412cj, byte b10) {
        this(interfaceC8397bv, c8371ax, c8412cj);
    }
}
