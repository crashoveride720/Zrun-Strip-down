package com.baidu.p055ar.auth;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IAuthenticateCallback {
    void onAvailFeaturesChanged(List<Integer> list);

    void onFeatureRejected(int i10);

    void onResult(boolean z10, List<Integer> list);
}
