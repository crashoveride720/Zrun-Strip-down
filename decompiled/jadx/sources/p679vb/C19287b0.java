package p679vb;

import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.p259uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p456ld.C15679a0;
import p640tb.C18822o1;

/* JADX INFO: renamed from: vb.b0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19287b0 {

    /* JADX INFO: renamed from: a */
    public static final int[] f97441a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b */
    public static final int[] f97442b = {-1, 8000, 16000, LogType.UNEXP_KNOWN_REASON, -1, -1, 11025, 22050, 44100, -1, -1, ErrorCode.MSP_ERROR_HTTP_BASE, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c */
    public static final int[] f97443c = {64, 112, 128, 192, 224, 256, 384, 448, 512, ScreenUtil.SCREEN_SIZE_Y_LARGE, LogType.UNEXP_OTHER, 896, 1024, 1152, 1280, 1536, ScreenUtil.DEFAULT_HEIGHT, 2048, 2304, 2560, 2688, 2816, 2823, 2944, FileBrowseManager.f64829y, 3840, 4096, BmLocated.HALF_LEFT_BOTTOM, 7680};

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static int m93167a(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        int i12;
        byte b11;
        boolean z10 = false;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i12 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b11 = bArr[9];
            } else if (b12 != 31) {
                i10 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b10 = bArr[7];
            } else {
                i12 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b11 = bArr[8];
            }
            i11 = (((b11 & 60) >> 2) | i12) + 1;
            z10 = true;
            if (z10) {
                return (i11 * 16) / 14;
            }
            return i11;
        }
        i10 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b10 = bArr[6];
        i11 = (((b10 & 240) >> 4) | i10) + 1;
        if (z10) {
            return (i11 * 16) / 14;
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static C15679a0 m93168b(byte[] bArr) {
        if (bArr[0] == 127) {
            return new C15679a0(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (m93169c(bArrCopyOf)) {
            for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                byte b10 = bArrCopyOf[i10];
                int i11 = i10 + 1;
                bArrCopyOf[i10] = bArrCopyOf[i11];
                bArrCopyOf[i11] = b10;
            }
        }
        C15679a0 c15679a0 = new C15679a0(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C15679a0 c15679a1 = new C15679a0(bArrCopyOf);
            while (c15679a1.m80399b() >= 16) {
                c15679a1.m80415r(2);
                c15679a0.m80403f(c15679a1.m80405h(14), 14);
            }
        }
        c15679a0.m80411n(bArrCopyOf);
        return c15679a0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m93169c(byte[] bArr) {
        byte b10 = bArr[0];
        return b10 == -2 || b10 == -1;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m93170d(int i10) {
        return i10 == 2147385345 || i10 == -25230976 || i10 == 536864768 || i10 == -14745368;
    }

    /* JADX INFO: renamed from: e */
    public static int m93171e(ByteBuffer byteBuffer) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        int iPosition = byteBuffer.position();
        byte b12 = byteBuffer.get(iPosition);
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 7);
            } else if (b12 != 31) {
                i10 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b10 = byteBuffer.get(iPosition + 5);
            } else {
                i10 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 6);
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b10 = byteBuffer.get(iPosition + 4);
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    /* JADX INFO: renamed from: f */
    public static int m93172f(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (bArr[4] & 7) << 4;
                b11 = bArr[7];
            } else if (b12 != 31) {
                i10 = (bArr[4] & 1) << 6;
                b10 = bArr[5];
            } else {
                i10 = (bArr[5] & 7) << 4;
                b11 = bArr[6];
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (bArr[5] & 1) << 6;
        b10 = bArr[4];
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    /* JADX INFO: renamed from: g */
    public static C18822o1 m93173g(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        C15679a0 c15679a0M93168b = m93168b(bArr);
        c15679a0M93168b.m80415r(60);
        int i10 = f97441a[c15679a0M93168b.m80405h(6)];
        int i11 = f97442b[c15679a0M93168b.m80405h(4)];
        int iM80405h = c15679a0M93168b.m80405h(5);
        int[] iArr = f97443c;
        int i12 = iM80405h >= iArr.length ? -1 : (iArr[iM80405h] * 1000) / 2;
        c15679a0M93168b.m80415r(10);
        return new C18822o1.b().m91462S(str).m91474e0("audio/vnd.dts").m91450G(i12).m91451H(i10 + (c15679a0M93168b.m80405h(2) > 0 ? 1 : 0)).m91475f0(i11).m91456M(drmInitData).m91465V(str2).m91448E();
    }
}
