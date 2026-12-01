package p679vb;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.LogType;
import com.umeng.commonsdk.statistics.UMErrorCode;
import p456ld.C15679a0;
import p456ld.C15710s;
import p640tb.C18798j2;

/* JADX INFO: renamed from: vb.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C19284a {

    /* JADX INFO: renamed from: a */
    public static final int[] f97412a = {96000, 88200, 64000, 48000, 44100, LogType.UNEXP_KNOWN_REASON, 24000, 22050, 16000, ErrorCode.MSP_ERROR_HTTP_BASE, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    public static final int[] f97413b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: vb.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f97414a;

        /* JADX INFO: renamed from: b */
        public final int f97415b;

        /* JADX INFO: renamed from: c */
        public final String f97416c;

        public b(int i10, int i11, String str) {
            this.f97414a = i10;
            this.f97415b = i11;
            this.f97416c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m93138a(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & UMErrorCode.E_UM_BE_NOT_MAINPROCESS))};
    }

    /* JADX INFO: renamed from: b */
    public static int m93139b(C15679a0 c15679a0) {
        int iM80405h = c15679a0.m80405h(5);
        return iM80405h == 31 ? c15679a0.m80405h(6) + 32 : iM80405h;
    }

    /* JADX INFO: renamed from: c */
    public static int m93140c(C15679a0 c15679a0) throws C18798j2 {
        int iM80405h = c15679a0.m80405h(4);
        if (iM80405h == 15) {
            return c15679a0.m80405h(24);
        }
        if (iM80405h < 13) {
            return f97412a[iM80405h];
        }
        throw C18798j2.m91184a(null, null);
    }

    /* JADX INFO: renamed from: d */
    public static b m93141d(C15679a0 c15679a0, boolean z10) throws C18798j2 {
        int iM93139b = m93139b(c15679a0);
        int iM93140c = m93140c(c15679a0);
        int iM80405h = c15679a0.m80405h(4);
        StringBuilder sb2 = new StringBuilder(19);
        sb2.append("mp4a.40.");
        sb2.append(iM93139b);
        String string = sb2.toString();
        if (iM93139b == 5 || iM93139b == 29) {
            iM93140c = m93140c(c15679a0);
            iM93139b = m93139b(c15679a0);
            if (iM93139b == 22) {
                iM80405h = c15679a0.m80405h(4);
            }
        }
        if (z10) {
            if (iM93139b != 1 && iM93139b != 2 && iM93139b != 3 && iM93139b != 4 && iM93139b != 6 && iM93139b != 7 && iM93139b != 17) {
                switch (iM93139b) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(42);
                        sb3.append("Unsupported audio object type: ");
                        sb3.append(iM93139b);
                        throw C18798j2.m91186c(sb3.toString());
                }
            }
            m93143f(c15679a0, iM93139b, iM80405h);
            switch (iM93139b) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM80405h2 = c15679a0.m80405h(2);
                    if (iM80405h2 == 2 || iM80405h2 == 3) {
                        StringBuilder sb4 = new StringBuilder(33);
                        sb4.append("Unsupported epConfig: ");
                        sb4.append(iM80405h2);
                        throw C18798j2.m91186c(sb4.toString());
                    }
                    break;
            }
        }
        int i10 = f97413b[iM80405h];
        if (i10 != -1) {
            return new b(iM93140c, i10, string);
        }
        throw C18798j2.m91184a(null, null);
    }

    /* JADX INFO: renamed from: e */
    public static b m93142e(byte[] bArr) throws C18798j2 {
        return m93141d(new C15679a0(bArr), false);
    }

    /* JADX INFO: renamed from: f */
    public static void m93143f(C15679a0 c15679a0, int i10, int i11) {
        if (c15679a0.m80404g()) {
            C15710s.m80717i("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c15679a0.m80404g()) {
            c15679a0.m80415r(14);
        }
        boolean zM80404g = c15679a0.m80404g();
        if (i11 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i10 == 6 || i10 == 20) {
            c15679a0.m80415r(3);
        }
        if (zM80404g) {
            if (i10 == 22) {
                c15679a0.m80415r(16);
            }
            if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                c15679a0.m80415r(3);
            }
            c15679a0.m80415r(1);
        }
    }
}
