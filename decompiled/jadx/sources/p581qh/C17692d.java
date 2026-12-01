package p581qh;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p580qg.C17673h;
import p580qg.EnumC17670e;
import p732xg.C20166c;
import p732xg.C20168e;
import p732xg.C20175l;
import p732xg.EnumC20167d;

/* JADX INFO: renamed from: qh.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C17692d {

    /* JADX INFO: renamed from: a */
    public static final char[] f90374a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* JADX INFO: renamed from: qh.d$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f90375a;

        static {
            int[] iArr = new int[EnumC17696h.values().length];
            f90375a = iArr;
            try {
                iArr[EnumC17696h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90375a[EnumC17696h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90375a[EnumC17696h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90375a[EnumC17696h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90375a[EnumC17696h.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f90375a[EnumC17696h.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f90375a[EnumC17696h.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f90375a[EnumC17696h.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f90375a[EnumC17696h.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f90375a[EnumC17696h.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C20168e m86279a(byte[] bArr, C17698j c17698j, EnumC17694f enumC17694f, Map<EnumC17670e, ?> map) throws C17673h {
        byte[] bArr2 = bArr;
        C20166c c20166c = new C20166c(bArr2);
        StringBuilder sb2 = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        int iM95432d = -1;
        int iM95432d2 = -1;
        boolean z10 = false;
        EnumC20167d enumC20167dM95434b = null;
        while (true) {
            try {
                EnumC17696h enumC17696hM86297a = c20166c.m95429a() < 4 ? EnumC17696h.TERMINATOR : EnumC17696h.m86297a(c20166c.m95432d(4));
                int[] iArr = a.f90375a;
                switch (iArr[enumC17696hM86297a.ordinal()]) {
                    case 5:
                        break;
                    case 6:
                    case 7:
                        z10 = true;
                        break;
                    case 8:
                        if (c20166c.m95429a() < 16) {
                            throw C17673h.m86239a();
                        }
                        iM95432d = c20166c.m95432d(8);
                        iM95432d2 = c20166c.m95432d(8);
                        break;
                        break;
                    case 9:
                        enumC20167dM95434b = EnumC20167d.m95434b(m86285g(c20166c));
                        if (enumC20167dM95434b == null) {
                            throw C17673h.m86239a();
                        }
                        break;
                        break;
                    case 10:
                        int iM95432d3 = c20166c.m95432d(4);
                        int iM95432d4 = c20166c.m95432d(enumC17696hM86297a.m86299c(c17698j));
                        if (iM95432d3 == 1) {
                            m86282d(c20166c, sb2, iM95432d4);
                        }
                        break;
                    default:
                        int iM95432d5 = c20166c.m95432d(enumC17696hM86297a.m86299c(c17698j));
                        int i10 = iArr[enumC17696hM86297a.ordinal()];
                        if (i10 == 1) {
                            m86284f(c20166c, sb2, iM95432d5);
                        } else if (i10 == 2) {
                            m86280b(c20166c, sb2, iM95432d5, z10);
                        } else if (i10 == 3) {
                            m86281c(c20166c, sb2, iM95432d5, enumC20167dM95434b, arrayList, map);
                        } else {
                            if (i10 != 4) {
                                throw C17673h.m86239a();
                            }
                            m86283e(c20166c, sb2, iM95432d5);
                        }
                        break;
                }
                if (enumC17696hM86297a == EnumC17696h.TERMINATOR) {
                    String string = sb2.toString();
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    return new C20168e(bArr2, string, arrayList, enumC17694f != null ? enumC17694f.toString() : null, iM95432d, iM95432d2);
                }
                bArr2 = bArr;
            } catch (IllegalArgumentException unused) {
                throw C17673h.m86239a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX INFO: renamed from: b */
    public static void m86280b(C20166c c20166c, StringBuilder sb2, int i10, boolean z10) throws C17673h {
        while (i10 > 1) {
            if (c20166c.m95429a() < 11) {
                throw C17673h.m86239a();
            }
            int iM95432d = c20166c.m95432d(11);
            sb2.append(m86286h(iM95432d / 45));
            sb2.append(m86286h(iM95432d % 45));
            i10 -= 2;
        }
        if (i10 == 1) {
            if (c20166c.m95429a() < 6) {
                throw C17673h.m86239a();
            }
            sb2.append(m86286h(c20166c.m95432d(6)));
        }
        if (z10) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i11 = length + 1;
                        if (sb2.charAt(i11) == '%') {
                            sb2.deleteCharAt(i11);
                        } else {
                            sb2.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb2.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m86281c(C20166c c20166c, StringBuilder sb2, int i10, EnumC20167d enumC20167d, Collection<byte[]> collection, Map<EnumC17670e, ?> map) throws C17673h {
        if ((i10 << 3) > c20166c.m95429a()) {
            throw C17673h.m86239a();
        }
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) c20166c.m95432d(8);
        }
        try {
            sb2.append(new String(bArr, enumC20167d == null ? C20175l.m95467a(bArr, map) : enumC20167d.name()));
            collection.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw C17673h.m86239a();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m86282d(C20166c c20166c, StringBuilder sb2, int i10) throws C17673h {
        if (i10 * 13 > c20166c.m95429a()) {
            throw C17673h.m86239a();
        }
        byte[] bArr = new byte[i10 * 2];
        int i11 = 0;
        while (i10 > 0) {
            int iM95432d = c20166c.m95432d(13);
            int i12 = (iM95432d % 96) | ((iM95432d / 96) << 8);
            int i13 = i12 + (i12 < 2560 ? 41377 : 42657);
            bArr[i11] = (byte) (i13 >> 8);
            bArr[i11 + 1] = (byte) i13;
            i11 += 2;
            i10--;
        }
        try {
            sb2.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw C17673h.m86239a();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m86283e(C20166c c20166c, StringBuilder sb2, int i10) throws C17673h {
        if (i10 * 13 > c20166c.m95429a()) {
            throw C17673h.m86239a();
        }
        byte[] bArr = new byte[i10 * 2];
        int i11 = 0;
        while (i10 > 0) {
            int iM95432d = c20166c.m95432d(13);
            int i12 = (iM95432d % 192) | ((iM95432d / 192) << 8);
            int i13 = i12 + (i12 < 7936 ? 33088 : 49472);
            bArr[i11] = (byte) (i13 >> 8);
            bArr[i11 + 1] = (byte) i13;
            i11 += 2;
            i10--;
        }
        try {
            sb2.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw C17673h.m86239a();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m86284f(C20166c c20166c, StringBuilder sb2, int i10) throws C17673h {
        while (i10 >= 3) {
            if (c20166c.m95429a() < 10) {
                throw C17673h.m86239a();
            }
            int iM95432d = c20166c.m95432d(10);
            if (iM95432d >= 1000) {
                throw C17673h.m86239a();
            }
            sb2.append(m86286h(iM95432d / 100));
            sb2.append(m86286h((iM95432d / 10) % 10));
            sb2.append(m86286h(iM95432d % 10));
            i10 -= 3;
        }
        if (i10 == 2) {
            if (c20166c.m95429a() < 7) {
                throw C17673h.m86239a();
            }
            int iM95432d2 = c20166c.m95432d(7);
            if (iM95432d2 >= 100) {
                throw C17673h.m86239a();
            }
            sb2.append(m86286h(iM95432d2 / 10));
            sb2.append(m86286h(iM95432d2 % 10));
            return;
        }
        if (i10 == 1) {
            if (c20166c.m95429a() < 4) {
                throw C17673h.m86239a();
            }
            int iM95432d3 = c20166c.m95432d(4);
            if (iM95432d3 >= 10) {
                throw C17673h.m86239a();
            }
            sb2.append(m86286h(iM95432d3));
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m86285g(C20166c c20166c) throws C17673h {
        int iM95432d = c20166c.m95432d(8);
        if ((iM95432d & 128) == 0) {
            return iM95432d & 127;
        }
        if ((iM95432d & 192) == 128) {
            return c20166c.m95432d(8) | ((iM95432d & 63) << 8);
        }
        if ((iM95432d & 224) == 192) {
            return c20166c.m95432d(16) | ((iM95432d & 31) << 16);
        }
        throw C17673h.m86239a();
    }

    /* JADX INFO: renamed from: h */
    public static char m86286h(int i10) throws C17673h {
        char[] cArr = f90374a;
        if (i10 < cArr.length) {
            return cArr[i10];
        }
        throw C17673h.m86239a();
    }
}
