package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4934c extends AbstractC4942k {

    /* JADX INFO: renamed from: p */
    private int f23690p;

    public C4934c(int i10, AbstractC5337a abstractC5337a) {
        super(abstractC5337a);
        this.f23690p = i10;
        try {
            m22621a(abstractC5337a.mo21132f(i10));
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException(mo20611h(), e10);
            }
        }
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "ABCommonData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return this.f23690p;
    }
}
