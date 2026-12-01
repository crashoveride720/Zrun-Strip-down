package com.baidu.p055ar.auth;

import android.content.Context;
import android.graphics.Bitmap;
import com.baidu.p055ar.C3270kl;
import com.baidu.p055ar.InterfaceC3000bu;
import com.baidu.p055ar.callback.ICallbackWith;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ARAuth {

    /* JADX INFO: renamed from: kY */
    private static C3270kl<InterfaceC3000bu> f14122kY = new C3270kl<>("com.baidu.ar.auth.ARAuthFacade");

    public static List<Integer> checkAuth(Context context, byte[] bArr, IDuMixAuthCallback iDuMixAuthCallback) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        return interfaceC3000buM14472hh != null ? interfaceC3000buM14472hh.checkAuth(context, bArr, iDuMixAuthCallback) : new ArrayList();
    }

    public static boolean checkFeatureAuth(int i10) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            return interfaceC3000buM14472hh.checkFeatureAuth(i10);
        }
        return true;
    }

    public static boolean checkOfflineLicenseAuth(Context context, byte[] bArr) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            return interfaceC3000buM14472hh.checkOfflineLicenseAuth(context, bArr);
        }
        return true;
    }

    public static Bitmap createTipBitmap(Context context) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            return interfaceC3000buM14472hh.createTipBitmap(context);
        }
        return null;
    }

    public static void doAuth(Context context, IAuthCallback iAuthCallback) {
        AuthJni.init();
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            interfaceC3000buM14472hh.doAuth(context, iAuthCallback);
        }
    }

    public static boolean enableFeature(int i10) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            return interfaceC3000buM14472hh.enableFeature(i10);
        }
        return true;
    }

    public static boolean isShowAuthTip() {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            return interfaceC3000buM14472hh.isShowAuthTip();
        }
        return true;
    }

    public static void loadAuthInfo(Context context) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            interfaceC3000buM14472hh.loadAuthInfo(context);
        }
    }

    public static void loadWhiteAuthInfo(Context context) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            interfaceC3000buM14472hh.loadWhiteAuthInfo(context);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m13027n(int i10) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            interfaceC3000buM14472hh.m13213n(i10);
        }
    }

    public static void release() {
        InterfaceC3000bu interfaceC3000buM14473hi = f14122kY.m14473hi();
        if (interfaceC3000buM14473hi != null) {
            interfaceC3000buM14473hi.release();
        }
        f14122kY.release();
        AuthJni.release();
    }

    public static void setAuthLicense(byte[] bArr, String str, String str2, String str3) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        if (interfaceC3000buM14472hh != null) {
            interfaceC3000buM14472hh.setAuthLicense(bArr, str, str2, str3);
        }
    }

    public static List<Integer> checkAuth(Context context, byte[] bArr, ICallbackWith<List<Integer>> iCallbackWith, ICallbackWith<Integer> iCallbackWith2) {
        InterfaceC3000bu interfaceC3000buM14472hh = f14122kY.m14472hh();
        return interfaceC3000buM14472hh != null ? interfaceC3000buM14472hh.checkAuth(context, bArr, iCallbackWith, iCallbackWith2) : new ArrayList();
    }
}
