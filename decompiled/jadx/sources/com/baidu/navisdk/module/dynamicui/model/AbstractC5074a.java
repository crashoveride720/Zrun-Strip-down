package com.baidu.navisdk.module.dynamicui.model;

import com.baidu.navisdk.module.dynamicui.p129i.AbstractC5073c;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.model.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5074a<T extends AbstractC5073c> {

    /* JADX INFO: renamed from: a */
    String f24515a;

    /* JADX INFO: renamed from: b */
    String f24516b;

    /* JADX INFO: renamed from: c */
    String f24517c;

    /* JADX INFO: renamed from: d */
    T f24518d;

    /* JADX INFO: renamed from: a */
    public T m23352a() {
        return this.f24518d;
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo23309a(String str);

    /* JADX INFO: renamed from: b */
    public void m23354b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f24515a = jSONObject.getString("ui");
            this.f24516b = jSONObject.optString("uiData");
            String strOptString = jSONObject.optString(StyleAttr.NAME_STYLE);
            this.f24517c = strOptString;
            this.f24518d = (T) mo23309a(strOptString);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public String m23355c() {
        return this.f24516b;
    }

    /* JADX INFO: renamed from: b */
    public String m23353b() {
        return this.f24515a;
    }
}
