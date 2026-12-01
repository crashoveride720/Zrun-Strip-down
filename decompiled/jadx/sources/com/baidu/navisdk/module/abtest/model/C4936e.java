package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.LogUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4936e extends AbstractC4942k {
    public C4936e(AbstractC5337a abstractC5337a) {
        super(abstractC5337a);
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: a */
    public void mo22590a(JSONObject jSONObject, int i10) {
        super.mo22590a(jSONObject, i10);
        if (jSONObject != null && jSONObject.has("route_tab_btn")) {
            jSONObject.optString("route_tab_btn", "");
        }
        if (jSONObject == null || !jSONObject.has("type")) {
            return;
        }
        jSONObject.optInt("type", -1);
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k, com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteEntranceData", "onEvent");
        }
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-ABCommuteEntranceData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return 7;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: o */
    public int mo22593o() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteEntranceData", "plan:" + super.mo22593o());
        }
        return super.mo22593o();
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
    }
}
