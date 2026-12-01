package com.baidu.navisdk.module.abtest.model;

import android.os.Build;
import android.os.Bundle;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4672a;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4932a extends AbstractC4942k {

    /* JADX INFO: renamed from: p */
    private boolean f23688p;

    /* JADX INFO: renamed from: q */
    private int f23689q;

    public C4932a(AbstractC5337a abstractC5337a) {
        super(abstractC5337a);
        this.f23688p = false;
        this.f23689q = 29;
        m22588u();
    }

    /* JADX INFO: renamed from: t */
    public static C4932a m22587t() {
        InterfaceC4672a interfaceC4672aM21148a = C4678c.m21147p().m21148a();
        if (interfaceC4672aM21148a == null) {
            return null;
        }
        return (C4932a) interfaceC4672aM21148a.mo21133h(14);
    }

    /* JADX INFO: renamed from: u */
    private void m22588u() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABARNaviData", "init");
        }
        AbstractC5337a abstractC5337a = this.f23696j;
        if (abstractC5337a != null) {
            m22621a(abstractC5337a.mo21132f(mo22592n()));
        }
    }

    /* JADX INFO: renamed from: v */
    public static boolean m22589v() {
        C4932a c4932aM22587t = m22587t();
        return c4932aM22587t != null && c4932aM22587t.m22595s();
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: a */
    public void mo22590a(JSONObject jSONObject, int i10) {
        super.mo22590a(jSONObject, i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("Statistics-ABARNaviData", "parseConfig: " + jSONObject);
        }
        if (jSONObject != null) {
            jSONObject.toString();
            this.f23688p = jSONObject.optBoolean("enable", false);
            jSONObject.optBoolean("disable_portrait", false);
            this.f23689q = jSONObject.optInt("min_sdk", this.f23689q);
        }
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k, com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABARNaviData", "onEvent");
        }
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-ABARNaviData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return 14;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: o */
    public int mo22593o() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABARNaviData", "plan:" + super.mo22593o());
        }
        return super.mo22593o();
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: r */
    public void mo22594r() {
        super.mo22594r();
        m22588u();
    }

    /* JADX INFO: renamed from: s */
    public boolean m22595s() {
        return this.f23688p && Build.VERSION.SDK_INT >= this.f23689q;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
    }
}
