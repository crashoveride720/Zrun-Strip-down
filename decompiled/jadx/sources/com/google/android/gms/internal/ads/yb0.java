package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import com.umeng.ccg.C11902a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class yb0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final Object f60175a = new Object();

    /* JADX INFO: renamed from: b */
    public final Map f60176b = new HashMap();

    /* JADX INFO: renamed from: e */
    public static final void m58180e(String str, String str2) {
        j22 j22VarM57496A = C19070s.m92446l().m57496A();
        if (j22VarM57496A != null) {
            i22 i22VarM51083a = j22VarM57496A.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, str);
            i22VarM51083a.m50570c("fn", str2);
            i22VarM51083a.m50573f();
        }
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        String str = (String) map.get("id");
        String str2 = (String) map.get("fail");
        String str3 = (String) map.get("fail_reason");
        String str4 = (String) map.get("fail_stack");
        String str5 = (String) map.get("result");
        if (true == TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        String strConcat = TextUtils.isEmpty(str4) ? "" : "\n".concat(String.valueOf(str4));
        synchronized (this.f60175a) {
            try {
                xb0 xb0Var = (xb0) this.f60176b.remove(str);
                if (xb0Var == null) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 50);
                    sb2.append("Received result for unexpected method invocation: ");
                    sb2.append(str);
                    String string = sb2.toString();
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f(string);
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + strConcat.length());
                    sb3.append(str3);
                    sb3.append(strConcat);
                    xb0Var.mo46221o(sb3.toString());
                    return;
                }
                if (str5 == null) {
                    xb0Var.mo46220a(null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    if (C21183m1.m98904m()) {
                        String string2 = jSONObject.toString(2);
                        StringBuilder sb4 = new StringBuilder(String.valueOf(string2).length() + 13);
                        sb4.append("Result GMSG: ");
                        sb4.append(string2);
                        C21183m1.m98902k(sb4.toString());
                    }
                    xb0Var.mo46220a(jSONObject);
                } catch (JSONException e10) {
                    xb0Var.mo46221o(e10.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m58181b(String str, xb0 xb0Var) {
        synchronized (this.f60175a) {
            this.f60176b.put(str, xb0Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n m58182c(fe0 fe0Var, String str, JSONObject jSONObject) {
        qq0 qq0Var = new qq0();
        C19070s.m92441g();
        String string = UUID.randomUUID().toString();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43499Ic)).booleanValue()) {
            m58181b(string, new vb0(this, new WeakReference(qq0Var), str));
        } else {
            m58181b(string, new wb0(this, qq0Var));
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", string);
            jSONObject2.put("args", jSONObject);
            fe0Var.mo49204e(str, jSONObject2);
            return qq0Var;
        } catch (Exception e10) {
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43516Jc)).booleanValue();
            if (zBooleanValue) {
                synchronized (this.f60175a) {
                    this.f60176b.remove(string);
                }
            }
            m58180e(true != zBooleanValue ? "rl_exception" : "rl_exception_cleanup", str);
            qq0Var.m54792d(e10);
            return qq0Var;
        }
    }
}
