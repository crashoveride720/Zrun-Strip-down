package com.baidu.navisdk.module.dynamicui;

import com.baidu.navisdk.C4824l;
import com.baidu.navisdk.EnumC4863m;
import com.baidu.navisdk.InterfaceC5386n;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5067e {

    /* JADX INFO: renamed from: e */
    private static C5067e f24491e;

    /* JADX INFO: renamed from: a */
    private Map<String, String> f24492a = new HashMap();

    /* JADX INFO: renamed from: b */
    private Map<String, String> f24493b = new HashMap();

    /* JADX INFO: renamed from: c */
    private C5068f f24494c = C5068f.m23334a();

    /* JADX INFO: renamed from: d */
    private boolean f24495d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.e$a */
    public class a implements InterfaceC5386n {
        public a() {
        }

        @Override // com.baidu.navisdk.InterfaceC5386n
        /* JADX INFO: renamed from: a */
        public void mo21728a(boolean z10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("DynamicUIData", "onResult(), isSuccess = " + z10 + " data = " + str);
            }
            if (z10) {
                C5067e.this.m23328a(str);
                C5067e.this.f24494c.m23348a(C5067e.this.f24492a, C5067e.this.f24493b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23328a(String str) {
        try {
            this.f24492a.clear();
            this.f24493b.clear();
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.getJSONObject("ui");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.f24492a.put(next, jSONObject2.getString(next));
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("data");
            Iterator<String> itKeys2 = jSONObject3.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                this.f24493b.put(next2, jSONObject3.getString(next2));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("DynamicUIData", "parseUi(), data = " + str + " e = " + e10);
            }
            this.f24492a.clear();
            this.f24493b.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C5067e m23329b() {
        if (f24491e == null) {
            synchronized (C5067e.class) {
                f24491e = new C5067e();
            }
        }
        return f24491e;
    }

    /* JADX INFO: renamed from: a */
    public void m23333a() {
        if (this.f24495d) {
            return;
        }
        this.f24495d = true;
        C4824l.m21715a().m21727b(EnumC4863m.UI, new a());
    }

    /* JADX INFO: renamed from: a */
    public String m23332a(String str, String str2) {
        return C5060d.m23315a(this.f24492a.get(str), this.f24493b.get(str2));
    }
}
