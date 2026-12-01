package com.baidu.navisdk.module.dynamicui.model;

import android.text.TextUtils;
import com.baidu.navisdk.module.dynamicui.p129i.InterfaceC5071a;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.model.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5075b {

    /* JADX INFO: renamed from: a */
    private a f24519a;

    public C5075b(InterfaceC5071a interfaceC5071a, String str, String str2, String str3, String str4) {
        this.f24519a = a.m23357a(str4);
    }

    /* JADX INFO: renamed from: a */
    public a m23356a() {
        return this.f24519a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.model.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f24520a;

        /* JADX INFO: renamed from: b */
        private String f24521b;

        /* JADX INFO: renamed from: c */
        private boolean f24522c = true;

        /* JADX INFO: renamed from: d */
        private String f24523d;

        /* JADX INFO: renamed from: a */
        public static a m23357a(String str) {
            a aVar = new a();
            if (TextUtils.isEmpty(str)) {
                return aVar;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                aVar.f24520a = jSONObject.optString("key");
                aVar.f24522c = jSONObject.optBoolean(NavigationLuaField.NAVI_LUA_NPC_CLOSE, true);
                aVar.f24521b = jSONObject.optString("log", null);
                aVar.f24523d = str;
                return aVar;
            } catch (Exception e10) {
                e10.printStackTrace();
                return aVar;
            }
        }

        /* JADX INFO: renamed from: b */
        public String m23359b() {
            return this.f24520a;
        }

        /* JADX INFO: renamed from: c */
        public String m23360c() {
            return this.f24521b;
        }

        /* JADX INFO: renamed from: d */
        public boolean m23361d() {
            return this.f24522c;
        }

        /* JADX INFO: renamed from: a */
        public String m23358a() {
            return this.f24523d;
        }
    }
}
