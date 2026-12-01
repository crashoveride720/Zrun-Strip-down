package org.bouncycastle.pqc.crypto.qtesla;

import com.baidu.p055ar.C3091e0;

/* JADX INFO: loaded from: classes5.dex */
public class QTESLASecurityCategory {
    public static final int PROVABLY_SECURE_I = 5;
    public static final int PROVABLY_SECURE_III = 6;

    private QTESLASecurityCategory() {
    }

    public static String getName(int i10) {
        if (i10 == 5) {
            return "qTESLA-p-I";
        }
        if (i10 == 6) {
            return "qTESLA-p-III";
        }
        C3091e0.m13616a("unknown security category: ", i10);
        return null;
    }

    public static int getPrivateSize(int i10) {
        if (i10 == 5) {
            return 5224;
        }
        if (i10 == 6) {
            return 12392;
        }
        C3091e0.m13616a("unknown security category: ", i10);
        return 0;
    }

    public static int getPublicSize(int i10) {
        if (i10 == 5) {
            return 14880;
        }
        if (i10 == 6) {
            return 38432;
        }
        C3091e0.m13616a("unknown security category: ", i10);
        return 0;
    }

    public static int getSignatureSize(int i10) {
        if (i10 == 5) {
            return 2592;
        }
        if (i10 == 6) {
            return 5664;
        }
        C3091e0.m13616a("unknown security category: ", i10);
        return 0;
    }

    public static void validate(int i10) {
        if (i10 == 5 || i10 == 6) {
            return;
        }
        C3091e0.m13616a("unknown security category: ", i10);
    }
}
