package com.baidu.navisdk.asr.sceneguide;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.data.C4483a;
import com.baidu.navisdk.behavrules.data.C4484b;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.model.asr.C4867c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.umeng.analytics.pro.C11869f;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.sceneguide.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4360a {

    /* JADX INFO: renamed from: a */
    public String f21355a;

    /* JADX INFO: renamed from: b */
    public String f21356b;

    /* JADX INFO: renamed from: c */
    public String f21357c;

    /* JADX INFO: renamed from: d */
    public String f21358d;

    /* JADX INFO: renamed from: e */
    public String f21359e;

    /* JADX INFO: renamed from: f */
    public String f21360f;

    /* JADX INFO: renamed from: g */
    public String f21361g;

    /* JADX INFO: renamed from: h */
    public String f21362h;

    /* JADX INFO: renamed from: i */
    public String f21363i;

    /* JADX INFO: renamed from: j */
    public String f21364j;

    /* JADX INFO: renamed from: k */
    public String f21365k;

    /* JADX INFO: renamed from: l */
    public String f21366l;

    /* JADX INFO: renamed from: m */
    public String f21367m;

    /* JADX INFO: renamed from: n */
    public String f21368n;

    /* JADX INFO: renamed from: o */
    public String f21369o;

    /* JADX INFO: renamed from: p */
    public int f21370p;

    /* JADX INFO: renamed from: a */
    public static C4360a m19386a(String str, String str2, String str3, String str4) {
        C4360a c4360a = new C4360a();
        try {
            c4360a.f21356b = str3;
            c4360a.f21357c = str4;
            c4360a.f21355a = str2;
            JSONObject jSONObject = new JSONObject(str);
            c4360a.f21358d = jSONObject.optString("tts", "");
            c4360a.f21359e = jSONObject.optString(TextBundle.TEXT_ENTRY, "");
            c4360a.f21360f = jSONObject.optString("data_id", "");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("next_order");
            if (jSONObjectOptJSONObject == null) {
                return c4360a;
            }
            c4360a.f21369o = jSONObjectOptJSONObject.optString("order");
            c4360a.f21367m = jSONObjectOptJSONObject.optString("approach_data");
            c4360a.f21368n = jSONObjectOptJSONObject.optString("approach_data_id");
            c4360a.f21363i = jSONObjectOptJSONObject.optString("confirm_tts");
            c4360a.f21364j = jSONObjectOptJSONObject.optString("confirm_data_id");
            c4360a.f21365k = jSONObjectOptJSONObject.optString("cancel_tts");
            c4360a.f21366l = jSONObjectOptJSONObject.optString("cancel_data_id");
            c4360a.f21361g = jSONObjectOptJSONObject.optString("fail_tts");
            c4360a.f21362h = jSONObjectOptJSONObject.optString("fail_data_id");
            c4360a.f21370p = jSONObjectOptJSONObject.optInt("value");
            return c4360a;
        } catch (JSONException e10) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("behavRulesBNAsrSceneAction", "parse() error , jsonStr = " + str + " e = " + e10);
            }
            e10.printStackTrace();
            return c4360a;
        }
    }

    /* JADX INFO: renamed from: b */
    public C4866b m19390b() {
        C4866b c4866b = new C4866b();
        c4866b.f22942D = this.f21369o;
        c4866b.f23026z0 = this.f21356b;
        c4866b.f23014t0 = this.f21370p;
        String str = this.f21367m;
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    m19387a(c4866b, strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return c4866b;
    }

    public String toString() {
        return "BNAsrSceneXDActinoData{mOrder='" + this.f21355a + "', mSceneId='" + this.f21356b + "', mRecInfo='" + this.f21357c + "', mTTS='" + this.f21358d + "', mText='" + this.f21359e + "', mDataId='" + this.f21360f + "', mSecondFailTTS='" + this.f21361g + "', mSecondFailDataId='" + this.f21362h + "', mSecondConfirmTTS='" + this.f21363i + "', mSecondConfirmDataId='" + this.f21364j + "', mSecondCancelTTS='" + this.f21365k + "', mSecondCanelDataId='" + this.f21366l + "', mSecondParamsData='" + this.f21367m + "', mSecondParamsDataId='" + this.f21368n + "', mSecondOrder='" + this.f21369o + "', mSecondValue=" + this.f21370p + '}';
    }

    /* JADX INFO: renamed from: a */
    public boolean m19389a(C4483a c4483a) {
        if (c4483a == null) {
            return false;
        }
        try {
            this.f21358d = c4483a.m19805a(this.f21358d, this.f21360f);
            this.f21363i = c4483a.m19805a(this.f21363i, this.f21364j);
            this.f21365k = c4483a.m19805a(this.f21365k, this.f21366l);
            this.f21367m = c4483a.m19805a(this.f21367m, this.f21368n);
            return true;
        } catch (C4484b e10) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("behavRulesBNAsrSceneAction", "parseData(), e = " + e10);
            }
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public C4866b m19388a() {
        C4867c c4867c = new C4867c();
        c4867c.m22025c(this.f21358d);
        c4867c.m22023a(this.f21355a);
        c4867c.m22024b(this.f21359e);
        c4867c.f23035d = this.f21357c;
        C4866b c4866b = new C4866b(c4867c);
        c4866b.f23026z0 = this.f21356b;
        c4866b.f22942D = this.f21355a;
        return c4866b;
    }

    /* JADX INFO: renamed from: a */
    private void m19387a(C4866b c4866b, String str, String str2) {
        if (c4866b == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            int iHashCode = str.hashCode();
            if (iHashCode == 106911) {
                if (str.equals("lat")) {
                    c4866b.f22937A0.setLatitudeE6(Integer.valueOf(str2).intValue());
                }
            } else if (iHashCode == 107301) {
                if (str.equals(C11869f.f67377D)) {
                    c4866b.f22937A0.setLongitudeE6(Integer.valueOf(str2).intValue());
                }
            } else if (iHashCode == 115792) {
                if (str.equals("uid")) {
                    c4866b.f22986f0 = str2;
                }
            } else if (iHashCode == 3373707 && str.equals("name")) {
                c4866b.f22939B0 = str2;
            }
        } catch (NumberFormatException unused) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("behavRulesBNAsrSceneAction", "parseDataItem() error, result = " + c4866b + " key = " + str + " value = " + str2);
            }
        }
    }
}
