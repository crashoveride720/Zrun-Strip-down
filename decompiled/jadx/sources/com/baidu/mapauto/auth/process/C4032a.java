package com.baidu.mapauto.auth.process;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.AbstractC3933b;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.base.InterfaceC3935d;
import com.baidu.mapauto.auth.data.license.impl.C3937a;
import com.baidu.mapauto.auth.data.license.impl.C3938b;
import com.baidu.mapauto.auth.net.C3939a;
import com.baidu.mapauto.auth.net.C3940b;
import com.baidu.mapauto.auth.net.base.InterfaceC3941a;
import com.baidu.mapauto.auth.proxy.C4034a;
import com.baidu.mapauto.auth.proxy.C4035b;
import com.baidu.mapauto.auth.store.C4038a;
import com.baidu.mapauto.auth.util.AESECBPKCS5PaddingUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.baidu.mapauto.auth.verification.C4039a;
import com.baidu.mapauto.auth.verification.C4040b;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.analytics.pro.C11869f;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.process.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4032a extends BaseLicenseAuthDataStandardProcess<C4035b, C4034a> {

    /* JADX INFO: renamed from: b */
    public final C3937a f20078b;

    /* JADX INFO: renamed from: c */
    public final C3938b f20079c;

    public C4032a(int i10, C3937a c3937a, C3938b c3938b) {
        super(i10);
        this.f20078b = c3937a;
        this.f20079c = c3938b;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean mo17291a(AuthCore.AuthParam authParam, C4035b c4035b) {
        C3938b c3938b = this.f20079c;
        if (c3938b == null) {
            return false;
        }
        String strM17284e = authParam.m17284e();
        Object obj = authParam.get("function_name");
        String str = obj instanceof String ? (String) obj : null;
        String strEncrypt = c4035b.f19937a;
        if (!TextUtils.isEmpty(c3938b.f19941b) && c3938b.f19940a != null) {
            if (!TextUtils.isEmpty(strEncrypt)) {
                strEncrypt = AESECBPKCS5PaddingUtil.encrypt(strEncrypt, c3938b.f19941b);
            }
            InterfaceC3935d interfaceC3935d = c3938b.f19940a;
            StringBuilder sb2 = new StringBuilder("license_file");
            if (!TextUtils.isEmpty(strM17284e)) {
                sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
                sb2.append(strM17284e);
            }
            if (!TextUtils.isEmpty(str)) {
                sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
                sb2.append(str);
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
    public final String mo17292b(AuthCore.AuthParam authParam) {
        InterfaceC3935d interfaceC3935d;
        C3938b c3938b = this.f20079c;
        if (c3938b == null) {
            return null;
        }
        String strM17284e = authParam.m17284e();
        Object obj = authParam.get("function_name");
        String str = obj instanceof String ? (String) obj : null;
        if (TextUtils.isEmpty(c3938b.f19941b) || (interfaceC3935d = c3938b.f19940a) == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("license_file");
        if (!TextUtils.isEmpty(strM17284e)) {
            sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
            sb2.append(strM17284e);
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
            sb2.append(str);
        }
        String string = sb2.toString();
        SharedPreferences sharedPreferences = ((C4038a) interfaceC3935d).f20084a;
        return AESECBPKCS5PaddingUtil.decrypt(sharedPreferences != null ? sharedPreferences.getString(string, "") : "", c3938b.f19941b);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: c */
    public final C3940b mo17294c(AuthCore.AuthParam authParam) throws Exception {
        C3937a c3937a = this.f20078b;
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
                map.put("device_id", RSAUtil.encryptToHexStringPub(strM17283d, publicKeyFromPemString));
                if (!TextUtils.isEmpty(str2)) {
                    map.put("function_name", str2);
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
                return ((C3939a) interfaceC3941a).m17299a("/license/device/file", map);
            }
        }
        return null;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: b */
    public final HashMap mo17293b(AbstractC3933b abstractC3933b) {
        JSONObject jSONObject = ((C4035b) abstractC3933b).f19938b;
        JSONArray jSONArrayOptJSONArray = jSONObject == null ? null : jSONObject.optJSONArray("file");
        if (jSONArrayOptJSONArray == null) {
            return new HashMap(0);
        }
        int length = jSONArrayOptJSONArray.length();
        HashMap map = new HashMap(length);
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            String strOptString = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optString("function");
            Integer numValueOf = jSONObjectOptJSONObject == null ? null : Integer.valueOf(jSONObjectOptJSONObject.optInt("status"));
            if (!TextUtils.isEmpty(strOptString) && numValueOf != null) {
                map.put(strOptString, Integer.valueOf(numValueOf.intValue() == 0 ? 0 : 1));
            }
        }
        return map;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: a */
    public final AbstractC3933b mo17287a(String str) {
        return new C4035b(str);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: a */
    public final void mo17290a(AbstractC3933b abstractC3933b) throws BaseLicenseAuthDataStandardProcess.ProcessException {
        C4035b c4035b = (C4035b) abstractC3933b;
        JSONObject jSONObject = c4035b.f19938b;
        JSONArray jSONArrayOptJSONArray = jSONObject == null ? null : jSONObject.optJSONArray("file");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            JSONObject jSONObject2 = c4035b.f19938b;
            JSONArray jSONArrayOptJSONArray2 = jSONObject2 == null ? null : jSONObject2.optJSONArray("errors");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 1) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0);
                Integer numValueOf = jSONObjectOptJSONObject == null ? null : Integer.valueOf(jSONObjectOptJSONObject.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE));
                if (numValueOf == null || numValueOf.intValue() == 0) {
                    return;
                }
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("error_msg") : null;
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = "没有权限";
                }
                throw new BaseLicenseAuthDataStandardProcess.ProcessException(numValueOf.intValue(), strOptString);
            }
        }
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    /* JADX INFO: renamed from: a */
    public final ArrayList mo17288a(int i10, AuthCore.AuthParam authParam, AbstractC3933b abstractC3933b) {
        JSONObject jSONObject = ((C4035b) abstractC3933b).f19938b;
        JSONArray jSONArrayOptJSONArray = jSONObject == null ? null : jSONObject.optJSONArray("file");
        if (jSONArrayOptJSONArray == null) {
            return new ArrayList(0);
        }
        int length = jSONArrayOptJSONArray.length();
        ArrayList arrayList = new ArrayList((length * 2) + 1);
        for (int i11 = 0; i11 < length; i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
            if (jSONObjectOptJSONObject != null) {
                C4034a c4034a = new C4034a(jSONObjectOptJSONObject);
                arrayList.add(new C4039a(i10, authParam, c4034a));
                arrayList.add(new C4040b(i10, authParam, c4034a));
            }
        }
        return arrayList;
    }
}
