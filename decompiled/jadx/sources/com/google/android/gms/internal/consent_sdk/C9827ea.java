package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ea */
/* JADX INFO: loaded from: classes4.dex */
public final class C9827ea {

    /* JADX INFO: renamed from: a */
    public final C9997n f61741a;

    /* JADX INFO: renamed from: b */
    public final Context f61742b;

    public C9827ea(Application application, C9997n c9997n) {
        this.f61741a = c9997n;
        this.f61742b = application.getApplicationContext();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public final void m58983a(Map map) {
        String str;
        String str2;
        C9997n c9997n = this.f61741a;
        if (c9997n.m59207d()) {
            c9997n.m59205b(this.f61742b);
            Integer num = (Integer) map.get("IABTCF_gdprApplies");
            HashMap map2 = new HashMap();
            for (String str3 : map.keySet()) {
                if (!str3.equals("IABTCF_gdprApplies")) {
                    switch (str3.hashCode()) {
                        case -1926457382:
                            if (str3.equals("UMP_CoMoAdPersonalizationPurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_personalization_signals";
                                str2 = "AD_PERSONALIZATION";
                            }
                            break;
                        case -142866440:
                            if (str3.equals("UMP_CoMoAnalyticsStoragePurposeConsentStatus")) {
                                str = "google_analytics_default_allow_analytics_storage";
                                str2 = "ANALYTICS_STORAGE";
                            }
                            break;
                        case 1068702385:
                            if (str3.equals("UMP_CoMoAdStoragePurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_storage";
                                str2 = "AD_STORAGE";
                            }
                            break;
                        case 1479307131:
                            if (str3.equals("UMP_CoMoAdUserDataPurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_user_data";
                                str2 = "AD_USER_DATA";
                            }
                            break;
                        default:
                            continue;
                    }
                    int iIntValue = ((Integer) map.get(str3)).intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 1) {
                            map2.put(str2, "GRANTED");
                        } else if (iIntValue == 2) {
                            map2.put(str2, "DENIED");
                        } else if (iIntValue != 4) {
                            if (iIntValue != 5) {
                                Log.w("UserMessagingPlatform", "Invalid CoMo consent status: " + iIntValue);
                            } else {
                                Object objM59204a = c9997n.m59204a(str);
                                if (objM59204a == null) {
                                    Log.w("UserMessagingPlatform", "No default metadata");
                                } else if (objM59204a instanceof Boolean) {
                                    map2.put(str2, true != ((Boolean) objM59204a).booleanValue() ? "DENIED" : "GRANTED");
                                } else if ((objM59204a instanceof String) && objM59204a.equals("eu_consent_policy") && ((str2.equals("AD_PERSONALIZATION") || str2.equals("AD_USER_DATA")) && num != null)) {
                                    map2.put(str2, num.intValue() == 1 ? "DENIED" : "GRANTED");
                                } else {
                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                }
                            }
                        }
                    }
                }
            }
            c9997n.m59206c(map2);
        }
    }
}
