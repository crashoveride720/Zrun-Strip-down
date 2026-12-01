package com.baidu.navisdk.behavrules.judge;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.util.C4506b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.judge.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4492b implements InterfaceC4496f {

    /* JADX INFO: renamed from: a */
    private String f21609a;

    /* JADX INFO: renamed from: b */
    public static InterfaceC4496f m19818b(String str) {
        try {
            C4492b c4492b = new C4492b();
            c4492b.f21609a = new JSONObject(str).getString("equals");
            return c4492b;
        } catch (JSONException e10) {
            C4506b.m19882a("BRuleValueEquealsJudge", "parse(), json = " + str + " e = " + e10);
            return null;
        }
    }

    @Override // com.baidu.navisdk.behavrules.judge.InterfaceC4496f
    /* JADX INFO: renamed from: a */
    public boolean mo19817a(String str) {
        return TextUtils.equals(str, this.f21609a);
    }
}
