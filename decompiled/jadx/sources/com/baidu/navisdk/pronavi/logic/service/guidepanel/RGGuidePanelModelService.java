package com.baidu.navisdk.pronavi.logic.service.guidepanel;

import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.pronavi.data.model.C5465h;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;

/* JADX INFO: loaded from: classes2.dex */
public final class RGGuidePanelModelService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final C5465h f27847q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGGuidePanelModelService(C c10) {
        super(c10);
        c10.getClass();
        this.f27847q = (C5465h) ((C5758a) this.f22320i).m25951b(C5465h.class);
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 30001) {
            this.f27847q.m26460b(c4323a.m19135c("paramA"));
            return null;
        }
        if (iM19143f != 30002) {
            return null;
        }
        this.f27847q.m26458a(c4323a.m19135c("paramA"));
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGGuidePanelModelService";
    }
}
