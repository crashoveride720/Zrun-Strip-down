package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4748b;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.destrec.C4886b;
import com.baidu.navisdk.model.datastruct.destrec.C4888d;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.C5443e;
import com.baidu.navisdk.pronavi.data.model.C5461d;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;
import com.baidu.navisdk.pronavi.newenergy.logic.data.p150vm.C5895a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p483n.InterfaceC16370a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5606u extends C5429d {

    /* JADX INFO: renamed from: c */
    private C5443e f27193c;

    /* JADX INFO: renamed from: e */
    private C5476q f27195e;

    /* JADX INFO: renamed from: f */
    private C5609v f27196f;

    /* JADX INFO: renamed from: b */
    private final C4748b f27192b = new C4748b("RGNormalParkingVM");

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27194d = C20228j.m95603a(b.f27197a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.u$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<C5443e>> {

        /* JADX INFO: renamed from: a */
        public static final b f27197a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5443e> invoke() {
            return new C4749c<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m27301a(C5863a c5863a) {
        C4888d c4888dM28557a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalParkingVM", "handleDestParkingInfoData: " + c5863a);
        }
        C5443e c5443e = new C5443e();
        boolean z10 = false;
        c5443e.m26280c((c5863a != null ? c5863a.m28557a() : null) != null && c5863a.m28557a().m22286i());
        if (c5863a != null && c5863a.m28559c() && c5863a.m28557a() != null && c5863a.m28557a().m22280c().size() > 0) {
            z10 = true;
        }
        c5443e.m26275a(z10);
        if (c5863a != null && (c4888dM28557a = c5863a.m28557a()) != null) {
            c5443e.m26274a(c4888dM28557a.m22280c());
            c5443e.m26273a(c4888dM28557a.m22281d());
            C4886b c4886bM26279c = c5443e.m26279c();
            if (c4886bM26279c != null) {
                c4886bM26279c.m22256e(3);
            }
        }
        if (!c5443e.m26281d()) {
            c5443e = null;
        }
        this.f27193c = c5443e;
        m27312i().setValue(this.f27193c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Boolean m27305c(Boolean bool) {
        return Boolean.valueOf(bool == null || !C15526s.m79938b(bool, Boolean.TRUE));
    }

    /* JADX INFO: renamed from: h */
    private final void m27311h() {
        C5895a c5895a;
        C4750d<Integer> c4750dM28661e;
        C5461d c5461d;
        AbstractC1063x<Integer> abstractC1063xM26427b;
        C5476q c5476q = this.f27195e;
        if (c5476q != null) {
            this.f27192b.addSource(c5476q.m26581g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.l1
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5606u.m27300a(this.f26995a, (C5863a) obj);
                }
            });
            this.f27192b.m21386a("ParkRec", m27312i(), false, new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.m1
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C5606u.m27302b((C5443e) obj);
                }
            });
            this.f27192b.m21386a("inParkingNav", c5476q.m26576b(), true, new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.n1
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C5606u.m27298a((Boolean) obj);
                }
            });
        }
        this.f27192b.m21386a("ParkNaviState", C6813d.m34556K().m34627g(), true, new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.o1
            @Override // p483n.InterfaceC16370a
            public final Object apply(Object obj) {
                return C5606u.m27303b((Boolean) obj);
            }
        });
        C5609v c5609v = this.f27196f;
        if (c5609v != null) {
            this.f27192b.m21386a("AceParkingTipShow", c5609v.m27345g(), true, new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.p1
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C5606u.m27305c((Boolean) obj);
                }
            });
        }
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || !c5978bM25963a.m26185J()) {
            return;
        }
        C5978b c5978bM25963a2 = m25963a();
        if (c5978bM25963a2 != null && (c5461d = (C5461d) c5978bM25963a2.m25968b(C5461d.class)) != null && (abstractC1063xM26427b = c5461d.m26427b()) != null) {
            this.f27192b.m21386a("roadGrade", abstractC1063xM26427b, true, new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.q1
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C5606u.m27304b((Integer) obj);
                }
            });
        }
        C5978b c5978bM25963a3 = m25963a();
        if (c5978bM25963a3 == null || (c5895a = (C5895a) c5978bM25963a3.mo25969c(C5895a.class)) == null || (c4750dM28661e = c5895a.m28661e()) == null) {
            return;
        }
        this.f27192b.m21386a("chargeStationType", c4750dM28661e, true, new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.r1
            @Override // p483n.InterfaceC16370a
            public final Object apply(Object obj) {
                return C5606u.m27299a((Integer) obj);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    private final C4749c<C5443e> m27312i() {
        return (C4749c) this.f27194d.getValue();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        this.f27195e = c5978bM25963a != null ? (C5476q) c5978bM25963a.m25968b(C5476q.class) : null;
        C5978b c5978bM25963a2 = m25963a();
        this.f27196f = c5978bM25963a2 != null ? (C5609v) c5978bM25963a2.mo25969c(C5609v.class) : null;
        m27311h();
    }

    /* JADX INFO: renamed from: f */
    public final void m27318f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalParkingVM:", "hideParkingTipPanel");
        }
        C5443e c5443e = this.f27193c;
        if (c5443e == null || !c5443e.m26281d()) {
            return;
        }
        C5443e c5443e2 = this.f27193c;
        if (c5443e2 != null) {
            c5443e2.m26275a(false);
        }
        m27312i().setValue(this.f27193c);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m27319g() {
        return C15526s.m79938b(this.f27192b.getValue(), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.u$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d */
    public final C5443e m27316d() {
        return this.f27193c;
    }

    /* JADX INFO: renamed from: e */
    public final C1065y<Boolean> m27317e() {
        return this.f27192b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Boolean m27302b(C5443e c5443e) {
        return Boolean.valueOf(c5443e != null && c5443e.m26281d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Boolean m27303b(Boolean bool) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalParkingVM:", "停车位导航状态切换--" + bool);
        }
        return Boolean.valueOf(!C15526s.m79938b(bool, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Boolean m27304b(Integer num) {
        return Boolean.valueOf(num == null || num.intValue() != 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Boolean m27298a(Boolean bool) {
        return Boolean.valueOf(!C15526s.m79938b(bool, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Boolean m27299a(Integer num) {
        return Boolean.valueOf(num == null || num.intValue() != 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27300a(C5606u c5606u, C5863a c5863a) {
        c5606u.getClass();
        c5606u.m27301a(c5863a);
    }

    /* JADX INFO: renamed from: a */
    public final void m27315a(C5443e c5443e) {
        c5443e.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalParkingVM:", "handleTestShowData: destParkingInfoData = " + c5443e);
        }
        if (c5443e.m26281d()) {
            this.f27193c = c5443e;
            m27312i().setValue(c5443e);
        }
    }
}
