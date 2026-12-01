package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class vo0 {
    /* JADX INFO: renamed from: a */
    public static String m57048a(String str, Context context, boolean z10, Map map) {
        String strM56292k;
        if ((((Boolean) C19327a0.m93451c().m58502d(b40.f43938i1)).booleanValue() && !z10) || !C19070s.m92438d().m56283b(context) || TextUtils.isEmpty(str) || (strM56292k = C19070s.m92438d().m56292k(context)) == null) {
            return str;
        }
        String str2 = (String) C19327a0.m93451c().m58502d(b40.f43812b1);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43794a1)).booleanValue() && str.contains(str2)) {
            if (C19070s.m92441g().m98855S(str)) {
                C19070s.m92438d().m56293l(context, strM56292k, (Map) map.get("_ac"));
                return m57051d(str, context).replace(str2, strM56292k);
            }
            if (!C19070s.m92441g().m98856T(str)) {
                return str;
            }
            C19070s.m92438d().m56294m(context, strM56292k, (Map) map.get("_ai"));
            return m57051d(str, context).replace(str2, strM56292k);
        }
        if (str.contains("fbs_aeid")) {
            return str;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43776Z0)).booleanValue()) {
            return str;
        }
        if (C19070s.m92441g().m98855S(str)) {
            C19070s.m92438d().m56293l(context, strM56292k, (Map) map.get("_ac"));
            return m57050c(m57051d(str, context), "fbs_aeid", strM56292k).toString();
        }
        if (!C19070s.m92441g().m98856T(str)) {
            return str;
        }
        C19070s.m92438d().m56294m(context, strM56292k, (Map) map.get("_ai"));
        return m57050c(m57051d(str, context), "fbs_aeid", strM56292k).toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m57049b(Uri uri, Context context, Map map) {
        String strM56292k;
        if (C19070s.m92438d().m56283b(context) && (strM56292k = C19070s.m92438d().m56292k(context)) != null) {
            String str = (String) C19327a0.m93451c().m58502d(b40.f43812b1);
            String string = uri.toString();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43794a1)).booleanValue() && string.contains(str)) {
                C19070s.m92438d().m56293l(context, strM56292k, (Map) map.get("_ac"));
                return m57051d(string, context).replace(str, strM56292k);
            }
            if (TextUtils.isEmpty(uri.getQueryParameter("fbs_aeid"))) {
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43776Z0)).booleanValue()) {
                    String string2 = m57050c(m57051d(string, context), "fbs_aeid", strM56292k).toString();
                    C19070s.m92438d().m56293l(context, strM56292k, (Map) map.get("_ac"));
                    return string2;
                }
            }
            return string;
        }
        return uri.toString();
    }

    /* JADX INFO: renamed from: c */
    public static Uri m57050c(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i10 = iIndexOf + 1;
        return Uri.parse(str.substring(0, i10) + str2 + "=" + str3 + "&" + str.substring(i10));
    }

    /* JADX INFO: renamed from: d */
    public static String m57051d(String str, Context context) {
        String strM56290i = C19070s.m92438d().m56290i(context);
        String strM56291j = C19070s.m92438d().m56291j(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(strM56290i)) {
            str = m57050c(str, "gmp_app_id", strM56290i).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(strM56291j)) ? str : m57050c(str, "fbs_aiid", strM56291j).toString();
    }
}
