package com.baidu.navisdk.pronavi.data.p138vm.multiroute;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.multiroute.C5471a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5547b extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27027b = C20228j.m95603a(e.f27039a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27028c = C20228j.m95603a(c.f27037a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27029d = C20228j.m95603a(d.f27038a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27030e = C20228j.m95603a(g.f27041a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27031f = C20228j.m95603a(f.f27040a);

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f27032g = C20228j.m95603a(b.f27036a);

    /* JADX INFO: renamed from: h */
    private String f27033h = "";

    /* JADX INFO: renamed from: i */
    private final AbstractRunnableC7425b f27034i = new i("BNWorkerCentershowPreferContent");

    /* JADX INFO: renamed from: j */
    private final AbstractRunnableC7425b f27035j = new h("BNWorkerCentershowNormalContent");

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f27036a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f27037a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f27038a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final e f27039a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C4749c<String>> {

        /* JADX INFO: renamed from: a */
        public static final f f27040a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<String> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final g f27041a = new g();

        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$h */
    public static final class h extends AbstractRunnableC7425b {
        public h(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5547b.this.m27062a("全览");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$i */
    public static final class i extends AbstractRunnableC7425b {
        public i(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (C5547b.this.f27033h == null || C5547b.this.f27033h.length() <= 0) {
                return;
            }
            C5547b c5547b = C5547b.this;
            c5547b.m27062a(c5547b.f27033h);
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: k */
    private final void m27054k() {
        C5471a c5471a;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5471a = (C5471a) c5978bM25963a.m25968b(C5471a.class)) == null) {
            return;
        }
        m27058o().addSource(c5471a.m26533f(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.j
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5547b.m27045a(this.f27063a, (Integer) obj);
            }
        });
        m27056m().addSource(c5471a.m26528b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.k
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5547b.m27044a(this.f27064a, (Boolean) obj);
            }
        });
        m27057n().addSource(c5471a.m26532e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.l
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5547b.m27047b(this.f27065a, (Integer) obj);
            }
        });
        m27060q().addSource(c5471a.m26531d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.m
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5547b.m27048c(this.f27066a, (Integer) obj);
            }
        });
        m27059p().addSource(c5471a.m26530c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.n
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5547b.m27046a(this.f27067a, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    private final C4749c<Boolean> m27055l() {
        return (C4749c) this.f27032g.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final C4749c<Boolean> m27056m() {
        return (C4749c) this.f27028c.getValue();
    }

    /* JADX INFO: renamed from: n */
    private final C4749c<Integer> m27057n() {
        return (C4749c) this.f27029d.getValue();
    }

    /* JADX INFO: renamed from: o */
    private final C4749c<Integer> m27058o() {
        return (C4749c) this.f27027b.getValue();
    }

    /* JADX INFO: renamed from: p */
    private final C4749c<String> m27059p() {
        return (C4749c) this.f27031f.getValue();
    }

    /* JADX INFO: renamed from: q */
    private final C4749c<Integer> m27060q() {
        return (C4749c) this.f27030e.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m27062a(String str) {
        str.getClass();
        if (!C15526s.m79938b(m27059p().getValue(), str)) {
            m27059p().setValue(str);
        }
        if (m27073j()) {
            return;
        }
        C7424a.m39130a(this.f27035j);
        C7424a.m39130a(this.f27034i);
        Boolean value = m27056m().getValue();
        Boolean bool = Boolean.TRUE;
        if (!C15526s.m79938b(value, bool)) {
            if (C15526s.m79938b(str, "全览")) {
                return;
            }
            C7424a.m39133a(this.f27035j, 10001, 5000L);
        } else if (C15526s.m79938b(m27056m().getValue(), bool)) {
            if (C15526s.m79938b(str, "全览")) {
                C7424a.m39133a(this.f27034i, 10001, ((long) C5044f.m23195c().f24122d0.f24221a) * ((long) 1000));
            } else {
                C7424a.m39133a(this.f27035j, 10001, ((long) C5044f.m23195c().f24122d0.f24222b) * ((long) 1000));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27064b(int i10) {
        Integer value = m27058o().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m27058o().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public final void m27066c(int i10) {
        Integer value = m27060q().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m27060q().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<Boolean> m27067d() {
        return m27055l();
    }

    /* JADX INFO: renamed from: e */
    public final C4749c<Boolean> m27068e() {
        return m27056m();
    }

    /* JADX INFO: renamed from: f */
    public final String m27069f() {
        String value = m27059p().getValue();
        return value == null ? "全览" : value;
    }

    /* JADX INFO: renamed from: g */
    public final C4749c<String> m27070g() {
        return m27059p();
    }

    /* JADX INFO: renamed from: h */
    public final C4749c<Integer> m27071h() {
        return m27057n();
    }

    /* JADX INFO: renamed from: i */
    public final C4749c<Integer> m27072i() {
        return m27058o();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m27073j() {
        Integer value = m27058o().getValue();
        boolean z10 = value != null && value.intValue() == 1;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("lxktest", "isSearchState = " + z10);
        }
        Integer value2 = m27058o().getValue();
        return value2 != null && value2.intValue() == 1;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27047b(C5547b c5547b, Integer num) {
        c5547b.getClass();
        num.getClass();
        c5547b.m27061a(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m27048c(C5547b c5547b, Integer num) {
        c5547b.getClass();
        num.getClass();
        c5547b.m27066c(num.intValue());
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        m27054k();
    }

    /* JADX INFO: renamed from: b */
    public final void m27065b(boolean z10) {
        if (C15526s.m79938b(Boolean.valueOf(z10), m27056m().getValue())) {
            return;
        }
        m27056m().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27045a(C5547b c5547b, Integer num) {
        c5547b.getClass();
        num.getClass();
        c5547b.m27064b(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27044a(C5547b c5547b, Boolean bool) {
        c5547b.getClass();
        bool.getClass();
        c5547b.m27065b(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27046a(C5547b c5547b, String str) {
        c5547b.getClass();
        str.getClass();
        c5547b.m27062a(str);
        c5547b.f27033h = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m27061a(int i10) {
        m27057n().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public final void m27063a(boolean z10) {
        if (C15526s.m79938b(Boolean.valueOf(z10), m27055l().getValue())) {
            return;
        }
        m27055l().setValue(Boolean.valueOf(z10));
    }
}
