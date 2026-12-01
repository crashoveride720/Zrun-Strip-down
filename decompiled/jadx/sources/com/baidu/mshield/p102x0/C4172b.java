package com.baidu.mshield.p102x0;

import android.content.Context;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p108g.C4190a;
import com.baidu.mshield.p114x6.InterfaceC4202a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4172b implements InterfaceC4202a {
    @Override // com.baidu.mshield.p114x6.InterfaceC4202a
    /* JADX INFO: renamed from: a */
    public void mo18239a(Context context, JSONObject jSONObject) {
        try {
            C4190a.m18334a(context, jSONObject);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }
}
