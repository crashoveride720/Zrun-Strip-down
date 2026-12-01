package com.baidu.navisdk.pronavi.data.p138vm;

import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5522f extends C5429d {

    /* JADX INFO: renamed from: b */
    private boolean f26930b;

    /* JADX INFO: renamed from: c */
    private final Object f26931c = new Object();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m26870a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeMapVM", "setIsShowEnlargeRoadMap: " + z10);
        }
        synchronized (this.f26931c) {
            this.f26930b = z10;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26871d() {
        boolean z10;
        synchronized (this.f26931c) {
            z10 = this.f26930b;
        }
        return z10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
