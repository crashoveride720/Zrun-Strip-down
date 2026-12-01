package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5473n extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26726a = C20228j.m95603a(e.f26735a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26727b = C20228j.m95603a(c.f26733a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26728c = C20228j.m95603a(d.f26734a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26729d = C20228j.m95603a(b.f26732a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f26730e = C20228j.m95603a(a.f26731a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.n$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final a f26731a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.n$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f26732a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.n$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<ArrayList<Integer>>> {

        /* JADX INFO: renamed from: a */
        public static final c f26733a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<ArrayList<Integer>> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.n$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<ArrayList<Integer>>> {

        /* JADX INFO: renamed from: a */
        public static final d f26734a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<ArrayList<Integer>> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.n$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<C6946q>> {

        /* JADX INFO: renamed from: a */
        public static final e f26735a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C6946q> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: i */
    private final C4750d<Boolean> m26538i() {
        return (C4750d) this.f26730e.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final C4750d<Boolean> m26539j() {
        return (C4750d) this.f26729d.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final C4750d<ArrayList<Integer>> m26540k() {
        return (C4750d) this.f26727b.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final C4750d<ArrayList<Integer>> m26541l() {
        return (C4750d) this.f26728c.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final C4750d<C6946q> m26542m() {
        return (C4750d) this.f26726a.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m26543a(boolean z10) {
        C6946q value = m26542m().getValue();
        if (value == null) {
            return;
        }
        value.m36746b(z10);
    }

    /* JADX INFO: renamed from: b */
    public final void m26545b(boolean z10) {
        m26538i().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<ArrayList<Integer>> m26546c() {
        return m26540k();
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<ArrayList<Integer>> m26547d() {
        return m26541l();
    }

    /* JADX INFO: renamed from: e */
    public final int m26548e() {
        C6946q value = m26542m().getValue();
        if (value != null) {
            return value.m36754f();
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final C4750d<Boolean> m26549f() {
        return m26538i();
    }

    /* JADX INFO: renamed from: g */
    public final C4750d<C6946q> m26550g() {
        return m26542m();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m26551h() {
        C6946q value = m26542m().getValue();
        return value != null && value.m36759i() && value.m36758h();
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<Boolean> m26544b() {
        return m26539j();
    }
}
