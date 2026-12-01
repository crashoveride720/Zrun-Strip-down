package com.baidu.navisdk.pronavi.data.p138vm;

import android.os.Bundle;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.C5454j;
import com.baidu.navisdk.pronavi.data.model.C5481v;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C5621z extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27248b = C20228j.m95603a(a.f27249a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.z$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C1065y<C5454j>> {

        /* JADX INFO: renamed from: a */
        public static final a f27249a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<C5454j> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27399a(C5621z c5621z, Bundle bundle) {
        c5621z.getClass();
        c5621z.m27401d().setValue(bundle != null ? C5454j.f26581j.m26364a(bundle) : null);
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5481v c5481v;
        C4750d<Bundle> c4750dM26658b;
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5481v = (C5481v) c5978bM25963a.m25968b(C5481v.class)) == null || (c4750dM26658b = c5481v.m26658b()) == null) {
            return;
        }
        m27401d().addSource(c4750dM26658b, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.c2
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5621z.m27399a(this.f26863a, (Bundle) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final C1065y<C5454j> m27401d() {
        return (C1065y) this.f27248b.getValue();
    }
}
