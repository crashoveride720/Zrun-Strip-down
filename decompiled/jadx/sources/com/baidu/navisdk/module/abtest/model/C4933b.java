package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4933b extends AbstractC4942k {
    public C4933b(AbstractC5337a abstractC5337a) {
        Bundle bundleMo21132f;
        super(abstractC5337a);
        if (abstractC5337a == null || (bundleMo21132f = abstractC5337a.mo21132f(9)) == null || !bundleMo21132f.containsKey("plan")) {
            return;
        }
        m22621a(bundleMo21132f);
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-ABCarHomeData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return 9;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: o */
    public int mo22593o() {
        int iMo22593o = super.mo22593o();
        EnumC7268i enumC7268i = EnumC7268i.AB_TEST;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("Statistics-ABCarHomeData", "getPlan --> plan = " + iMo22593o);
        }
        return iMo22593o;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: r */
    public void mo22594r() {
        super.mo22594r();
        AbstractC5337a abstractC5337a = this.f23696j;
        if (abstractC5337a != null) {
            m22621a(abstractC5337a.mo21132f(9));
        }
    }
}
