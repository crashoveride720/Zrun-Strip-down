package com.baidu.navisdk.module.abtest.mpabtest;

import android.content.Context;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.util.common.C7269i0;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.mpabtest.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4946c {

    /* JADX INFO: renamed from: a */
    public static final C4946c f23714a = new C4946c();

    /* JADX INFO: renamed from: b */
    private static volatile JSONObject f23715b;

    /* JADX INFO: renamed from: c */
    private static C7269i0 f23716c;

    private C4946c() {
    }

    /* JADX INFO: renamed from: a */
    public final void m22652a(Context context) {
        JSONObject jSONObject;
        f23716c = C7269i0.m38129a(context);
        String mPAbTestData = JNIGuidanceControl.getInstance().getMPAbTestData();
        if (mPAbTestData != null) {
            try {
                jSONObject = new JSONObject(mPAbTestData);
            } catch (Exception unused) {
                jSONObject = null;
            }
            f23715b = jSONObject;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C7269i0 m22654b() {
        return f23716c;
    }

    /* JADX INFO: renamed from: a */
    public final void m22653a(C7269i0 c7269i0) {
        f23716c = c7269i0;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m22651a() {
        return f23715b;
    }
}
