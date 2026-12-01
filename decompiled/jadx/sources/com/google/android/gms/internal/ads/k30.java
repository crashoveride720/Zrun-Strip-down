package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class k30 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    public final Object f51104a = new Object();

    /* JADX INFO: renamed from: b */
    public SharedPreferences f51105b = null;

    /* JADX INFO: renamed from: c */
    public JSONObject f51106c = new JSONObject();

    /* JADX INFO: renamed from: a */
    public final void m51598a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (this.f51104a) {
            try {
                if (this.f51105b != null) {
                    return;
                }
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                C19327a0.m93449a();
                SharedPreferences sharedPreferencesM56412a = u30.m56412a(context);
                this.f51105b = sharedPreferencesM56412a;
                m51604g(sharedPreferencesM56412a);
                if (!((Boolean) e60.f46774b.m53280e()).booleanValue() && (sharedPreferences = this.f51105b) != null) {
                    sharedPreferences.registerOnSharedPreferenceChangeListener(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m51599b(String str, String str2) {
        return !str.startsWith("adapter:") ? str2 : this.f51106c.optString(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public final long m51600c(String str, long j10) {
        return !str.startsWith("adapter:") ? j10 : this.f51106c.optLong(str, j10);
    }

    /* JADX INFO: renamed from: d */
    public final int m51601d(String str, int i10) {
        return !str.startsWith("adapter:") ? i10 : this.f51106c.optInt(str, i10);
    }

    /* JADX INFO: renamed from: e */
    public final float m51602e(String str, float f10) {
        return !str.startsWith("adapter:") ? f10 : (float) this.f51106c.optDouble(str, f10);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m51603f(String str, boolean z10) {
        return !str.startsWith("adapter:") ? z10 : this.f51106c.optBoolean(str, z10);
    }

    /* JADX INFO: renamed from: g */
    public final void m51604g(final SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.f51106c = new JSONObject((String) d40.m48051a(new z64() { // from class: com.google.android.gms.internal.ads.i30
                    @Override // com.google.android.gms.internal.ads.z64
                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Object mo46013k() {
                        return sharedPreferences.getString("flag_configuration", "{}");
                    }
                }));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            m51604g(sharedPreferences);
        }
    }
}
