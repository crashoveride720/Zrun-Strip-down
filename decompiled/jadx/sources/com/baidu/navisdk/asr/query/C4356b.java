package com.baidu.navisdk.asr.query;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.query.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4356b {

    /* JADX INFO: renamed from: a */
    private Map<String, C4357c> f21346a = new HashMap();

    /* JADX INFO: renamed from: a */
    public C4357c m19369a(String str) {
        C4357c c4357c = this.f21346a.get(str);
        if (c4357c == null) {
            return TextUtils.equals(str, "all") ? new C4357c(9999, 9999, 9999) : new C4357c(3, 2, 1);
        }
        return c4357c;
    }

    /* JADX INFO: renamed from: a */
    public void m19370a(String str, C4357c c4357c) {
        this.f21346a.put(str, c4357c);
    }
}
