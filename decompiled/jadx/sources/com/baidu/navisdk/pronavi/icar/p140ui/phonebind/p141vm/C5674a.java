package com.baidu.navisdk.pronavi.icar.p140ui.phonebind.p141vm;

import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.data.C5672a;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.model.C5673a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.phonebind.vm.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5674a extends C5429d {

    /* JADX INFO: renamed from: b */
    private final C1065y<C5672a> f27392b = new C1065y<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27662a(C5674a c5674a, C5672a c5672a) {
        c5674a.getClass();
        c5674a.f27392b.setValue(c5672a);
    }

    /* JADX INFO: renamed from: e */
    private final void m27664e() {
        C5673a c5673a;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5673a = (C5673a) c5978bM25963a.m25968b(C5673a.class)) == null) {
            return;
        }
        this.f27392b.addSource(c5673a.m27661b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.phonebind.vm.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5674a.m27662a(this.f27393a, (C5672a) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final C1065y<C5672a> m27666d() {
        return this.f27392b;
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        super.mo25965a(c5978b);
        m27664e();
    }
}
