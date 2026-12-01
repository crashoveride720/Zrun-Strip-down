package com.baidu.navisdk.pronavi.data.model.multiroute;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5471a extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26714a = C20228j.m95603a(d.f26721a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26715b = C20228j.m95603a(b.f26719a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26716c = C20228j.m95603a(c.f26720a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26717d = C20228j.m95603a(f.f26723a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f26718e = C20228j.m95603a(e.f26722a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f26719a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final c f26720a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f26721a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.a$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<String>> {

        /* JADX INFO: renamed from: a */
        public static final e f26722a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<String> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.a$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final f f26723a = new f();

        public f() {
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

    /* JADX INFO: renamed from: h */
    private final C4750d<Boolean> m26520h() {
        return (C4750d) this.f26715b.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final C4750d<Integer> m26521i() {
        return (C4750d) this.f26716c.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final C4750d<Integer> m26522j() {
        return (C4750d) this.f26714a.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final C4750d<String> m26523k() {
        return (C4750d) this.f26718e.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final C4750d<Integer> m26524l() {
        return (C4750d) this.f26717d.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m26527a(boolean z10) {
        if (C15526s.m79938b(Boolean.valueOf(z10), m26520h().getValue())) {
            return;
        }
        m26520h().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: b */
    public final void m26529b(int i10) {
        Integer value = m26522j().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m26522j().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<String> m26530c() {
        return m26523k();
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<Integer> m26531d() {
        return m26524l();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Integer> m26532e() {
        return m26521i();
    }

    /* JADX INFO: renamed from: f */
    public final C4750d<Integer> m26533f() {
        return m26522j();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX INFO: renamed from: g */
    public final boolean m26534g() {
        boolean z10;
        Integer value = m26522j().getValue();
        if (value != null) {
            z10 = value.intValue() == 1;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiRouteStateM", "isSearchState = " + z10);
        }
        return z10;
    }

    public String toString() {
        return super.toString() + " mMultiRouteState = " + m26522j().getValue() + " mHasPreferRoute = " + m26520h().getValue() + " mMultiRouteNum = " + m26521i().getValue() + " mRoatateTime = " + m26524l().getValue() + " mResultContent = " + m26523k().getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26526a(String str) {
        str.getClass();
        m26523k().setValue(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m26525a(int i10) {
        m26521i().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<Boolean> m26528b() {
        return m26520h();
    }
}
