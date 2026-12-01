package com.baidu.p055ar.auth;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public interface IAuthenticator {
    void init(Context context, byte[] bArr);

    void init(Context context, byte[] bArr, IAuthenticateCallback iAuthenticateCallback);

    void release();
}
