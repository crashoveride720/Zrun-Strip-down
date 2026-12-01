package com.baidu.navisdk.asr;

import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4757e;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4336c implements C4751a.a {
    /* JADX INFO: renamed from: a */
    public void m19190a() {
        C4751a.m21395a().m21400a(this, C4757e.class, new Class[0]);
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        if (obj instanceof C4757e) {
            C4757e c4757e = (C4757e) obj;
            AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
            if (abstractC4714bM21157g == null || !abstractC4714bM21157g.mo21251y0()) {
                C4757e.a aVar = c4757e.f22418b;
                C4757e.a aVar2 = C4757e.a.CANCEL;
                if ((aVar == aVar2 || aVar == C4757e.a.FINISH) && C4338e.m19198E().m19259t()) {
                    C4338e.m19198E().m19241d();
                }
                C4757e.a aVar3 = c4757e.f22418b;
                if (aVar3 == C4757e.a.START) {
                    C4338e.m19198E().m19244e(true);
                } else if (aVar3 == C4757e.a.FINISH || aVar3 == aVar2) {
                    C4338e.m19198E().m19244e(false);
                }
            }
        }
    }
}
