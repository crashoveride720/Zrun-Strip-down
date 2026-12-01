package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class mx0 {

    /* JADX INFO: renamed from: a */
    public static final Pattern f52909a = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>", 2);

    /* JADX INFO: renamed from: b */
    public static final Pattern f52910b = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE[^>]*>", 2);

    /* JADX INFO: renamed from: a */
    public static String m53171a(String str, String... strArr) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        Matcher matcher = f52909a.matcher(str);
        if (matcher.find()) {
            int iEnd = matcher.end();
            sb2.append(str.substring(0, iEnd));
            String str3 = strArr[0];
            if (str3 != null) {
                sb2.append(str3);
            }
            sb2.append(str.substring(iEnd));
        } else {
            if (!f52910b.matcher(str).find() && (str2 = strArr[0]) != null) {
                sb2.append(str2);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m53172b(z43 z43Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43355A6)).booleanValue() && z43Var.f60734T) {
            w53 w53Var = z43Var.f60736V;
            if (w53Var.m57251b() && z43Var.f60743b != 4) {
                ue2 ue2Var = w53Var.m57252c() == 1 ? ue2.VIDEO : ue2.HTML_DISPLAY;
                String str = z43Var.f60764l0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("creativeType", ue2Var.toString());
                    jSONObject.put("contentUrl", str);
                    return "<script>Object.defineProperty(window,'GOOG_OMID_JAVASCRIPT_SESSION_SERVICE_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                } catch (JSONException e10) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m908g("Unable to build OMID ENV JSON", e10);
                }
            }
        }
        return null;
    }
}
