package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.baidu.location.LocationConst;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.ccg.C11902a;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public class mj0 {

    /* JADX INFO: renamed from: a */
    public final sv0 f52641a;

    /* JADX INFO: renamed from: b */
    public final String f52642b;

    public mj0(sv0 sv0Var, String str) {
        this.f52641a = sv0Var;
        this.f52642b = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m52843b(String str) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("message", str).put(C11902a.f67838w, this.f52642b);
            sv0 sv0Var = this.f52641a;
            if (sv0Var != null) {
                sv0Var.mo54432j("onError", jSONObjectPut);
            }
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while dispatching error event.", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m52844c(String str) {
        try {
            this.f52641a.mo54432j("onReadyEventReceived", new JSONObject().put("js", str));
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while dispatching ready Event.", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m52845d(int i10, int i11, int i12, int i13) {
        try {
            this.f52641a.mo54432j("onSizeChanged", new JSONObject().put("x", i10).put("y", i11).put("width", i12).put("height", i13));
        } catch (JSONException e10) {
            int i14 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while dispatching size change.", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m52846e(int i10, int i11, int i12, int i13) {
        try {
            this.f52641a.mo54432j("onDefaultPositionReceived", new JSONObject().put("x", i10).put("y", i11).put("width", i12).put("height", i13));
        } catch (JSONException e10) {
            int i14 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while dispatching default position.", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m52847f(String str) {
        try {
            this.f52641a.mo54432j("onStateChanged", new JSONObject().put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, str));
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while dispatching state change.", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m52848g(int i10, int i11, int i12, int i13, float f10, int i14) {
        try {
            this.f52641a.mo54432j("onScreenInfoChanged", new JSONObject().put("width", i10).put("height", i11).put("maxSizeWidth", i12).put("maxSizeHeight", i13).put("density", f10).put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, i14));
        } catch (JSONException e10) {
            int i15 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while obtaining screen information.", e10);
        }
    }
}
