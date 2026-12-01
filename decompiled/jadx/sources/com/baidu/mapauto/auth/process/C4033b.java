package com.baidu.mapauto.auth.process;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.AbstractC3933b;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.base.InterfaceC3935d;
import com.baidu.mapauto.auth.data.license.impl.C3937a;
import com.baidu.mapauto.auth.data.license.impl.C3938b;
import com.baidu.mapauto.auth.net.C3939a;
import com.baidu.mapauto.auth.net.C3940b;
import com.baidu.mapauto.auth.net.base.InterfaceC3941a;
import com.baidu.mapauto.auth.proxy.C4036c;
import com.baidu.mapauto.auth.proxy.C4037d;
import com.baidu.mapauto.auth.store.C4038a;
import com.baidu.mapauto.auth.util.AESECBPKCS5PaddingUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.baidu.mapauto.auth.verification.C4041c;
import com.baidu.mapauto.auth.verification.C4042d;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.analytics.pro.C11869f;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.process.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4033b extends BaseLicenseAuthDataStandardProcess<C4037d, C4036c> {

    /* JADX INFO: renamed from: b */
    public final C3937a f20080b;

    /* JADX INFO: renamed from: c */
    public final C3938b f20081c;

    public C4033b(int i10, C3937a c3937a, C3938b c3938b) {
        super(i10);
        this.f20080b = c3937a;
        this.f20081c = c3938b;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean mo17291a(AuthCore.AuthParam authParam, C4037d c4037d) {
        C3938b c3938b = this.f20081c;
        if (c3938b == null) {
            return false;
        }
        String strM17284e = authParam.m17284e();
        String strEncrypt = c4037d.f19937a;
        if (!TextUtils.isEmpty(c3938b.f19941b) && c3938b.f19940a != null) {
            if (!TextUtils.isEmpty(strEncrypt)) {
                strEncrypt = AESECBPKCS5PaddingUtil.encrypt(strEncrypt, c3938b.f19941b);
            }
            InterfaceC3935d interfaceC3935d = c3938b.f19940a;
            StringBuilder sb2 = new StringBuilder("license_function");
            if (!TextUtils.isEmpty(strM17284e)) {
                sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
                sb2.append(strM17284e);
            }
            String string = sb2.toString();
            SharedPreferences.Editor editor = ((C4038a) interfaceC3935d).f20085b;
            if (editor != null) {
                return editor.putString(string, strEncrypt).commit();
            }
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: b */
    public final HashMap mo17293b(AbstractC3933b abstractC3933b) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = ((C4037d) abstractC3933b).f19938b;
        JSONObject jSONObjectOptJSONObject = jSONObject == null ? null : jSONObject.optJSONObject("file");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("functions")) != null) {
            int length = jSONArrayOptJSONArray.length();
            HashMap map = new HashMap(length);
            for (int i10 = 0; i10 < length; i10++) {
                String strOptString = jSONArrayOptJSONArray.optString(i10);
                if (!TextUtils.isEmpty(strOptString)) {
                    map.put(strOptString, 0);
                }
            }
            return map;
        }
        return new HashMap(0);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: c */
    public final C3940b mo17294c(AuthCore.AuthParam authParam) throws Exception {
        C3937a c3937a = this.f20080b;
        if (c3937a == null) {
            return null;
        }
        String strM17281b = authParam.m17281b();
        String strM17282c = authParam.m17282c();
        String strM17284e = authParam.m17284e();
        Object obj = authParam.get("public_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = authParam.get("function_name");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        String strM17283d = authParam.m17283d();
        Object obj3 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_OS_VERSION);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_MODEL);
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_APP_VERSION);
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        Object obj6 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_CUID);
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        Object obj7 = authParam.get(HttpConstants.SDK_VERSION_NAME);
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        authParam.get(HttpConstants.SDK_VERSION_CODE);
        InterfaceC3941a interfaceC3941a = c3937a.f19939a;
        if (interfaceC3941a != null) {
            HashMap map = new HashMap(13);
            PublicKey publicKeyFromPemString = RSAUtil.getPublicKeyFromPemString("MIIBCgKCAQEAz4ZBbWFih8n59i6cwKDW9aBQqMstCa0LgmkArRZ2WZgDLXFo9BBZAmcLqdgDUzm8yV7fB8isBDruyC3ADKSvWyJt5xQBGFiMkuEKvvnmbT4WEotwUu9Id3Xt0tPzefSixulhQ4UcaBNzPs2bU+1pphbsr2Rv4PdpMs66jZ8r5UF4H6fwAQwqRmhTKhSvkLvkhQ1nyxel/98nszHZRgKXTLv1EPafr290WJo24G+f6kEvGfK+gN87WCat8ftRZL7zeZSNLMDA5oqfjRKMZYg9eg6k0JWnAqUcY1MsLrQw7tFPkLlEVpd8rigfq0zPNZRrf1xdTCcnofpGD+WAH2nTIwIDAQAB", false);
            if (publicKeyFromPemString != null) {
                map.put("ak", RSAUtil.encryptToHexStringPub(strM17281b, publicKeyFromPemString));
                map.put("channel", strM17282c);
                map.put("service_name", strM17284e);
                map.put(C11869f.f67392S, str);
                if (!TextUtils.isEmpty(str2)) {
                    map.put("function_name", str2);
                }
                if (!TextUtils.isEmpty(strM17283d)) {
                    map.put("device_id", RSAUtil.encryptToHexStringPub(strM17283d, publicKeyFromPemString));
                }
                if (!TextUtils.isEmpty(str3)) {
                    map.put("os_version", str3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    map.put("model", str4);
                }
                if (!TextUtils.isEmpty(str5)) {
                    map.put("app_version", str5);
                }
                if (!TextUtils.isEmpty(str6)) {
                    map.put("cuid", str6);
                }
                if (!TextUtils.isEmpty(str7)) {
                    map.put("sdk_version", str7);
                }
                return ((C3939a) interfaceC3941a).m17299a("/license/permission/verify", map);
            }
        }
        return null;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: b */
    public final String mo17292b(AuthCore.AuthParam authParam) {
        InterfaceC3935d interfaceC3935d;
        C3938b c3938b = this.f20081c;
        if (c3938b == null) {
            return null;
        }
        String strM17284e = authParam.m17284e();
        if (TextUtils.isEmpty(c3938b.f19941b) || (interfaceC3935d = c3938b.f19940a) == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("license_function");
        if (!TextUtils.isEmpty(strM17284e)) {
            sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
            sb2.append(strM17284e);
        }
        String string = sb2.toString();
        SharedPreferences sharedPreferences = ((C4038a) interfaceC3935d).f20084a;
        return AESECBPKCS5PaddingUtil.decrypt(sharedPreferences != null ? sharedPreferences.getString(string, "") : "", c3938b.f19941b);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: a */
    public final AbstractC3933b mo17287a(String str) {
        return new C4037d(str);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: a */
    public final ArrayList mo17288a(int i10, AuthCore.AuthParam authParam, AbstractC3933b abstractC3933b) {
        ArrayList arrayList = new ArrayList(2);
        JSONObject jSONObject = ((C4037d) abstractC3933b).f19938b;
        C4036c c4036c = new C4036c(jSONObject == null ? null : jSONObject.optJSONObject("file"));
        arrayList.add(new C4042d(i10, authParam, c4036c));
        arrayList.add(new C4041c(i10, authParam, c4036c));
        return arrayList;
    }
}
