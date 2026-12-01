package p443ko;

import com.baidu.p055ar.C3091e0;
import com.baidu.p057b.p058a.C3530l;
import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;
import p490n6.C16412h0;
import p614rp.C18237m;
import p614rp.C18248r0;
import p687vo.C19601a;
import p687vo.C19605c;
import p765yn.AbstractC20776d;

/* JADX INFO: renamed from: ko.c */
/* JADX INFO: loaded from: classes5.dex */
public class C15489c {

    /* JADX INFO: renamed from: f */
    public static final a f83299f = new a(null);

    /* JADX INFO: renamed from: g */
    public static final byte[] f83300g = {13, 10};

    /* JADX INFO: renamed from: h */
    public static final C15489c f83301h;

    /* JADX INFO: renamed from: i */
    public static final C15489c f83302i;

    /* JADX INFO: renamed from: j */
    public static final C15489c f83303j;

    /* JADX INFO: renamed from: a */
    public final boolean f83304a;

    /* JADX INFO: renamed from: b */
    public final boolean f83305b;

    /* JADX INFO: renamed from: c */
    public final int f83306c;

    /* JADX INFO: renamed from: d */
    public final b f83307d;

    /* JADX INFO: renamed from: e */
    public final int f83308e;

    /* JADX INFO: renamed from: ko.c$b */
    public enum b {
        PRESENT,
        ABSENT,
        PRESENT_OPTIONAL,
        ABSENT_OPTIONAL;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f83314f = C13782b.m73170a(m79872a());
    }

    static {
        b bVar = b.PRESENT;
        f83301h = new C15489c(true, false, -1, bVar);
        f83302i = new C15489c(false, true, 76, bVar);
        f83303j = new C15489c(false, true, 64, bVar);
    }

    public C15489c(boolean z10, boolean z11, int i10, b bVar) {
        this.f83304a = z10;
        this.f83305b = z11;
        this.f83306c = i10;
        this.f83307d = bVar;
        if (z10 && z11) {
            C16412h0.m82600a("Failed requirement.");
            throw null;
        }
        this.f83308e = i10 / 4;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ byte[] m79854g(C15489c c15489c, CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: decode");
            return null;
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        return c15489c.m79861e(charSequence, i10, i11);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ byte[] m79855h(C15489c c15489c, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: decode");
            return null;
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return c15489c.m79862f(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ String m79856l(C15489c c15489c, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: encode");
            return null;
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return c15489c.m79865k(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m79857a(CharSequence charSequence, int i10, int i11) {
        charSequence.getClass();
        m79860d(charSequence.length(), i10, i11);
        byte[] bArr = new byte[i11 - i10];
        int i12 = 0;
        while (i10 < i11) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt <= 255) {
                bArr[i12] = (byte) cCharAt;
                i12++;
            } else {
                bArr[i12] = 63;
                i12++;
            }
            i10++;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public final void m79858b(int i10, int i11, int i12) {
        if (i11 < 0 || i11 > i10) {
            C3530l.m15299a("destination offset: ", i11, ", destination size: ", i10);
            return;
        }
        int i13 = i11 + i12;
        if (i13 < 0 || i13 > i10) {
            C15488b.m79853a("The destination array does not have enough capacity, destination offset: ", i11, ", destination size: ", i10, ", capacity needed: ", i12);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m79859c(int i10) {
        if (this.f83307d != b.ABSENT) {
            return;
        }
        C3091e0.m13616a("The padding option is set to ABSENT, but the input has a pad character at index ", i10);
    }

    /* JADX INFO: renamed from: d */
    public final void m79860d(int i10, int i11, int i12) {
        AbstractC20776d.f101994a.m97572a(i11, i12, i10);
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m79861e(CharSequence charSequence, int i10, int i11) {
        byte[] bArrM79857a;
        charSequence.getClass();
        if (charSequence instanceof String) {
            String str = (String) charSequence;
            m79860d(str.length(), i10, i11);
            bArrM79857a = str.substring(i10, i11).getBytes(C19605c.f98127g);
            bArrM79857a.getClass();
        } else {
            bArrM79857a = m79857a(charSequence, i10, i11);
        }
        return m79855h(this, bArrM79857a, 0, 0, 6, null);
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m79862f(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        m79860d(bArr.length, i10, i11);
        int iM79864j = m79864j(bArr, i10, i11);
        byte[] bArr2 = new byte[iM79864j];
        if (m79863i(bArr, bArr2, 0, i10, i11) == iM79864j) {
            return bArr2;
        }
        C18248r0.m88772a("Check failed.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00be A[SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public final int m79863i(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr = this.f83304a ? C15490d.f83318d : C15490d.f83316b;
        int i19 = i10;
        int iM79869p = i11;
        int i20 = -8;
        int i21 = 0;
        while (true) {
            if (iM79869p >= i12) {
                i13 = 8;
                i14 = 0;
                break;
            }
            if (i20 != -8 || iM79869p + 3 >= i12) {
                i13 = 8;
                i15 = 1;
                i16 = bArr[iM79869p] & 255;
                i17 = iArr[i16];
                if (i17 < 0) {
                    iM79869p++;
                    i21 = (i21 << 6) | i17;
                    i18 = i20 + 6;
                    if (i18 >= 0) {
                        bArr2[i19] = (byte) (i21 >>> i18);
                        i21 &= (i15 << i18) - 1;
                        i20 -= 2;
                        i19++;
                    } else {
                        i20 = i18;
                    }
                } else {
                    if (i17 == -2) {
                        iM79869p = m79869p(bArr, iM79869p, i12, i20);
                        i14 = i15;
                        break;
                    }
                    if (this.f83305b) {
                        char c10 = (char) i16;
                        String string = Integer.toString(i16, C19601a.m93794a(i13));
                        string.getClass();
                        throw new IllegalArgumentException("Invalid symbol '" + c10 + "'(" + string + ") at index " + iM79869p);
                    }
                    iM79869p++;
                }
            } else {
                i13 = 8;
                int i22 = iM79869p + 4;
                i15 = 1;
                int i23 = (iArr[bArr[iM79869p] & 255] << 18) | (iArr[bArr[iM79869p + 1] & 255] << 12) | (iArr[bArr[iM79869p + 2] & 255] << 6) | iArr[bArr[iM79869p + 3] & 255];
                if (i23 >= 0) {
                    bArr2[i19] = (byte) (i23 >> 16);
                    int i24 = i19 + 2;
                    bArr2[i19 + 1] = (byte) (i23 >> 8);
                    i19 += 3;
                    bArr2[i24] = (byte) i23;
                    iM79869p = i22;
                } else {
                    i16 = bArr[iM79869p] & 255;
                    i17 = iArr[i16];
                    if (i17 < 0) {
                        iM79869p++;
                        i21 = (i21 << 6) | i17;
                        i18 = i20 + 6;
                        if (i18 >= 0) {
                            bArr2[i19] = (byte) (i21 >>> i18);
                            i21 &= (i15 << i18) - 1;
                            i20 -= 2;
                            i19++;
                        } else {
                            i20 = i18;
                        }
                    } else {
                        if (i17 == -2) {
                            iM79869p = m79869p(bArr, iM79869p, i12, i20);
                            i14 = i15;
                            break;
                        }
                        if (this.f83305b) {
                            char c11 = (char) i16;
                            String string2 = Integer.toString(i16, C19601a.m93794a(i13));
                            string2.getClass();
                            throw new IllegalArgumentException("Invalid symbol '" + c11 + "'(" + string2 + ") at index " + iM79869p);
                        }
                        iM79869p++;
                    }
                }
            }
        }
        if (i20 == -2) {
            C16412h0.m82600a("The last unit of input does not have enough bits");
            return 0;
        }
        if (i20 != -8 && i14 == 0 && this.f83307d == b.PRESENT) {
            C16412h0.m82600a("The padding option is set to PRESENT, but the input is not properly padded");
            return 0;
        }
        if (i21 != 0) {
            C16412h0.m82600a("The pad bits must be zeros");
            return 0;
        }
        int iM79871r = m79871r(bArr, iM79869p, i12);
        if (iM79871r >= i12) {
            return i19 - i10;
        }
        int i25 = bArr[iM79871r] & 255;
        char c12 = (char) i25;
        String string3 = Integer.toString(i25, C19601a.m93794a(i13));
        string3.getClass();
        StringBuilder sb2 = new StringBuilder("Symbol '");
        sb2.append(c12);
        sb2.append("'(");
        sb2.append(string3);
        sb2.append(") at index ");
        sb2.append(iM79871r - 1);
        sb2.append(" is prohibited after the pad character");
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: j */
    public final int m79864j(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        int i12 = i11 - i10;
        if (i12 == 0) {
            return 0;
        }
        if (i12 == 1) {
            C15487a.m79852a("Input should have at least 2 symbols for Base64 decoding, startIndex: ", i10, ", endIndex: ", i11);
            return 0;
        }
        if (this.f83305b) {
            while (i10 < i11) {
                int i13 = C15490d.f83316b[bArr[i10] & 255];
                if (i13 < 0) {
                    if (i13 == -2) {
                        i12 -= i11 - i10;
                        break;
                    }
                    i12--;
                }
                i10++;
            }
        } else if (bArr[i11 - 1] == 61) {
            i12 = bArr[i11 + (-2)] == 61 ? i12 - 2 : i12 - 1;
        }
        return (int) ((((long) i12) * ((long) 6)) / ((long) 8));
    }

    /* JADX INFO: renamed from: k */
    public final String m79865k(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        return new String(m79868o(bArr, i10, i11), C19605c.f98127g);
    }

    /* JADX INFO: renamed from: m */
    public final int m79866m(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        int i13 = i11;
        bArr.getClass();
        bArr2.getClass();
        m79860d(bArr.length, i13, i12);
        m79858b(bArr2.length, i10, m79867n(i12 - i13));
        byte[] bArr3 = this.f83304a ? C15490d.f83317c : C15490d.f83315a;
        int i14 = this.f83305b ? this.f83308e : Integer.MAX_VALUE;
        int i15 = i10;
        while (i13 + 2 < i12) {
            int iMin = Math.min((i12 - i13) / 3, i14);
            for (int i16 = 0; i16 < iMin; i16++) {
                int i17 = bArr[i13] & 255;
                int i18 = i13 + 2;
                int i19 = bArr[i13 + 1] & 255;
                i13 += 3;
                int i20 = (i19 << 8) | (i17 << 16) | (bArr[i18] & 255);
                bArr2[i15] = bArr3[i20 >>> 18];
                bArr2[i15 + 1] = bArr3[(i20 >>> 12) & 63];
                int i21 = i15 + 3;
                bArr2[i15 + 2] = bArr3[(i20 >>> 6) & 63];
                i15 += 4;
                bArr2[i21] = bArr3[i20 & 63];
            }
            if (iMin == i14 && i13 != i12) {
                int i22 = i15 + 1;
                byte[] bArr4 = f83300g;
                bArr2[i15] = bArr4[0];
                i15 += 2;
                bArr2[i22] = bArr4[1];
            }
        }
        int i23 = i12 - i13;
        if (i23 == 1) {
            int i24 = i13 + 1;
            int i25 = (bArr[i13] & 255) << 4;
            bArr2[i15] = bArr3[i25 >>> 6];
            int i26 = i15 + 2;
            bArr2[i15 + 1] = bArr3[i25 & 63];
            if (m79870q()) {
                int i27 = i15 + 3;
                bArr2[i26] = 61;
                i15 += 4;
                bArr2[i27] = 61;
                i13 = i24;
            } else {
                i13 = i24;
                i15 = i26;
            }
        } else if (i23 == 2) {
            int i28 = i13 + 1;
            int i29 = bArr[i13] & 255;
            i13 += 2;
            int i30 = ((bArr[i28] & 255) << 2) | (i29 << 10);
            bArr2[i15] = bArr3[i30 >>> 12];
            bArr2[i15 + 1] = bArr3[(i30 >>> 6) & 63];
            int i31 = i15 + 3;
            bArr2[i15 + 2] = bArr3[i30 & 63];
            if (m79870q()) {
                i15 += 4;
                bArr2[i31] = 61;
            } else {
                i15 = i31;
            }
        }
        if (i13 == i12) {
            return i15 - i10;
        }
        C18248r0.m88772a("Check failed.");
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public final int m79867n(int i10) {
        int i11 = i10 / 3;
        int i12 = i10 % 3;
        int i13 = i11 * 4;
        if (i12 != 0) {
            i13 += m79870q() ? 4 : i12 + 1;
        }
        if (i13 < 0) {
            C16412h0.m82600a("Input is too big");
            return 0;
        }
        if (this.f83305b) {
            i13 += ((i13 - 1) / this.f83306c) * 2;
        }
        if (i13 >= 0) {
            return i13;
        }
        C16412h0.m82600a("Input is too big");
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public final byte[] m79868o(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        m79860d(bArr.length, i10, i11);
        byte[] bArr2 = new byte[m79867n(i11 - i10)];
        m79866m(bArr, bArr2, 0, i10, i11);
        return bArr2;
    }

    /* JADX INFO: renamed from: p */
    public final int m79869p(byte[] bArr, int i10, int i11, int i12) {
        if (i12 == -8) {
            C3091e0.m13616a("Redundant pad character at index ", i10);
            return 0;
        }
        if (i12 == -6) {
            m79859c(i10);
            return i10 + 1;
        }
        if (i12 != -4) {
            if (i12 == -2) {
                return i10 + 1;
            }
            C18248r0.m88772a("Unreachable");
            return 0;
        }
        m79859c(i10);
        int iM79871r = m79871r(bArr, i10 + 1, i11);
        if (iM79871r != i11 && bArr[iM79871r] == 61) {
            return iM79871r + 1;
        }
        C3091e0.m13616a("Missing one pad character at index ", iM79871r);
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m79870q() {
        b bVar = this.f83307d;
        return bVar == b.PRESENT || bVar == b.PRESENT_OPTIONAL;
    }

    /* JADX INFO: renamed from: r */
    public final int m79871r(byte[] bArr, int i10, int i11) {
        if (!this.f83305b) {
            return i10;
        }
        while (i10 < i11) {
            if (C15490d.f83316b[bArr[i10] & 255] != -1) {
                break;
            }
            i10++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: ko.c$a */
    public static final class a extends C15489c {
        public a() {
            super(false, false, -1, b.PRESENT, null);
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C15489c(boolean z10, boolean z11, int i10, b bVar, C15509j c15509j) {
        this(z10, z11, i10, bVar);
    }
}
