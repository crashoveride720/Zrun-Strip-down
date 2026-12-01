package com.baidu.navisdk.module.cloudconfig.config.jarvis;

import android.os.Bundle;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.config.jarvis.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5040b {

    /* JADX INFO: renamed from: g */
    public static final a f24066g = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f24067a;

    /* JADX INFO: renamed from: b */
    private final String f24068b;

    /* JADX INFO: renamed from: c */
    private final C5039a f24069c;

    /* JADX INFO: renamed from: d */
    private final HashMap<String, String> f24070d;

    /* JADX INFO: renamed from: e */
    private ArrayList<String> f24071e;

    /* JADX INFO: renamed from: f */
    private boolean f24072f;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.config.jarvis.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f24073a = new b();

        /* JADX INFO: renamed from: b */
        private static final C5040b f24074b = new C5040b(null);

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public final C5040b m23160a() {
            return f24074b;
        }
    }

    private C5040b() {
        this.f24067a = "j_cloud_config";
        this.f24068b = "digital_man_used";
        C5039a c5039aM23150a = C5039a.f24063c.m23150a();
        this.f24069c = c5039aM23150a;
        this.f24070d = new HashMap<>();
        this.f24071e = new ArrayList<>();
        String strM21416a = c5039aM23150a.m21416a("j_cloud_config", (String) null);
        if (strM21416a != null) {
            try {
                m23152b(new JSONObject(strM21416a));
            } catch (Exception e10) {
                EnumC7268i.JARVIS.m38115c("e:" + e10.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m23152b(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rec_call");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f24071e.add(jSONArrayOptJSONArray.optString(i10));
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("duplex");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.optBoolean(NavigationLuaField.NAVI_LUA_NPC_OPEN, true);
            jSONObjectOptJSONObject.optBoolean("ask_open", false);
            this.f24072f = jSONObjectOptJSONObject.optBoolean("duplex_setting_support", false);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("actions");
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                HashMap<String, String> map = this.f24070d;
                next.getClass();
                String string = jSONObjectOptJSONObject2.getString(next);
                string.getClass();
                map.put(next, string);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m23154a(JSONObject jSONObject) throws JSONException {
        if (EnumC7268i.JARVIS.m38114b()) {
            EnumC7268i.CAR_HOME.m38112b("j_model_config,jsonObject:" + jSONObject);
        }
        if (jSONObject == null) {
            this.f24069c.m21418b(this.f24067a, "");
            return;
        }
        if (this.f24071e.isEmpty() || this.f24070d.isEmpty()) {
            m23152b(jSONObject);
        }
        this.f24069c.m21418b(this.f24067a, jSONObject.toString());
    }

    /* JADX INFO: renamed from: c */
    public final boolean m23157c() {
        return this.f24072f;
    }

    /* JADX INFO: renamed from: d */
    public final void m23158d() {
        Bundle bundleM21079l = C4666b.m21079l();
        EnumC7268i enumC7268i = EnumC7268i.JARVIS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNJResManager", "requestDigitalCloudConfigFromBase bundle = " + bundleM21079l);
        }
        if (bundleM21079l != null) {
            boolean z10 = bundleM21079l.getInt("digital_man_used", 0) == 1;
            m23155a(z10);
            try {
                JSONObject jSONObject = new JSONObject(bundleM21079l.getString("digital_man_config", ""));
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNJResManager", "requestCloudConfigFromBase: used = " + z10 + ", digitalconfig = " + jSONObject);
                }
                m23154a(jSONObject);
            } catch (JSONException e10) {
                e10.printStackTrace();
                LogUtil.m37974e("BNJResManager", "requestDigitalCloudConfigFromBase exception = " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.config.jarvis.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5040b m23159a() {
            return b.f24073a.m23160a();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<String> m23153a() {
        return this.f24071e;
    }

    /* JADX INFO: renamed from: a */
    public final void m23155a(boolean z10) {
        this.f24069c.m21419b(this.f24068b, z10);
    }

    public /* synthetic */ C5040b(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m23156b() {
        return this.f24069c.m21417a(this.f24068b, false);
    }
}
