package com.baidu.mshield.p095rp.p099e.p100a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4165d;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.umcrash.custommapping.UAPMCustomMapping;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.rp.e.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4157a {

    /* JADX INFO: renamed from: a */
    public Context f20712a;

    public C4157a(Context context) {
        this.f20712a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m18065a() {
        try {
            JSONObject jSONObject = new JSONObject(C4165d.m18224a(this.f20712a, C4162a.m18192f(this.f20712a) + "p/1/rs", false, true)).getJSONObject(C11807bt.f67028aL);
            C4159a c4159aM18089a = C4159a.m18089a(this.f20712a);
            int iOptInt = jSONObject.optInt("n");
            if (iOptInt > 0) {
                c4159aM18089a.m18138i(iOptInt);
            }
            int iOptInt2 = jSONObject.optInt(C11807bt.f67025aI);
            if (iOptInt2 > 0) {
                c4159aM18089a.m18150m(iOptInt2);
            }
            int iOptInt3 = jSONObject.optInt("i2");
            if (iOptInt3 > 0) {
                c4159aM18089a.m18147l(iOptInt3);
            }
            int iOptInt4 = jSONObject.optInt("w");
            if (iOptInt4 > 0) {
                c4159aM18089a.m18135h(iOptInt4);
            }
            if (jSONObject.optInt(UAPMCustomMapping.STRING_PARAM_1) > 0) {
                c4159aM18089a.m18141j(jSONObject.optInt(UAPMCustomMapping.STRING_PARAM_1));
            }
            int iOptInt5 = jSONObject.optInt(UAPMCustomMapping.STRING_PARAM_2);
            if (iOptInt5 > 0) {
                c4159aM18089a.m18129f(iOptInt5);
            }
            int iOptInt6 = jSONObject.optInt(C11807bt.f67031aO);
            if (iOptInt6 > 0) {
                c4159aM18089a.m18144k(iOptInt6);
            }
            int iOptInt7 = jSONObject.optInt("l1");
            if (iOptInt7 > 0) {
                c4159aM18089a.m18153n(iOptInt7);
            }
            int iOptInt8 = jSONObject.optInt("l2");
            if (iOptInt8 > 0) {
                c4159aM18089a.m18156o(iOptInt8);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m18066a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        C4134a.m17967b("report from" + str3);
        C4134a.m17967b("sj-trigger report" + str);
        try {
            if (TextUtils.isEmpty(str2)) {
                str4 = null;
            } else {
                str4 = "&topic=" + str2;
            }
            String str5 = str4;
            String str6 = C4162a.m18192f(this.f20712a) + "p/1/r";
            C4134a.m17967b("sj-trigger report".concat(str6));
            String strM18222a = C4165d.m18222a(this.f20712a, str6, str, false, false, str5);
            return !TextUtils.isEmpty(strM18222a) && new JSONObject(strM18222a).getInt("response") == 1;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return true;
        }
    }
}
