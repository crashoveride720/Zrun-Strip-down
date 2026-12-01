package com.baidu.mapauto.auth;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ILicenseAuthListener {
    void onError(int i10, String str);

    void onSuccess(Map<String, Integer> map);
}
