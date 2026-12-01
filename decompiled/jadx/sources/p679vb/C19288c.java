package p679vb;

import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.UIMsg;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.qix.library.command.CommandCode;
import java.nio.ByteBuffer;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p640tb.C18822o1;

/* JADX INFO: renamed from: vb.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C19288c {

    /* JADX INFO: renamed from: a */
    public static final int[] f97444a = {2002, 2000, ScreenUtil.DEFAULT_HEIGHT, 1601, FeatureCodes.ADVANCE_BEAUTY, 1001, 1000, 960, 800, 800, 480, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, 2048};

    /* JADX INFO: renamed from: vb.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f97445a;

        /* JADX INFO: renamed from: b */
        public final int f97446b;

        /* JADX INFO: renamed from: c */
        public final int f97447c;

        /* JADX INFO: renamed from: d */
        public final int f97448d;

        /* JADX INFO: renamed from: e */
        public final int f97449e;

        public b(int i10, int i11, int i12, int i13, int i14) {
            this.f97445a = i10;
            this.f97447c = i11;
            this.f97446b = i12;
            this.f97448d = i13;
            this.f97449e = i14;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m93174a(int i10, C15681b0 c15681b0) {
        c15681b0.m80430L(7);
        byte[] bArrM80439d = c15681b0.m80439d();
        bArrM80439d[0] = CommandCode.COMMAND_TEST_GET_FLASH_RECORD2;
        bArrM80439d[1] = CommandCode.COMMAND_SET_NOTIFY;
        bArrM80439d[2] = -1;
        bArrM80439d[3] = -1;
        bArrM80439d[4] = (byte) ((i10 >> 16) & 255);
        bArrM80439d[5] = (byte) ((i10 >> 8) & 255);
        bArrM80439d[6] = (byte) (i10 & 255);
    }

    /* JADX INFO: renamed from: b */
    public static C18822o1 m93175b(C15681b0 c15681b0, String str, String str2, DrmInitData drmInitData) {
        c15681b0.m80435Q(1);
        return new C18822o1.b().m91462S(str).m91474e0("audio/ac4").m91451H(2).m91475f0(((c15681b0.m80422D() & 32) >> 5) == 1 ? 48000 : 44100).m91456M(drmInitData).m91465V(str2).m91448E();
    }

    /* JADX INFO: renamed from: c */
    public static int m93176c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m93177d(new C15679a0(bArr)).f97449e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX INFO: renamed from: d */
    public static b m93177d(C15679a0 c15679a0) {
        int i10;
        int i11;
        int i12;
        int iM80405h = c15679a0.m80405h(16);
        int iM80405h2 = c15679a0.m80405h(16);
        if (iM80405h2 == 65535) {
            iM80405h2 = c15679a0.m80405h(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i13 = iM80405h2 + i10;
        if (iM80405h == 44097) {
            i13 += 2;
        }
        int i14 = i13;
        int iM80405h3 = c15679a0.m80405h(2);
        if (iM80405h3 == 3) {
            iM80405h3 += m93179f(c15679a0, 2);
        }
        int i15 = iM80405h3;
        int iM80405h4 = c15679a0.m80405h(10);
        if (c15679a0.m80404g() && c15679a0.m80405h(3) > 0) {
            c15679a0.m80415r(2);
        }
        int i16 = 48000;
        if (!c15679a0.m80404g()) {
            i16 = 44100;
        }
        int iM80405h5 = c15679a0.m80405h(4);
        if (i16 != 44100 || iM80405h5 != 13) {
            if (i16 == 48000) {
                int[] iArr = f97444a;
                if (iM80405h5 < iArr.length) {
                    int i17 = iArr[iM80405h5];
                    int i18 = iM80405h4 % 5;
                    if (i18 == 1) {
                        if (iM80405h5 != 3 || iM80405h5 == 8) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (i18 != 2) {
                        if (i18 == 3) {
                            if (iM80405h5 != 3) {
                            }
                            i11 = i17 + 1;
                        } else if (i18 == 4 && (iM80405h5 == 3 || iM80405h5 == 8 || iM80405h5 == 11)) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (iM80405h5 == 8 || iM80405h5 == 11) {
                        i11 = i17 + 1;
                    } else {
                        i12 = i17;
                    }
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            return new b(i15, 2, i16, i14, i12);
        }
        i11 = f97444a[iM80405h5];
        i12 = i11;
        return new b(i15, 2, i16, i14, i12);
    }

    /* JADX INFO: renamed from: e */
    public static int m93178e(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    /* JADX INFO: renamed from: f */
    public static int m93179f(C15679a0 c15679a0, int i10) {
        int i11 = 0;
        while (true) {
            int iM80405h = i11 + c15679a0.m80405h(i10);
            if (!c15679a0.m80404g()) {
                return iM80405h;
            }
            i11 = (iM80405h + 1) << i10;
        }
    }
}
