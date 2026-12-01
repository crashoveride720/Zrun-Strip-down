package com.baidu.navisdk.module.dynamicui.bubble;

import android.graphics.Color;
import android.text.TextUtils;
import com.baidu.navisdk.module.dynamicui.p129i.AbstractC5073c;
import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.bubble.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5058d extends AbstractC5073c {

    /* JADX INFO: renamed from: a */
    private boolean f24468a = true;

    /* JADX INFO: renamed from: b */
    private String f24469b = null;

    /* JADX INFO: renamed from: c */
    private int f24470c = 0;

    /* JADX INFO: renamed from: d */
    private int f24471d = 1;

    /* JADX INFO: renamed from: e */
    private int f24472e = -1;

    /* JADX INFO: renamed from: f */
    private int f24473f = 0;

    /* JADX INFO: renamed from: a */
    public C5058d m23312a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f24469b = jSONObject.getString("anchor_tag");
            this.f24470c = jSONObject.optInt("direction", 0);
            this.f24471d = jSONObject.optInt("align", 1);
            this.f24468a = jSONObject.optBoolean("cancelOnTouchOutSide", true);
            this.f24472e = jSONObject.optInt("countdown", -1);
            String strOptString = jSONObject.optString("bg_color", null);
            if (TextUtils.isEmpty(strOptString)) {
                return this;
            }
            this.f24473f = Color.parseColor(strOptString);
            return this;
        } catch (Exception e10) {
            EnumC7268i.DYNA_DATA.m38118d("dyna bubble params err:" + e10.getLocalizedMessage());
            return this;
        }
    }

    public String toString() {
        return "BubbleStyleParams{anchorTag=" + this.f24469b + ", direction=" + this.f24470c + ", align=" + this.f24471d + ", cancelOnTouchOusSide=" + this.f24468a + ", countDown=" + this.f24472e + ", bgColor=" + this.f24473f + '}';
    }

    /* JADX INFO: renamed from: a */
    public boolean m23313a() {
        int i10;
        int i11;
        return !TextUtils.isEmpty(this.f24469b) && (i10 = this.f24470c) >= 1 && i10 <= 8 && (i11 = this.f24471d) >= 1 && i11 <= 63;
    }
}
