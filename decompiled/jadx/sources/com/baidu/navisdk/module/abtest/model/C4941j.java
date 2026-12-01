package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4941j extends AbstractC4942k {

    /* JADX INFO: renamed from: p */
    private int f23692p;

    /* JADX INFO: renamed from: q */
    private int f23693q;

    /* JADX INFO: renamed from: r */
    private int f23694r;

    /* JADX INFO: renamed from: s */
    private int f23695s;

    public C4941j(AbstractC5337a abstractC5337a) {
        super(abstractC5337a);
        m22621a(abstractC5337a.mo21132f(3));
    }

    /* JADX INFO: renamed from: w */
    public static C4941j m22615w() {
        return (C4941j) C4678c.m21147p().m21148a().mo21133h(3);
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ABSwitchRouteData", "parseConfig:" + bundle);
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "ABSwitchRouteData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return 3;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: o */
    public int mo22593o() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ABSwitchRouteData", "plan:" + super.mo22593o());
        }
        return super.mo22593o();
    }

    /* JADX INFO: renamed from: s */
    public void m22616s() {
        this.f23695s++;
        m22624e("continueRouteClickedCount", "" + this.f23695s);
    }

    /* JADX INFO: renamed from: t */
    public void m22617t() {
        this.f23693q++;
        m22624e("labelClickedCount", "" + this.f23693q);
    }

    /* JADX INFO: renamed from: u */
    public void m22618u() {
        this.f23692p++;
        m22624e("routeClickedCount", "" + this.f23692p);
    }

    /* JADX INFO: renamed from: v */
    public void m22619v() {
        this.f23694r++;
        m22624e("switchRouteClickedCount", "" + this.f23694r);
    }
}
