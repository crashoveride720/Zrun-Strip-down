package com.baidu.platform.comapi.longlink;

/* JADX INFO: loaded from: classes3.dex */
public class BNLongLink {

    /* JADX INFO: renamed from: a */
    private static BNLongLinkInitCallBack f36729a;

    public static void initLongLink() {
        BNLongLinkInitCallBack bNLongLinkInitCallBack = f36729a;
        if (bNLongLinkInitCallBack != null) {
            bNLongLinkInitCallBack.onLongLinkInit();
        }
    }

    public static void registerLongLinkInitCallBack(BNLongLinkInitCallBack bNLongLinkInitCallBack) {
        f36729a = bNLongLinkInitCallBack;
    }

    public static void unRegisterLongLinkInitCallBack(BNLongLinkInitCallBack bNLongLinkInitCallBack) {
        f36729a = bNLongLinkInitCallBack;
    }
}
