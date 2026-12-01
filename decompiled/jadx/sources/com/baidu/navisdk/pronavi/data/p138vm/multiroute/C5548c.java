package com.baidu.navisdk.pronavi.data.p138vm.multiroute;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5475p;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5548c extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27044b = C20228j.m95603a(d.f27053a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27045c = C20228j.m95603a(g.f27056a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27046d = C20228j.m95603a(c.f27052a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27047e = C20228j.m95603a(b.f27051a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27048f = C20228j.m95603a(e.f27054a);

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f27049g = C20228j.m95603a(f.f27055a);

    /* JADX INFO: renamed from: h */
    private C5701c f27050h;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f27051a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C1014a0<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f27052a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Boolean> invoke() {
            return new C1014a0<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.c$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final d f27053a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.c$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final e f27054a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.c$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C1014a0<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final f f27055a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Boolean> invoke() {
            return new C1014a0<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.c$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final g f27056a = new g();

        public g() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27074a(C5548c c5548c, Boolean bool) {
        c5548c.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiRouteTabVM", "NotificationState change: " + bool + ' ');
        }
        c5548c.m27100l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m27076c(C5548c c5548c, Boolean bool) {
        c5548c.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiRouteTabVM", "iParkNaviStateModel state change: " + bool + ' ');
        }
        c5548c.m27100l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m27077d(C5548c c5548c, Boolean bool) {
        c5548c.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiRouteTabVM", "nearbySearchState change: " + bool + ' ');
        }
        c5548c.m27100l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m27078e(C5548c c5548c, Boolean bool) {
        c5548c.getClass();
        bool.getClass();
        if (!bool.booleanValue()) {
            c5548c.m27079e(false);
            return;
        }
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        C5758a c5758aM34233j = c6784bM34169g0 != null ? c6784bM34169g0.m34233j() : null;
        if (c5758aM34233j != null) {
            c5758aM34233j.m20786j().m19141e("RGMultiRouteService").m19123a(69633).m19126a();
        }
        c5548c.m27079e(RouteGuideFSM.getInstance().isSetFullViewByUser());
    }

    /* JADX INFO: renamed from: m */
    private final C1065y<Boolean> m27085m() {
        return (C1065y) this.f27047e.getValue();
    }

    /* JADX INFO: renamed from: n */
    private final C1065y<Boolean> m27086n() {
        return (C1065y) this.f27044b.getValue();
    }

    /* JADX INFO: renamed from: o */
    private final boolean m27087o() {
        C1014a0<Boolean> c1014a0M27856g;
        Boolean value = C6813d.m34556K().m34627g().getValue();
        Boolean bool = Boolean.TRUE;
        if (C15526s.m79938b(value, bool) || C15526s.m79938b(m27091d().getValue(), bool) || C15526s.m79938b(m27096h().getValue(), bool)) {
            return true;
        }
        C5701c c5701c = this.f27050h;
        return ((c5701c == null || (c1014a0M27856g = c5701c.m27856g()) == null) ? false : C15526s.m79938b(c1014a0M27856g.getValue(), bool)) || C6929b0.m36405D().m36456y() || C6929b0.m36405D().m36445n();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        m27097i().addSource(m27091d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.o
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5548c.m27074a(this.f27068a, (Boolean) obj);
            }
        });
        C5978b c5978bM25963a = m25963a();
        C5701c c5701c = c5978bM25963a != null ? (C5701c) c5978bM25963a.mo25969c(C5701c.class) : null;
        this.f27050h = c5701c;
        if (c5701c != null) {
            m27097i().addSource(c5701c.m27856g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.p
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5548c.m27075b(this.f27069a, (Boolean) obj);
                }
            });
        }
        m27097i().addSource(C6813d.m34556K().m34627g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.q
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5548c.m27076c(this.f27070a, (Boolean) obj);
            }
        });
        m27097i().addSource(m27096h(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.r
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5548c.m27077d(this.f27071a, (Boolean) obj);
            }
        });
        C5978b c5978bM25963a2 = m25963a();
        C5475p c5475p = c5978bM25963a2 != null ? (C5475p) c5978bM25963a2.m25968b(C5475p.class) : null;
        if (c5475p != null) {
            m27086n().addSource(c5475p.m26575b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.s
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5548c.m27078e(this.f27072a, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public final C1065y<Boolean> m27094f() {
        return (C1065y) this.f27048f.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final C1065y<Boolean> m27095g() {
        return m27086n();
    }

    /* JADX INFO: renamed from: h */
    public final C1014a0<Boolean> m27096h() {
        return (C1014a0) this.f27049g.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final C1065y<Boolean> m27097i() {
        return (C1065y) this.f27045c.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m27098j() {
        return C15526s.m79938b(m27086n().getValue(), Boolean.TRUE) && !m27087o();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m27099k() {
        return C15526s.m79938b(m27085m().getValue(), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: l */
    public final void m27100l() {
        m25964a(m27097i(), Boolean.valueOf(m27087o()));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27088a(boolean z10) {
        m27091d().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: c */
    public final void m27090c(boolean z10) {
        m25964a(m27094f(), Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: d */
    public final C1014a0<Boolean> m27091d() {
        return (C1014a0) this.f27046d.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m27092d(boolean z10) {
        m27096h().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: e */
    private final void m27079e(boolean z10) {
        if (C15526s.m79938b(m27086n().getValue(), Boolean.valueOf(z10))) {
            return;
        }
        m25964a(m27086n(), Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<Boolean> m27093e() {
        return m27085m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27075b(C5548c c5548c, Boolean bool) {
        c5548c.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiRouteTabVM", "xdWakeUpState change: " + bool + ' ');
        }
        c5548c.m27100l();
    }

    /* JADX INFO: renamed from: b */
    public final void m27089b(boolean z10) {
        if (C15526s.m79938b(m27085m().getValue(), Boolean.valueOf(z10))) {
            return;
        }
        m25964a(m27085m(), Boolean.valueOf(z10));
    }
}
