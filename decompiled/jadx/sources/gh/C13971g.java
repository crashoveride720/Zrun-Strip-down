package gh;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.p259uc.crashsdk.export.ExitType;
import java.util.Arrays;
import java.util.Map;
import okhttp3.internal.http.StatusLine;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C13971g extends AbstractC13982r {

    /* JADX INFO: renamed from: c */
    public static final char[] f77416c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* JADX INFO: renamed from: d */
    public static final int[] f77417d;

    /* JADX INFO: renamed from: e */
    public static final int f77418e;

    /* JADX INFO: renamed from: a */
    public final StringBuilder f77419a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    public final int[] f77420b = new int[6];

    static {
        int[] iArr = {BNMapObserver.EventMapView.EVENT_CLICKED_FAV_POI_LAYER, 328, 324, 322, 296, 292, 290, 336, BNMapObserver.EventMapView.EVENT_MAP_ZOOM_UPDATE, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, StatusLine.HTTP_PERM_REDIRECT, 282, 344, 332, 326, 300, BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA, 350};
        f77417d = iArr;
        f77418e = iArr[47];
    }

    /* JADX INFO: renamed from: h */
    public static void m73816h(CharSequence charSequence) throws C17669d {
        int length = charSequence.length();
        m73817i(charSequence, length - 2, 20);
        m73817i(charSequence, length - 1, 15);
    }

    /* JADX INFO: renamed from: i */
    public static void m73817i(CharSequence charSequence, int i10, int i11) throws C17669d {
        int iIndexOf = 0;
        int i12 = 1;
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i13)) * i12;
            i12++;
            if (i12 > i11) {
                i12 = 1;
            }
        }
        if (charSequence.charAt(i10) != f77416c[iIndexOf % 47]) {
            throw C17669d.m86235a();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX INFO: renamed from: j */
    private static String m73818j(CharSequence charSequence) throws C17673h {
        int i10;
        char c10;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i11 >= length - 1) {
                    throw C17673h.m86239a();
                }
                i11++;
                char cCharAt2 = charSequence.charAt(i11);
                switch (cCharAt) {
                    case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw C17673h.m86239a();
                        }
                        i10 = cCharAt2 - '@';
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                    case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                            i10 = cCharAt2 - '&';
                        } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                            i10 = cCharAt2 - 11;
                        } else if (cCharAt2 < 'K' || cCharAt2 > 'O') {
                            if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                                i10 = cCharAt2 + '+';
                            } else if (cCharAt2 == 'U') {
                                c10 = 0;
                            } else if (cCharAt2 == 'V') {
                                c10 = '@';
                            } else if (cCharAt2 == 'W') {
                                c10 = '`';
                            } else {
                                if (cCharAt2 < 'X' || cCharAt2 > 'Z') {
                                    throw C17673h.m86239a();
                                }
                                c10 = 127;
                            }
                            sb2.append(c10);
                        } else {
                            i10 = cCharAt2 + 16;
                        }
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                    case RGLaneInfoModel.DEFAULT_ERROR_ID /* 99 */:
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                            i10 = cCharAt2 - ' ';
                            c10 = (char) i10;
                        } else {
                            if (cCharAt2 != 'Z') {
                                throw C17673h.m86239a();
                            }
                            c10 = ':';
                        }
                        sb2.append(c10);
                        break;
                    case 'd':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw C17673h.m86239a();
                        }
                        i10 = cCharAt2 + ' ';
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                    default:
                        c10 = 0;
                        sb2.append(c10);
                        break;
                }
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: l */
    private static char m73819l(int i10) throws C17678m {
        int i11 = 0;
        while (true) {
            int[] iArr = f77417d;
            if (i11 >= iArr.length) {
                throw C17678m.m86252a();
            }
            if (iArr[i11] == i10) {
                return f77416c[i11];
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m73820m(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int iRound = Math.round((iArr[i13] * 9.0f) / i10);
            if (iRound <= 0 || iRound > 4) {
                return -1;
            }
            if ((i13 & 1) == 0) {
                for (int i14 = 0; i14 < iRound; i14++) {
                    i12 = (i12 << 1) | 1;
                }
            } else {
                i12 <<= iRound;
            }
        }
        return i12;
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        int[] iArrM73821k = m73821k(c20164a);
        int iM95403j = c20164a.m95403j(iArrM73821k[1]);
        int iM95405l = c20164a.m95405l();
        int[] iArr = this.f77420b;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f77419a;
        sb2.setLength(0);
        while (true) {
            AbstractC13982r.m73837f(c20164a, iM95403j, iArr);
            int iM73820m = m73820m(iArr);
            if (iM73820m < 0) {
                throw C17678m.m86252a();
            }
            char cM73819l = m73819l(iM73820m);
            sb2.append(cM73819l);
            int i11 = iM95403j;
            for (int i12 : iArr) {
                i11 += i12;
            }
            int iM95403j2 = c20164a.m95403j(i11);
            if (cM73819l == '*') {
                sb2.deleteCharAt(sb2.length() - 1);
                int i13 = 0;
                for (int i14 : iArr) {
                    i13 += i14;
                }
                if (iM95403j2 == iM95405l || !c20164a.m95401h(iM95403j2)) {
                    throw C17678m.m86252a();
                }
                if (sb2.length() < 2) {
                    throw C17678m.m86252a();
                }
                m73816h(sb2);
                sb2.setLength(sb2.length() - 2);
                float f10 = i10;
                return new C17683r(m73818j(sb2), null, new C17685t[]{new C17685t((iArrM73821k[1] + iArrM73821k[0]) / 2.0f, f10), new C17685t(iM95403j + (i13 / 2.0f), f10)}, EnumC17666a.CODE_93);
            }
            iM95403j = iM95403j2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final int[] m73821k(C20164a c20164a) throws C17678m {
        int iM95405l = c20164a.m95405l();
        int iM95403j = c20164a.m95403j(0);
        Arrays.fill(this.f77420b, 0);
        int[] iArr = this.f77420b;
        int length = iArr.length;
        boolean z10 = false;
        int i10 = 0;
        int i11 = iM95403j;
        while (iM95403j < iM95405l) {
            if (c20164a.m95401h(iM95403j) != z10) {
                iArr[i10] = iArr[i10] + 1;
            } else {
                if (i10 != length - 1) {
                    i10++;
                } else {
                    if (m73820m(iArr) == f77418e) {
                        return new int[]{i11, iM95403j};
                    }
                    i11 += iArr[0] + iArr[1];
                    int i12 = i10 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i12);
                    iArr[i12] = 0;
                    iArr[i10] = 0;
                    i10--;
                }
                iArr[i10] = 1;
                z10 = !z10;
            }
            iM95403j++;
        }
        throw C17678m.m86252a();
    }
}
