package com.baidu.platform.util;

import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.platform.util.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7959a implements ParamBuilder<C7959a> {

    /* JADX INFO: renamed from: a */
    protected Map<String, String> f38431a;

    /* JADX INFO: renamed from: a */
    public String m42676a() {
        Map<String, String> map = this.f38431a;
        if (map == null || map.isEmpty()) {
            return null;
        }
        String str = new String();
        int i10 = 0;
        for (String str2 : this.f38431a.keySet()) {
            String strEncodeUrlParamsValue = AppMD5.encodeUrlParamsValue(this.f38431a.get(str2));
            str = i10 == 0 ? str + str2 + "=" + strEncodeUrlParamsValue : str + "&" + str2 + "=" + strEncodeUrlParamsValue;
            i10++;
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public C7959a m42675a(String str, String str2) {
        if (this.f38431a == null) {
            this.f38431a = new LinkedHashMap();
        }
        this.f38431a.put(str, str2);
        return this;
    }
}
