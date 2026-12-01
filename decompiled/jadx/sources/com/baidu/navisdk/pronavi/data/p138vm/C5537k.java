package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5479t;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5537k extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26973b = C20228j.m95603a(a.f26974a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.k$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final a f26974a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26960a(boolean z10) {
        Boolean value = m26959e().getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        if (value.booleanValue() != z10) {
            m26959e().setValue(Boolean.valueOf(z10));
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5479t c5479t;
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5479t = (C5479t) c5978bM25963a.m25968b(C5479t.class)) == null) {
            return;
        }
        m26959e().addSource(c5479t.m26644b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.c1
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5537k.m26957a(this.f26862a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<Boolean> m26961d() {
        return m26959e();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26962e() {
        Boolean value = m26959e().getValue();
        if (value == null) {
            return false;
        }
        return value.booleanValue();
    }

    /* JADX INFO: renamed from: e */
    private final C4749c<Boolean> m26959e() {
        return (C4749c) this.f26973b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26957a(C5537k c5537k, Boolean bool) {
        c5537k.getClass();
        c5537k.m26960a(!bool.booleanValue());
    }
}
