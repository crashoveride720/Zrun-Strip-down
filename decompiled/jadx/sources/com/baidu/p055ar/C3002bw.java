package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.auth.ARAuth;
import com.baidu.p055ar.auth.IAuthenticateCallback;
import com.baidu.p055ar.auth.IAuthenticator;
import com.baidu.p055ar.auth.IDuMixAuthCallback;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.bw */
/* JADX INFO: loaded from: classes.dex */
public class C3002bw implements IAuthenticator {

    /* JADX INFO: renamed from: lk */
    private static volatile C3002bw f14348lk;

    private C3002bw() {
    }

    /* JADX INFO: renamed from: cl */
    public static C3002bw m13217cl() {
        if (f14348lk == null) {
            f14348lk = new C3002bw();
        }
        return f14348lk;
    }

    @Override // com.baidu.p055ar.auth.IAuthenticator
    public void init(final Context context, byte[] bArr, final IAuthenticateCallback iAuthenticateCallback) {
        C3135fn.load(context, null);
        final List[] listArr = new List[1];
        listArr[0] = ARAuth.checkAuth(context, bArr, new IDuMixAuthCallback() { // from class: com.baidu.ar.bw.1
            @Override // com.baidu.p055ar.auth.IDuMixAuthCallback
            public void onAvailFeaturesUpdate(List<Integer> list) {
                listArr[0] = list;
                IAuthenticateCallback iAuthenticateCallback2 = iAuthenticateCallback;
                if (iAuthenticateCallback2 != null) {
                    iAuthenticateCallback2.onAvailFeaturesChanged(list);
                }
            }

            @Override // com.baidu.p055ar.auth.IDuMixAuthCallback
            public void onFeatureRejected(int i10) {
                IAuthenticateCallback iAuthenticateCallback2 = iAuthenticateCallback;
                if (iAuthenticateCallback2 != null) {
                    iAuthenticateCallback2.onFeatureRejected(i10);
                }
            }

            @Override // com.baidu.p055ar.auth.IDuMixAuthCallback
            public void onResult(boolean z10) {
                if (z10) {
                    ARAuth.doAuth(context, null);
                } else {
                    listArr[0].clear();
                }
                IAuthenticateCallback iAuthenticateCallback2 = iAuthenticateCallback;
                if (iAuthenticateCallback2 != null) {
                    iAuthenticateCallback2.onResult(z10, listArr[0]);
                }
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
