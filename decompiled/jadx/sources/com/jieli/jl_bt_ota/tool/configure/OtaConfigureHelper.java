package com.jieli.jl_bt_ota.tool.configure;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.jieli.jl_bt_ota.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class OtaConfigureHelper {

    /* JADX INFO: renamed from: b */
    private static final String f64705b = "ota_cfg.sp";

    /* JADX INFO: renamed from: c */
    private static final String f64706c = "address";

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f64707a;

    public OtaConfigureHelper(Context context) {
        this.f64707a = context.getSharedPreferences(f64705b, 0);
    }

    /* JADX INFO: renamed from: a */
    private String m62241a(int i10, int i11, int i12, int i13) {
        return "address_" + i10 + JNISearchConst.LAYER_ID_DIVIDER + i11 + JNISearchConst.LAYER_ID_DIVIDER + i12 + JNISearchConst.LAYER_ID_DIVIDER + i13;
    }

    public String getAddress(int i10, int i11, int i12, int i13) {
        return this.f64707a.getString(m62241a(i10, i11, i12, i13), "");
    }

    public void removeAddress(int i10, int i11) {
        SharedPreferences.Editor editorEdit = this.f64707a.edit();
        editorEdit.remove(m62241a(i10, i11, 0, 0));
        editorEdit.remove(m62241a(i10, i11, 0, 1));
        editorEdit.remove(m62241a(i10, i11, 1, 0));
        editorEdit.apply();
    }

    public void saveAddress(int i10, int i11, int i12, int i13, String str) {
        if (CHexConver.checkBluetoothAddress(str)) {
            this.f64707a.edit().putString(m62241a(i10, i11, i12, i13), str).apply();
        }
    }
}
