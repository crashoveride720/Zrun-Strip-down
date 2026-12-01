package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class x21 {

    /* JADX INFO: renamed from: a */
    public final Map f59498a;

    /* JADX INFO: renamed from: b */
    public final Map f59499b;

    public x21(Map map, Map map2) {
        this.f59498a = map;
        this.f59499b = map2;
    }

    /* JADX INFO: renamed from: a */
    public final void m57688a(l53 l53Var) throws Exception {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        for (i53 i53Var : l53Var.f51866b.f51172c) {
            Map map = this.f59498a;
            String str = i53Var.f49766a;
            if (!map.containsKey(str) || (jSONObject2 = i53Var.f49767b) == null) {
                Map map2 = this.f59499b;
                if (map2.containsKey(str) && (jSONObject = i53Var.f49767b) != null) {
                    z21 z21Var = (z21) map2.get(str);
                    HashMap map3 = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObject.optString(next);
                        if (strOptString != null) {
                            map3.put(next, strOptString);
                        }
                    }
                    z21Var.mo46014a(map3);
                }
            } else {
                ((a31) map.get(str)).mo45994a(jSONObject2);
            }
        }
    }
}
