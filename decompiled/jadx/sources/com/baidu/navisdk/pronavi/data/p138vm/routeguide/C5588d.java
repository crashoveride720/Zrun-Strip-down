package com.baidu.navisdk.pronavi.data.p138vm.routeguide;

import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5478s;
import com.baidu.navisdk.pronavi.logic.service.guidepanel.InterfaceC5818a;
import com.baidu.navisdk.pronavi.logic.service.guidepanel.RGRouteGuideService;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5588d extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27159b = C20228j.m95603a(new a());

    /* JADX INFO: renamed from: c */
    private InterfaceC5818a f27160c;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.d$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            C5978b c5978bM27258a = C5588d.m27258a(C5588d.this);
            c5978bM27258a.getClass();
            C5403b c5403bM25968b = c5978bM27258a.m25968b((Class<C5403b>) C5478s.class);
            c5403bM25968b.getClass();
            return ((C5478s) c5403bM25968b).m26630e();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27259a(int i10) {
        InterfaceC5818a interfaceC5818a = this.f27160c;
        if (interfaceC5818a != null) {
            interfaceC5818a.mo28381b(i10);
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        this.f27160c = c5978bM25963a != null ? (RGRouteGuideService) c5978bM25963a.m25971e("RGRouteGuideService") : null;
    }

    /* JADX INFO: renamed from: d */
    public final int m27260d() {
        Integer value = m27261e().getValue();
        if (value == null) {
            return 1;
        }
        return value.intValue();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<Integer> m27261e() {
        return (AbstractC1063x) this.f27159b.getValue();
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m27258a(C5588d c5588d) {
        return c5588d.m25963a();
    }
}
