package com.baidu.mapauto.auth.verification;

import android.text.TextUtils;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.AbstractC3932a;
import com.baidu.mapauto.auth.proxy.C4036c;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.umeng.analytics.pro.C11807bt;
import java.security.PrivateKey;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.verification.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4041c extends AbstractC3932a<C4036c> {
    public C4041c(int i10, AuthCore.AuthParam authParam, C4036c c4036c) {
        super(i10, authParam, c4036c);
    }

    @Override // com.baidu.mapauto.auth.base.InterfaceC3934c
    /* JADX INFO: renamed from: a */
    public final boolean mo17295a(int i10, AuthCore.AuthParam authParam, Object obj) {
        C4036c c4036c = (C4036c) obj;
        LogUtil.getInstance().mo17297i(C11807bt.f67028aL, "开始检验设备");
        String strM17284e = authParam.m17284e();
        JSONObject jSONObject = c4036c.f20083a;
        if (!TextUtils.equals(strM17284e, jSONObject == null ? null : jSONObject.optString("service"))) {
            LogUtil.getInstance().mo17296e(C11807bt.f67028aL, "校验签名失败: 服务名不一致");
            return false;
        }
        String strM17282c = authParam.m17282c();
        JSONObject jSONObject2 = c4036c.f20083a;
        if (!TextUtils.equals(strM17282c, jSONObject2 == null ? null : jSONObject2.optString("channel"))) {
            LogUtil.getInstance().mo17296e(C11807bt.f67028aL, "校验签名失败: 渠道不一致");
            return false;
        }
        if (i10 == 0) {
            Object obj2 = authParam.get("private_key");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (TextUtils.isEmpty(str)) {
                LogUtil.getInstance().mo17296e(C11807bt.f67028aL, "校验签名失败: 本地私钥为空");
                return false;
            }
            PrivateKey privateKeyFrom16 = RSAUtil.getPrivateKeyFrom16(str);
            JSONObject jSONObject3 = c4036c.f20083a;
            byte[] bArrDecryptHexStringBySec = RSAUtil.decryptHexStringBySec(jSONObject3 != null ? jSONObject3.optString("ak") : null, privateKeyFrom16);
            if (bArrDecryptHexStringBySec == null) {
                LogUtil.getInstance().mo17296e(C11807bt.f67028aL, "校验签名失败: 解析 ak 失败");
                return false;
            }
            if (!new String(bArrDecryptHexStringBySec).equals(authParam.m17281b())) {
                LogUtil.getInstance().mo17296e(C11807bt.f67028aL, "校验签名失败: ak 不一致");
                return false;
            }
        }
        LogUtil.getInstance().mo17297i(C11807bt.f67028aL, "设备校验通过");
        return true;
    }
}
