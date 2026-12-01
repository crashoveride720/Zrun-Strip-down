package com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean;

import com.baidu.navisdk.model.asr.C4865a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.MapItem;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5315a {

    /* JADX INFO: renamed from: a */
    public List<C4865a> f25988a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static C5315a m25388a(String str) {
        try {
            C5315a c5315a = new C5315a();
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optInt("status");
            jSONObject.optString("msg");
            jSONObject.optString(MapItem.KEY_EXT);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    c5315a.f25988a.add(C4865a.m22019a(jSONArrayOptJSONArray.getString(i10)));
                }
            }
            jSONObject.optString("reclogid");
            return c5315a;
        } catch (Exception unused) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (!enumC7268i.m38117c()) {
                return null;
            }
            enumC7268i.m38115c("BNASrRecommendResultModel parse err:" + str);
            return null;
        }
    }
}
