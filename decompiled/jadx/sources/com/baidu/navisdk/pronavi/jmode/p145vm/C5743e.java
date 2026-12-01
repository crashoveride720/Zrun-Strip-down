package com.baidu.navisdk.pronavi.jmode.p145vm;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.pronavi.data.C5441c;
import com.baidu.navisdk.pronavi.data.C5455k;
import com.baidu.navisdk.pronavi.data.model.C5470m;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5743e extends C5618y {

    /* JADX INFO: renamed from: e */
    private final C5618y.b f27658e = new C5618y.b("平均");

    /* JADX INFO: renamed from: f */
    private boolean f27659f;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m28053a(C5441c c5441c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGJSpeedViewVM", "handleIntervalSpeedData: " + c5441c);
        }
        if (c5441c == null || !c5441c.m26256e()) {
            return;
        }
        this.f27658e.m27387a(String.valueOf(c5441c.m26249b()));
        this.f27658e.m27388a(c5441c.m26249b() > c5441c.m26251c());
        this.f27658e.m27390b(c5441c.m26249b());
        this.f27658e.m27386a(c5441c.m26251c());
        if (this.f27659f) {
            m25964a(m27382d(), this.f27658e);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        C5470m c5470m;
        super.mo25965a(c5978b);
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5470m = (C5470m) c5978bM25963a.m25968b(C5470m.class)) == null) {
            return;
        }
        m27382d().addSource(c5470m.m26517c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.vm.n
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5743e.m28054a(this.f27672a, (C5441c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28054a(C5743e c5743e, C5441c c5441c) {
        c5743e.getClass();
        c5743e.m28053a(c5441c);
    }

    @Override // com.baidu.navisdk.pronavi.data.p138vm.C5618y
    /* JADX INFO: renamed from: a */
    public void mo27380a(C5455k c5455k) {
        if (this.f27659f) {
            return;
        }
        super.mo27380a(c5455k);
    }
}
