package p393ic;

import android.util.Pair;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import okhttp3.internal.http.StatusLine;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19307l0;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: ic.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14581b implements InterfaceC20589h {

    /* JADX INFO: renamed from: h */
    public static final InterfaceC20594m f79786h = new InterfaceC20594m() { // from class: ic.a
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C14581b.m75896b();
        }
    };

    /* JADX INFO: renamed from: a */
    public InterfaceC20591j f79787a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20606y f79788b;

    /* JADX INFO: renamed from: e */
    public b f79791e;

    /* JADX INFO: renamed from: c */
    public int f79789c = 0;

    /* JADX INFO: renamed from: d */
    public long f79790d = -1;

    /* JADX INFO: renamed from: f */
    public int f79792f = -1;

    /* JADX INFO: renamed from: g */
    public long f79793g = -1;

    /* JADX INFO: renamed from: ic.b$a */
    public static final class a implements b {

        /* JADX INFO: renamed from: m */
        public static final int[] f79794m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n */
        public static final int[] f79795n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a */
        public final InterfaceC20591j f79796a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC20606y f79797b;

        /* JADX INFO: renamed from: c */
        public final C14582c f79798c;

        /* JADX INFO: renamed from: d */
        public final int f79799d;

        /* JADX INFO: renamed from: e */
        public final byte[] f79800e;

        /* JADX INFO: renamed from: f */
        public final C15681b0 f79801f;

        /* JADX INFO: renamed from: g */
        public final int f79802g;

        /* JADX INFO: renamed from: h */
        public final C18822o1 f79803h;

        /* JADX INFO: renamed from: i */
        public int f79804i;

        /* JADX INFO: renamed from: j */
        public long f79805j;

        /* JADX INFO: renamed from: k */
        public int f79806k;

        /* JADX INFO: renamed from: l */
        public long f79807l;

        public a(InterfaceC20591j interfaceC20591j, InterfaceC20606y interfaceC20606y, C14582c c14582c) throws C18798j2 {
            this.f79796a = interfaceC20591j;
            this.f79797b = interfaceC20606y;
            this.f79798c = c14582c;
            int iMax = Math.max(1, c14582c.f79818c / 10);
            this.f79802g = iMax;
            C15681b0 c15681b0 = new C15681b0(c14582c.f79822g);
            c15681b0.m80457v();
            int iM80457v = c15681b0.m80457v();
            this.f79799d = iM80457v;
            int i10 = c14582c.f79817b;
            int i11 = (((c14582c.f79820e - (i10 * 4)) * 8) / (c14582c.f79821f * i10)) + 1;
            if (iM80457v == i11) {
                int iM80638l = C15703m0.m80638l(iMax, iM80457v);
                this.f79800e = new byte[c14582c.f79820e * iM80638l];
                this.f79801f = new C15681b0(iM80638l * m75903h(iM80457v, i10));
                int i12 = ((c14582c.f79818c * c14582c.f79820e) * 8) / iM80457v;
                this.f79803h = new C18822o1.b().m91474e0("audio/raw").m91450G(i12).m91469Z(i12).m91466W(m75903h(iMax, i10)).m91451H(c14582c.f79817b).m91475f0(c14582c.f79818c).m91468Y(2).m91448E();
                return;
            }
            StringBuilder sb2 = new StringBuilder(56);
            sb2.append("Expected frames per block: ");
            sb2.append(i11);
            sb2.append("; got: ");
            sb2.append(iM80457v);
            throw C18798j2.m91184a(sb2.toString(), null);
        }

        /* JADX INFO: renamed from: h */
        public static int m75903h(int i10, int i11) {
            return i10 * 2 * i11;
        }

        @Override // p393ic.C14581b.b
        /* JADX INFO: renamed from: a */
        public void mo75904a(int i10, long j10) {
            this.f79796a.mo9216u(new C14584e(this.f79798c, this.f79799d, i10, j10));
            this.f79797b.mo88149e(this.f79803h);
        }

        @Override // p393ic.C14581b.b
        /* JADX INFO: renamed from: b */
        public void mo75905b(long j10) {
            this.f79804i = 0;
            this.f79805j = j10;
            this.f79806k = 0;
            this.f79807l = 0L;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p393ic.C14581b.b
        /* JADX INFO: renamed from: c */
        public boolean mo75906c(p754yb.InterfaceC20590i r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f79802g
                int r1 = r6.f79806k
                int r1 = r6.m75909f(r1)
                int r0 = r0 - r1
                int r1 = r6.f79799d
                int r0 = p456ld.C15703m0.m80638l(r0, r1)
                ic.c r1 = r6.f79798c
                int r1 = r1.f79820e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f79804i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f79800e
                int r5 = r6.f79804i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f79804i
                int r4 = r4 + r3
                r6.f79804i = r4
                goto L1e
            L3e:
                int r7 = r6.f79804i
                ic.c r8 = r6.f79798c
                int r8 = r8.f79820e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f79800e
                ld.b0 r9 = r6.f79801f
                r6.m75907d(r8, r7, r9)
                int r8 = r6.f79804i
                ic.c r9 = r6.f79798c
                int r9 = r9.f79820e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f79804i = r8
                ld.b0 r7 = r6.f79801f
                int r7 = r7.m80441f()
                yb.y r8 = r6.f79797b
                ld.b0 r9 = r6.f79801f
                r8.m97150a(r9, r7)
                int r8 = r6.f79806k
                int r8 = r8 + r7
                r6.f79806k = r8
                int r7 = r6.m75909f(r8)
                int r8 = r6.f79802g
                if (r7 < r8) goto L75
                r6.m75911i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f79806k
                int r7 = r6.m75909f(r7)
                if (r7 <= 0) goto L82
                r6.m75911i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p393ic.C14581b.a.mo75906c(yb.i, long):boolean");
        }

        /* JADX INFO: renamed from: d */
        public final void m75907d(byte[] bArr, int i10, C15681b0 c15681b0) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f79798c.f79817b; i12++) {
                    m75908e(bArr, i11, i12, c15681b0.m80439d());
                }
            }
            int iM75910g = m75910g(this.f79799d * i10);
            c15681b0.m80434P(0);
            c15681b0.m80433O(iM75910g);
        }

        /* JADX INFO: renamed from: e */
        public final void m75908e(byte[] bArr, int i10, int i11, byte[] bArr2) {
            C14582c c14582c = this.f79798c;
            int i12 = c14582c.f79820e;
            int i13 = c14582c.f79817b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iM80646p = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f79795n[iMin];
            int i18 = ((i10 * this.f79799d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iM80646p & 255);
            bArr2[i18 + 1] = (byte) (iM80646p >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iM80646p = C15703m0.m80646p(iM80646p + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iM80646p & 255);
                bArr2[i18 + 1] = (byte) (iM80646p >> 8);
                int i22 = iMin + f79794m[i20];
                int[] iArr = f79795n;
                iMin = C15703m0.m80646p(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        /* JADX INFO: renamed from: f */
        public final int m75909f(int i10) {
            return i10 / (this.f79798c.f79817b * 2);
        }

        /* JADX INFO: renamed from: g */
        public final int m75910g(int i10) {
            return m75903h(i10, this.f79798c.f79817b);
        }

        /* JADX INFO: renamed from: i */
        public final void m75911i(int i10) {
            long jM80582D0 = this.f79805j + C15703m0.m80582D0(this.f79807l, 1000000L, this.f79798c.f79818c);
            int iM75910g = m75910g(i10);
            this.f79797b.mo88146b(jM80582D0, 1, iM75910g, this.f79806k - iM75910g, null);
            this.f79807l += (long) i10;
            this.f79806k -= iM75910g;
        }
    }

    /* JADX INFO: renamed from: ic.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo75904a(int i10, long j10) throws C18798j2;

        /* JADX INFO: renamed from: b */
        void mo75905b(long j10);

        /* JADX INFO: renamed from: c */
        boolean mo75906c(InterfaceC20590i interfaceC20590i, long j10) throws IOException;
    }

    /* JADX INFO: renamed from: ic.b$c */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20591j f79808a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC20606y f79809b;

        /* JADX INFO: renamed from: c */
        public final C14582c f79810c;

        /* JADX INFO: renamed from: d */
        public final C18822o1 f79811d;

        /* JADX INFO: renamed from: e */
        public final int f79812e;

        /* JADX INFO: renamed from: f */
        public long f79813f;

        /* JADX INFO: renamed from: g */
        public int f79814g;

        /* JADX INFO: renamed from: h */
        public long f79815h;

        public c(InterfaceC20591j interfaceC20591j, InterfaceC20606y interfaceC20606y, C14582c c14582c, String str, int i10) throws C18798j2 {
            this.f79808a = interfaceC20591j;
            this.f79809b = interfaceC20606y;
            this.f79810c = c14582c;
            int i11 = (c14582c.f79817b * c14582c.f79821f) / 8;
            int i12 = c14582c.f79820e;
            if (i12 == i11) {
                int i13 = c14582c.f79818c;
                int i14 = i13 * i11 * 8;
                int iMax = Math.max(i11, (i13 * i11) / 10);
                this.f79812e = iMax;
                this.f79811d = new C18822o1.b().m91474e0(str).m91450G(i14).m91469Z(i14).m91466W(iMax).m91451H(c14582c.f79817b).m91475f0(c14582c.f79818c).m91468Y(i10).m91448E();
                return;
            }
            StringBuilder sb2 = new StringBuilder(50);
            sb2.append("Expected block size: ");
            sb2.append(i11);
            sb2.append("; got: ");
            sb2.append(i12);
            throw C18798j2.m91184a(sb2.toString(), null);
        }

        @Override // p393ic.C14581b.b
        /* JADX INFO: renamed from: a */
        public void mo75904a(int i10, long j10) {
            this.f79808a.mo9216u(new C14584e(this.f79810c, 1, i10, j10));
            this.f79809b.mo88149e(this.f79811d);
        }

        @Override // p393ic.C14581b.b
        /* JADX INFO: renamed from: b */
        public void mo75905b(long j10) {
            this.f79813f = j10;
            this.f79814g = 0;
            this.f79815h = 0L;
        }

        @Override // p393ic.C14581b.b
        /* JADX INFO: renamed from: c */
        public boolean mo75906c(InterfaceC20590i interfaceC20590i, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f79814g) < (i11 = this.f79812e)) {
                int iM97151f = this.f79809b.m97151f(interfaceC20590i, (int) Math.min(i11 - i10, j11), true);
                if (iM97151f == -1) {
                    j11 = 0;
                } else {
                    this.f79814g += iM97151f;
                    j11 -= (long) iM97151f;
                }
            }
            C14582c c14582c = this.f79810c;
            int i12 = c14582c.f79820e;
            int i13 = this.f79814g / i12;
            if (i13 > 0) {
                long jM80582D0 = this.f79813f + C15703m0.m80582D0(this.f79815h, 1000000L, c14582c.f79818c);
                int i14 = i13 * i12;
                int i15 = this.f79814g - i14;
                this.f79809b.mo88146b(jM80582D0, 1, i14, i15, null);
                this.f79815h += (long) i13;
                this.f79814g = i15;
            }
            return j11 <= 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m75896b() {
        return new InterfaceC20589h[]{new C14581b()};
    }

    /* JADX INFO: renamed from: c */
    private void m75897c() {
        C15678a.m80396h(this.f79788b);
        C15703m0.m80634j(this.f79787a);
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        this.f79789c = j10 == 0 ? 0 : 4;
        b bVar = this.f79791e;
        if (bVar != null) {
            bVar.mo75905b(j11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m75898d(InterfaceC20590i interfaceC20590i) throws IOException {
        C15678a.m80394f(interfaceC20590i.getPosition() == 0);
        int i10 = this.f79792f;
        if (i10 != -1) {
            interfaceC20590i.mo97094i(i10);
            this.f79789c = 4;
        } else {
            if (!C14583d.m75912a(interfaceC20590i)) {
                throw C18798j2.m91184a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC20590i.mo97094i((int) (interfaceC20590i.mo9212f() - interfaceC20590i.getPosition()));
            this.f79789c = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m75899e(InterfaceC20590i interfaceC20590i) throws IOException {
        C14582c c14582cM75913b = C14583d.m75913b(interfaceC20590i);
        int i10 = c14582cM75913b.f79816a;
        if (i10 == 17) {
            this.f79791e = new a(this.f79787a, this.f79788b, c14582cM75913b);
        } else if (i10 == 6) {
            this.f79791e = new c(this.f79787a, this.f79788b, c14582cM75913b, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f79791e = new c(this.f79787a, this.f79788b, c14582cM75913b, "audio/g711-mlaw", -1);
        } else {
            int iM93283a = C19307l0.m93283a(i10, c14582cM75913b.f79821f);
            if (iM93283a == 0) {
                int i11 = c14582cM75913b.f79816a;
                StringBuilder sb2 = new StringBuilder(40);
                sb2.append("Unsupported WAV format type: ");
                sb2.append(i11);
                throw C18798j2.m91186c(sb2.toString());
            }
            this.f79791e = new c(this.f79787a, this.f79788b, c14582cM75913b, "audio/raw", iM93283a);
        }
        this.f79789c = 3;
    }

    /* JADX INFO: renamed from: f */
    public final void m75900f(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f79790d = C14583d.m75914c(interfaceC20590i);
        this.f79789c = 2;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f79787a = interfaceC20591j;
        this.f79788b = interfaceC20591j.mo9215l(0, 1);
        interfaceC20591j.mo9214j();
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        m75897c();
        int i10 = this.f79789c;
        if (i10 == 0) {
            m75898d(interfaceC20590i);
            return 0;
        }
        if (i10 == 1) {
            m75900f(interfaceC20590i);
            return 0;
        }
        if (i10 == 2) {
            m75899e(interfaceC20590i);
            return 0;
        }
        if (i10 == 3) {
            m75902k(interfaceC20590i);
            return 0;
        }
        if (i10 == 4) {
            return m75901j(interfaceC20590i);
        }
        C11759a0.m64510a();
        return 0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        return C14583d.m75912a(interfaceC20590i);
    }

    /* JADX INFO: renamed from: j */
    public final int m75901j(InterfaceC20590i interfaceC20590i) throws IOException {
        C15678a.m80394f(this.f79793g != -1);
        return ((b) C15678a.m80393e(this.f79791e)).mo75906c(interfaceC20590i, this.f79793g - interfaceC20590i.getPosition()) ? -1 : 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m75902k(InterfaceC20590i interfaceC20590i) throws IOException {
        Pair<Long, Long> pairM75916e = C14583d.m75916e(interfaceC20590i);
        this.f79792f = ((Long) pairM75916e.first).intValue();
        long jLongValue = ((Long) pairM75916e.second).longValue();
        long j10 = this.f79790d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f79793g = ((long) this.f79792f) + jLongValue;
        long length = interfaceC20590i.getLength();
        if (length != -1) {
            long j11 = this.f79793g;
            if (j11 > length) {
                StringBuilder sb2 = new StringBuilder(69);
                sb2.append("Data exceeds input length: ");
                sb2.append(j11);
                sb2.append(", ");
                sb2.append(length);
                C15710s.m80717i("WavExtractor", sb2.toString());
                this.f79793g = length;
            }
        }
        ((b) C15678a.m80393e(this.f79791e)).mo75904a(this.f79792f, this.f79793g);
        this.f79789c = 4;
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }
}
