package com.baidu.navisdk;

import android.content.Context;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.C7269i0;

/* JADX INFO: renamed from: com.baidu.navisdk.o */
/* JADX INFO: loaded from: classes2.dex */
public class C5395o {
    /* JADX INFO: renamed from: a */
    public static String m25948a(EnumC4863m enumC4863m) {
        if (m25947a() == null) {
            return null;
        }
        return C7269i0.m38129a(m25947a()).m38134a("dynamic_data" + enumC4863m, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m25949a(EnumC4863m enumC4863m, String str) {
        if (m25947a() == null) {
            return;
        }
        C7269i0.m38129a(m25947a()).m38143b("dynamic_data" + enumC4863m, str);
    }

    /* JADX INFO: renamed from: a */
    private static Context m25947a() {
        return C4665a.m20958c().m20959a();
    }
}
