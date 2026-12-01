package com.baidu.navisdk.module.dynamicui.dialog;

import android.text.TextUtils;
import com.baidu.navisdk.module.dynamicui.p129i.AbstractC5073c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5064d extends AbstractC5073c {

    /* JADX INFO: renamed from: a */
    private boolean f24475a = true;

    /* JADX INFO: renamed from: b */
    private int f24476b = -1;

    /* JADX INFO: renamed from: c */
    private int f24477c = -1;

    /* JADX INFO: renamed from: d */
    private int f24478d = -1;

    /* JADX INFO: renamed from: a */
    public C5064d m23318a(String str) {
        String[] strArrSplit;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f24475a = jSONObject.optBoolean("cancelOnTouchOutSide", true);
            this.f24478d = jSONObject.optInt("countdown", -1) * 1000;
            String strOptString = jSONObject.optString("position");
            if (TextUtils.isEmpty(strOptString) || (strArrSplit = strOptString.split("-")) == null || strArrSplit.length != 2) {
                return this;
            }
            this.f24476b = Integer.valueOf(strArrSplit[0]).intValue();
            this.f24477c = Integer.valueOf(strArrSplit[1]).intValue();
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    public String toString() {
        return "DynaUIDialogParams{cancaelOnTouchOusSide=" + this.f24475a + ", positionX=" + this.f24476b + ", positionY=" + this.f24477c + ", countDown=" + this.f24478d + '}';
    }
}
