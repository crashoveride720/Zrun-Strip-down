package ug;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p732xg.C20164a;

/* JADX INFO: renamed from: ug.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C19079d {

    /* JADX INFO: renamed from: b */
    public static final String[] f96741b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: c */
    public static final int[][] f96742c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: d */
    public static final int[][] f96743d;

    /* JADX INFO: renamed from: e */
    public static final int[][] f96744e;

    /* JADX INFO: renamed from: a */
    public final byte[] f96745a;

    /* JADX INFO: renamed from: ug.d$a */
    public class a implements Comparator<C19081f> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C19081f c19081f, C19081f c19081f2) {
            return c19081f.m92496e() - c19081f2.m92496e();
        }
    }

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        f96743d = iArr;
        iArr[0][32] = 1;
        for (int i10 = 65; i10 <= 90; i10++) {
            f96743d[0][i10] = i10 - 63;
        }
        f96743d[1][32] = 1;
        for (int i11 = 97; i11 <= 122; i11++) {
            f96743d[1][i11] = i11 - 95;
        }
        f96743d[2][32] = 1;
        for (int i12 = 48; i12 <= 57; i12++) {
            f96743d[2][i12] = i12 - 46;
        }
        int[] iArr2 = f96743d[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, WebSocketProtocol.PAYLOAD_SHORT, 127};
        for (int i13 = 0; i13 < 28; i13++) {
            f96743d[3][iArr3[i13]] = i13;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i14 = 0; i14 < 31; i14++) {
            int i15 = iArr4[i14];
            if (i15 > 0) {
                f96743d[4][i15] = i14;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f96744e = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f96744e;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public C19079d(byte[] bArr) {
        this.f96745a = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static Collection<C19081f> m92485b(Iterable<C19081f> iterable) {
        LinkedList linkedList = new LinkedList();
        for (C19081f c19081f : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedList.add(c19081f);
                    break;
                }
                C19081f c19081f2 = (C19081f) it.next();
                if (c19081f2.m92498g(c19081f)) {
                    break;
                }
                if (c19081f.m92498g(c19081f2)) {
                    it.remove();
                }
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: d */
    public static void m92486d(C19081f c19081f, int i10, int i11, Collection<C19081f> collection) {
        C19081f c19081fM92494c = c19081f.m92494c(i10);
        collection.add(c19081fM92494c.m92499h(4, i11));
        if (c19081f.m92497f() != 4) {
            collection.add(c19081fM92494c.m92500i(4, i11));
        }
        if (i11 == 3 || i11 == 4) {
            collection.add(c19081fM92494c.m92499h(2, 16 - i11).m92499h(2, 1));
        }
        if (c19081f.m92495d() > 0) {
            collection.add(c19081f.m92493a(i10).m92493a(i10 + 1));
        }
    }

    /* JADX INFO: renamed from: f */
    public static Collection<C19081f> m92487f(Iterable<C19081f> iterable, int i10, int i11) {
        LinkedList linkedList = new LinkedList();
        Iterator<C19081f> it = iterable.iterator();
        while (it.hasNext()) {
            m92486d(it.next(), i10, i11, linkedList);
        }
        return m92485b(linkedList);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a  */
    /* JADX INFO: renamed from: a */
    public C20164a m92488a() {
        int i10;
        Collection<C19081f> collectionSingletonList = Collections.singletonList(C19081f.f96749e);
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f96745a;
            if (i11 >= bArr.length) {
                return ((C19081f) Collections.min(collectionSingletonList, new a())).m92501j(this.f96745a);
            }
            int i12 = i11 + 1;
            byte b10 = i12 < bArr.length ? bArr[i12] : (byte) 0;
            byte b11 = bArr[i11];
            if (b11 != 13) {
                if (b11 != 44) {
                    if (b11 != 46) {
                        if (b11 == 58 && b10 == 32) {
                            i10 = 5;
                        } else {
                            i10 = 0;
                        }
                    } else if (b10 == 32) {
                        i10 = 3;
                    } else {
                        i10 = 0;
                    }
                } else if (b10 == 32) {
                    i10 = 4;
                } else {
                    i10 = 0;
                }
            } else if (b10 == 10) {
                i10 = 2;
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                collectionSingletonList = m92487f(collectionSingletonList, i11, i10);
                i11 = i12;
            } else {
                collectionSingletonList = m92490e(collectionSingletonList, i11);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m92489c(C19081f c19081f, int i10, Collection<C19081f> collection) {
        char c10 = (char) (this.f96745a[i10] & 255);
        boolean z10 = f96743d[c19081f.m92497f()][c10] > 0;
        C19081f c19081fM92494c = null;
        for (int i11 = 0; i11 <= 4; i11++) {
            int i12 = f96743d[i11][c10];
            if (i12 > 0) {
                if (c19081fM92494c == null) {
                    c19081fM92494c = c19081f.m92494c(i10);
                }
                if (!z10 || i11 == c19081f.m92497f() || i11 == 2) {
                    collection.add(c19081fM92494c.m92499h(i11, i12));
                }
                if (!z10 && f96744e[c19081f.m92497f()][i11] >= 0) {
                    collection.add(c19081fM92494c.m92500i(i11, i12));
                }
            }
        }
        if (c19081f.m92495d() > 0 || f96743d[c19081f.m92497f()][c10] == 0) {
            collection.add(c19081f.m92493a(i10));
        }
    }

    /* JADX INFO: renamed from: e */
    public final Collection<C19081f> m92490e(Iterable<C19081f> iterable, int i10) {
        LinkedList linkedList = new LinkedList();
        Iterator<C19081f> it = iterable.iterator();
        while (it.hasNext()) {
            m92489c(it.next(), i10, linkedList);
        }
        return m92485b(linkedList);
    }
}
