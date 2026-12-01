package com.baidu.navisdk.behavrules.judge;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.util.C4506b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.judge.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4491a implements InterfaceC4496f {

    /* JADX INFO: renamed from: a */
    private String f21607a;

    /* JADX INFO: renamed from: b */
    private boolean f21608b;

    /* JADX INFO: renamed from: b */
    public static InterfaceC4496f m19816b(String str) {
        try {
            C4491a c4491a = new C4491a();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("contains")) {
                c4491a.f21608b = true;
                c4491a.f21607a = jSONObject.getString("contains");
                return c4491a;
            }
            if (!jSONObject.has("nocontains")) {
                return null;
            }
            c4491a.f21608b = false;
            c4491a.f21607a = jSONObject.getString("nocontains");
            return c4491a;
        } catch (JSONException e10) {
            C4506b.m19882a("BRuleValueContainsJudge", "parse(), json = " + str + " e = " + e10);
            return null;
        }
    }

    @Override // com.baidu.navisdk.behavrules.judge.InterfaceC4496f
    /* JADX INFO: renamed from: a */
    public boolean mo19817a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.f21608b && str.contains(this.f21607a)) {
            return true;
        }
        return (this.f21608b || str.contains(this.f21607a)) ? false : true;
    }
}
