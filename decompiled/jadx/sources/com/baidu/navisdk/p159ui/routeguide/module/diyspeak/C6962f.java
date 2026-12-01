package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6962f {

    /* JADX INFO: renamed from: g */
    public int f33917g;

    /* JADX INFO: renamed from: a */
    public a[] f33911a = null;

    /* JADX INFO: renamed from: b */
    public long f33912b = 0;

    /* JADX INFO: renamed from: c */
    public long f33913c = 0;

    /* JADX INFO: renamed from: d */
    public long f33914d = 0;

    /* JADX INFO: renamed from: e */
    public long f33915e = 0;

    /* JADX INFO: renamed from: f */
    public long f33916f = 0;

    /* JADX INFO: renamed from: h */
    public int f33918h = -1;

    /* JADX INFO: renamed from: i */
    private boolean f33919i = false;

    /* JADX INFO: renamed from: j */
    private SharedPreferences f33920j = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f33921a = null;

        /* JADX INFO: renamed from: b */
        public c[] f33922b = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public boolean f33923a = false;

        /* JADX INFO: renamed from: b */
        public int f33924b = -1;

        /* JADX INFO: renamed from: c */
        public int f33925c = 1;

        /* JADX INFO: renamed from: d */
        public String f33926d = null;

        /* JADX INFO: renamed from: e */
        public String f33927e = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.f$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public int f33928a = -1;

        /* JADX INFO: renamed from: b */
        public String f33929b = null;

        /* JADX INFO: renamed from: c */
        public String f33930c = null;

        /* JADX INFO: renamed from: d */
        public boolean f33931d = false;

        /* JADX INFO: renamed from: e */
        public d[] f33932e = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.f$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public String f33933a = null;

        /* JADX INFO: renamed from: b */
        public b[] f33934b = null;
    }

    /* JADX INFO: renamed from: a */
    private void m36937a(JSONArray jSONArray, boolean z10) throws JSONException {
        this.f33919i = true;
        this.f33912b = 0L;
        int length = jSONArray.length();
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            aVarArr[i10] = m36936a(jSONArray.getJSONObject(i10));
        }
        this.f33911a = aVarArr;
        this.f33919i = false;
        if (C6961e.f33903f.mo21175b() == 6) {
            m36943a();
        }
        if (z10) {
            return;
        }
        try {
            m36939b(jSONArray);
        } catch (Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "saveConfigToLocal err:" + th2.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private b m36938b(JSONObject jSONObject) {
        b bVar = new b();
        bVar.f33927e = jSONObject.optString("name");
        bVar.f33924b = jSONObject.optInt("cmd");
        bVar.f33923a = jSONObject.optInt("isblock", 0) == 1;
        bVar.f33925c = jSONObject.optInt("len", 1);
        bVar.f33926d = jSONObject.optString("value");
        this.f33912b |= (long) (1 << bVar.f33924b);
        for (int i10 = 1; i10 < bVar.f33925c; i10++) {
            this.f33912b |= (long) (1 << (bVar.f33924b + i10));
        }
        return bVar;
    }

    /* JADX INFO: renamed from: c */
    private c m36940c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        c cVar = new c();
        cVar.f33928a = jSONObject.optInt("type");
        cVar.f33929b = jSONObject.optString(MessageBundle.TITLE_ENTRY);
        cVar.f33930c = jSONObject.optString("preview");
        cVar.f33931d = jSONObject.optInt("isblock", 0) == 1;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("settings");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            cVar.f33932e = new d[length];
            for (int i10 = 0; i10 < length; i10++) {
                cVar.f33932e[i10] = m36942d(jSONArrayOptJSONArray.optJSONObject(i10));
            }
        }
        return cVar;
    }

    /* JADX INFO: renamed from: d */
    private d m36942d(JSONObject jSONObject) {
        d dVar = new d();
        dVar.f33933a = jSONObject.optString(MapParams.PanoramaKeys.DESC);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("checkboxs");
        int length = jSONArrayOptJSONArray.length();
        dVar.f33934b = new b[length];
        for (int i10 = 0; i10 < length; i10++) {
            dVar.f33934b[i10] = m36938b(jSONArrayOptJSONArray.optJSONObject(i10));
        }
        return dVar;
    }

    /* JADX INFO: renamed from: b */
    public void m36946b() {
        if (this.f33919i) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "parseLocalConfig isParsing");
                return;
            }
            return;
        }
        try {
            m36937a(m36941c(), true);
        } catch (Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "parseLocalConfig err:" + th2.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private JSONArray m36941c() {
        if (this.f33920j == null) {
            this.f33920j = C4665a.m20958c().m20959a().getSharedPreferences("navi_diy_config", 0);
        }
        String string = this.f33920j.getString("diy_speak_config", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONArray(string);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36944a(JSONArray jSONArray) throws JSONException {
        m36937a(jSONArray, false);
    }

    /* JADX INFO: renamed from: a */
    public void m36945a(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    public void m36943a() {
        if (BNSettingManager.containsKey(SettingParams.Key.NAVI_DIY_CUSTOM_MODE_VALUE)) {
            long diyCustomModeValue = BNSettingManager.getDiyCustomModeValue();
            long voiceModeValue = JNIGuidanceControl.getInstance().getVoiceModeValue(0);
            long j10 = this.f33912b;
            long j11 = 0;
            if (j10 != 0) {
                j11 = (diyCustomModeValue & j10) | (voiceModeValue & (~j10));
                BNSettingManager.setDiyCustomModeValue(j11);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "fixLocalValue :" + diyCustomModeValue + SystemInfoUtil.COMMA + j11);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m36939b(JSONArray jSONArray) {
        if (this.f33920j == null) {
            this.f33920j = C4665a.m20958c().m20959a().getSharedPreferences("navi_diy_config", 0);
        }
        this.f33920j.edit().putString("diy_speak_config", jSONArray.toString()).commit();
    }

    /* JADX INFO: renamed from: a */
    private a m36936a(JSONObject jSONObject) throws JSONException {
        a aVar = new a();
        aVar.f33921a = jSONObject.getString(MessageBundle.TITLE_ENTRY);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subcontent");
        int length = jSONArrayOptJSONArray.length();
        aVar.f33922b = new c[length];
        for (int i10 = 0; i10 < length; i10++) {
            aVar.f33922b[i10] = m36940c(jSONArrayOptJSONArray.getJSONObject(i10));
        }
        return aVar;
    }
}
