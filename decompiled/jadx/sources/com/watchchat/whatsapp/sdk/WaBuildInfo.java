package com.watchchat.whatsapp.sdk;

/* JADX INFO: loaded from: classes5.dex */
public final class WaBuildInfo {
    public final String sdkVersion = "1.0.5";
    public final String sourceCommit = BuildConfig.WATCHCHAT_SOURCE_COMMIT;
    public final String nativeProtocol = "native-auth-v4";

    public static WaBuildInfo current() {
        return new WaBuildInfo();
    }
}
