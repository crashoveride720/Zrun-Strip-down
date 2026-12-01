package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class xv1 {

    /* JADX INFO: renamed from: a */
    public final Executor f59907a;

    /* JADX INFO: renamed from: b */
    public final sv1 f59908b;

    /* JADX INFO: renamed from: c */
    public final e22 f59909c;

    public xv1(Executor executor, sv1 sv1Var, e22 e22Var) {
        this.f59907a = executor;
        this.f59908b = sv1Var;
        this.f59909c = e22Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m57996a(JSONObject jSONObject, String str) {
        InterfaceFutureC16850n interfaceFutureC16850nM51318a;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray == null) {
            return jf4.m51318a(Collections.EMPTY_LIST);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
            this.f59909c.m48502f(s12.NATIVE_ASSETS_LOADING_CUSTOM_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject == null) {
                interfaceFutureC16850nM51318a = jf4.m51318a(null);
            } else {
                final String strOptString = jSONObjectOptJSONObject.optString("name");
                if (strOptString == null) {
                    interfaceFutureC16850nM51318a = jf4.m51318a(null);
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("type");
                    interfaceFutureC16850nM51318a = "string".equals(strOptString2) ? jf4.m51318a(new uv1(strOptString, jSONObjectOptJSONObject.optString("string_value"))) : "image".equals(strOptString2) ? jf4.m51328k(this.f59908b.m55871a(jSONObjectOptJSONObject, "image_value", null), new x54() { // from class: com.google.android.gms.internal.ads.vv1
                        @Override // com.google.android.gms.internal.ads.x54
                        public final /* synthetic */ Object apply(Object obj) {
                            return new uv1(strOptString, (e70) obj);
                        }
                    }, this.f59907a) : jf4.m51318a(null);
                }
            }
            arrayList.add(interfaceFutureC16850nM51318a);
        }
        return jf4.m51328k(jf4.m51330m(arrayList), new x54() { // from class: com.google.android.gms.internal.ads.wv1
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (uv1 uv1Var : (List) obj) {
                    if (uv1Var != null) {
                        arrayList2.add(uv1Var);
                    }
                }
                return arrayList2;
            }
        }, this.f59907a);
    }
}
