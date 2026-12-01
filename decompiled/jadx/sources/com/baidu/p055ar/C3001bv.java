package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.auth.ARAuth;
import com.baidu.p055ar.auth.AuthJni;
import com.baidu.p055ar.auth.IAuthenticateCallback;
import com.baidu.p055ar.auth.IAuthenticator;

/* JADX INFO: renamed from: com.baidu.ar.bv */
/* JADX INFO: loaded from: classes.dex */
public class C3001bv implements IAuthenticator {

    /* JADX INFO: renamed from: lg */
    private static volatile C3001bv f14341lg;

    /* JADX INFO: renamed from: ld */
    private String f14342ld;

    /* JADX INFO: renamed from: le */
    private String f14343le;

    /* JADX INFO: renamed from: lf */
    private C3266kh f14344lf;
    private String mSecretKey;

    private C3001bv(String str, String str2, String str3) {
        this.f14342ld = str;
        this.f14343le = str2;
        this.mSecretKey = str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13214a(Context context, byte[] bArr, IAuthenticateCallback iAuthenticateCallback) {
        C3002bw.m13217cl().init(context, bArr, iAuthenticateCallback);
    }

    /* JADX INFO: renamed from: b */
    public static C3001bv m13216b(String str, String str2, String str3) {
        if (f14341lg == null) {
            f14341lg = new C3001bv(str, str2, str3);
        } else {
            f14341lg.f14342ld = str;
            f14341lg.f14343le = str2;
            f14341lg.mSecretKey = str3;
        }
        return f14341lg;
    }

    @Override // com.baidu.p055ar.auth.IAuthenticator
    public void init(final Context context, final byte[] bArr, final IAuthenticateCallback iAuthenticateCallback) {
        C3135fn.load(context, null);
        ARAuth.setAuthLicense(bArr, this.f14342ld, this.f14343le, this.mSecretKey);
        if (this.f14344lf == null) {
            C3266kh c3266kh = new C3266kh("AsyncAuthenticator");
            this.f14344lf = c3266kh;
            c3266kh.start();
        }
        AuthJni.init();
        this.f14344lf.execute(new Runnable() { // from class: com.baidu.ar.bv.1
            @Override // java.lang.Runnable
            public void run() {
                C3001bv.this.m13214a(context, bArr, iAuthenticateCallback);
            }
        });
    }

    @Override // com.baidu.p055ar.auth.IAuthenticator
    public void release() {
        ARAuth.release();
    }

    @Override // com.baidu.p055ar.auth.IAuthenticator
    public void init(Context context, byte[] bArr) {
        init(context, bArr, null);
    }
}
