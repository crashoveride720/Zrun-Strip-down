package com.baidu.navisdk.pronavi.data.p138vm;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.pronavi.base.C5429d;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5574q extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27091b = C20228j.m95603a(c.f27098a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27092c = C20228j.m95603a(d.f27099a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27093d = C20228j.m95603a(b.f27097a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27094e = C20228j.m95603a(a.f27096a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27095f = C20228j.m95603a(e.f27100a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.q$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final a f27096a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.q$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f27097a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.q$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<EnumC4915u>> {

        /* JADX INFO: renamed from: a */
        public static final c f27098a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<EnumC4915u> invoke() {
            return new C4750d<>(EnumC4915u.BOTTOM);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.q$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f27099a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.q$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final e f27100a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: i */
    private final C4750d<Boolean> m27135i() {
        return (C4750d) this.f27094e.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final C4750d<Boolean> m27136j() {
        return (C4750d) this.f27093d.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final C4750d<EnumC4915u> m27137k() {
        return (C4750d) this.f27091b.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final C4750d<Integer> m27138l() {
        return (C4750d) this.f27092c.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final C4750d<Boolean> m27139m() {
        return (C4750d) this.f27095f.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m27140a(int i10) {
        m27138l().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public final void m27143b(boolean z10) {
        m27136j().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: c */
    public final void m27144c(boolean z10) {
        m27139m().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<Boolean> m27145d() {
        return m27139m();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<EnumC4915u> m27146e() {
        return m27137k();
    }

    /* JADX INFO: renamed from: f */
    public final C4750d<Boolean> m27147f() {
        return m27135i();
    }

    /* JADX INFO: renamed from: g */
    public final C4750d<Boolean> m27148g() {
        return m27136j();
    }

    /* JADX INFO: renamed from: h */
    public final C4750d<Integer> m27149h() {
        return m27138l();
    }

    /* JADX INFO: renamed from: a */
    public final void m27141a(EnumC4915u enumC4915u) {
        enumC4915u.getClass();
        m27137k().setValue(enumC4915u);
    }

    /* JADX INFO: renamed from: a */
    public final void m27142a(boolean z10) {
        m27135i().setValue(Boolean.valueOf(z10));
    }
}
