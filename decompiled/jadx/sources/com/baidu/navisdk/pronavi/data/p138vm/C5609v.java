package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.destrec.C4886b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.model.C6951v;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.C5443e;
import com.baidu.navisdk.pronavi.data.model.C5461d;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.newenergy.logic.data.p150vm.C5895a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5609v extends C5429d {

    /* JADX INFO: renamed from: d */
    private C4886b f27202d;

    /* JADX INFO: renamed from: e */
    private C4886b f27203e;

    /* JADX INFO: renamed from: f */
    private boolean f27204f;

    /* JADX INFO: renamed from: h */
    private int f27206h;

    /* JADX INFO: renamed from: b */
    private final C1065y<C5443e> f27200b = new C1065y<>();

    /* JADX INFO: renamed from: c */
    private final C1065y<Boolean> f27201c = new C1065y<>();

    /* JADX INFO: renamed from: g */
    private int f27205g = 100;

    /* JADX INFO: renamed from: i */
    private final InterfaceC20227i f27207i = C20228j.m95604b(EnumC20229k.NONE, b.f27208a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.v$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f27208a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m27326a(C4886b c4886b) {
        C5978b c5978bM25963a;
        boolean zM34633l = C6813d.m34556K().m34633l();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("isNeedShowTipPanel: isInParkingNav = ");
            sb2.append(this.f27204f);
            sb2.append(", iParkNavi = ");
            sb2.append(zM34633l);
            sb2.append(", isMockNavi = ");
            C5978b c5978bM25963a2 = m25963a();
            sb2.append(c5978bM25963a2 != null ? Boolean.valueOf(c5978bM25963a2.m26184I()) : null);
            sb2.append(",  isARNavi = ");
            C5978b c5978bM25963a3 = m25963a();
            sb2.append(c5978bM25963a3 != null ? Boolean.valueOf(c5978bM25963a3.m26180E()) : null);
            sb2.append(", ");
            sb2.append(this.f27205g);
            enumC7268i.m38122e("RGParkingTipVM:", sb2.toString());
        }
        C5978b c5978bM25963a4 = m25963a();
        c5978bM25963a4.getClass();
        if (!c5978bM25963a4.m26184I()) {
            C5978b c5978bM25963a5 = m25963a();
            c5978bM25963a5.getClass();
            if (!c5978bM25963a5.m26180E() && !this.f27204f && !zM34633l) {
                C5978b c5978bM25963a6 = m25963a();
                c5978bM25963a6.getClass();
                if (!c5978bM25963a6.m29115f0()) {
                    return m27331b(c4886b) || (c5978bM25963a = m25963a()) == null || !c5978bM25963a.m26185J() || !(this.f27205g == 0 || this.f27206h == 2);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private final void m27327b(int i10) {
        C5476q c5476q;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingTipVM", "handleCurRoadGradeChange:" + this.f27205g + " -> " + i10);
        }
        if (this.f27205g != i10) {
            this.f27205g = i10;
            C5978b c5978bM25963a = m25963a();
            m27330b((c5978bM25963a == null || (c5476q = (C5476q) c5978bM25963a.m25968b(C5476q.class)) == null) ? null : c5476q.m26577c());
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m27333c(C4886b c4886b) {
        if (!m27326a(c4886b)) {
            m27346h();
            return;
        }
        if (c4886b != null ? c4886b.equals(this.f27202d) : false) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGParkingTipVM:", "showParkingTipPanel: 数据相同，不单独刷新");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGParkingTipVM:", "showParkingTipPanel: destParkingInfoData = " + c4886b);
        }
        this.f27202d = c4886b;
        this.f27203e = c4886b;
        m27341a(true);
    }

    /* JADX INFO: renamed from: j */
    private final void m27339j() {
        C4750d<Integer> c4750dM28661e;
        AbstractC1063x<Integer> abstractC1063xM26427b;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5476q c5476q = (C5476q) c5978bM25963a.m25968b(C5476q.class);
            if (c5476q != null) {
                this.f27201c.addSource(c5476q.m26576b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.s1
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5609v.m27322a(this.f27187a, (Boolean) obj);
                    }
                });
                this.f27201c.addSource(c5476q.m26578d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.t1
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5609v.m27321a(this.f27191a, (C6951v) obj);
                    }
                });
            }
            if (c5978bM25963a.m26185J()) {
                C5461d c5461d = (C5461d) c5978bM25963a.m25968b(C5461d.class);
                if (c5461d != null && (abstractC1063xM26427b = c5461d.m26427b()) != null) {
                    this.f27201c.addSource(abstractC1063xM26427b, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.u1
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C5609v.m27323a(this.f27199a, (Integer) obj);
                        }
                    });
                }
                C5895a c5895a = (C5895a) c5978bM25963a.mo25969c(C5895a.class);
                if (c5895a != null && (c4750dM28661e = c5895a.m28661e()) != null) {
                    this.f27201c.addSource(c4750dM28661e, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.v1
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C5609v.m27329b(this.f27210a, (Integer) obj);
                        }
                    });
                }
            }
        }
        this.f27201c.addSource(C6813d.m34556K().m34627g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.w1
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5609v.m27328b(this.f27228a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final boolean m27344f() {
        Boolean value = this.f27201c.getValue();
        if (value == null) {
            return false;
        }
        return value.booleanValue();
    }

    /* JADX INFO: renamed from: h */
    public final void m27346h() {
        if (m27344f()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGParkingTipVM:", "hideParkingTipPanel");
            }
            m27341a(false);
        }
    }

    /* JADX INFO: renamed from: i */
    public final C4750d<Boolean> m27347i() {
        return (C4750d) this.f27207i.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.v$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d */
    public final C4886b m27342d() {
        return this.f27203e;
    }

    /* JADX INFO: renamed from: e */
    public final C1065y<C5443e> m27343e() {
        return this.f27200b;
    }

    /* JADX INFO: renamed from: g */
    public final C1065y<Boolean> m27345g() {
        return this.f27201c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27329b(C5609v c5609v, Integer num) {
        c5609v.getClass();
        num.getClass();
        c5609v.m27320a(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27328b(C5609v c5609v, Boolean bool) {
        c5609v.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingTipVM:", "停车位导航状态切换--" + bool);
        }
        if (C15526s.m79938b(bool, Boolean.TRUE)) {
            c5609v.m27346h();
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m27332c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("hideParkingTipPanel parkingShowType = ");
            sb2.append(i10);
            sb2.append(", cutShowType = ");
            C4886b c4886b = this.f27203e;
            sb2.append(c4886b != null ? Integer.valueOf(c4886b.m22257f()) : null);
            enumC7268i.m38122e("RGParkingTipVM:", sb2.toString());
        }
        C4886b c4886b2 = this.f27203e;
        if (c4886b2 == null || c4886b2.m22257f() != i10) {
            return;
        }
        m27346h();
    }

    /* JADX INFO: renamed from: b */
    private final boolean m27331b(C4886b c4886b) {
        return c4886b != null && c4886b.m22257f() == 2 && c4886b.m22260h();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        m27339j();
    }

    /* JADX INFO: renamed from: b */
    private final void m27330b(C6951v c6951v) {
        if (c6951v != null) {
            m27324a(c6951v);
        } else {
            m27332c(2);
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        super.mo25965a(c5978b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27322a(C5609v c5609v, Boolean bool) {
        c5609v.getClass();
        if (C15526s.m79938b(bool, Boolean.TRUE)) {
            c5609v.f27204f = true;
            c5609v.m27346h();
        } else {
            c5609v.f27204f = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27321a(C5609v c5609v, C6951v c6951v) {
        c5609v.getClass();
        c5609v.m27330b(c6951v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27323a(C5609v c5609v, Integer num) {
        c5609v.getClass();
        num.getClass();
        c5609v.m27327b(num.intValue());
    }

    /* JADX INFO: renamed from: a */
    public final void m27341a(boolean z10) {
        boolean zM27331b = m27331b(this.f27203e);
        if (!z10) {
            this.f27202d = null;
            this.f27203e = null;
        }
        this.f27201c.setValue(Boolean.valueOf(z10));
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || !c5978bM25963a.m26185J()) {
            return;
        }
        m27325a(z10, zM27331b);
    }

    /* JADX INFO: renamed from: a */
    private final void m27324a(C6951v c6951v) {
        if (c6951v.m36825c() == C6951v.f33818l.m36838a()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGParkingTipVM:", "hide by DYNAMIC_CLOSED");
            }
            m27332c(2);
            return;
        }
        m27333c(c6951v.m36821a());
    }

    /* JADX INFO: renamed from: a */
    private final void m27320a(int i10) {
        C5476q c5476q;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingTipVM", "handleChargeStationTypeChange: " + this.f27206h + " -> " + i10);
        }
        if (this.f27206h != i10) {
            this.f27206h = i10;
            C5978b c5978bM25963a = m25963a();
            m27330b((c5978bM25963a == null || (c5476q = (C5476q) c5978bM25963a.m25968b(C5476q.class)) == null) ? null : c5476q.m26577c());
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m27325a(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingTipVM", "updateTeslaPanelChangeStatus: isShow=" + z10 + ", isTesla=" + z11);
        }
        m27347i().setValue(Boolean.valueOf(z10 && z11));
    }
}
