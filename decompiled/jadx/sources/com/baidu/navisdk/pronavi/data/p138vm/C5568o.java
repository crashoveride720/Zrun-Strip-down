package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5684c;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5778a;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5779b;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.InterfaceC5848a;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5568o extends C5429d {

    /* JADX INFO: renamed from: b */
    private InterfaceC5848a f27076b;

    /* JADX INFO: renamed from: c */
    private int f27077c = 1;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27078d = C20228j.m95603a(new e());

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27079e = C20228j.m95603a(b.f27083a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27080f = C20228j.m95603a(new d());

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f27081g = C20228j.m95603a(c.f27084a);

    /* JADX INFO: renamed from: h */
    private InterfaceC6249a f27082h;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.o$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final b f27083a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.o$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f27084a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.o$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            C5978b c5978bM27107a = C5568o.m27107a(C5568o.this);
            c5978bM27107a.getClass();
            C5403b c5403bM25968b = c5978bM27107a.m25968b((Class<C5403b>) C5474o.class);
            c5403bM25968b.getClass();
            return ((C5474o) c5403bM25968b).m26563g();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.o$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<C5474o.b>> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C5474o.b> invoke() {
            C5978b c5978bM27107a = C5568o.m27107a(C5568o.this);
            c5978bM27107a.getClass();
            C5403b c5403bM25968b = c5978bM27107a.m25968b((Class<C5403b>) C5474o.class);
            c5403bM25968b.getClass();
            return ((C5474o) c5403bM25968b).m26559c();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27110a(C5568o c5568o, EnumC5684c enumC5684c) {
        BNExpandConstraintLayout.State value;
        EnumC5850a enumC5850aM26572c;
        C5978b c5978bM25963a;
        C6092b c6092b;
        C4750d<BNExpandConstraintLayout.State> c4750dM29736e;
        c5568o.getClass();
        C5978b c5978bM25963a2 = c5568o.m25963a();
        if (c5978bM25963a2 == null || (c6092b = (C6092b) c5978bM25963a2.mo25969c(C6092b.class)) == null || (c4750dM29736e = c6092b.m29736e()) == null || (value = c4750dM29736e.getValue()) == null) {
            value = BNExpandConstraintLayout.State.CLOSE;
        }
        value.getClass();
        C5474o.b value2 = c5568o.m27117k().getValue();
        if (value2 == null || (enumC5850aM26572c = value2.m26572c()) == null) {
            enumC5850aM26572c = EnumC5850a.INVALID;
        }
        c5568o.m27113b((enumC5684c == EnumC5684c.IN_ASR || enumC5684c == EnumC5684c.SHOW_NOTIFICATION || ((c5978bM25963a = c5568o.m25963a()) != null && c5978bM25963a.m26182G()) || ((value == BNExpandConstraintLayout.State.OPEN && c5568o.f27077c != 2) || enumC5850aM26572c != EnumC5850a.SPLIT)) ? 8 : 0);
    }

    /* JADX INFO: renamed from: k */
    private final C4750d<C5474o.b> m27117k() {
        return (C4750d) this.f27078d.getValue();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5701c c5701c;
        AbstractC1063x abstractC1063xM27855f;
        C6092b c6092b;
        C4750d<BNExpandConstraintLayout.State> c4750dM29736e;
        C5474o c5474o;
        C4750d<C5474o.b> c4750dM26559c;
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        this.f27076b = c5978bM25963a != null ? (RGMultiMapStateService) c5978bM25963a.m25971e("RGMultiMapStateService") : null;
        C5978b c5978bM25963a2 = m25963a();
        if (c5978bM25963a2 != null && (c5474o = (C5474o) c5978bM25963a2.m25968b(C5474o.class)) != null && (c4750dM26559c = c5474o.m26559c()) != null) {
            m27126d().addSource(c4750dM26559c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.f1
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5568o.m27109a(this.f26933a, (C5474o.b) obj);
                }
            });
        }
        C5978b c5978bM25963a3 = m25963a();
        if (c5978bM25963a3 != null && (c6092b = (C6092b) c5978bM25963a3.mo25969c(C6092b.class)) != null && (c4750dM29736e = c6092b.m29736e()) != null) {
            m27126d().addSource(c4750dM29736e, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.g1
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5568o.m27111a(this.f26938a, (BNExpandConstraintLayout.State) obj);
                }
            });
        }
        C5978b c5978bM25963a4 = m25963a();
        if (c5978bM25963a4 == null || (c5701c = (C5701c) c5978bM25963a4.mo25969c(C5701c.class)) == null || (abstractC1063xM27855f = c5701c.m27855f()) == null) {
            return;
        }
        m27126d().addSource(abstractC1063xM27855f, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.h1
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5568o.m27110a(this.f26948a, (EnumC5684c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m27125c(boolean z10) {
        InterfaceC5848a interfaceC5848a = this.f27076b;
        if (interfaceC5848a != null) {
            interfaceC5848a.mo28508a(z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<Integer> m27126d() {
        return (C4749c) this.f27079e.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<C5474o.b> m27127e() {
        return m27117k();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m27128f() {
        EnumC5850a enumC5850aM26572c;
        C5474o.b value = m27117k().getValue();
        if (value == null || (enumC5850aM26572c = value.m26572c()) == null) {
            enumC5850aM26572c = EnumC5850a.INVALID;
        }
        return enumC5850aM26572c == EnumC5850a.D3 || enumC5850aM26572c == EnumC5850a.SPLIT;
    }

    /* JADX INFO: renamed from: g */
    public final C4749c<Boolean> m27129g() {
        return (C4749c) this.f27081g.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final C4750d<Boolean> m27130h() {
        return (C4750d) this.f27080f.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m27131i() {
        EnumC5850a enumC5850aM26572c;
        C5474o.b value = m27117k().getValue();
        if (value == null || (enumC5850aM26572c = value.m26572c()) == null) {
            enumC5850aM26572c = EnumC5850a.INVALID;
        }
        return enumC5850aM26572c == EnumC5850a.SPLIT;
    }

    /* JADX INFO: renamed from: j */
    public final void m27132j() {
        InterfaceC5848a interfaceC5848a = this.f27076b;
        if (interfaceC5848a != null) {
            interfaceC5848a.mo28511c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.o$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27122a(InterfaceC6249a interfaceC6249a) {
        this.f27082h = interfaceC6249a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX INFO: renamed from: a */
    public static final void m27109a(C5568o c5568o, C5474o.b bVar) {
        BNExpandConstraintLayout.State value;
        int i10;
        C6092b c6092b;
        C4750d<BNExpandConstraintLayout.State> c4750dM29736e;
        c5568o.getClass();
        C5978b c5978bM25963a = c5568o.m25963a();
        if ((c5978bM25963a == null || !c5978bM25963a.m26182G()) && bVar.m26572c() == EnumC5850a.SPLIT) {
            C5978b c5978bM25963a2 = c5568o.m25963a();
            if (c5978bM25963a2 == null || (c6092b = (C6092b) c5978bM25963a2.mo25969c(C6092b.class)) == null || (c4750dM29736e = c6092b.m29736e()) == null || (value = c4750dM29736e.getValue()) == null) {
                value = BNExpandConstraintLayout.State.CLOSE;
            }
            value.getClass();
            if (value == BNExpandConstraintLayout.State.CLOSE) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 8;
        }
        c5568o.m27113b(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX INFO: renamed from: a */
    public static final void m27111a(C5568o c5568o, BNExpandConstraintLayout.State state) {
        EnumC5850a enumC5850aM26572c;
        int i10;
        c5568o.getClass();
        C5978b c5978bM25963a = c5568o.m25963a();
        if ((c5978bM25963a == null || !c5978bM25963a.m26182G()) && (state != BNExpandConstraintLayout.State.OPEN || c5568o.f27077c == 2)) {
            C5474o.b value = c5568o.m27117k().getValue();
            if (value == null || (enumC5850aM26572c = value.m26572c()) == null) {
                enumC5850aM26572c = EnumC5850a.INVALID;
            }
            if (enumC5850aM26572c == EnumC5850a.SPLIT) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 8;
        }
        c5568o.m27113b(i10);
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m27107a(C5568o c5568o) {
        return c5568o.m25963a();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m27112a(C5568o c5568o, EnumC5850a enumC5850a, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c5568o.m27123a(enumC5850a, z10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX INFO: renamed from: a */
    public final boolean m27123a(EnumC5850a enumC5850a, boolean z10) {
        boolean z11;
        enumC5850a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiMapStateViewVM", "updateCurrentState: state = " + enumC5850a);
        }
        InterfaceC5848a interfaceC5848a = this.f27076b;
        if (interfaceC5848a != null) {
            z11 = interfaceC5848a.mo28509a(enumC5850a);
        }
        C7411b c7411bM39083r = C7411b.m39083r();
        StringBuilder sb2 = new StringBuilder("");
        C5978b c5978bM25963a = m25963a();
        sb2.append(c5978bM25963a != null ? Integer.valueOf(c5978bM25963a.mo26199o()) : null);
        c7411bM39083r.m39087a("11.0.7.1598", sb2.toString(), RGMultiMapStateService.f27926y.m28513a(enumC5850a), z10 ? "1" : "0");
        return z11;
    }

    /* JADX INFO: renamed from: a */
    public final void m27119a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiMapStateViewVM", "onClickClose3DMap: " + i10);
        }
        InterfaceC5848a interfaceC5848a = this.f27076b;
        if (interfaceC5848a != null) {
            interfaceC5848a.mo28509a(EnumC5850a.D2);
        }
        C7411b.m39083r().mo21702a("11.0.1.1600", "" + i10);
    }

    /* JADX INFO: renamed from: b */
    private final void m27113b(int i10) {
        Integer value = m27126d().getValue();
        if (value == null) {
            value = 8;
        }
        if (value.intValue() != i10) {
            m27126d().setValue(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m27108a(C5568o c5568o, int i10, C5779b c5779b, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        c5568o.m27121a(i10, c5779b, z10);
    }

    /* JADX INFO: renamed from: b */
    public final int m27124b(boolean z10) {
        InterfaceC6249a interfaceC6249a = this.f27082h;
        if (interfaceC6249a != null) {
            return interfaceC6249a.mo27601a(z10);
        }
        if (z10) {
            return (int) (((double) C6378a.f29433a.m31099d()) * 0.33d);
        }
        C6378a c6378a = C6378a.f29433a;
        int iM31101e = c6378a.m31101e() - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height_land);
        C5978b c5978bM25963a = m25963a();
        return iM31101e - (c6378a.m31100d(c5978bM25963a != null ? c5978bM25963a.mo20774a() : null) + (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_view_size) / 2));
    }

    /* JADX INFO: renamed from: a */
    public final void m27121a(int i10, C5779b c5779b, boolean z10) {
        this.f27077c = i10;
        InterfaceC5848a interfaceC5848a = this.f27076b;
        if (interfaceC5848a != null) {
            interfaceC5848a.mo28507a(i10, c5779b, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27120a(int i10, C5474o.b bVar, C5779b c5779b, C5778a c5778a) {
        bVar.getClass();
        InterfaceC5848a interfaceC5848a = this.f27076b;
        if (interfaceC5848a != null) {
            interfaceC5848a.mo28506a(i10, bVar, c5779b, c5778a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m27118a(boolean z10) {
        InterfaceC6249a interfaceC6249a = this.f27082h;
        if (interfaceC6249a != null) {
            return interfaceC6249a.mo27604b(z10);
        }
        if (z10) {
            return ((int) (((double) C6378a.f29433a.m31099d()) * 0.33d)) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height);
        }
        C6378a c6378a = C6378a.f29433a;
        int iM31101e = c6378a.m31101e() - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height_land);
        C5978b c5978bM25963a = m25963a();
        return iM31101e - (c6378a.m31100d(c5978bM25963a != null ? c5978bM25963a.mo20774a() : null) + (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_view_size) / 2));
    }
}
