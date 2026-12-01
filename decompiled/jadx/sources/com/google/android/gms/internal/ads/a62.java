package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class a62 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    public final JSONObject f42602a = new JSONObject();

    /* JADX INFO: renamed from: b */
    public List f42603b;

    /* JADX INFO: renamed from: a */
    public final void m46041a(SharedPreferences sharedPreferences, List list) {
        this.f42603b = list;
        sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            onSharedPreferenceChanged(sharedPreferences, (String) it.next());
        }
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m46042b() throws JSONException {
        return this.f42602a;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && this.f42603b.contains(str)) {
            try {
                Object obj = sharedPreferences.getAll().get(str);
                JSONObject jSONObject = this.f42602a;
                if (obj == null) {
                    jSONObject.remove(str);
                } else {
                    jSONObject.put(str, obj);
                }
            } catch (JSONException e10) {
                C19070s.m92446l().m57512m(e10, "InspectorSharedPreferenceCollector.onSharedPreferenceChanged");
            }
        }
    }
}
