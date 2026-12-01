package com.baidu.p055ar;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11807bt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.s */
/* JADX INFO: loaded from: classes.dex */
class C3481s {
    /* JADX INFO: renamed from: a */
    public static C3400o m15148a(Context context) {
        JSONObject jSONObject;
        SharedPreferences sharedPreferences = context.getSharedPreferences("ar_ability_classification", 0);
        String string = sharedPreferences.getString("s", null);
        if (TextUtils.isEmpty(string)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                e10.printStackTrace();
                jSONObject = null;
            }
        }
        if (jSONObject == null) {
            return null;
        }
        C3400o c3400o = new C3400o();
        c3400o.f15898eG = sharedPreferences.getString(C11807bt.f67027aK, "");
        c3400o.f15899eH = jSONObject;
        return c3400o;
    }

    /* JADX INFO: renamed from: a */
    public static void m15149a(Context context, C3400o c3400o) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("ar_ability_classification", 0).edit();
        editorEdit.putString(C11807bt.f67027aK, c3400o.f15898eG);
        editorEdit.putString("s", c3400o.f15899eH.toString());
        editorEdit.putInt("sv", C3265kg.getVersionCode());
        editorEdit.apply();
    }
}
