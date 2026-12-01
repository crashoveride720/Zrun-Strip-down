package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.umeng.analytics.pro.C11807bt;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21137b;

/* JADX INFO: loaded from: classes4.dex */
public final class l51 implements jf0 {

    /* JADX INFO: renamed from: a */
    public final Context f51861a;

    /* JADX INFO: renamed from: b */
    public final C9243mw f51862b;

    /* JADX INFO: renamed from: c */
    public final PowerManager f51863c;

    public l51(Context context, C9243mw c9243mw) {
        this.f51861a = context;
        this.f51862b = c9243mw;
        this.f51863c = (PowerManager) context.getSystemService("power");
    }

    @Override // com.google.android.gms.internal.ads.jf0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final JSONObject mo51304b(o51 o51Var) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        C9318ow c9318ow = o51Var.f53671f;
        if (c9318ow == null) {
            jSONObject = new JSONObject();
        } else {
            C9243mw c9243mw = this.f51862b;
            if (c9243mw.m53159c() == null) {
                throw new JSONException("Active view Info cannot be null.");
            }
            boolean z10 = c9318ow.f54083a;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObjectPut = jSONObject3.put("afmaVersion", c9243mw.m53158b()).put("activeViewJSON", c9243mw.m53159c()).put("timestamp", o51Var.f53669d).put("adFormat", c9243mw.m53157a()).put("hashCode", c9243mw.m53160d()).put("isMraid", false).put("isStopped", false).put("isPaused", o51Var.f53667b).put("isNative", c9243mw.m53161e()).put("isScreenOn", this.f51863c.isInteractive()).put("appMuted", C19070s.m92447m().m98786d()).put("appVolume", C19070s.m92447m().m98784b());
            Context context = this.f51861a;
            jSONObjectPut.put("deviceVolume", C21137b.m98781e(context.getApplicationContext()));
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            JSONObject jSONObjectPut2 = jSONObject3.put("windowVisibility", c9318ow.f54084b).put("isAttachedToWindow", z10);
            JSONObject jSONObject4 = new JSONObject();
            Rect rect = c9318ow.f54085c;
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("viewBox", jSONObject4.put("top", rect.top).put("bottom", rect.bottom).put("left", rect.left).put("right", rect.right));
            JSONObject jSONObject5 = new JSONObject();
            Rect rect2 = c9318ow.f54086d;
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("adBox", jSONObject5.put("top", rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put("right", rect2.right));
            JSONObject jSONObject6 = new JSONObject();
            Rect rect3 = c9318ow.f54087e;
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("globalVisibleBox", jSONObject6.put("top", rect3.top).put("bottom", rect3.bottom).put("left", rect3.left).put("right", rect3.right)).put("globalVisibleBoxVisible", c9318ow.f54088f);
            JSONObject jSONObject7 = new JSONObject();
            Rect rect4 = c9318ow.f54089g;
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("localVisibleBox", jSONObject7.put("top", rect4.top).put("bottom", rect4.bottom).put("left", rect4.left).put("right", rect4.right)).put("localVisibleBoxVisible", c9318ow.f54090h);
            JSONObject jSONObject8 = new JSONObject();
            Rect rect5 = c9318ow.f54091i;
            jSONObjectPut6.put("hitBox", jSONObject8.put("top", rect5.top).put("bottom", rect5.bottom).put("left", rect5.left).put("right", rect5.right)).put("screenDensity", displayMetrics.density);
            jSONObject3.put("isVisible", o51Var.f53666a);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43956j2)).booleanValue()) {
                JSONArray jSONArray2 = new JSONArray();
                List<Rect> list = c9318ow.f54093k;
                if (list != null) {
                    for (Rect rect6 : list) {
                        jSONArray2.put(new JSONObject().put("top", rect6.top).put("bottom", rect6.bottom).put("left", rect6.left).put("right", rect6.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray2);
            }
            if (!TextUtils.isEmpty(o51Var.f53670e)) {
                jSONObject3.put("doneReasonCode", C11807bt.f67030aN);
            }
            jSONObject = jSONObject3;
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
