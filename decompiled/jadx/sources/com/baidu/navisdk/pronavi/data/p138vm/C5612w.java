package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1060v0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.model.C5477r;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p483n.InterfaceC16370a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C5612w extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27211b = C20228j.m95603a(new f());

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27212c = C20228j.m95603a(new e());

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27213d = C20228j.m95603a(new g());

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27214e = C20228j.m95603a(new a());

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27215f = C20228j.m95603a(d.f27222a);

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f27216g = C20228j.m95603a(new b());

    /* JADX INFO: renamed from: h */
    private final InterfaceC20227i f27217h = C20228j.m95603a(h.f27226a);

    /* JADX INFO: renamed from: i */
    private final InterfaceC20227i f27218i = C20228j.m95603a(new c());

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return C5612w.this.m27358m().m26596e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Double>> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Double> invoke() {
            return C5612w.this.m27358m().m26591b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<AbstractC1063x<Boolean>> {
        public c() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final Boolean m27370a(Boolean bool) {
            return Boolean.valueOf((bool == null || !bool.booleanValue()) ? BNRoutePlaner.getInstance().m20332B() : bool.booleanValue());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final AbstractC1063x<Boolean> invoke() {
            AbstractC1063x<Boolean> abstractC1063xM5367a = C1060v0.m5367a(C5612w.this.m27358m().m26594c(), new InterfaceC16370a() { // from class: com.baidu.navisdk.pronavi.data.vm.z1
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C5612w.c.m27370a((Boolean) obj);
                }
            });
            abstractC1063xM5367a.getClass();
            return abstractC1063xM5367a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f27222a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<List<? extends C4912r>>> {
        public e() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final C4750d<List<? extends C4912r>> invoke() {
            return C5612w.this.m27358m().m26597f();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C5477r> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5477r invoke() {
            C5978b c5978bM27349a = C5612w.m27349a(C5612w.this);
            c5978bM27349a.getClass();
            C5403b c5403bM25968b = c5978bM27349a.m25968b((Class<C5403b>) C5477r.class);
            c5403bM25968b.getClass();
            return (C5477r) c5403bM25968b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C4750d<List<? extends C5248d>>> {
        public g() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final C4750d<List<? extends C5248d>> invoke() {
            return C5612w.this.m27358m().m26598g();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.w$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<C4750d<C5248d>> {

        /* JADX INFO: renamed from: a */
        public static final h f27226a = new h();

        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C5248d> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m27351a(int i10, EnumC5850a enumC5850a) {
        Integer value;
        if (enumC5850a == EnumC5850a.SPLIT && !m27359n()) {
            i10 = 3;
        }
        if (m27365h().getValue() == null || (value = m27365h().getValue()) == null || value.intValue() != i10) {
            m27365h().setValue(Integer.valueOf(i10));
            m27350a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final C5477r m27358m() {
        return (C5477r) this.f27211b.getValue();
    }

    /* JADX INFO: renamed from: n */
    private final boolean m27359n() {
        if (m25963a() == null) {
            return false;
        }
        C5978b c5978bM25963a = m25963a();
        c5978bM25963a.getClass();
        return c5978bM25963a.m26182G();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        final C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5477r c5477r = (C5477r) c5978bM25963a.m25968b(C5477r.class);
            if (c5477r != null) {
                m27365h().addSource(c5477r.m26595d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.x1
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5612w.m27353a(this.f27232a, c5978bM25963a, (Integer) obj);
                    }
                });
            }
            C5474o c5474o = (C5474o) c5978bM25963a.m25968b(C5474o.class);
            if (c5474o != null) {
                m27365h().addSource(c5474o.m26559c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.y1
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5612w.m27352a(this.f27246a, c5978bM25963a, (C5474o.b) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<Integer> m27361d() {
        return (C4750d) this.f27214e.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Double> m27362e() {
        return (C4750d) this.f27216g.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final int m27363f() {
        if (m27365h().getValue() == null) {
            return BNCommSettingManager.getInstance().getIsShowMapSwitch();
        }
        Integer value = m27365h().getValue();
        value.getClass();
        value.getClass();
        return value.intValue();
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC1063x<Boolean> m27364g() {
        return (AbstractC1063x) this.f27218i.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final C4749c<Integer> m27365h() {
        return (C4749c) this.f27215f.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final C4750d<List<C4912r>> m27366i() {
        return (C4750d) this.f27212c.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final C4750d<List<C5248d>> m27367j() {
        return (C4750d) this.f27213d.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final C4750d<C5248d> m27368k() {
        return (C4750d) this.f27217h.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final void m27369l() {
        m27368k().setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27353a(C5612w c5612w, C5978b c5978b, Integer num) {
        c5612w.getClass();
        c5978b.getClass();
        num.getClass();
        c5612w.m27351a(num.intValue(), c5612w.m27348a(c5978b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27352a(C5612w c5612w, C5978b c5978b, C5474o.b bVar) {
        c5612w.getClass();
        c5978b.getClass();
        c5612w.m27351a(c5612w.m27354b(c5978b), bVar.m26572c());
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m27349a(C5612w c5612w) {
        return c5612w.m25963a();
    }

    /* JADX INFO: renamed from: a */
    private final void m27350a(int i10) {
        String str;
        if (i10 != 0) {
            str = i10 != 1 ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        } else {
            str = "3";
        }
        C7411b.m39083r().mo21702a("11.0.11.1599", str);
    }

    /* JADX INFO: renamed from: a */
    private final EnumC5850a m27348a(C5978b c5978b) {
        C4750d<C5474o.b> c4750dM26559c;
        C5474o.b value;
        EnumC5850a enumC5850aM26572c;
        C5474o c5474o = (C5474o) c5978b.m25968b(C5474o.class);
        return (c5474o == null || (c4750dM26559c = c5474o.m26559c()) == null || (value = c4750dM26559c.getValue()) == null || (enumC5850aM26572c = value.m26572c()) == null) ? EnumC5850a.INVALID : enumC5850aM26572c;
    }

    /* JADX INFO: renamed from: a */
    public final void m27360a(C5248d c5248d) {
        c5248d.getClass();
        m27368k().setValue(c5248d);
    }

    /* JADX INFO: renamed from: b */
    private final int m27354b(C5978b c5978b) {
        C4750d<Integer> c4750dM26595d;
        C5477r c5477r = (C5477r) c5978b.m25968b(C5477r.class);
        Integer value = (c5477r == null || (c4750dM26595d = c5477r.m26595d()) == null) ? null : c4750dM26595d.getValue();
        if (value == null) {
            return BNCommSettingManager.getInstance().getIsShowMapSwitch();
        }
        return value.intValue();
    }
}
