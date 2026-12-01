package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class mj3 {
    /* JADX INFO: renamed from: a */
    public static boolean m52856a(String str) {
        if (str != null && str.startsWith("omid-native")) {
            try {
                Uri uri = Uri.parse(str);
                if ("omid-native".equals(uri.getScheme())) {
                    try {
                        String queryParameter = uri.getQueryParameter("method");
                        if (TextUtils.isEmpty(queryParameter)) {
                            uri.toString();
                            vf3.f58454a.getClass();
                            return true;
                        }
                        if (queryParameter.hashCode() != -1407254715 || !queryParameter.equals("attest")) {
                            vf3.f58454a.getClass();
                            return true;
                        }
                        HashMap map = new HashMap();
                        for (String str2 : uri.getQueryParameterNames()) {
                            map.put(str2, uri.getQueryParameter(str2));
                        }
                        try {
                            xg3.m57845a(qh3.m54701a().m54702b().getApplicationContext(), (String) map.get("mechanism"), new sg3(map));
                            return true;
                        } catch (Exception e10) {
                            pi3.m54286a("Error processing attestation request in OmidNativeUrlHandler", e10);
                            return true;
                        }
                    } catch (Exception e11) {
                        String string = uri.toString();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 44);
                        sb2.append("OmidNativeUrlHandler failed to handle url [");
                        sb2.append(string);
                        sb2.append("]");
                        pi3.m54286a(sb2.toString(), e11);
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
