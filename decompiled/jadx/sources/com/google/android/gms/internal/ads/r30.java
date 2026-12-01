package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class r30 extends s30 {
    public r30(int i10, String str, String str2, String str3) {
        super(1, str, str2, str3, null);
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo53253a(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m55431e())) ? bundle.getString("com.google.android.gms.ads.flag.".concat(m55431e())) : (String) m55432f();
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo53254b(SharedPreferences.Editor editor, Object obj) {
        editor.putString(m55431e(), (String) obj);
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo53255c(JSONObject jSONObject) {
        return jSONObject.optString(m55431e(), (String) m55432f());
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo53256d(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString(m55431e(), (String) m55432f());
    }
}
