package com.baidu.navisdk.speed.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.speed.data.C6453c;
import com.baidu.navisdk.util.common.C7255b0;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.speed.model.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6457c extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C6453c f29821a = new C6453c();

    /* JADX INFO: renamed from: b */
    private final C4750d<C6453c> f29822b = new C4750d<>();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: d */
    private final void m31476d() {
        this.f29822b.setValue(this.f29821a);
    }

    /* JADX INFO: renamed from: a */
    public final void m31477a(double d10) {
        int iM37984a;
        if (d10 >= 0.0d && this.f29821a.m31465c() != (iM37984a = (int) C7255b0.m37984a(d10))) {
            this.f29821a.m31464b(iM37984a);
            m31476d();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31480b() {
        this.f29821a.m31460a();
        m31476d();
    }

    /* JADX INFO: renamed from: c */
    public final int m31481c() {
        return this.f29821a.m31465c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.speed.model.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31478a(int i10) {
        if (this.f29821a.m31463b() != i10) {
            this.f29821a.m31461a(i10);
            m31476d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31479a(boolean z10) {
        if (this.f29821a.m31466d() != z10) {
            this.f29821a.m31462a(z10);
            m31476d();
        }
    }
}
