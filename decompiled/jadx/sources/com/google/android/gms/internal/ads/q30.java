package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class q30 extends s30 {
    public q30(int i10, String str, Float f10, Float f11) {
        super(1, str, f10, f11, null);
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo53253a(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m55431e())) ? Float.valueOf(bundle.getFloat("com.google.android.gms.ads.flag.".concat(m55431e()))) : (Float) m55432f();
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo53254b(SharedPreferences.Editor editor, Object obj) {
        editor.putFloat(m55431e(), ((Float) obj).floatValue());
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo53255c(JSONObject jSONObject) {
        return Float.valueOf((float) jSONObject.optDouble(m55431e(), ((Float) m55432f()).floatValue()));
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo53256d(SharedPreferences sharedPreferences) {
        return Float.valueOf(sharedPreferences.getFloat(m55431e(), ((Float) m55432f()).floatValue()));
    }
}
