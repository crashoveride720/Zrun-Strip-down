package com.baidu.p055ar;

import android.text.TextUtils;
import com.umeng.ccg.C11902a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.dq */
/* JADX INFO: loaded from: classes.dex */
public class C3075dq {
    private int code;

    /* JADX INFO: renamed from: nC */
    private String f14685nC;

    /* JADX INFO: renamed from: pC */
    private String f14686pC;

    /* JADX INFO: renamed from: pD */
    private String f14687pD;

    /* JADX INFO: renamed from: pF */
    private String f14688pF;

    /* JADX INFO: renamed from: ai */
    public static C3075dq m13522ai(String str) {
        C3075dq c3075dq = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                C3075dq c3075dq2 = new C3075dq();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has(C11902a.f67838w)) {
                        c3075dq2.m13524af(jSONObject.getString(C11902a.f67838w));
                    }
                    if (jSONObject.has("code")) {
                        c3075dq2.setCode(jSONObject.getInt("code"));
                    }
                    if (jSONObject.has("message")) {
                        c3075dq2.setMessage(jSONObject.getString("message"));
                    }
                    if (jSONObject.has("requestId")) {
                        c3075dq2.m13523ae(jSONObject.getString("requestId"));
                    }
                    if (jSONObject.has("body")) {
                        c3075dq2.m13525ah(jSONObject.getString("body"));
                    }
                    return c3075dq2;
                } catch (Exception e10) {
                    e = e10;
                    c3075dq = c3075dq2;
                    e.printStackTrace();
                    return c3075dq;
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        return c3075dq;
    }

    /* JADX INFO: renamed from: ae */
    public void m13523ae(String str) {
        this.f14686pC = str;
    }

    /* JADX INFO: renamed from: af */
    public void m13524af(String str) {
        this.f14687pD = str;
    }

    /* JADX INFO: renamed from: ah */
    public void m13525ah(String str) {
        this.f14688pF = str;
    }

    public String getAction() {
        return this.f14687pD;
    }

    public String getBody() {
        return this.f14688pF;
    }

    public int getCode() {
        return this.code;
    }

    public boolean isSuccess() {
        return getCode() == 0;
    }

    public void setCode(int i10) {
        this.code = i10;
    }

    public void setMessage(String str) {
        this.f14685nC = str;
    }
}
