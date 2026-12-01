package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p394ig.InterfaceC14620c;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.r */
/* JADX INFO: loaded from: classes4.dex */
public final class C10077r {

    /* JADX INFO: renamed from: d */
    public static final AbstractC10160v2 f62034d = AbstractC10160v2.m59387r("IABTCF_TCString", "IABGPP_HDR_GppString", "IABGPP_GppSID", "IABUSPrivacy_String");

    /* JADX INFO: renamed from: a */
    public final Application f62035a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f62036b;

    /* JADX INFO: renamed from: c */
    public final Set f62037c;

    public C10077r(Application application) {
        this.f62035a = application;
        SharedPreferences sharedPreferences = application.getSharedPreferences("__GOOGLE_FUNDING_CHOICE_SDK_INTERNAL__", 0);
        this.f62036b = sharedPreferences;
        this.f62037c = new HashSet(sharedPreferences.getStringSet("written_values", Collections.EMPTY_SET));
    }

    /* JADX INFO: renamed from: a */
    public final int m59300a() {
        return this.f62036b.getInt("consent_status", 0);
    }

    /* JADX INFO: renamed from: b */
    public final Map m59301b() {
        String string;
        Set<String> stringSet = this.f62036b.getStringSet("stored_info", AbstractC10160v2.m59386q());
        if (stringSet.isEmpty()) {
            stringSet = f62034d;
        }
        HashMap map = new HashMap();
        for (String str : stringSet) {
            Application application = this.f62035a;
            C10099s1 c10099s1M59367a = C10139u1.m59367a(application, str);
            if (c10099s1M59367a == null) {
                Log.d("UserMessagingPlatform", "Fetching request info: failed for key: ".concat(String.valueOf(str)));
            } else {
                Object obj = application.getSharedPreferences(c10099s1M59367a.f62052a, 0).getAll().get(c10099s1M59367a.f62053b);
                if (obj == null) {
                    Log.d("UserMessagingPlatform", "Stored info not exists: ".concat(String.valueOf(str)));
                } else {
                    if (obj instanceof Boolean) {
                        string = true != ((Boolean) obj).booleanValue() ? "0" : "1";
                    } else if (obj instanceof Number) {
                        string = obj.toString();
                    } else if (obj instanceof String) {
                        string = (String) obj;
                    } else {
                        Log.d("UserMessagingPlatform", "Failed to fetch stored info: ".concat(String.valueOf(str)));
                    }
                    map.put(str, string);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public final Set m59302c() {
        return this.f62037c;
    }

    /* JADX INFO: renamed from: d */
    public final void m59303d() {
        this.f62036b.edit().putStringSet("written_values", this.f62037c).commit();
    }

    /* JADX INFO: renamed from: e */
    public final void m59304e(int i10) {
        this.f62036b.edit().putInt("consent_status", i10).commit();
    }

    /* JADX INFO: renamed from: f */
    public final void m59305f(boolean z10) {
        this.f62036b.edit().putBoolean("is_pub_misconfigured", z10).commit();
    }

    /* JADX INFO: renamed from: g */
    public final void m59306g(InterfaceC14620c.c cVar) {
        this.f62036b.edit().putString("privacy_options_requirement_status", cVar.name()).commit();
    }

    /* JADX INFO: renamed from: h */
    public final void m59307h(Set set) {
        this.f62036b.edit().putStringSet("stored_info", set).commit();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m59308i() {
        return this.f62036b.getBoolean("is_pub_misconfigured", false);
    }
}
