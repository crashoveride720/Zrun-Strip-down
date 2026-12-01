package com.baidu.platform.comapi.license;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface ILicenseAuthManagerListener {
    void onError(String str, String str2, int i10, int i11, String str3);

    void onSuccess(String str, String str2, int i10, Map<String, Integer> map);
}
