package com.baidu.navisdk.behavrules.judge;

import com.baidu.navisdk.behavrules.util.C4506b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.judge.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4495e implements InterfaceC4496f {

    /* JADX INFO: renamed from: a */
    public int f21612a;

    /* JADX INFO: renamed from: b */
    public int f21613b;

    /* JADX INFO: renamed from: b */
    public static InterfaceC4496f m19821b(String str) {
        try {
            C4495e c4495e = new C4495e();
            JSONObject jSONObject = new JSONObject(str);
            c4495e.f21612a = jSONObject.optInt("min", Integer.MIN_VALUE);
            c4495e.f21613b = jSONObject.optInt("max", Integer.MAX_VALUE);
            return c4495e;
        } catch (JSONException e10) {
            C4506b.m19882a("BRuleValueMinMaxJudge", "parse(), json = " + str + " e = " + e10);
            return null;
        }
    }

    @Override // com.baidu.navisdk.behavrules.judge.InterfaceC4496f
    /* JADX INFO: renamed from: a */
    public boolean mo19817a(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 >= this.f21612a && i10 <= this.f21613b;
        } catch (NumberFormatException unused) {
            C4506b.m19882a("BRuleValueMinMaxJudge", "isTrue(), value = " + str);
            return false;
        }
    }
}
