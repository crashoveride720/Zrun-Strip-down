package com.google.android.gms.internal.ads;

import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class eh5 extends jh5 {

    /* JADX INFO: renamed from: a */
    public final String f46955a;

    public eh5(String str) {
        this.f46955a = str;
    }

    @Override // com.google.android.gms.internal.ads.jh5
    /* JADX INFO: renamed from: a */
    public final void mo48732a(String str) {
        String str2 = this.f46955a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
        sb2.append(str2);
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(str);
        Log.d("isoparser", sb2.toString());
    }
}
