package com.baidu.navisdk.module.carlogo.datas;

import android.graphics.Color;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Arrays;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.datas.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5015d {

    /* JADX INFO: renamed from: a */
    public int f23982a;

    /* JADX INFO: renamed from: b */
    public String f23983b;

    /* JADX INFO: renamed from: c */
    public String f23984c;

    /* JADX INFO: renamed from: d */
    public String f23985d;

    /* JADX INFO: renamed from: e */
    public int f23986e = 1;

    /* JADX INFO: renamed from: f */
    public boolean f23987f;

    /* JADX INFO: renamed from: g */
    public String f23988g;

    /* JADX INFO: renamed from: h */
    public String f23989h;

    /* JADX INFO: renamed from: i */
    public String f23990i;

    /* JADX INFO: renamed from: j */
    public String f23991j;

    /* JADX INFO: renamed from: k */
    public String f23992k;

    /* JADX INFO: renamed from: l */
    public String f23993l;

    /* JADX INFO: renamed from: m */
    public C5012a[] f23994m;

    /* JADX INFO: renamed from: a */
    public boolean m23033a(JSONObject jSONObject) {
        int length;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDOriginalModel", "parseJson: " + jSONObject);
        }
        if (jSONObject == null) {
            return false;
        }
        this.f23982a = jSONObject.optInt("id", -1);
        this.f23983b = jSONObject.optString(MessageBundle.TITLE_ENTRY, "");
        this.f23984c = jSONObject.optString("icon", "");
        this.f23985d = jSONObject.optString(MapParams.PanoramaKeys.DESC, "");
        this.f23987f = jSONObject.optInt("used", 0) == 1;
        this.f23986e = jSONObject.optInt("type", -1);
        this.f23988g = jSONObject.optString("used_color_id", null);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra");
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        this.f23989h = jSONObjectOptJSONObject.optString("default_color_id", null);
        this.f23990i = jSONObjectOptJSONObject.optString("3d_zip", null);
        this.f23991j = jSONObjectOptJSONObject.optString(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, null);
        this.f23992k = jSONObjectOptJSONObject.optString("3d_gif", null);
        String strOptString = jSONObjectOptJSONObject.optString("3d_night_gif", null);
        this.f23993l = strOptString;
        if (TextUtils.isEmpty(strOptString)) {
            this.f23993l = this.f23992k;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("color_list");
        if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
            return false;
        }
        this.f23994m = new C5012a[length];
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject2 != null) {
                C5012a c5012a = new C5012a();
                this.f23994m[i10] = c5012a;
                String strOptString2 = jSONObjectOptJSONObject2.optString("color_id", null);
                c5012a.f23972d = strOptString2;
                if (!TextUtils.isEmpty(strOptString2)) {
                    c5012a.f23972d = c5012a.f23972d.trim();
                }
                c5012a.f23969a = c5012a.f23972d + ".gif";
                c5012a.f23970b = c5012a.f23972d + "_night.gif";
                c5012a.f23973e = c5012a.f23972d + ".mtl";
                String strOptString3 = jSONObjectOptJSONObject2.optString("color_value", null);
                if (!TextUtils.isEmpty(strOptString3)) {
                    try {
                        c5012a.f23971c = Color.parseColor(strOptString3.trim());
                    } catch (Throwable th2) {
                        LogUtil.m37974e("ThreeDOriginalModel", th2.getMessage());
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m23034b() {
        C5012a[] c5012aArr;
        if (!this.f23987f || TextUtils.isEmpty(this.f23988g) || (c5012aArr = this.f23994m) == null) {
            return -1;
        }
        for (C5012a c5012a : c5012aArr) {
            if (c5012a != null && this.f23988g.equals(c5012a.f23972d)) {
                return c5012a.f23971c;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public boolean m23035c() {
        C5012a[] c5012aArr = this.f23994m;
        return c5012aArr != null && c5012aArr.length > 1;
    }

    /* JADX INFO: renamed from: d */
    public boolean m23036d() {
        C5012a[] c5012aArr;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDOriginalModel", "isValid: " + toString());
        }
        return (this.f23982a < 0 || TextUtils.isEmpty(this.f23990i) || TextUtils.isEmpty(this.f23992k) || (c5012aArr = this.f23994m) == null || c5012aArr.length <= 0) ? false : true;
    }

    public String toString() {
        return "ThreeDOriginalModel{id=" + this.f23982a + ", title='" + this.f23983b + "', iconUrl='" + this.f23984c + "', desc='" + this.f23985d + "', type=" + this.f23986e + ", isUsed=" + this.f23987f + ", usedColorId='" + this.f23988g + "', defaultShowColorId='" + this.f23989h + "', zipUrl='" + this.f23990i + "', zipSize='" + this.f23991j + "', default3DGifUrl='" + this.f23992k + "', default3DNightGifUrl='" + this.f23993l + "', gifArrays=" + Arrays.toString(this.f23994m) + '}';
    }

    /* JADX INFO: renamed from: a */
    public int m23031a() {
        int i10;
        C5012a[] c5012aArr = this.f23994m;
        if (c5012aArr == null || c5012aArr.length <= 0) {
            return -1;
        }
        String str = this.f23989h;
        if (this.f23987f && !TextUtils.isEmpty(this.f23988g)) {
            str = this.f23988g;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDOriginalModel", "getCurrentColorValue currentColor: " + str);
        }
        if (TextUtils.isEmpty(str)) {
            i10 = -1;
        } else {
            for (C5012a c5012a : this.f23994m) {
                if (c5012a != null && str.equals(c5012a.f23972d)) {
                    i10 = c5012a.f23971c;
                }
            }
            i10 = -1;
        }
        return i10 == -1 ? this.f23994m[0].f23971c : i10;
    }

    /* JADX INFO: renamed from: a */
    public String m23032a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDOriginalModel", "getColorIdByValue: " + i10);
        }
        C5012a[] c5012aArr = this.f23994m;
        if (c5012aArr != null && c5012aArr.length > 0) {
            for (C5012a c5012a : c5012aArr) {
                if (c5012a != null && c5012a.f23971c == i10) {
                    return c5012a.f23972d;
                }
            }
        }
        return null;
    }
}
