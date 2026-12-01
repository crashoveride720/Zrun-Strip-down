package com.baidu.navisdk.module.asr;

import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.asr.query.C4357c;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.userclassification.C5366f;
import com.baidu.navisdk.module.userclassification.InterfaceC5365e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.MapItem;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4976f {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC5365e f23840a = new a();

    /* JADX INFO: renamed from: b */
    public static void m22781b() {
        C5366f.m25719a().m25739a(f23840a);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.f$a */
    public class a implements InterfaceC5365e {
        @Override // com.baidu.navisdk.module.userclassification.InterfaceC5365e
        /* JADX INFO: renamed from: a */
        public void mo22783a(Map<String, JSONObject> map, boolean z10, long j10) {
            JSONObject jSONObject = map.get("xd_query");
            if (jSONObject == null) {
                return;
            }
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("son_key");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
                    if (jSONObject3 != null) {
                        String string = jSONObject3.getString("id");
                        int iOptInt = jSONObject3.optInt(MapItem.KEY_IS_MAP_ITEM, 1);
                        int iOptInt2 = jSONObject3.optInt("day", 2);
                        int iOptInt3 = jSONObject3.optInt("week", 3);
                        EnumC7268i enumC7268i = EnumC7268i.ASR;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RGAsrQueryInitializer", "key = " + next + "init freq = " + iOptInt + " " + iOptInt2 + " " + iOptInt3);
                        }
                        C4355a.m19359a(C4665a.m20958c().m20959a()).m19363a(string, new C4357c(iOptInt3, iOptInt2, iOptInt));
                    }
                }
            } catch (JSONException e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.ASR;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38116c("RGAsrQueryInitializer", "jsonException e = " + e10);
                }
            }
            C5366f.m25719a().m25740b(C4976f.f23840a);
        }

        @Override // com.baidu.navisdk.module.userclassification.InterfaceC5365e
        /* JADX INFO: renamed from: a */
        public Set<String> mo22782a() {
            HashSet hashSet = new HashSet();
            hashSet.add("xd_query");
            return hashSet;
        }
    }
}
