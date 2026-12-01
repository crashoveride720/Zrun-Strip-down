package p649u4;

import android.util.Pair;
import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import okhttp3.internal.http.StatusLine;
import p472m3.C15876i0;
import p472m3.C15896s0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: u4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18960b implements InterfaceC15889p {

    /* JADX INFO: renamed from: h */
    public static final InterfaceC15898u f96364h = new InterfaceC15898u() { // from class: u4.a
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C18960b.m92145b();
        }
    };

    /* JADX INFO: renamed from: a */
    public InterfaceC15893r f96365a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15888o0 f96366b;

    /* JADX INFO: renamed from: e */
    public b f96369e;

    /* JADX INFO: renamed from: c */
    public int f96367c = 0;

    /* JADX INFO: renamed from: d */
    public long f96368d = -1;

    /* JADX INFO: renamed from: f */
    public int f96370f = -1;

    /* JADX INFO: renamed from: g */
    public long f96371g = -1;

    /* JADX INFO: renamed from: u4.b$a */
    public static final class a implements b {

        /* JADX INFO: renamed from: m */
        public static final int[] f96372m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n */
        public static final int[] f96373n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a */
        public final InterfaceC15893r f96374a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC15888o0 f96375b;

        /* JADX INFO: renamed from: c */
        public final C18961c f96376c;

        /* JADX INFO: renamed from: d */
        public final int f96377d;

        /* JADX INFO: renamed from: e */
        public final byte[] f96378e;

        /* JADX INFO: renamed from: f */
        public final C18615i0 f96379f;

        /* JADX INFO: renamed from: g */
        public final int f96380g;

        /* JADX INFO: renamed from: h */
        public final C1072a f96381h;

        /* JADX INFO: renamed from: i */
        public int f96382i;

        /* JADX INFO: renamed from: j */
        public long f96383j;

        /* JADX INFO: renamed from: k */
        public int f96384k;

        /* JADX INFO: renamed from: l */
        public long f96385l;

        public a(InterfaceC15893r interfaceC15893r, InterfaceC15888o0 interfaceC15888o0, C18961c c18961c) throws C17555d0 {
            this.f96374a = interfaceC15893r;
            this.f96375b = interfaceC15888o0;
            this.f96376c = c18961c;
            int iMax = Math.max(1, c18961c.f96396c / 10);
            this.f96380g = iMax;
            C18615i0 c18615i0 = new C18615i0(c18961c.f96400g);
            c18615i0.m90088D();
            int iM90088D = c18615i0.m90088D();
            this.f96377d = iM90088D;
            int i10 = c18961c.f96395b;
            int i11 = (((c18961c.f96398e - (i10 * 4)) * 8) / (c18961c.f96399f * i10)) + 1;
            if (iM90088D != i11) {
                throw C17555d0.m85644a("Expected frames per block: " + i11 + "; got: " + iM90088D, null);
            }
            int iM90428j = C18643w0.m90428j(iMax, iM90088D);
            this.f96378e = new byte[c18961c.f96398e * iM90428j];
            this.f96379f = new C18615i0(iM90428j * m92152h(iM90088D, i10));
            int i12 = ((c18961c.f96396c * c18961c.f96398e) * 8) / iM90088D;
            this.f96381h = new C1072a.b().m5489y0("audio/raw").m5457S(i12).m5484t0(i12).m5479o0(m92152h(iMax, i10)).m5458T(c18961c.f96395b).m5490z0(c18961c.f96396c).m5483s0(2).m5454P();
        }

        /* JADX INFO: renamed from: h */
        public static int m92152h(int i10, int i11) {
            return i10 * 2 * i11;
        }

        @Override // p649u4.C18960b.b
        /* JADX INFO: renamed from: a */
        public void mo92153a(int i10, long j10) {
            C18963e c18963e = new C18963e(this.f96376c, this.f96377d, i10, j10);
            this.f96374a.mo72505u(c18963e);
            this.f96375b.mo72592a(this.f96381h);
            this.f96375b.m81266d(c18963e.mo72506f());
        }

        @Override // p649u4.C18960b.b
        /* JADX INFO: renamed from: b */
        public void mo92154b(long j10) {
            this.f96382i = 0;
            this.f96383j = j10;
            this.f96384k = 0;
            this.f96385l = 0L;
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
        @Override // p649u4.C18960b.b
        /* JADX INFO: renamed from: c */
        public boolean mo92155c(p472m3.InterfaceC15891q r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f96380g
                int r1 = r6.f96384k
                int r1 = r6.m92158f(r1)
                int r0 = r0 - r1
                int r1 = r6.f96377d
                int r0 = p631t2.C18643w0.m90428j(r0, r1)
                u4.c r1 = r6.f96376c
                int r1 = r1.f96398e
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
                int r3 = r6.f96382i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f96378e
                int r5 = r6.f96382i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f96382i
                int r4 = r4 + r3
                r6.f96382i = r4
                goto L1e
            L3e:
                int r7 = r6.f96382i
                u4.c r8 = r6.f96376c
                int r8 = r8.f96398e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f96378e
                t2.i0 r9 = r6.f96379f
                r6.m92156d(r8, r7, r9)
                int r8 = r6.f96382i
                u4.c r9 = r6.f96376c
                int r9 = r9.f96398e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f96382i = r8
                t2.i0 r7 = r6.f96379f
                int r7 = r7.m90121j()
                m3.o0 r8 = r6.f96375b
                t2.i0 r9 = r6.f96379f
                r8.m81268f(r9, r7)
                int r8 = r6.f96384k
                int r8 = r8 + r7
                r6.f96384k = r8
                int r7 = r6.m92158f(r8)
                int r8 = r6.f96380g
                if (r7 < r8) goto L75
                r6.m92160i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f96384k
                int r7 = r6.m92158f(r7)
                if (r7 <= 0) goto L82
                r6.m92160i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p649u4.C18960b.a.mo92155c(m3.q, long):boolean");
        }

        /* JADX INFO: renamed from: d */
        public final void m92156d(byte[] bArr, int i10, C18615i0 c18615i0) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f96376c.f96395b; i12++) {
                    m92157e(bArr, i11, i12, c18615i0.m90119f());
                }
            }
            int iM92159g = m92159g(this.f96377d * i10);
            c18615i0.m90112a0(0);
            c18615i0.m90110Z(iM92159g);
        }

        /* JADX INFO: renamed from: e */
        public final void m92157e(byte[] bArr, int i10, int i11, byte[] bArr2) {
            C18961c c18961c = this.f96376c;
            int i12 = c18961c.f96398e;
            int i13 = c18961c.f96395b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iM90436n = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f96373n[iMin];
            int i18 = ((i10 * this.f96377d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iM90436n & 255);
            bArr2[i18 + 1] = (byte) (iM90436n >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iM90436n = C18643w0.m90436n(iM90436n + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iM90436n & 255);
                bArr2[i18 + 1] = (byte) (iM90436n >> 8);
                int i22 = iMin + f96372m[i20];
                int[] iArr = f96373n;
                iMin = C18643w0.m90436n(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        /* JADX INFO: renamed from: f */
        public final int m92158f(int i10) {
            return i10 / (this.f96376c.f96395b * 2);
        }

        /* JADX INFO: renamed from: g */
        public final int m92159g(int i10) {
            return m92152h(i10, this.f96376c.f96395b);
        }

        /* JADX INFO: renamed from: i */
        public final void m92160i(int i10) {
            long jM90393V0 = this.f96383j + C18643w0.m90393V0(this.f96385l, 1000000L, this.f96376c.f96396c);
            int iM92159g = m92159g(i10);
            this.f96375b.mo72593b(jM90393V0, 1, iM92159g, this.f96384k - iM92159g, null);
            this.f96385l += (long) i10;
            this.f96384k -= iM92159g;
        }
    }

    /* JADX INFO: renamed from: u4.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo92153a(int i10, long j10) throws C17555d0;

        /* JADX INFO: renamed from: b */
        void mo92154b(long j10);

        /* JADX INFO: renamed from: c */
        boolean mo92155c(InterfaceC15891q interfaceC15891q, long j10) throws IOException;
    }

    /* JADX INFO: renamed from: u4.b$c */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15893r f96386a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC15888o0 f96387b;

        /* JADX INFO: renamed from: c */
        public final C18961c f96388c;

        /* JADX INFO: renamed from: d */
        public final C1072a f96389d;

        /* JADX INFO: renamed from: e */
        public final int f96390e;

        /* JADX INFO: renamed from: f */
        public long f96391f;

        /* JADX INFO: renamed from: g */
        public int f96392g;

        /* JADX INFO: renamed from: h */
        public long f96393h;

        public c(InterfaceC15893r interfaceC15893r, InterfaceC15888o0 interfaceC15888o0, C18961c c18961c, String str, int i10) throws C17555d0 {
            this.f96386a = interfaceC15893r;
            this.f96387b = interfaceC15888o0;
            this.f96388c = c18961c;
            int i11 = (c18961c.f96395b * c18961c.f96399f) / 8;
            if (c18961c.f96398e != i11) {
                throw C17555d0.m85644a("Expected block size: " + i11 + "; got: " + c18961c.f96398e, null);
            }
            int i12 = c18961c.f96396c;
            int i13 = i12 * i11 * 8;
            int iMax = Math.max(i11, (i12 * i11) / 10);
            this.f96390e = iMax;
            this.f96389d = new C1072a.b().m5461W("audio/wav").m5489y0(str).m5457S(i13).m5484t0(i13).m5479o0(iMax).m5458T(c18961c.f96395b).m5490z0(c18961c.f96396c).m5483s0(i10).m5454P();
        }

        @Override // p649u4.C18960b.b
        /* JADX INFO: renamed from: a */
        public void mo92153a(int i10, long j10) {
            C18963e c18963e = new C18963e(this.f96388c, 1, i10, j10);
            this.f96386a.mo72505u(c18963e);
            this.f96387b.mo72592a(this.f96389d);
            this.f96387b.m81266d(c18963e.mo72506f());
        }

        @Override // p649u4.C18960b.b
        /* JADX INFO: renamed from: b */
        public void mo92154b(long j10) {
            this.f96391f = j10;
            this.f96392g = 0;
            this.f96393h = 0L;
        }

        @Override // p649u4.C18960b.b
        /* JADX INFO: renamed from: c */
        public boolean mo92155c(InterfaceC15891q interfaceC15891q, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f96392g) < (i11 = this.f96390e)) {
                int iM81267e = this.f96387b.m81267e(interfaceC15891q, (int) Math.min(i11 - i10, j11), true);
                if (iM81267e == -1) {
                    j11 = 0;
                } else {
                    this.f96392g += iM81267e;
                    j11 -= (long) iM81267e;
                }
            }
            C18961c c18961c = this.f96388c;
            int i12 = c18961c.f96398e;
            int i13 = this.f96392g / i12;
            if (i13 > 0) {
                long jM90393V0 = this.f96391f + C18643w0.m90393V0(this.f96393h, 1000000L, c18961c.f96396c);
                int i14 = i13 * i12;
                int i15 = this.f96392g - i14;
                this.f96387b.mo72593b(jM90393V0, 1, i14, i15, null);
                this.f96393h += (long) i13;
                this.f96392g = i15;
            }
            return j11 <= 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m92145b() {
        return new InterfaceC15889p[]{new C18960b()};
    }

    /* JADX INFO: renamed from: c */
    private void m92146c() {
        C18598a.m90020i(this.f96366b);
        C18643w0.m90423h(this.f96365a);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f96367c = j10 == 0 ? 0 : 4;
        b bVar = this.f96369e;
        if (bVar != null) {
            bVar.mo92154b(j11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m92147d(InterfaceC15891q interfaceC15891q) throws IOException {
        C18598a.m90018g(interfaceC15891q.getPosition() == 0);
        int i10 = this.f96370f;
        if (i10 != -1) {
            interfaceC15891q.mo81224i(i10);
            this.f96367c = 4;
        } else {
            if (!C18962d.m92161a(interfaceC15891q)) {
                throw C17555d0.m85644a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC15891q.mo81224i((int) (interfaceC15891q.mo81221f() - interfaceC15891q.getPosition()));
            this.f96367c = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m92148e(InterfaceC15891q interfaceC15891q) throws IOException {
        C18961c c18961cM92162b = C18962d.m92162b(interfaceC15891q);
        int i10 = c18961cM92162b.f96394a;
        if (i10 == 17) {
            this.f96369e = new a(this.f96365a, this.f96366b, c18961cM92162b);
        } else if (i10 == 6) {
            this.f96369e = new c(this.f96365a, this.f96366b, c18961cM92162b, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f96369e = new c(this.f96365a, this.f96366b, c18961cM92162b, "audio/g711-mlaw", -1);
        } else {
            int iM81300a = C15896s0.m81300a(i10, c18961cM92162b.f96399f);
            if (iM81300a == 0) {
                throw C17555d0.m85646c("Unsupported WAV format type: " + c18961cM92162b.f96394a);
            }
            this.f96369e = new c(this.f96365a, this.f96366b, c18961cM92162b, "audio/raw", iM81300a);
        }
        this.f96367c = 3;
    }

    /* JADX INFO: renamed from: f */
    public final void m92149f(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f96368d = C18962d.m92163c(interfaceC15891q);
        this.f96367c = 2;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f96365a = interfaceC15893r;
        this.f96366b = interfaceC15893r.mo72503l(0, 1);
        interfaceC15893r.mo72500j();
    }

    /* JADX INFO: renamed from: h */
    public final int m92150h(InterfaceC15891q interfaceC15891q) throws IOException {
        C18598a.m90018g(this.f96371g != -1);
        return ((b) C18598a.m90016e(this.f96369e)).mo92155c(interfaceC15891q, this.f96371g - interfaceC15891q.getPosition()) ? -1 : 0;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        return C18962d.m92161a(interfaceC15891q);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        m92146c();
        int i10 = this.f96367c;
        if (i10 == 0) {
            m92147d(interfaceC15891q);
            return 0;
        }
        if (i10 == 1) {
            m92149f(interfaceC15891q);
            return 0;
        }
        if (i10 == 2) {
            m92148e(interfaceC15891q);
            return 0;
        }
        if (i10 == 3) {
            m92151m(interfaceC15891q);
            return 0;
        }
        if (i10 == 4) {
            return m92150h(interfaceC15891q);
        }
        C11759a0.m64510a();
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m92151m(InterfaceC15891q interfaceC15891q) throws IOException {
        Pair<Long, Long> pairM92165e = C18962d.m92165e(interfaceC15891q);
        this.f96370f = ((Long) pairM92165e.first).intValue();
        long jLongValue = ((Long) pairM92165e.second).longValue();
        long j10 = this.f96368d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f96371g = ((long) this.f96370f) + jLongValue;
        long length = interfaceC15891q.getLength();
        if (length != -1 && this.f96371g > length) {
            C18642w.m90344i("WavExtractor", "Data exceeds input length: " + this.f96371g + ", " + length);
            this.f96371g = length;
        }
        ((b) C18598a.m90016e(this.f96369e)).mo92153a(this.f96370f, this.f96371g);
        this.f96367c = 4;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }
}
