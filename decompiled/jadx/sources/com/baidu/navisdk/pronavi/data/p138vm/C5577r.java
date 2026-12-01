package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5577r extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27102b = C20228j.m95603a(new a());

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27103c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27104d;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.r$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C5574q> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5574q invoke() {
            C5978b c5978bM27154b = C5577r.m27154b(C5577r.this);
            C5574q c5574q = c5978bM27154b != null ? (C5574q) c5978bM27154b.mo25969c(C5574q.class) : null;
            c5574q.getClass();
            return c5574q;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.r$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<EnumC4915u>> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<EnumC4915u> invoke() {
            return C5577r.this.m27158f().m27146e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.r$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f27107a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.r$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C5548c> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5548c invoke() {
            C5978b c5978bM27154b = C5577r.m27154b(C5577r.this);
            if (c5978bM27154b != null) {
                return (C5548c) c5978bM27154b.mo25969c(C5548c.class);
            }
            return null;
        }
    }

    public C5577r() {
        C20228j.m95603a(new b());
        this.f27103c = C20228j.m95603a(c.f27107a);
        this.f27104d = C20228j.m95603a(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27153a(C5577r c5577r, Integer num) {
        c5577r.getClass();
        if (num != null && num.intValue() == 1) {
            c5577r.m27165a(true);
        } else if (num != null && num.intValue() == 0) {
            C5548c c5548cM27161h = c5577r.m27161h();
            c5577r.m27165a(c5548cM27161h != null && c5548cM27161h.m27099k());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C5978b m27154b(C5577r c5577r) {
        return c5577r.m25963a();
    }

    /* JADX INFO: renamed from: e */
    private final void m27156e() {
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            final C5574q c5574q = (C5574q) c5978bM25963a.mo25969c(C5574q.class);
            if (c5574q != null) {
                m27160g().addSource(c5574q.m27149h(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.i1
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5577r.m27153a(this.f26968a, (Integer) obj);
                    }
                });
                m27160g().addSource(c5574q.m27146e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.j1
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5577r.m27152a(this.f26972a, (EnumC4915u) obj);
                    }
                });
            }
            C5548c c5548cM27161h = m27161h();
            if (c5548cM27161h != null) {
                m27160g().addSource(c5548cM27161h.m27093e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.k1
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5577r.m27151a(c5574q, this, (Boolean) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final C5574q m27158f() {
        return (C5574q) this.f27102b.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final C1065y<Boolean> m27160g() {
        return (C1065y) this.f27103c.getValue();
    }

    /* JADX INFO: renamed from: h */
    private final C5548c m27161h() {
        return (C5548c) this.f27104d.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final boolean m27162i() {
        C5548c c5548cM27161h;
        C5978b c5978bM25963a = m25963a();
        return (((c5978bM25963a == null || !c5978bM25963a.m26194c(RGFSMTable.FsmState.BrowseMap)) && ((c5548cM27161h = m27161h()) == null || !c5548cM27161h.m27099k())) || C5415a.m26041k().m26058h() || m27163j()) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m27163j() {
        C4323a c4323aM20786j;
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        C5978b c5978bM25963a = m25963a();
        C4330h c4330hM19126a = (c5978bM25963a == null || (c4323aM20786j = c5978bM25963a.m20786j()) == null || (c4323aM19141e = c4323aM20786j.m19141e("RGBottomBarStatusComponent")) == null || (c4323aM19123a = c4323aM19141e.m19123a(ErrorCode.MSP_ERROR_ACCESS)) == null) ? null : c4323aM19123a.m19126a();
        return c4330hM19126a != null && c4330hM19126a.m19165b("resultA");
    }

    /* JADX INFO: renamed from: d */
    public final C1065y<Boolean> m27166d() {
        return m27160g();
    }

    /* JADX INFO: renamed from: a */
    public final void m27165a(boolean z10) {
        m27160g().setValue(Boolean.valueOf(z10 && m27162i()));
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        super.mo25965a(c5978b);
        m27156e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27152a(C5577r c5577r, EnumC4915u enumC4915u) {
        c5577r.getClass();
        if (enumC4915u == EnumC4915u.BOTTOM) {
            c5577r.m27165a(true);
        } else {
            c5577r.m27165a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27151a(C5574q c5574q, C5577r c5577r, Boolean bool) {
        C4750d<EnumC4915u> c4750dM27146e;
        c5577r.getClass();
        if (((c5574q == null || (c4750dM27146e = c5574q.m27146e()) == null) ? null : c4750dM27146e.getValue()) == EnumC4915u.BOTTOM) {
            c5577r.m27165a(true);
        }
    }
}
