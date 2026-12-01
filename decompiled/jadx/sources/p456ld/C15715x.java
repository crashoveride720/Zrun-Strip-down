package p456ld;

import com.qix.library.sdk.BTConstants;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: ld.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C15715x {

    /* JADX INFO: renamed from: a */
    public static final byte[] f83880a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final float[] f83881b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c */
    public static final Object f83882c = new Object();

    /* JADX INFO: renamed from: d */
    public static int[] f83883d = new int[10];

    /* JADX INFO: renamed from: ld.x$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f83884a;

        /* JADX INFO: renamed from: b */
        public final boolean f83885b;

        /* JADX INFO: renamed from: c */
        public final int f83886c;

        /* JADX INFO: renamed from: d */
        public final int f83887d;

        /* JADX INFO: renamed from: e */
        public final int[] f83888e;

        /* JADX INFO: renamed from: f */
        public final int f83889f;

        /* JADX INFO: renamed from: g */
        public final int f83890g;

        /* JADX INFO: renamed from: h */
        public final int f83891h;

        /* JADX INFO: renamed from: i */
        public final int f83892i;

        /* JADX INFO: renamed from: j */
        public final float f83893j;

        public a(int i10, boolean z10, int i11, int i12, int[] iArr, int i13, int i14, int i15, int i16, float f10) {
            this.f83884a = i10;
            this.f83885b = z10;
            this.f83886c = i11;
            this.f83887d = i12;
            this.f83888e = iArr;
            this.f83889f = i13;
            this.f83890g = i14;
            this.f83891h = i15;
            this.f83892i = i16;
            this.f83893j = f10;
        }
    }

    /* JADX INFO: renamed from: ld.x$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f83894a;

        /* JADX INFO: renamed from: b */
        public final int f83895b;

        /* JADX INFO: renamed from: c */
        public final boolean f83896c;

        public b(int i10, int i11, boolean z10) {
            this.f83894a = i10;
            this.f83895b = i11;
            this.f83896c = z10;
        }
    }

    /* JADX INFO: renamed from: ld.x$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f83897a;

        /* JADX INFO: renamed from: b */
        public final int f83898b;

        /* JADX INFO: renamed from: c */
        public final int f83899c;

        /* JADX INFO: renamed from: d */
        public final int f83900d;

        /* JADX INFO: renamed from: e */
        public final int f83901e;

        /* JADX INFO: renamed from: f */
        public final int f83902f;

        /* JADX INFO: renamed from: g */
        public final float f83903g;

        /* JADX INFO: renamed from: h */
        public final boolean f83904h;

        /* JADX INFO: renamed from: i */
        public final boolean f83905i;

        /* JADX INFO: renamed from: j */
        public final int f83906j;

        /* JADX INFO: renamed from: k */
        public final int f83907k;

        /* JADX INFO: renamed from: l */
        public final int f83908l;

        /* JADX INFO: renamed from: m */
        public final boolean f83909m;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, float f10, boolean z10, boolean z11, int i16, int i17, int i18, boolean z12) {
            this.f83897a = i10;
            this.f83898b = i11;
            this.f83899c = i12;
            this.f83900d = i13;
            this.f83901e = i14;
            this.f83902f = i15;
            this.f83903g = f10;
            this.f83904h = z10;
            this.f83905i = z11;
            this.f83906j = i16;
            this.f83907k = i17;
            this.f83908l = i18;
            this.f83909m = z12;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m80745a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: renamed from: b */
    public static void m80746b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 1;
            if (i12 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i13 = byteBuffer.get(i10) & 255;
            if (i11 == 3) {
                if (i13 == 1 && (byteBuffer.get(i12) & BTConstants.NOTIFY_TYPE_OTHER) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i10 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i13 == 0) {
                i11++;
            }
            if (i13 != 0) {
                i11 = 0;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m80747c(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        C15678a.m80394f(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            m80745a(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            m80745a(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            m80745a(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    m80745a(zArr);
                    return i15;
                }
                i14 -= 2;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    /* JADX INFO: renamed from: d */
    public static int m80748d(byte[] bArr, int i10, int i11) {
        while (i10 < i11 - 2) {
            if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public static int m80749e(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 126) >> 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m80750f(byte[] bArr, int i10) {
        return bArr[i10 + 3] & BTConstants.NOTIFY_TYPE_OTHER;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m80751g(String str, byte b10) {
        return ("video/avc".equals(str) && (b10 & BTConstants.NOTIFY_TYPE_OTHER) == 6) || ("video/hevc".equals(str) && ((b10 & 126) >> 1) == 39);
    }

    /* JADX INFO: renamed from: h */
    public static a m80752h(byte[] bArr, int i10, int i11) {
        return m80753i(bArr, i10 + 2, i11);
    }

    /* JADX INFO: renamed from: i */
    public static a m80753i(byte[] bArr, int i10, int i11) {
        C15683c0 c15683c0 = new C15683c0(bArr, i10, i11);
        c15683c0.m80479l(4);
        int iM80472e = c15683c0.m80472e(3);
        c15683c0.m80478k();
        int iM80472e2 = c15683c0.m80472e(2);
        boolean zM80471d = c15683c0.m80471d();
        int iM80472e3 = c15683c0.m80472e(5);
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= 32) {
                break;
            }
            if (c15683c0.m80471d()) {
                i12 |= 1 << i13;
            }
            i13++;
        }
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = c15683c0.m80472e(8);
        }
        int iM80472e4 = c15683c0.m80472e(8);
        int i15 = 0;
        for (int i16 = 0; i16 < iM80472e; i16++) {
            if (c15683c0.m80471d()) {
                i15 += 89;
            }
            if (c15683c0.m80471d()) {
                i15 += 8;
            }
        }
        c15683c0.m80479l(i15);
        if (iM80472e > 0) {
            c15683c0.m80479l((8 - iM80472e) * 2);
        }
        int iM80475h = c15683c0.m80475h();
        int iM80475h2 = c15683c0.m80475h();
        if (iM80475h2 == 3) {
            c15683c0.m80478k();
        }
        int iM80475h3 = c15683c0.m80475h();
        int iM80475h4 = c15683c0.m80475h();
        if (c15683c0.m80471d()) {
            int iM80475h5 = c15683c0.m80475h();
            int iM80475h6 = c15683c0.m80475h();
            int iM80475h7 = c15683c0.m80475h();
            int iM80475h8 = c15683c0.m80475h();
            iM80475h3 -= ((iM80475h2 == 1 || iM80475h2 == 2) ? 2 : 1) * (iM80475h5 + iM80475h6);
            iM80475h4 -= (iM80475h2 == 1 ? 2 : 1) * (iM80475h7 + iM80475h8);
        }
        int i17 = iM80475h3;
        c15683c0.m80475h();
        c15683c0.m80475h();
        int iM80475h9 = c15683c0.m80475h();
        for (int i18 = c15683c0.m80471d() ? 0 : iM80472e; i18 <= iM80472e; i18++) {
            c15683c0.m80475h();
            c15683c0.m80475h();
            c15683c0.m80475h();
        }
        c15683c0.m80475h();
        c15683c0.m80475h();
        c15683c0.m80475h();
        c15683c0.m80475h();
        c15683c0.m80475h();
        c15683c0.m80475h();
        if (c15683c0.m80471d() && c15683c0.m80471d()) {
            m80758n(c15683c0);
        }
        c15683c0.m80479l(2);
        if (c15683c0.m80471d()) {
            c15683c0.m80479l(8);
            c15683c0.m80475h();
            c15683c0.m80475h();
            c15683c0.m80478k();
        }
        m80760p(c15683c0);
        if (c15683c0.m80471d()) {
            for (int i19 = 0; i19 < c15683c0.m80475h(); i19++) {
                c15683c0.m80479l(iM80475h9 + 5);
            }
        }
        c15683c0.m80479l(2);
        float f10 = 1.0f;
        if (c15683c0.m80471d()) {
            if (c15683c0.m80471d()) {
                int iM80472e5 = c15683c0.m80472e(8);
                if (iM80472e5 == 255) {
                    int iM80472e6 = c15683c0.m80472e(16);
                    int iM80472e7 = c15683c0.m80472e(16);
                    if (iM80472e6 != 0 && iM80472e7 != 0) {
                        f10 = iM80472e6 / iM80472e7;
                    }
                } else {
                    float[] fArr = f83881b;
                    if (iM80472e5 < fArr.length) {
                        f10 = fArr[iM80472e5];
                    } else {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Unexpected aspect_ratio_idc value: ");
                        sb2.append(iM80472e5);
                        C15710s.m80717i("NalUnitUtil", sb2.toString());
                    }
                }
            }
            if (c15683c0.m80471d()) {
                c15683c0.m80478k();
            }
            if (c15683c0.m80471d()) {
                c15683c0.m80479l(4);
                if (c15683c0.m80471d()) {
                    c15683c0.m80479l(24);
                }
            }
            if (c15683c0.m80471d()) {
                c15683c0.m80475h();
                c15683c0.m80475h();
            }
            c15683c0.m80478k();
            if (c15683c0.m80471d()) {
                iM80475h4 *= 2;
            }
        }
        return new a(iM80472e2, zM80471d, iM80472e3, i12, iArr, iM80472e4, iM80475h, i17, iM80475h4, f10);
    }

    /* JADX INFO: renamed from: j */
    public static b m80754j(byte[] bArr, int i10, int i11) {
        return m80755k(bArr, i10 + 1, i11);
    }

    /* JADX INFO: renamed from: k */
    public static b m80755k(byte[] bArr, int i10, int i11) {
        C15683c0 c15683c0 = new C15683c0(bArr, i10, i11);
        int iM80475h = c15683c0.m80475h();
        int iM80475h2 = c15683c0.m80475h();
        c15683c0.m80478k();
        return new b(iM80475h, iM80475h2, c15683c0.m80471d());
    }

    /* JADX INFO: renamed from: l */
    public static c m80756l(byte[] bArr, int i10, int i11) {
        return m80757m(bArr, i10 + 1, i11);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:62:0x010b  */
    /* JADX WARN: Code duplicated, block: B:64:0x010f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0112  */
    /* JADX WARN: Code duplicated, block: B:68:0x0119  */
    /* JADX WARN: Code duplicated, block: B:77:0x0142  */
    /* JADX WARN: Code duplicated, block: B:81:0x0155  */
    /* JADX WARN: Code duplicated, block: B:83:0x015a  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x010b, please report this as an issue */
    /*  JADX ERROR: StackOverflowError in pass: IfRegionVisitor
        java.lang.StackOverflowError
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1672)
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1660)
        	at jadx.core.dex.instructions.args.SSAVar.removeUse(SSAVar.java:139)
        	at jadx.core.dex.instructions.args.SSAVar.use(SSAVar.java:132)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:514)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:96)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:100)
        */
    /* JADX INFO: renamed from: m */
    public static p456ld.C15715x.c m80757m(byte[] r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p456ld.C15715x.m80757m(byte[], int, int):ld.x$c");
    }

    /* JADX INFO: renamed from: n */
    public static void m80758n(C15683c0 c15683c0) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (c15683c0.m80471d()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        c15683c0.m80474g();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        c15683c0.m80474g();
                    }
                } else {
                    c15683c0.m80475h();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m80759o(C15683c0 c15683c0, int i10) {
        int iM80474g = 8;
        int i11 = 8;
        for (int i12 = 0; i12 < i10; i12++) {
            if (iM80474g != 0) {
                iM80474g = ((c15683c0.m80474g() + i11) + 256) % 256;
            }
            if (iM80474g != 0) {
                i11 = iM80474g;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m80760p(C15683c0 c15683c0) {
        int iM80475h = c15683c0.m80475h();
        boolean zM80471d = false;
        int i10 = 0;
        for (int i11 = 0; i11 < iM80475h; i11++) {
            if (i11 != 0) {
                zM80471d = c15683c0.m80471d();
            }
            if (zM80471d) {
                c15683c0.m80478k();
                c15683c0.m80475h();
                for (int i12 = 0; i12 <= i10; i12++) {
                    if (!c15683c0.m80471d()) {
                        c15683c0.m80478k();
                    }
                }
            } else {
                int iM80475h2 = c15683c0.m80475h();
                int iM80475h3 = c15683c0.m80475h();
                int i13 = iM80475h2 + iM80475h3;
                for (int i14 = 0; i14 < iM80475h2; i14++) {
                    c15683c0.m80475h();
                    c15683c0.m80478k();
                }
                for (int i15 = 0; i15 < iM80475h3; i15++) {
                    c15683c0.m80475h();
                    c15683c0.m80478k();
                }
                i10 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m80761q(byte[] bArr, int i10) {
        int i11;
        synchronized (f83882c) {
            int iM80748d = 0;
            int i12 = 0;
            while (iM80748d < i10) {
                try {
                    iM80748d = m80748d(bArr, iM80748d, i10);
                    if (iM80748d < i10) {
                        int[] iArr = f83883d;
                        if (iArr.length <= i12) {
                            f83883d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f83883d[i12] = iM80748d;
                        iM80748d += 3;
                        i12++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i11 = i10 - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = f83883d[i15] - i14;
                System.arraycopy(bArr, i14, bArr, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                bArr[i17] = 0;
                i13 = i17 + 2;
                bArr[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i13, i11 - i13);
        }
        return i11;
    }
}
