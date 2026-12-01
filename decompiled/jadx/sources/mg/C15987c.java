package mg;

import com.baidu.p055ar.camera.CameraManager;
import com.baidu.p057b.p058a.C3531m;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.jieli.jl_rcsp.constant.Command;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.math.RoundingMode;
import ng.C16475f;
import okhttp3.internal.http2.Http2Connection;
import p416jg.C14892o;
import p643tp.C18913a;

/* JADX INFO: renamed from: mg.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C15987c {

    /* JADX INFO: renamed from: a */
    public static final byte[] f84661a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    public static final int[] f84662b = {1, 10, 100, 1000, 10000, ComplexPt.TEN_THOUSAND, CrashStatKey.STATS_REPORT_FINISHED, 10000000, 100000000, Http2Connection.DEGRADED_PONG_TIMEOUT_NS};

    /* JADX INFO: renamed from: c */
    public static final int[] f84663c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: d */
    public static final int[] f84664d = {1, 1, 2, 6, 24, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, CameraManager.DEFAULTHEIGHT, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* JADX INFO: renamed from: e */
    public static int[] f84665e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, Command.CMD_ADV_GET_INFO, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* JADX INFO: renamed from: mg.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f84666a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f84666a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84666a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84666a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84666a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f84666a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f84666a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f84666a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f84666a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81615a(int i10, int i11) {
        long j10 = ((long) i10) + ((long) i11);
        int i12 = (int) j10;
        C15989e.m81623b(j10 == ((long) i12), "checkedAdd", i10, i11);
        return i12;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: b */
    public static int m81616b(int i10, int i11, RoundingMode roundingMode) {
        C14892o.m77294l(roundingMode);
        if (i11 == 0) {
            C18913a.m91905a("/ by zero");
            return 0;
        }
        int i12 = i10 / i11;
        int i13 = i10 - (i11 * i12);
        if (i13 == 0) {
            return i12;
        }
        int i14 = ((i10 ^ i11) >> 31) | 1;
        switch (a.f84666a[roundingMode.ordinal()]) {
            case 1:
                C15989e.m81627f(i13 == 0);
                return i12;
            case 2:
                return i12;
            case 3:
                if (i14 >= 0) {
                    return i12;
                }
                return i12 + i14;
            case 4:
                return i12 + i14;
            case 5:
                if (i14 <= 0) {
                    return i12;
                }
                return i12 + i14;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i13);
                int iAbs2 = iAbs - (Math.abs(i11) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i12 & 1) != 0))) {
                            return i12;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i12;
                }
                return i12 + i14;
            default:
                C3531m.m15300a();
                return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m81617c(int i10, int i11) {
        return C16475f.m82790m(((long) i10) * ((long) i11));
    }
}
