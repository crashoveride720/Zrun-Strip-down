package com.baidu.navisdk.behavrules.judge;

import com.baidu.navisdk.behavrules.util.C4506b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.judge.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4494d implements InterfaceC4497g {
    @Override // com.baidu.navisdk.behavrules.judge.InterfaceC4497g
    /* JADX INFO: renamed from: a */
    public InterfaceC4496f mo19820a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("equals")) {
                return C4492b.m19818b(str);
            }
            if (!jSONObject.has("max") && !jSONObject.has("min")) {
                if (!jSONObject.has("in") && !jSONObject.has("no_in")) {
                    if (jSONObject.has("nocontains") || jSONObject.has("contains")) {
                        return C4491a.m19816b(str);
                    }
                    return null;
                }
                return C4493c.m19819b(str);
            }
            return C4495e.m19821b(str);
        } catch (JSONException e10) {
            C4506b.m19882a("BRuleValueJudgeFactory", "parse(), json = " + str + " e = " + e10);
            return null;
        }
    }
}
