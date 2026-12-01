package com.baidu.navisdk.pronavi.data.p138vm;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pronavi.base.C5429d;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5525g extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26934b = C20228j.m95603a(a.f26936a);

    /* JADX INFO: renamed from: c */
    private boolean f26935c;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.g$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final a f26936a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26872a(boolean z10) {
        this.f26935c = z10;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26873d() {
        return this.f26935c;
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Boolean> m26874e() {
        return (C4750d) this.f26934b.getValue();
    }
}
