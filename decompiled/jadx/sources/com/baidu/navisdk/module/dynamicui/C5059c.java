package com.baidu.navisdk.module.dynamicui;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5059c {

    /* JADX INFO: renamed from: a */
    public static final C5059c f24474a = new C5059c();

    private C5059c() {
    }

    /* JADX INFO: renamed from: a */
    public final String m23314a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str + '~' + str2;
    }
}
