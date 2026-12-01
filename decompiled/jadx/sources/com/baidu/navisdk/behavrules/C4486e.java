package com.baidu.navisdk.behavrules;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.condition.C4473g;
import com.baidu.navisdk.behavrules.condition.InterfaceC4476j;
import com.baidu.navisdk.behavrules.condition.InterfaceC4477k;
import com.baidu.navisdk.behavrules.scene.C4499a;
import com.baidu.navisdk.behavrules.scene.C4500b;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.behavrules.util.C4506b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4486e {

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.e$a */
    public class a implements Comparator<InterfaceC4501c> {
        public a(C4486e c4486e) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(InterfaceC4501c interfaceC4501c, InterfaceC4501c interfaceC4501c2) {
            return interfaceC4501c2.mo19836j() - interfaceC4501c.mo19836j();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m19810a(String str, C4462a c4462a, C4500b c4500b) {
        InterfaceC4476j interfaceC4476jM19808a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                C4499a c4499aM19822a = C4499a.m19822a(next, jSONObject2.toString(), c4462a, c4500b);
                if (c4499aM19822a != null) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("stratgies");
                    Iterator<String> itKeys2 = jSONObject3.keys();
                    ArrayList arrayList = new ArrayList();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        InterfaceC4476j interfaceC4476jM19808a2 = m19808a(c4462a, next2, jSONObject3.getJSONObject(next2).toString(), c4499aM19822a);
                        if (interfaceC4476jM19808a2 != null) {
                            arrayList.add(interfaceC4476jM19808a2);
                        }
                    }
                    if (!TextUtils.equals(c4499aM19822a.mo19832f(), "invalid") && (interfaceC4476jM19808a = m19808a(c4462a, "scene_type", c4499aM19822a.mo19832f(), c4499aM19822a)) != null) {
                        arrayList.add(0, interfaceC4476jM19808a);
                    }
                    c4499aM19822a.m19827a(arrayList);
                    c4500b.m19844a(c4499aM19822a);
                }
            }
            return true;
        } catch (JSONException e10) {
            C4506b.m19883b("BRuleParseHelper", "parseSceneies() error, e = " + e10.toString());
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19809a(List<InterfaceC4501c> list) {
        if (list != null) {
            Collections.sort(list, new a(this));
        }
    }

    /* JADX INFO: renamed from: a */
    public C4500b m19811a(String str, C4462a c4462a) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C4506b.m19883b("BRuleParseHelper", "parseConfig(), content = " + jSONObject);
            C4500b c4500bM19841a = C4500b.m19841a(str, c4462a);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("frequency");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c4462a.m19747a(C4473g.m19790a(next, jSONObjectOptJSONObject.getString(next), c4462a));
                }
            }
            boolean zM19810a = m19810a(jSONObject.getJSONObject("scene_array").toString(), c4462a, c4500bM19841a);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bubble_array");
            if (jSONObjectOptJSONObject2 != null) {
                zM19810a = m19810a(jSONObjectOptJSONObject2.toString(), c4462a, c4500bM19841a);
            }
            if (!zM19810a) {
                C4506b.m19883b("BRuleParseHelper", "parseSceneSet() fail, return null");
                return null;
            }
            m19809a(c4500bM19841a.m19847e());
            return c4500bM19841a;
        } catch (Exception e10) {
            C4506b.m19883b("BRuleParseHelper", "parseConfig(), json = " + str + " e = " + e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4476j m19808a(C4462a c4462a, String str, String str2, C4499a c4499a) {
        InterfaceC4477k interfaceC4477kM19754c;
        if (c4462a == null || (interfaceC4477kM19754c = c4462a.m19754c(str)) == null) {
            return null;
        }
        return interfaceC4477kM19754c.mo19783a(str2, c4499a);
    }
}
