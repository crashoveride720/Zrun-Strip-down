package gh;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.platform.comapi.UIMsg;
import com.jieli.jl_rcsp.constant.Command;
import java.util.Arrays;
import java.util.Map;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C13969e extends AbstractC13982r {

    /* JADX INFO: renamed from: e */
    public static final int[] f77411e = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, BNMapObserver.EventMapView.EVENT_CLICKED_POI_BKG_LAYER, 73, 328, 25, 280, 88, 13, 268, 76, 28, BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN, 67, 322, 19, BNMapObserver.EventMapView.EVENT_MAP_ZOOM_UPDATE, 82, 7, BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER, 70, 22, 385, Command.CMD_ADV_GET_INFO, 448, 145, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, 208, 133, 388, 196, 168, 162, 138, 42};

    /* JADX INFO: renamed from: a */
    public final boolean f77412a;

    /* JADX INFO: renamed from: b */
    public final boolean f77413b;

    /* JADX INFO: renamed from: c */
    public final StringBuilder f77414c;

    /* JADX INFO: renamed from: d */
    public final int[] f77415d;

    public C13969e(boolean z10, boolean z11) {
        this.f77412a = z10;
        this.f77413b = z11;
        this.f77414c = new StringBuilder(20);
        this.f77415d = new int[9];
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX INFO: renamed from: h */
    public static String m73810h(CharSequence charSequence) throws C17673h {
        int i10;
        char c10;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == '+' || cCharAt == '$' || cCharAt == '%' || cCharAt == '/') {
                i11++;
                char cCharAt2 = charSequence.charAt(i11);
                if (cCharAt != '$') {
                    if (cCharAt != '%') {
                        if (cCharAt != '+') {
                            if (cCharAt != '/') {
                                c10 = 0;
                            } else if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                i10 = cCharAt2 - ' ';
                            } else {
                                if (cCharAt2 != 'Z') {
                                    throw C17673h.m86239a();
                                }
                                c10 = ':';
                            }
                        } else {
                            if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                                throw C17673h.m86239a();
                            }
                            i10 = cCharAt2 + ' ';
                        }
                    } else if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                        i10 = cCharAt2 - '&';
                    } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                        i10 = cCharAt2 - 11;
                    } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                        i10 = cCharAt2 + 16;
                    } else if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                        i10 = cCharAt2 + '+';
                    } else if (cCharAt2 == 'U') {
                        c10 = 0;
                    } else if (cCharAt2 == 'V') {
                        c10 = '@';
                    } else if (cCharAt2 == 'W') {
                        c10 = '`';
                    } else {
                        if (cCharAt2 != 'X' && cCharAt2 != 'Y' && cCharAt2 != 'Z') {
                            throw C17673h.m86239a();
                        }
                        c10 = 127;
                    }
                    sb2.append(c10);
                } else {
                    if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                        throw C17673h.m86239a();
                    }
                    i10 = cCharAt2 - '@';
                }
                c10 = (char) i10;
                sb2.append(c10);
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public static int[] m73811i(C20164a c20164a, int[] iArr) throws C17678m {
        int iM95405l = c20164a.m95405l();
        int iM95403j = c20164a.m95403j(0);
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
                    if (m73813k(iArr) == 148 && c20164a.m95407n(Math.max(0, i11 - ((iM95403j - i11) / 2)), i11, false)) {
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

    /* JADX INFO: renamed from: j */
    public static char m73812j(int i10) throws C17678m {
        int i11 = 0;
        while (true) {
            int[] iArr = f77411e;
            if (i11 >= iArr.length) {
                if (i10 == 148) {
                    return '*';
                }
                throw C17678m.m86252a();
            }
            if (iArr[i11] == i10) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i11);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m73813k(int[] iArr) {
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            int i11 = Integer.MAX_VALUE;
            for (int i12 : iArr) {
                if (i12 < i11 && i12 > i10) {
                    i11 = i12;
                }
            }
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = iArr[i16];
                if (i17 > i11) {
                    i14 |= 1 << ((length - 1) - i16);
                    i13++;
                    i15 += i17;
                }
            }
            if (i13 == 3) {
                for (int i18 = 0; i18 < length && i13 > 0; i18++) {
                    int i19 = iArr[i18];
                    if (i19 > i11) {
                        i13--;
                        if ((i19 << 1) >= i15) {
                            return -1;
                        }
                    }
                }
                return i14;
            }
            if (i13 <= 3) {
                return -1;
            }
            i10 = i11;
        }
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        int[] iArr = this.f77415d;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f77414c;
        sb2.setLength(0);
        int[] iArrM73811i = m73811i(c20164a, iArr);
        int iM95403j = c20164a.m95403j(iArrM73811i[1]);
        int iM95405l = c20164a.m95405l();
        while (true) {
            AbstractC13982r.m73837f(c20164a, iM95403j, iArr);
            int iM73813k = m73813k(iArr);
            if (iM73813k < 0) {
                throw C17678m.m86252a();
            }
            char cM73812j = m73812j(iM73813k);
            sb2.append(cM73812j);
            int i11 = iM95403j;
            for (int i12 : iArr) {
                i11 += i12;
            }
            int iM95403j2 = c20164a.m95403j(i11);
            if (cM73812j == '*') {
                sb2.setLength(sb2.length() - 1);
                int i13 = 0;
                for (int i14 : iArr) {
                    i13 += i14;
                }
                int i15 = (iM95403j2 - iM95403j) - i13;
                if (iM95403j2 != iM95405l && (i15 << 1) < i13) {
                    throw C17678m.m86252a();
                }
                if (this.f77412a) {
                    int length = sb2.length() - 1;
                    int iIndexOf = 0;
                    for (int i16 = 0; i16 < length; i16++) {
                        iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f77414c.charAt(i16));
                    }
                    if (sb2.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                        throw C17669d.m86235a();
                    }
                    sb2.setLength(length);
                }
                if (sb2.length() == 0) {
                    throw C17678m.m86252a();
                }
                float f10 = i10;
                return new C17683r(this.f77413b ? m73810h(sb2) : sb2.toString(), null, new C17685t[]{new C17685t((iArrM73811i[1] + iArrM73811i[0]) / 2.0f, f10), new C17685t(iM95403j + (i13 / 2.0f), f10)}, EnumC17666a.CODE_39);
            }
            iM95403j = iM95403j2;
        }
    }

    public C13969e(boolean z10) {
        this(z10, false);
    }

    public C13969e() {
        this(false);
    }
}
