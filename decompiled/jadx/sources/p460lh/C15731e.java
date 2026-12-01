package p460lh;

import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kh.C15411c;
import p580qg.C17673h;
import p732xg.C20168e;
import p732xg.EnumC20167d;

/* JADX INFO: renamed from: lh.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C15731e {

    /* JADX INFO: renamed from: a */
    public static final char[] f83952a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* JADX INFO: renamed from: b */
    public static final char[] f83953b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* JADX INFO: renamed from: c */
    public static final BigInteger[] f83954c;

    /* JADX INFO: renamed from: lh.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f83955a;

        static {
            int[] iArr = new int[b.values().length];
            f83955a = iArr;
            try {
                iArr[b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83955a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f83955a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f83955a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f83955a[b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f83955a[b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: lh.e$b */
    public enum b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f83954c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i10 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f83954c;
            if (i10 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i10] = bigIntegerArr2[i10 - 1].multiply(bigIntegerValueOf);
            i10++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x0089. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x008c. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:31:0x0075 for B:36:0x0089 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:31:0x0075 for B:37:0x008c already processed. Defaulting to fallback option. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: a */
    public static int m80810a(int r19, int[] r20, java.nio.charset.Charset r21, int r22, java.lang.StringBuilder r23) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p460lh.C15731e.m80810a(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX INFO: renamed from: b */
    public static C20168e m80811b(int[] iArr, String str) throws C17673h {
        int iM80816g;
        StringBuilder sb2 = new StringBuilder(iArr.length << 1);
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i10 = iArr[1];
        C15411c c15411c = new C15411c();
        int i11 = 2;
        while (i11 < iArr[0]) {
            if (i10 != 913) {
                switch (i10) {
                    case BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE /* 900 */:
                        iM80816g = m80816g(iArr, i11, sb2);
                        break;
                    case 901:
                        iM80816g = m80810a(i10, iArr, charsetForName, i11, sb2);
                        break;
                    case 902:
                        iM80816g = m80815f(iArr, i11, sb2);
                        break;
                    default:
                        switch (i10) {
                            case 922:
                            case 923:
                                throw C17673h.m86239a();
                            case 924:
                                iM80816g = m80810a(i10, iArr, charsetForName, i11, sb2);
                                break;
                            case 925:
                                iM80816g = i11 + 1;
                                break;
                            case 926:
                                iM80816g = i11 + 2;
                                break;
                            case 927:
                                iM80816g = i11 + 1;
                                charsetForName = Charset.forName(EnumC20167d.m95434b(iArr[i11]).name());
                                break;
                            case 928:
                                iM80816g = m80813d(iArr, i11, c15411c);
                                break;
                            default:
                                iM80816g = m80816g(iArr, i11 - 1, sb2);
                                break;
                        }
                        break;
                }
            } else {
                iM80816g = i11 + 1;
                sb2.append((char) iArr[i11]);
            }
            if (iM80816g >= iArr.length) {
                throw C17673h.m86239a();
            }
            i11 = iM80816g + 1;
            i10 = iArr[iM80816g];
        }
        if (sb2.length() == 0) {
            throw C17673h.m86239a();
        }
        C20168e c20168e = new C20168e(null, sb2.toString(), null, str);
        c20168e.m95448m(c15411c);
        return c20168e;
    }

    /* JADX INFO: renamed from: c */
    public static String m80812c(int[] iArr, int i10) throws C17673h {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i11 = 0; i11 < i10; i11++) {
            bigIntegerAdd = bigIntegerAdd.add(f83954c[(i10 - i11) - 1].multiply(BigInteger.valueOf(iArr[i11])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw C17673h.m86239a();
    }

    /* JADX INFO: renamed from: d */
    public static int m80813d(int[] iArr, int i10, C15411c c15411c) throws C17673h {
        if (i10 + 2 > iArr[0]) {
            throw C17673h.m86239a();
        }
        int[] iArr2 = new int[2];
        int i11 = 0;
        while (i11 < 2) {
            iArr2[i11] = iArr[i10];
            i11++;
            i10++;
        }
        c15411c.m79775j(Integer.parseInt(m80812c(iArr2, 2)));
        StringBuilder sb2 = new StringBuilder();
        int iM80816g = m80816g(iArr, i10, sb2);
        c15411c.m79769d(sb2.toString());
        int i12 = iArr[iM80816g] == 923 ? iM80816g + 1 : -1;
        while (iM80816g < iArr[0]) {
            int i13 = iArr[iM80816g];
            if (i13 == 922) {
                iM80816g++;
                c15411c.m79772g(true);
            } else {
                if (i13 != 923) {
                    throw C17673h.m86239a();
                }
                switch (iArr[iM80816g + 1]) {
                    case 0:
                        StringBuilder sb3 = new StringBuilder();
                        iM80816g = m80816g(iArr, iM80816g + 2, sb3);
                        c15411c.m79770e(sb3.toString());
                        break;
                    case 1:
                        StringBuilder sb4 = new StringBuilder();
                        iM80816g = m80815f(iArr, iM80816g + 2, sb4);
                        c15411c.m79774i(Integer.parseInt(sb4.toString()));
                        break;
                    case 2:
                        StringBuilder sb5 = new StringBuilder();
                        iM80816g = m80815f(iArr, iM80816g + 2, sb5);
                        c15411c.m79777l(Long.parseLong(sb5.toString()));
                        break;
                    case 3:
                        StringBuilder sb6 = new StringBuilder();
                        iM80816g = m80816g(iArr, iM80816g + 2, sb6);
                        c15411c.m79776k(sb6.toString());
                        break;
                    case 4:
                        StringBuilder sb7 = new StringBuilder();
                        iM80816g = m80816g(iArr, iM80816g + 2, sb7);
                        c15411c.m79767b(sb7.toString());
                        break;
                    case 5:
                        StringBuilder sb8 = new StringBuilder();
                        iM80816g = m80815f(iArr, iM80816g + 2, sb8);
                        c15411c.m79771f(Long.parseLong(sb8.toString()));
                        break;
                    case 6:
                        StringBuilder sb9 = new StringBuilder();
                        iM80816g = m80815f(iArr, iM80816g + 2, sb9);
                        c15411c.m79768c(Integer.parseInt(sb9.toString()));
                        break;
                    default:
                        throw C17673h.m86239a();
                }
            }
        }
        if (i12 != -1) {
            int i14 = iM80816g - i12;
            if (c15411c.m79766a()) {
                i14--;
            }
            c15411c.m79773h(Arrays.copyOfRange(iArr, i12, i14 + i12));
        }
        return iM80816g;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX INFO: renamed from: e */
    public static void m80814e(int[] iArr, int[] iArr2, int i10, StringBuilder sb2) {
        b bVar;
        int i11;
        b bVar2 = b.ALPHA;
        b bVar3 = bVar2;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = iArr[i12];
            char c10 = ' ';
            switch (a.f83955a[bVar2.ordinal()]) {
                case 1:
                    if (i13 < 26) {
                        i11 = i13 + 65;
                        c10 = (char) i11;
                    } else {
                        if (i13 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i13 != 913) {
                            switch (i13) {
                                case 27:
                                    bVar2 = b.LOWER;
                                    break;
                                case 28:
                                    bVar2 = b.MIXED;
                                    break;
                                case 29:
                                    bVar = b.PUNCT_SHIFT;
                                    b bVar4 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar4;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 2:
                    if (i13 < 26) {
                        i11 = i13 + 97;
                        c10 = (char) i11;
                    } else {
                        if (i13 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i13 != 913) {
                            switch (i13) {
                                case 27:
                                    bVar = b.ALPHA_SHIFT;
                                    b bVar5 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar5;
                                    break;
                                case 28:
                                    bVar2 = b.MIXED;
                                    break;
                                case 29:
                                    bVar = b.PUNCT_SHIFT;
                                    b bVar6 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar6;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 3:
                    if (i13 < 25) {
                        c10 = f83953b[i13];
                    } else if (i13 == 900) {
                        bVar2 = b.ALPHA;
                        c10 = 0;
                    } else {
                        if (i13 != 913) {
                            switch (i13) {
                                case 25:
                                    bVar2 = b.PUNCT;
                                    break;
                                case 27:
                                    bVar2 = b.LOWER;
                                    break;
                                case 28:
                                    bVar2 = b.ALPHA;
                                    break;
                                case 29:
                                    bVar = b.PUNCT_SHIFT;
                                    b bVar7 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar7;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 4:
                    if (i13 < 29) {
                        c10 = f83952a[i13];
                    } else {
                        if (i13 == 29 || i13 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i13 == 913) {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 5:
                    if (i13 < 26) {
                        c10 = (char) (i13 + 65);
                    } else if (i13 != 26) {
                        bVar2 = i13 != 900 ? bVar3 : b.ALPHA;
                        c10 = 0;
                    }
                    bVar2 = bVar3;
                    break;
                case 6:
                    if (i13 < 29) {
                        c10 = f83952a[i13];
                    } else if (i13 == 29 || i13 == 900) {
                        bVar2 = b.ALPHA;
                        c10 = 0;
                    } else {
                        if (i13 == 913) {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    bVar2 = bVar3;
                    break;
                default:
                    c10 = 0;
                    break;
            }
            if (c10 != 0) {
                sb2.append(c10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0007 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static int m80815f(int[] iArr, int i10, StringBuilder sb2) throws C17673h {
        int[] iArr2 = new int[15];
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            int i12 = iArr[0];
            if (i10 < i12 && !z10) {
                int i13 = i10 + 1;
                int i14 = iArr[i10];
                if (i13 == i12) {
                    z10 = true;
                }
                if (i14 < 900) {
                    iArr2[i11] = i14;
                    i11++;
                } else {
                    if (i14 != 900 && i14 != 901 && i14 != 928) {
                        switch (i14) {
                            case 922:
                            case 923:
                            case 924:
                                z10 = true;
                                break;
                        }
                    } else {
                        z10 = true;
                    }
                    if (i11 % 15 != 0 || i14 == 902 || z10) {
                        if (i11 > 0) {
                            sb2.append(m80812c(iArr2, i11));
                            i11 = 0;
                        }
                    }
                }
                i10 = i13;
                if (i11 % 15 != 0) {
                }
                if (i11 > 0) {
                    sb2.append(m80812c(iArr2, i11));
                    i11 = 0;
                }
            }
        }
        return i10;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0033. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0036. Please report as an issue. */
    /* JADX INFO: renamed from: g */
    public static int m80816g(int[] iArr, int i10, StringBuilder sb2) {
        int i11 = iArr[0];
        int[] iArr2 = new int[(i11 - i10) << 1];
        int[] iArr3 = new int[(i11 - i10) << 1];
        boolean z10 = false;
        int i12 = 0;
        while (i10 < iArr[0] && !z10) {
            int i13 = i10 + 1;
            int i14 = iArr[i10];
            if (i14 < 900) {
                iArr2[i12] = i14 / 30;
                iArr2[i12 + 1] = i14 % 30;
                i12 += 2;
            } else if (i14 != 913) {
                if (i14 != 928) {
                    switch (i14) {
                        case BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE /* 900 */:
                            iArr2[i12] = 900;
                            i12++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i14) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                z10 = true;
            } else {
                iArr2[i12] = 913;
                i10 += 2;
                iArr3[i12] = iArr[i13];
                i12++;
            }
            i10 = i13;
        }
        m80814e(iArr2, iArr3, i12, sb2);
        return i10;
    }
}
