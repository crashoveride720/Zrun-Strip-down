package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5475p extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26745a = C20228j.m95603a(b.f26746a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.p$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f26746a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>(Boolean.FALSE);
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m26574a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNaviStateM", "updateFullViewState: " + z10);
        }
        m26575b().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<Boolean> m26575b() {
        return (C4750d) this.f26745a.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.p$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
