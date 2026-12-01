package com.umeng.analytics.pro;

import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ad */
/* JADX INFO: loaded from: classes3.dex */
public class C11763ad extends C11761ab {

    /* JADX INFO: renamed from: a */
    private String f66789a;

    /* JADX INFO: renamed from: b */
    private String f66790b;

    public C11763ad(String str, ArrayList<InterfaceC11762ac> arrayList) {
        super(str, arrayList);
        this.f66789a = "";
        this.f66790b = "";
    }

    @Override // com.umeng.analytics.pro.C11761ab, com.umeng.analytics.pro.InterfaceC11769aj
    /* JADX INFO: renamed from: a */
    public JSONObject mo64533a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectMo64533a = super.mo64533a(str, jSONObject);
        if (jSONObjectMo64533a != null) {
            try {
                jSONObjectMo64533a.put(C11902a.f67837v, this.f66789a);
                jSONObjectMo64533a.put(C11902a.f67838w, this.f66790b);
            } catch (Throwable unused) {
            }
        }
        return jSONObjectMo64533a;
    }

    @Override // com.umeng.analytics.pro.C11761ab, com.umeng.analytics.pro.InterfaceC11769aj
    /* JADX INFO: renamed from: b */
    public void mo64537b(String str, JSONObject jSONObject) {
        super.mo64537b(str, jSONObject);
        if (jSONObject.has(C11902a.f67838w)) {
            m64544d(jSONObject.optString(C11902a.f67838w));
        }
        if (jSONObject.has(C11902a.f67837v)) {
            m64542c(jSONObject.optString(C11902a.f67837v));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m64542c(String str) {
        this.f66789a = str;
    }

    /* JADX INFO: renamed from: d */
    public String m64543d() {
        return this.f66789a;
    }

    /* JADX INFO: renamed from: e */
    public String m64545e() {
        return this.f66790b;
    }

    /* JADX INFO: renamed from: d */
    public void m64544d(String str) {
        this.f66790b = str;
    }
}
