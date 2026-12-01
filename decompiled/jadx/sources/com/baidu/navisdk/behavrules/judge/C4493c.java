package com.baidu.navisdk.behavrules.judge;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.util.C4506b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.judge.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4493c implements InterfaceC4496f {

    /* JADX INFO: renamed from: a */
    boolean f21610a = true;

    /* JADX INFO: renamed from: b */
    public List<String> f21611b = new ArrayList();

    /* JADX INFO: renamed from: b */
    public static InterfaceC4496f m19819b(String str) {
        try {
            C4493c c4493c = new C4493c();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("in")) {
                c4493c.f21610a = true;
                Iterator<String> itKeys = jSONObject.getJSONObject("in").keys();
                while (itKeys.hasNext()) {
                    c4493c.f21611b.add(itKeys.next());
                }
            } else if (jSONObject.has("no_in")) {
                c4493c.f21610a = false;
                Iterator<String> itKeys2 = jSONObject.getJSONObject("no_in").keys();
                while (itKeys2.hasNext()) {
                    c4493c.f21611b.add(itKeys2.next());
                }
            }
            return c4493c;
        } catch (JSONException e10) {
            C4506b.m19882a("BRuleValueInJudge", "parse(), json = " + str + " e = " + e10);
            return null;
        }
    }

    @Override // com.baidu.navisdk.behavrules.judge.InterfaceC4496f
    /* JADX INFO: renamed from: a */
    public boolean mo19817a(String str) {
        boolean z10 = this.f21610a;
        List<String> list = this.f21611b;
        if (z10) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next(), str)) {
                    return true;
                }
            }
            return false;
        }
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            if (TextUtils.equals(it2.next(), str)) {
                return false;
            }
        }
        return true;
    }
}
