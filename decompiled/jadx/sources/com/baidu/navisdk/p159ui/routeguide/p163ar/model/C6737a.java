package com.baidu.navisdk.p159ui.routeguide.p163ar.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ar.model.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6737a extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C4750d<Boolean> f31908a = new C4750d<>();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m33894b() {
        Boolean value = this.f31908a.getValue();
        if (value == null) {
            return false;
        }
        return value.booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<Boolean> m33895c() {
        return this.f31908a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ar.model.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
