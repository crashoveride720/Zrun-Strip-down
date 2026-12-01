package com.baidu.navisdk.framework.interfaces.impl;

import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.InterfaceC4692h;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.init.C5099b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.impl.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4695b implements InterfaceC4692h {
    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4692h
    /* JADX INFO: renamed from: O */
    public boolean mo21181O() {
        return BNSettingManager.isShowJavaLog();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4692h
    /* JADX INFO: renamed from: R */
    public String mo21182R() {
        return C4864a.m22006g().m22012b();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4692h
    /* JADX INFO: renamed from: c */
    public int mo21183c() {
        return C5369b.m25766i().mo21370c();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4692h
    /* JADX INFO: renamed from: e */
    public boolean mo21184e() {
        return C5099b.m23434g().m23442d();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4692h
    /* JADX INFO: renamed from: h */
    public int mo21185h() {
        return C4864a.m22006g().m22014d().f23348b;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4692h
    /* JADX INFO: renamed from: i */
    public boolean mo21186i() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        return (c4927f == null || c4927f.m22505f() == 0) ? false : true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4692h
    /* JADX INFO: renamed from: i0 */
    public boolean mo21187i0() {
        return C5099b.m23434g().m23443e();
    }
}
