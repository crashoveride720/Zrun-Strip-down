package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class o30 extends s30 {
    public o30(int i10, String str, Integer num, Integer num2) {
        super(1, str, num, num2, null);
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo53253a(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m55431e())) ? Integer.valueOf(bundle.getInt("com.google.android.gms.ads.flag.".concat(m55431e()))) : (Integer) m55432f();
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo53254b(SharedPreferences.Editor editor, Object obj) {
        editor.putInt(m55431e(), ((Integer) obj).intValue());
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo53255c(JSONObject jSONObject) {
        return Integer.valueOf(jSONObject.optInt(m55431e(), ((Integer) m55432f()).intValue()));
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo53256d(SharedPreferences sharedPreferences) {
        return Integer.valueOf(sharedPreferences.getInt(m55431e(), ((Integer) m55432f()).intValue()));
    }
}
