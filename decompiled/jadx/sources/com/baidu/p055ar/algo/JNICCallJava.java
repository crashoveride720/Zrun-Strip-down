package com.baidu.p055ar.algo;

import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.C3265kg;
import com.baidu.p055ar.InterfaceC3487u;
import com.baidu.p055ar.InterfaceC3491v;
import com.baidu.p055ar.InterfaceC3514w;
import com.baidu.p055ar.InterfaceC3517z;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class JNICCallJava {
    private static InterfaceC3487u sIAlgoTransmitProtobufCallBack;
    private static InterfaceC3491v sIGravityOperation;
    private static InterfaceC3514w sITransModelPointCallback;
    private static String sUserID;
    private static InterfaceC3517z sVPASParamsTransCallback;

    public static float[] getGPS() {
        return sVPASParamsTransCallback.mo14668az() == null ? new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN} : new float[]{(float) sVPASParamsTransCallback.mo14668az()[0], (float) sVPASParamsTransCallback.mo14668az()[1], LlmConfig.TEMPERATURE_MIN};
    }

    public static float[] getGravityDirection() {
        InterfaceC3491v interfaceC3491v = sIGravityOperation;
        return interfaceC3491v != null ? interfaceC3491v.mo15180av() : new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
    }

    public static String getPhoneType() {
        return "Android_" + Build.MODEL;
    }

    public static String getSessionId() {
        return sVPASParamsTransCallback.mo14667ay() != null ? sVPASParamsTransCallback.mo14667ay() : "";
    }

    public static String getUserID() {
        return TextUtils.isEmpty(sUserID) ? "" : sUserID;
    }

    public static String getVersion() {
        return C3265kg.getVersionName();
    }

    public static void removeAllCallback() {
        sITransModelPointCallback = null;
        sIGravityOperation = null;
        sIAlgoTransmitProtobufCallBack = null;
        sUserID = null;
    }

    public static void setAlgoGeneraProtobufCallBack(InterfaceC3487u interfaceC3487u) {
        sIAlgoTransmitProtobufCallBack = interfaceC3487u;
    }

    public static void setGravityCallBack(InterfaceC3491v interfaceC3491v) {
        sIGravityOperation = interfaceC3491v;
    }

    public static int setProtobufBufStrs(byte[] bArr) {
        InterfaceC3487u interfaceC3487u = sIAlgoTransmitProtobufCallBack;
        if (interfaceC3487u == null) {
            return 0;
        }
        interfaceC3487u.mo14672a(bArr);
        return 0;
    }

    public static void setUserID(String str) {
        sUserID = str;
    }

    public static void setVPASsParamsTransCallback(InterfaceC3517z interfaceC3517z) {
        sVPASParamsTransCallback = interfaceC3517z;
    }

    public static void setsITransModelPointCallback(InterfaceC3514w interfaceC3514w) {
        sITransModelPointCallback = interfaceC3514w;
    }

    public static int transModelPointsData(float[] fArr) {
        InterfaceC3514w interfaceC3514w = sITransModelPointCallback;
        if (interfaceC3514w != null) {
            interfaceC3514w.mo14640a(0, fArr);
        }
        return 0;
    }

    public static void transSessionState(int i10, String str) {
        InterfaceC3514w interfaceC3514w = sITransModelPointCallback;
        if (interfaceC3514w == null || i10 != 1015) {
            return;
        }
        interfaceC3514w.mo14640a(2, Integer.valueOf(i10));
    }

    public static void transTrackerState(int i10) {
        InterfaceC3514w interfaceC3514w = sITransModelPointCallback;
        if (interfaceC3514w != null) {
            interfaceC3514w.mo14640a(1, Integer.valueOf(i10));
        }
    }
}
