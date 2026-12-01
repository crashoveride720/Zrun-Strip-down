package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class n30 extends s30 {
    public n30(int i10, String str, Boolean bool, Boolean bool2) {
        super(i10, str, bool, bool2, null);
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo53253a(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m55431e())) ? Boolean.valueOf(bundle.getBoolean("com.google.android.gms.ads.flag.".concat(m55431e()))) : (Boolean) m55432f();
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo53254b(SharedPreferences.Editor editor, Object obj) {
        editor.putBoolean(m55431e(), ((Boolean) obj).booleanValue());
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo53255c(JSONObject jSONObject) {
        return Boolean.valueOf(jSONObject.optBoolean(m55431e(), ((Boolean) m55432f()).booleanValue()));
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo53256d(SharedPreferences sharedPreferences) {
        return Boolean.valueOf(sharedPreferences.getBoolean(m55431e(), ((Boolean) m55432f()).booleanValue()));
    }
}
