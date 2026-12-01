package com.baidu.navisdk.b4nav.func.virtualhuman;

import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.comapi.tts.C4623e;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualHumanFunc extends CoreFunc<C4370a> {

    /* JADX INFO: renamed from: m */
    private final C4447a f21520m;

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: c */
    public void mo19500c(boolean z10) {
        super.mo19500c(z10);
        C4623e.f22099f.m20753a().m20752b(this.f21520m);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "VirtualHuman";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: o */
    public void mo19502o() {
        super.mo19502o();
        C4623e.f22099f.m20753a().m20750a(this.f21520m);
    }
}
