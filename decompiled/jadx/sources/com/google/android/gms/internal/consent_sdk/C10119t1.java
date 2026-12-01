package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.t1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10119t1 {

    /* JADX INFO: renamed from: d */
    public static final AbstractC10160v2 f62116d = AbstractC10160v2.m59388s("UMP_CoMoAdStoragePurposeConsentStatus", "UMP_CoMoAdUserDataPurposeConsentStatus", "UMP_CoMoAdPersonalizationPurposeConsentStatus", "UMP_CoMoAnalyticsStoragePurposeConsentStatus", "IABTCF_gdprApplies");

    /* JADX INFO: renamed from: b */
    public final Context f62118b;

    /* JADX INFO: renamed from: a */
    public final Map f62117a = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map f62119c = new HashMap();

    public C10119t1(Context context) {
        this.f62118b = context;
    }

    /* JADX INFO: renamed from: b */
    public final Map m59350b() {
        return this.f62117a;
    }

    /* JADX INFO: renamed from: c */
    public final void m59351c() {
        Iterator it = this.f62119c.values().iterator();
        while (it.hasNext()) {
            ((SharedPreferences.Editor) it.next()).commit();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m59352d() {
        this.f62117a.clear();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m59353e(String str, Object obj) {
        C10099s1 c10099s1M59367a = C10139u1.m59367a(this.f62118b, str);
        if (c10099s1M59367a == null) {
            return false;
        }
        SharedPreferences.Editor editorM59354f = m59354f(c10099s1M59367a.f62052a);
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            String str2 = c10099s1M59367a.f62053b;
            editorM59354f.putInt(str2, num.intValue());
            if (!f62116d.contains(str2)) {
                return true;
            }
            this.f62117a.put(str2, num);
            return true;
        }
        if (obj instanceof Long) {
            editorM59354f.putLong(c10099s1M59367a.f62053b, ((Long) obj).longValue());
            return true;
        }
        if (obj instanceof Double) {
            editorM59354f.putFloat(c10099s1M59367a.f62053b, ((Double) obj).floatValue());
            return true;
        }
        if (obj instanceof Float) {
            editorM59354f.putFloat(c10099s1M59367a.f62053b, ((Float) obj).floatValue());
            return true;
        }
        if (obj instanceof Boolean) {
            editorM59354f.putBoolean(c10099s1M59367a.f62053b, ((Boolean) obj).booleanValue());
            return true;
        }
        if (!(obj instanceof String)) {
            return false;
        }
        editorM59354f.putString(c10099s1M59367a.f62053b, (String) obj);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final SharedPreferences.Editor m59354f(String str) {
        Map map = this.f62119c;
        if (!map.containsKey(str)) {
            map.put(str, this.f62118b.getSharedPreferences(str, 0).edit());
        }
        return (SharedPreferences.Editor) map.get(str);
    }
}
