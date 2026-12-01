package com.google.android.gms.internal.ads;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.LogType;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.y4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9663y4 {

    /* JADX INFO: renamed from: a */
    public static final int[] f60077a = {96000, 88200, 64000, 48000, 44100, LogType.UNEXP_KNOWN_REASON, 24000, 22050, 16000, ErrorCode.MSP_ERROR_HTTP_BASE, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    public static final int[] f60078b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: a */
    public static C9626x4 m58121a(byte[] bArr) throws C8896dj {
        return m58122b(new gl2(bArr, bArr.length), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c9, code lost:
    
        if (r11 != 3) goto L58;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9626x4 m58122b(gl2 gl2Var, boolean z10) throws C8896dj {
        int i10;
        int iM58123c = m58123c(gl2Var);
        int iM58124d = m58124d(gl2Var);
        int iM49766j = gl2Var.m49766j(4);
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM58123c).length() + 8);
        sb2.append("mp4a.40.");
        sb2.append(iM58123c);
        String string = sb2.toString();
        if (iM58123c == 5 || iM58123c == 29) {
            iM58124d = m58124d(gl2Var);
            iM58123c = m58123c(gl2Var);
            if (iM58123c == 22) {
                iM49766j = gl2Var.m49766j(4);
            }
        }
        if (z10) {
            int i11 = 3;
            if (iM58123c != 1 && iM58123c != 2 && iM58123c != 3 && iM58123c != 4 && iM58123c != 6 && iM58123c != 7 && iM58123c != 17) {
                switch (iM58123c) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(String.valueOf(iM58123c).length() + 31);
                        sb3.append("Unsupported audio object type: ");
                        sb3.append(iM58123c);
                        throw C8896dj.m48238c(sb3.toString());
                }
            }
            if (gl2Var.m49765i()) {
                t82.m56035c("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (gl2Var.m49765i()) {
                gl2Var.m49764h(14);
            }
            boolean zM49765i = gl2Var.m49765i();
            if (iM49766j == 0) {
                throw new UnsupportedOperationException();
            }
            if (iM58123c == 6) {
                gl2Var.m49764h(3);
            } else if (iM58123c == 20) {
                iM58123c = 20;
                gl2Var.m49764h(3);
            }
            if (zM49765i) {
                if (iM58123c == 22) {
                    gl2Var.m49764h(16);
                    i10 = 22;
                } else {
                    i10 = iM58123c;
                }
                if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                    gl2Var.m49764h(3);
                }
                gl2Var.m49764h(1);
            }
            switch (iM58123c) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM49766j2 = gl2Var.m49766j(2);
                    if (iM49766j2 == 2) {
                        i11 = iM49766j2;
                    }
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i11).length() + 22);
                    sb4.append("Unsupported epConfig: ");
                    sb4.append(i11);
                    throw C8896dj.m48238c(sb4.toString());
            }
        }
        int i12 = f60078b[iM49766j];
        if (i12 != -1) {
            return new C9626x4(iM58124d, i12, string, null);
        }
        throw C8896dj.m48237b(null, null);
    }

    /* JADX INFO: renamed from: c */
    public static int m58123c(gl2 gl2Var) {
        int iM49766j = gl2Var.m49766j(5);
        return iM49766j == 31 ? gl2Var.m49766j(6) + 32 : iM49766j;
    }

    /* JADX INFO: renamed from: d */
    public static int m58124d(gl2 gl2Var) throws C8896dj {
        int iM49766j = gl2Var.m49766j(4);
        if (iM49766j == 15) {
            if (gl2Var.m49759c() >= 24) {
                return gl2Var.m49766j(24);
            }
            throw C8896dj.m48237b("AAC header insufficient data", null);
        }
        if (iM49766j < 13) {
            return f60077a[iM49766j];
        }
        throw C8896dj.m48237b("AAC header wrong Sampling Frequency Index", null);
    }
}
