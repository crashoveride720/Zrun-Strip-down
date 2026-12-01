package com.baidu.navisdk.util.statistic;

import com.artillery.wechat.model.ResultKt;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.util.common.C7261e0;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7393f extends AbstractC4595f {

    /* JADX INFO: renamed from: j */
    private static C7393f f35444j;

    public C7393f(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
    }

    /* JADX INFO: renamed from: n */
    public static C7393f m38974n() {
        if (f35444j == null) {
            f35444j = new C7393f(C4591b.m20535f());
        }
        return f35444j;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        m20605c("event_id", ResultKt.QUERY_DEVICE_TYPE);
        m20605c("brand", C7261e0.m38049b());
        super.mo20600b(i10);
    }

    /* JADX INFO: renamed from: c */
    public void m38975c(boolean z10) {
        m20605c("is_gps_enable", String.valueOf(z10 ? 1 : 0));
    }

    /* JADX INFO: renamed from: d */
    public void m38976d(int i10) {
        m20605c("area", i10 + "");
    }

    /* JADX INFO: renamed from: e */
    public void m38977e(int i10) {
        m20605c("indoor", i10 + "");
    }

    /* JADX INFO: renamed from: f */
    public void m38978f(int i10) {
        m20605c("link_level", i10 + "");
    }

    /* JADX INFO: renamed from: g */
    public void m38979g(int i10) {
        m20605c("indoor", i10 + "");
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-GPSWeakStatItem";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: i */
    public int mo20612i() {
        return 3;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "60001";
    }
}
