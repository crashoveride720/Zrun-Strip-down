package com.efs.sdk.base.core.p239a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.constants.HttpConstants;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.EfsConstant;
import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.secure.C8322a;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.efs.sdk.base.core.a.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8266c {

    /* JADX INFO: renamed from: a */
    String f40059a;

    /* JADX INFO: renamed from: b */
    String f40060b;

    /* JADX INFO: renamed from: c */
    String f40061c;

    /* JADX INFO: renamed from: d */
    public String f40062d;

    /* JADX INFO: renamed from: e */
    public int f40063e;

    /* JADX INFO: renamed from: f */
    public String f40064f;

    /* JADX INFO: renamed from: g */
    public byte f40065g;

    /* JADX INFO: renamed from: h */
    public String f40066h;

    /* JADX INFO: renamed from: i */
    String f40067i;

    /* JADX INFO: renamed from: j */
    String f40068j;

    /* JADX INFO: renamed from: k */
    String f40069k;

    /* JADX INFO: renamed from: l */
    String f40070l;

    /* JADX INFO: renamed from: m */
    String f40071m = "";

    /* JADX INFO: renamed from: n */
    String f40072n = "";

    /* JADX INFO: renamed from: o */
    public long f40073o = 0;

    /* JADX INFO: renamed from: a */
    public static C8266c m43920a() {
        C8266c c8266c = new C8266c();
        c8266c.f40059a = ControllerCenter.getGlobalEnvStruct().getAppid();
        c8266c.f40060b = ControllerCenter.getGlobalEnvStruct().getSecret();
        c8266c.f40070l = ControllerCenter.getGlobalEnvStruct().getUid();
        c8266c.f40071m = ControllerCenter.getGlobalEnvStruct().getLogUid();
        c8266c.f40072n = ControllerCenter.getGlobalEnvStruct().getLogDid();
        c8266c.f40068j = BuildConfig.VERSION_NAME;
        c8266c.f40061c = PackageUtil.getAppVersionName(ControllerCenter.getGlobalEnvStruct().mAppContext);
        c8266c.f40067i = String.valueOf(C8296b.m43978a().f40160d.mConfigVersion);
        c8266c.f40069k = EfsConstant.UM_SDK_VERSION;
        return c8266c;
    }

    /* JADX INFO: renamed from: b */
    public final String m43922b() {
        C8264a.m43909a();
        String strValueOf = String.valueOf(C8264a.m43912b() / 1000);
        String strBase64EncodeToStr = EncodeUtil.base64EncodeToStr(C8322a.m44071a(this.f40070l + strValueOf, this.f40060b));
        String strBase64EncodeToStr2 = EncodeUtil.base64EncodeToStr(C8322a.m44071a(EncodeUtil.base64DecodeToStr(this.f40071m.getBytes()) + JNISearchConst.LAYER_ID_DIVIDER + strValueOf, this.f40060b));
        TreeMap treeMap = new TreeMap();
        treeMap.put("app", this.f40059a);
        treeMap.put("sd", strBase64EncodeToStr);
        treeMap.put("logud", strBase64EncodeToStr2);
        String strM43921a = m43921a(ControllerCenter.getGlobalEnvStruct().mAppContext);
        if (!TextUtils.isEmpty(strM43921a)) {
            String strBase64EncodeToStr3 = EncodeUtil.base64EncodeToStr(C8322a.m44071a(strM43921a + JNISearchConst.LAYER_ID_DIVIDER + strValueOf, this.f40060b));
            treeMap.put("wl_dd", strBase64EncodeToStr3);
            treeMap.put("logdd", strBase64EncodeToStr3);
        }
        if (!TextUtils.isEmpty(this.f40062d)) {
            treeMap.put("cp", this.f40062d);
        }
        if (this.f40065g != 0) {
            treeMap.put("de", String.valueOf(this.f40063e));
            treeMap.put("type", this.f40066h);
            String str = this.f40064f;
            if (TextUtils.isEmpty(str)) {
                C8264a.m43909a();
                long jM43912b = C8264a.m43912b();
                str = String.format(Locale.SIMPLIFIED_CHINESE, "%d%04d", Long.valueOf(jM43912b), Integer.valueOf(new Random(jM43912b).nextInt(10000)));
            }
            treeMap.put("seq", str);
        }
        treeMap.put("cver", this.f40067i);
        treeMap.put(C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE);
        treeMap.put("sver", this.f40067i);
        treeMap.put("tm", strValueOf);
        treeMap.put("ver", this.f40061c);
        treeMap.put("um_sdk_ver", this.f40069k);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            String str2 = ((String) entry.getKey()) + "=" + ((String) entry.getValue());
            sb3.append(str2);
            sb2.append(str2);
            sb2.append("&");
        }
        String strMd5 = EncodeUtil.md5(sb3.toString() + this.f40060b);
        sb2.append("sign=");
        sb2.append(strMd5);
        Log.m44021d("efs.config", sb2.toString());
        return EncodeUtil.urlEncode(sb2.toString());
    }

    /* JADX INFO: renamed from: a */
    private static String m43921a(Context context) {
        Class<UMConfigure> cls;
        Method method;
        if (context == null) {
            return null;
        }
        try {
            cls = UMConfigure.class;
            UMLog uMLog = UMConfigure.umDebugLog;
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            method = cls.getMethod("getUMIDString", Context.class);
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, context);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }
}
