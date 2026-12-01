package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5479t extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26782a = C20228j.m95603a(c.f26786a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26783b = C20228j.m95603a(d.f26787a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26784c = C20228j.m95603a(b.f26785a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.t$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f26785a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.t$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final c f26786a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.t$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f26787a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: e */
    private final C4750d<Boolean> m26641e() {
        return (C4750d) this.f26784c.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m26643a(boolean z10) {
        if (C15526s.m79938b(Boolean.valueOf(z10), m26641e().getValue())) {
            return;
        }
        m26641e().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<Boolean> m26644b() {
        return m26641e();
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<Integer> m26645c() {
        return (C4750d) this.f26782a.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<Integer> m26646d() {
        return (C4750d) this.f26783b.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.t$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26642a(int i10) {
        m26645c().setValue(Integer.valueOf(i10));
    }
}
