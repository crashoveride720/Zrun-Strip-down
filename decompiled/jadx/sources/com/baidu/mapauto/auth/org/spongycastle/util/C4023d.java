package com.baidu.mapauto.auth.org.spongycastle.util;

import java.security.PrivilegedAction;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4023d {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f20066a = 0;

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.d$a */
    public class a implements PrivilegedAction<String> {
        @Override // java.security.PrivilegedAction
        public final String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
        } catch (Exception unused) {
            try {
                String.format("%n", new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m17371a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            cArr[i10] = (char) (bArr[i10] & 255);
        }
        return new String(cArr);
    }
}
