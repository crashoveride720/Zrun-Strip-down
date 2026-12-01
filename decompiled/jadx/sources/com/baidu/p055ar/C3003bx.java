package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.auth.ARAuth;
import com.baidu.p055ar.auth.IOfflineAuthenticator;

/* JADX INFO: renamed from: com.baidu.ar.bx */
/* JADX INFO: loaded from: classes.dex */
public class C3003bx implements IOfflineAuthenticator {

    /* JADX INFO: renamed from: ln */
    private static volatile C3003bx f14352ln;

    private C3003bx() {
    }

    /* JADX INFO: renamed from: cm */
    public static C3003bx m13218cm() {
        if (f14352ln == null) {
            f14352ln = new C3003bx();
        }
        return f14352ln;
    }

    @Override // com.baidu.p055ar.auth.IOfflineAuthenticator
    public boolean checkLicense(Context context, byte[] bArr) {
        C3135fn.load(context, null);
        return ARAuth.checkOfflineLicenseAuth(context, bArr);
    }
}
