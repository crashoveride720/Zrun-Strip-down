package com.baidu.mshield.p102x0.p104d;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p113l.C4200c;

/* JADX INFO: renamed from: com.baidu.mshield.x0.d.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4180e {
    /* JADX INFO: renamed from: a */
    public static String m18303a(Context context) {
        return EngineImpl.getInstance(context).getPropertyByType("arid");
    }

    /* JADX INFO: renamed from: b */
    public static String m18304b(Context context) {
        try {
            String strM18430f = new C4200c(context).m18430f();
            return !TextUtils.isEmpty(strM18430f) ? strM18430f : "";
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }
}
