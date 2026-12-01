package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.C1065y;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5490b extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26835b = C20228j.m95603a(c.f26840a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26836c = C20228j.m95603a(d.f26841a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26837d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f26838e;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f26839a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C1065y<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final c f26840a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Integer> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final d f26841a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.b$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final e f26842a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.b$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final f f26843a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    static {
        new a(null);
    }

    public C5490b() {
        C20228j.m95603a(b.f26839a);
        this.f26837d = C20228j.m95603a(f.f26843a);
        this.f26838e = C20228j.m95603a(e.f26842a);
    }

    /* JADX INFO: renamed from: h */
    private final C1065y<Integer> m26715h() {
        return (C1065y) this.f26835b.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final C1065y<Boolean> m26716i() {
        return (C1065y) this.f26836c.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final C1065y<Boolean> m26717j() {
        return (C1065y) this.f26838e.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final C1065y<Boolean> m26718k() {
        return (C1065y) this.f26837d.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m26719a(int i10) {
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || c5978bM25963a.m26186K() || C5232a.f25532j == 2) {
            return;
        }
        m26715h().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public final void m26721b(boolean z10) {
        m26717j().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: c */
    public final void m26722c(boolean z10) {
        m26718k().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: d */
    public final C1065y<Boolean> m26723d() {
        return m26716i();
    }

    /* JADX INFO: renamed from: e */
    public final C1065y<Boolean> m26724e() {
        return m26717j();
    }

    /* JADX INFO: renamed from: f */
    public final C1065y<Integer> m26725f() {
        return m26715h();
    }

    /* JADX INFO: renamed from: g */
    public final C1065y<Boolean> m26726g() {
        return m26718k();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26720a(boolean z10) {
        m26716i().setValue(Boolean.valueOf(z10));
    }
}
