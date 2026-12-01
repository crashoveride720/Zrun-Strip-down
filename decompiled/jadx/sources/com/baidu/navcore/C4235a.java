package com.baidu.navcore;

import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.navisdk.framework.C4665a;

/* JADX INFO: renamed from: com.baidu.navcore.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4235a {

    /* JADX INFO: renamed from: a */
    private static C4235a f20934a;

    /* JADX INFO: renamed from: d */
    public static C4235a m18680d() {
        if (f20934a == null) {
            f20934a = new C4235a();
        }
        return f20934a;
    }

    /* JADX INFO: renamed from: a */
    public String m18681a() {
        return "";
    }

    /* JADX INFO: renamed from: b */
    public Context m18682b() {
        return C4665a.m20958c().m20959a();
    }

    /* JADX INFO: renamed from: c */
    public String m18683c() {
        return LBSAuthManager.getInstance(C4665a.m20958c().m20959a()).getCUID();
    }
}
