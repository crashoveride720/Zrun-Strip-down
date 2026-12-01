package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class p30 extends s30 {
    public p30(int i10, String str, Long l10, Long l11) {
        super(1, str, l10, l11, null);
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo53253a(Bundle bundle) {
        return bundle.containsKey("com.google.android.gms.ads.flag.".concat(m55431e())) ? Long.valueOf(bundle.getLong("com.google.android.gms.ads.flag.".concat(m55431e()))) : (Long) m55432f();
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo53254b(SharedPreferences.Editor editor, Object obj) {
        editor.putLong(m55431e(), ((Long) obj).longValue());
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo53255c(JSONObject jSONObject) {
        return Long.valueOf(jSONObject.optLong(m55431e(), ((Long) m55432f()).longValue()));
    }

    @Override // com.google.android.gms.internal.ads.s30
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo53256d(SharedPreferences sharedPreferences) {
        return Long.valueOf(sharedPreferences.getLong(m55431e(), ((Long) m55432f()).longValue()));
    }
}
