package com.baidu.mapauto.auth.constant;

/* JADX INFO: loaded from: classes2.dex */
public final class FunctionStatus {
    public static final int STATUS_HAVE_AUTH = 0;
    public static final int STATUS_NOT_AUTH = 1;

    public static String getStatusDesc(int i10) {
        if (i10 == 0) {
            return "有权限";
        }
        if (i10 == 1) {
            return "没有权限";
        }
        throw new UnsupportedOperationException();
    }
}
