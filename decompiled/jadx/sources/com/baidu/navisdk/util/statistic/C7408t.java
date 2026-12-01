package com.baidu.navisdk.util.statistic;

import android.os.Bundle;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.module.statistics.InterfaceC5338b;
import com.baidu.navisdk.util.common.C7277m0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.datacheck.C7391a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.t */
/* JADX INFO: loaded from: classes3.dex */
public class C7408t extends AbstractC4595f implements InterfaceC5338b {

    /* JADX INFO: renamed from: p */
    private static C7408t f35499p;

    /* JADX INFO: renamed from: j */
    private int f35500j;

    /* JADX INFO: renamed from: k */
    private Bundle f35501k;

    /* JADX INFO: renamed from: l */
    public int f35502l;

    /* JADX INFO: renamed from: m */
    int f35503m;

    /* JADX INFO: renamed from: n */
    public int f35504n;

    /* JADX INFO: renamed from: o */
    public int f35505o;

    private C7408t(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35500j = -1;
        this.f35501k = new Bundle();
        this.f35503m = 4;
        this.f35504n = 0;
        this.f35505o = 0;
    }

    /* JADX INFO: renamed from: n */
    public static synchronized C7408t m39044n() {
        try {
            if (f35499p == null) {
                f35499p = new C7408t(C4591b.m20535f());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35499p;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        try {
            m20605c("rou_ret", Integer.toString(this.f35502l));
            this.f35501k.putInt("rou_ret", this.f35502l);
            m20605c("rou_way", String.valueOf(this.f35503m));
            this.f35501k.putInt("rou_way", this.f35503m);
            C7391a.m38971a().m38972a(this);
            C7277m0.m38172a().m38177a(this.f35502l);
            super.mo20600b(i10);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38115c(e10.toString());
            }
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: c */
    public String mo20603c() {
        return mo20606d() + "_light";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50002";
    }

    /* JADX INFO: renamed from: e */
    public void m39046e(int i10) {
        synchronized (this) {
            this.f35500j = i10;
            m20605c("rou_ret", "-" + Integer.toString(this.f35500j));
            this.f35501k.putInt("rou_ret", -this.f35500j);
            C7277m0.m38172a().m38177a(-this.f35500j);
        }
        m20605c("rou_way", String.valueOf(this.f35503m));
        this.f35501k.putString("rou_way", String.valueOf(this.f35503m));
        m20605c("rou_entry", Integer.toString(this.f35504n));
        this.f35501k.putInt("rou_entry", this.f35504n);
        m20605c("nt", Integer.toString(this.f35505o));
        this.f35501k.putInt("nt", this.f35505o);
        C7391a.m38971a().m38972a(this);
        super.m20614k();
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-RoutePlanIPOStatItem";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: l */
    public void mo20615l() {
        super.mo20615l();
        this.f35502l = 0;
        this.f35503m = 3;
        synchronized (this) {
            this.f35500j = -1;
        }
        this.f35501k.clear();
        LogUtil.m37974e("Statistics-RoutePlanIPOStatItem", "stat test route plan response time onCreateView");
    }

    /* JADX INFO: renamed from: d */
    public void m39045d(int i10) {
        this.f35503m = i10;
    }
}
