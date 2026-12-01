package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class jt2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f50981a;

    /* JADX INFO: renamed from: b */
    public final tf4 f50982b;

    public jt2(Context context, tf4 tf4Var) {
        this.f50981a = context;
        this.f50982b = tf4Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ht2 m51477a() {
        Bundle bundle;
        C19070s.m92441g();
        String string = !((Boolean) C19327a0.m93451c().m58502d(b40.f44015m7)).booleanValue() ? "" : this.f50981a.getSharedPreferences("mobileads_consent", 0).getString("consent_string", "");
        String string2 = ((Boolean) C19327a0.m93451c().m58502d(b40.f44051o7)).booleanValue() ? this.f50981a.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", "") : "";
        C19070s.m92441g();
        Context context = this.f50981a;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44033n7)).booleanValue()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            bundle = new Bundle();
            if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                bundle.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
            }
            String[] strArr = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
            for (int i10 = 0; i10 < 4; i10++) {
                String str = strArr[i10];
                if (defaultSharedPreferences.contains(str)) {
                    bundle.putString(str, defaultSharedPreferences.getString(str, null));
                }
            }
        } else {
            bundle = null;
        }
        return new ht2(string, string2, bundle, null);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f50982b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.it2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f50056a.m51477a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 18;
    }
}
