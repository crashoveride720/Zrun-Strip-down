package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4942k extends AbstractC4595f {

    /* JADX INFO: renamed from: j */
    protected AbstractC5337a f23696j;

    /* JADX INFO: renamed from: k */
    private int f23697k;

    /* JADX INFO: renamed from: l */
    private boolean f23698l;

    /* JADX INFO: renamed from: m */
    private int f23699m;

    /* JADX INFO: renamed from: n */
    private int f23700n;

    /* JADX INFO: renamed from: o */
    private boolean f23701o;

    public AbstractC4942k(AbstractC5337a abstractC5337a) {
        super(C4591b.m20535f());
        this.f23697k = 0;
        this.f23698l = false;
        this.f23699m = 0;
        this.f23700n = -1;
        this.f23701o = false;
        this.f23696j = abstractC5337a;
    }

    /* JADX INFO: renamed from: s */
    private void m22620s() {
        if (m22627q()) {
            m20605c("event_id", mo22592n() + "");
            m20605c("plan", mo22593o() + "");
            m20605c("real_time_analyze", m22626p() ? "1" : "0");
            m20596a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22621a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.AB_TEST;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20611h(), "initABTestStatData-> " + bundle);
        }
        if (bundle == null || bundle.isEmpty()) {
            C7411b.m39083r().mo21702a("7.2", "201");
            return;
        }
        this.f23700n = bundle.getInt("plan", -1);
        this.f23698l = bundle.getBoolean("statisticSwitch", false);
        int i10 = bundle.getInt("statisticType", 0);
        this.f23699m = i10;
        this.f23697k = i10 == 1 ? 0 : 3;
        this.f23701o = bundle.getInt("realTimeAnalyze", 0) == 1;
        m22623c(bundle);
        mo22591b(bundle);
        m22620s();
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        super.mo20600b(i10);
        this.f23696j.mo22586p(mo22592n());
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo22591b(Bundle bundle);

    /* JADX INFO: renamed from: c */
    public void m22623c(Bundle bundle) {
        JSONObject jSONObject;
        String string = "";
        if (bundle != null && bundle.containsKey("strContentJson")) {
            string = bundle.getString("strContentJson", "");
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            jSONObject = new JSONObject(string);
        } catch (JSONException e10) {
            e10.printStackTrace();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ABTestData", "parseConfig,e:" + e10);
            }
            jSONObject = null;
        }
        mo22590a(jSONObject, mo22592n());
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "60001";
    }

    /* JADX INFO: renamed from: e */
    public void m22624e(String str, String str2) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "addStatistics->key:" + str + ", value:" + str2);
        }
        if (m22627q()) {
            m22625f(str, str2);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m22625f(String str, String str2) {
        m20605c(str, str2);
        m20596a(false);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: i */
    public int mo20612i() {
        return this.f23697k;
    }

    /* JADX INFO: renamed from: n */
    public abstract int mo22592n();

    /* JADX INFO: renamed from: o */
    public int mo22593o() {
        return this.f23700n;
    }

    /* JADX INFO: renamed from: p */
    public boolean m22626p() {
        return this.f23701o;
    }

    /* JADX INFO: renamed from: q */
    public boolean m22627q() {
        return this.f23698l;
    }

    /* JADX INFO: renamed from: r */
    public void mo22594r() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "onDataUpdate");
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: c */
    public String mo20603c() {
        return mo20606d() + JNISearchConst.LAYER_ID_DIVIDER + mo22592n() + "";
    }

    /* JADX INFO: renamed from: a */
    public void mo22590a(JSONObject jSONObject, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ABTestData", "parseConfig,eventId:" + i10 + ",curIdJsonObject:" + jSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22622a(String str, Object obj) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "addStatistics->key:" + str + ", value:" + obj);
        }
        if (m22627q()) {
            m22625f(str, "" + obj);
        }
    }
}
