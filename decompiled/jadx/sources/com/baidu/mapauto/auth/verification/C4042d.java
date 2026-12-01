package com.baidu.mapauto.auth.verification;

import android.text.TextUtils;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.AbstractC3932a;
import com.baidu.mapauto.auth.proxy.C4036c;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.baidu.p055ar.constants.HttpConstants;
import java.security.PublicKey;
import java.util.Iterator;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.verification.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4042d extends AbstractC3932a<C4036c> {
    public C4042d(int i10, AuthCore.AuthParam authParam, C4036c c4036c) {
        super(i10, authParam, c4036c);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m17378a(AuthCore.AuthParam authParam, C4036c c4036c) {
        Object objOpt;
        LogUtil.getInstance().mo17297i("d", "开始检验 sign");
        JSONObject jSONObject = c4036c.f20083a;
        boolean zVerify = false;
        if (jSONObject == null) {
            LogUtil.getInstance().mo17296e("d", "校验签名失败: 验签结果为空");
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        TreeSet<String> treeSet = new TreeSet();
        while (itKeys.hasNext()) {
            treeSet.add(itKeys.next());
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : treeSet) {
            if (!"pub_key".equals(str) && !HttpConstants.SIGN.equals(str) && (objOpt = jSONObject.opt(str)) != null) {
                if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        String strOptString = jSONArray.optString(i10);
                        if (!TextUtils.isEmpty(strOptString)) {
                            sb2.append(strOptString);
                        }
                    }
                } else {
                    sb2.append(objOpt);
                }
            }
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            LogUtil.getInstance().mo17296e("d", "校验签名失败: sign 原数据为空");
            return false;
        }
        try {
            JSONObject jSONObject2 = c4036c.f20083a;
            PublicKey publicKeyFromPemString = RSAUtil.getPublicKeyFromPemString(jSONObject2 == null ? null : jSONObject2.optString("pub_key"), false);
            JSONObject jSONObject3 = c4036c.f20083a;
            zVerify = RSAUtil.verify(string, publicKeyFromPemString, jSONObject3 == null ? null : jSONObject3.optString(HttpConstants.SIGN));
        } catch (Exception e10) {
            LogUtil.getInstance().mo17296e("d", e10.toString());
        }
        LogUtil logUtil = LogUtil.getInstance();
        StringBuilder sb3 = new StringBuilder("校验签名结束: source: ");
        sb3.append(string);
        sb3.append(", pubKey: ");
        JSONObject jSONObject4 = c4036c.f20083a;
        sb3.append(jSONObject4 == null ? null : jSONObject4.optString("pub_key"));
        sb3.append(", sign: ");
        JSONObject jSONObject5 = c4036c.f20083a;
        sb3.append(jSONObject5 != null ? jSONObject5.optString(HttpConstants.SIGN) : null);
        sb3.append(" => 校验结果: ");
        sb3.append(zVerify);
        logUtil.mo17297i("d", sb3.toString());
        return zVerify;
    }

    @Override // com.baidu.mapauto.auth.base.InterfaceC3934c
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo17295a(int i10, AuthCore.AuthParam authParam, Object obj) {
        return m17378a(authParam, (C4036c) obj);
    }
}
