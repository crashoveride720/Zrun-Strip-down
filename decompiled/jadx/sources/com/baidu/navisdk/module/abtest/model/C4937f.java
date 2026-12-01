package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4937f extends AbstractC4942k {
    public C4937f(AbstractC5337a abstractC5337a) {
        super(abstractC5337a);
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-ABFutureTripData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return 2;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: o */
    public int mo22593o() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ABFutureTripData", "plan:" + super.mo22593o());
        }
        return super.mo22593o();
    }
}
