package com.baidu.p055ar;

import com.baidu.p055ar.auth.IAuthenticator;
import com.baidu.p055ar.auth.IOfflineAuthenticator;

/* JADX INFO: renamed from: com.baidu.ar.bt */
/* JADX INFO: loaded from: classes.dex */
public class C2999bt {
    public static IAuthenticator getAsyncAuthenticator(String str, String str2, String str3) {
        return C3001bv.m13216b(str, str2, str3);
    }

    public static IAuthenticator getAuthenticator() {
        return C3002bw.m13217cl();
    }

    public static IOfflineAuthenticator getOfflineAuthenticator() {
        return C3003bx.m13218cm();
    }
}
