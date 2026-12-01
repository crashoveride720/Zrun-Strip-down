package com.baidu.mshield.key;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4143b;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4165d;
import com.baidu.p055ar.constants.HttpConstants;
import java.security.PublicKey;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.key.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4150a {
    /* JADX INFO: renamed from: a */
    public static boolean m18036a(Context context) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        try {
            JSONObject jSONObject = new JSONObject();
            String packageName = context.getPackageName();
            jSONObject.put("pkg", packageName);
            try {
                packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
                packageInfo = null;
            }
            if (packageInfo != null) {
                PublicKey publicKeyM18007a = C4143b.m18007a(packageInfo.applicationInfo.sourceDir);
                if (publicKeyM18007a == null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                    try {
                        publicKeyM18007a = C4143b.m18006a(signature);
                    } catch (Throwable th3) {
                        C4162a.m18186a(th3);
                    }
                }
                if (publicKeyM18007a != null) {
                    byte[] encoded = publicKeyM18007a.getEncoded();
                    if (encoded != null) {
                        C4162a.m18184a(context, encoded);
                        jSONObject.put(HttpConstants.SIGN, C4146e.m18016a(Base64.encodeToString(encoded, 0).replace("\n", "").replace("\r", "")));
                    }
                } else {
                    jSONObject.put(HttpConstants.SIGN, "");
                }
                jSONObject.put("app", packageName);
            } else {
                jSONObject.put(HttpConstants.SIGN, "");
                jSONObject.put("app", "");
            }
            String strM18221a = C4165d.m18221a(context, C4162a.m18192f(context) + "p/1/auh", jSONObject.toString(), false, true);
            StringBuilder sb2 = new StringBuilder("auh res:");
            sb2.append(strM18221a);
            C4134a.m17967b(sb2.toString());
            JSONObject jSONObject2 = new JSONObject(strM18221a);
            if (jSONObject2.length() <= 0 || jSONObject2.optInt("code") != 200) {
                return false;
            }
            String strOptString = jSONObject2.optString("ak");
            String strOptString2 = jSONObject2.optString("sk");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return false;
            }
            C4162a.m18185a(strOptString, strOptString2);
            C4159a.m18089a(context).m18124d(strOptString, strOptString2);
            return true;
        } catch (Throwable th4) {
            C4162a.m18186a(th4);
            return false;
        }
    }
}
