package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.umeng.analytics.pro.au */
/* JADX INFO: loaded from: classes3.dex */
public class C11780au {

    /* JADX INFO: renamed from: a */
    public static final String f66862a = "cl_count";

    /* JADX INFO: renamed from: b */
    public static final String f66863b = "interval_";

    /* JADX INFO: renamed from: c */
    public static final String f66864c = "config_ts";

    /* JADX INFO: renamed from: d */
    public static final String f66865d = "iucc_s1";

    /* JADX INFO: renamed from: e */
    public static final String f66866e = "iucc_s2";

    /* JADX INFO: renamed from: f */
    public static final String f66867f = "sdk_type_ver";

    /* JADX INFO: renamed from: g */
    public static final String f66868g = "should_fetch";

    /* JADX INFO: renamed from: h */
    public static final String f66869h = "last_type_index";

    /* JADX INFO: renamed from: i */
    private static final String f66870i = "ccg_sp_config_file";

    private C11780au() {
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m64612a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(f66870i, 0);
        } catch (Throwable unused) {
            return null;
        }
    }
}
