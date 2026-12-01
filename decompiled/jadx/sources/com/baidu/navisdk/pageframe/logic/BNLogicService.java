package com.baidu.navisdk.pageframe.logic;

import com.baidu.navisdk.logicframe.LogicService;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BNLogicService<C extends C5397a> extends LogicService<C> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNLogicService(C c10) {
        super(c10);
        c10.getClass();
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onCreate");
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onDestroy");
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onPause");
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onResume");
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onStart");
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onStop");
        }
    }
}
