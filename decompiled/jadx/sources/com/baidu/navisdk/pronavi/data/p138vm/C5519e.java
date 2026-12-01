package com.baidu.navisdk.pronavi.data.p138vm;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5463f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5519e extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26927b = C20228j.m95603a(new a());

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.e$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            C5463f c5463f;
            C5978b c5978bM26868a = C5519e.m26868a(C5519e.this);
            if (c5978bM26868a == null || (c5463f = (C5463f) c5978bM26868a.m25968b(C5463f.class)) == null) {
                return null;
            }
            return c5463f.m26444b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m26868a(C5519e c5519e) {
        return c5519e.m25963a();
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<Boolean> m26869d() {
        return (C4750d) this.f26927b.getValue();
    }
}
