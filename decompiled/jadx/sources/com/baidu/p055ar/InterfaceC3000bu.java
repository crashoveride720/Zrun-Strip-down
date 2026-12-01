package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Bitmap;
import com.baidu.p055ar.auth.IAuthCallback;
import com.baidu.p055ar.auth.IDuMixAuthCallback;
import com.baidu.p055ar.callback.ICallbackWith;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.bu */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3000bu {
    List<Integer> checkAuth(Context context, byte[] bArr, IDuMixAuthCallback iDuMixAuthCallback);

    List<Integer> checkAuth(Context context, byte[] bArr, ICallbackWith<List<Integer>> iCallbackWith, ICallbackWith<Integer> iCallbackWith2);

    boolean checkFeatureAuth(int i10);

    boolean checkOfflineLicenseAuth(Context context, byte[] bArr);

    Bitmap createTipBitmap(Context context);

    void doAuth(Context context, IAuthCallback iAuthCallback);

    boolean enableFeature(int i10);

    boolean isShowAuthTip();

    void loadAuthInfo(Context context);

    void loadWhiteAuthInfo(Context context);

    /* JADX INFO: renamed from: n */
    void m13213n(int i10);

    void release();

    void setAuthLicense(byte[] bArr, String str, String str2, String str3);
}
