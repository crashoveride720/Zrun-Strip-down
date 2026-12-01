package com.baidu.navisdk.util.statistic;

import android.os.Bundle;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7392e extends AbstractC4595f {

    /* JADX INFO: renamed from: j */
    private static C7392e f35443j;

    public C7392e(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
    }

    /* JADX INFO: renamed from: n */
    public static C7392e m38973n() {
        if (f35443j == null) {
            f35443j = new C7392e(C4591b.m20535f());
        }
        return f35443j;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        new ArrayList();
        Bundle bundle = new Bundle();
        DefaultJniNavControl.sInstance.getConfigParamFromEngine(3, bundle);
        m20598a(bundle.getString("engine_statistic"));
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50016";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-EngineStatItem";
    }
}
