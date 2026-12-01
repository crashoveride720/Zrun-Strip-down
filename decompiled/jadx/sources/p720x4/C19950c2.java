package p720x4;

import android.util.SparseArray;
import androidx.media3.common.C1072a;
import com.qix.library.sdk.BTConstants;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15407z;
import p567q2.C17549a0;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p647u2.C18949g;
import p694w4.C19657a;
import p694w4.C19659c;
import p694w4.InterfaceC19658b;
import p718x2.C19874l;

/* JADX INFO: renamed from: x4.c2 */
/* JADX INFO: loaded from: classes.dex */
public final class C19950c2 {

    /* JADX INFO: renamed from: u */
    public static final long f98956u = C18643w0.m90371K0(500);

    /* JADX INFO: renamed from: a */
    public final String f98957a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19658b.a f98958b;

    /* JADX INFO: renamed from: c */
    public final b f98959c;

    /* JADX INFO: renamed from: d */
    public final boolean f98960d;

    /* JADX INFO: renamed from: e */
    public final SparseArray<c> f98961e;

    /* JADX INFO: renamed from: f */
    public final C1072a f98962f;

    /* JADX INFO: renamed from: g */
    public final boolean f98963g;

    /* JADX INFO: renamed from: h */
    public boolean f98964h;

    /* JADX INFO: renamed from: i */
    public boolean f98965i;

    /* JADX INFO: renamed from: j */
    public int f98966j;

    /* JADX INFO: renamed from: k */
    public long f98967k;

    /* JADX INFO: renamed from: l */
    public long f98968l;

    /* JADX INFO: renamed from: m */
    public long f98969m;

    /* JADX INFO: renamed from: n */
    public InterfaceC19658b f98970n;

    /* JADX INFO: renamed from: o */
    public int f98971o;

    /* JADX INFO: renamed from: p */
    public boolean f98972p;

    /* JADX INFO: renamed from: q */
    public boolean f98973q;

    /* JADX INFO: renamed from: r */
    public long f98974r;

    /* JADX INFO: renamed from: s */
    public volatile int f98975s;

    /* JADX INFO: renamed from: t */
    public volatile int f98976t;

    /* JADX INFO: renamed from: x4.c2$a */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: x4.c2$b */
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo94697b(int i10, C1072a c1072a, int i11, int i12);

        /* JADX INFO: renamed from: d */
        void mo94698d();

        /* JADX INFO: renamed from: e */
        void mo94699e(long j10, long j11);
    }

    /* JADX INFO: renamed from: x4.c2$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C1072a f98977a;

        /* JADX INFO: renamed from: b */
        public final int f98978b;

        /* JADX INFO: renamed from: c */
        public long f98979c;

        /* JADX INFO: renamed from: d */
        public long f98980d;

        /* JADX INFO: renamed from: e */
        public int f98981e;

        /* JADX INFO: renamed from: f */
        public long f98982f;

        public c(C1072a c1072a, int i10) {
            this.f98977a = c1072a;
            this.f98978b = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m94700a() {
            long j10 = this.f98982f;
            if (j10 <= 0) {
                return -2147483647;
            }
            long j11 = this.f98980d;
            if (j11 <= 0) {
                return -2147483647;
            }
            long j12 = this.f98979c;
            if (j10 == j12) {
                return -2147483647;
            }
            return (int) C18643w0.m90393V0(j11, 8000000L, j10 - j12);
        }
    }

    public C19950c2(String str, InterfaceC19658b.a aVar, b bVar, int i10, boolean z10, C1072a c1072a, boolean z11) {
        this.f98957a = str;
        this.f98958b = aVar;
        this.f98959c = bVar;
        boolean z12 = false;
        C18598a.m90012a(i10 == 0 || i10 == 1);
        this.f98971o = i10;
        this.f98960d = z10;
        this.f98963g = z11;
        if ((i10 == 0 && c1072a == null) || (i10 == 1 && c1072a != null)) {
            z12 = true;
        }
        C18598a.m90013b(z12, "appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.");
        this.f98962f = c1072a;
        this.f98961e = new SparseArray<>();
        this.f98966j = -2;
        this.f98974r = -9223372036854775807L;
        this.f98968l = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: h */
    public static List<byte[]> m94682h(C1072a c1072a, C1072a c1072a2) {
        if (c1072a.m5408f(c1072a2)) {
            return c1072a.f4707r;
        }
        if (!Objects.equals(c1072a2.f4704o, "video/avc") || !Objects.equals(c1072a.f4704o, "video/avc") || c1072a2.f4707r.size() != 2 || c1072a.f4707r.size() != 2 || !Arrays.equals(c1072a2.f4707r.get(1), c1072a.f4707r.get(1))) {
            return null;
        }
        int i10 = 0;
        byte[] bArr = c1072a2.f4707r.get(0);
        byte[] bArr2 = c1072a.f4707r.get(0);
        int length = C18949g.f96222a.length + 3;
        if (length >= bArr.length || bArr.length != bArr2.length) {
            return null;
        }
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (i11 != length && bArr[i11] != bArr2[i11]) {
                return null;
            }
        }
        while (true) {
            byte[] bArr3 = C18949g.f96222a;
            if (i10 >= bArr3.length) {
                if ((bArr[bArr3.length] & BTConstants.NOTIFY_TYPE_OTHER) == 7 && bArr[bArr3.length + 1] != 0) {
                    return bArr2[length] >= bArr[length] ? c1072a.f4707r : c1072a2.f4707r;
                }
                return null;
            }
            if (bArr[i10] != bArr3[i10]) {
                return null;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: j */
    public static c m94683j(SparseArray<c> sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        c cVarValueAt = sparseArray.valueAt(0);
        for (int i10 = 1; i10 < sparseArray.size(); i10++) {
            c cVarValueAt2 = sparseArray.valueAt(i10);
            if (cVarValueAt2.f98982f < cVarValueAt.f98982f) {
                cVarValueAt = cVarValueAt2;
            }
        }
        return cVarValueAt;
    }

    /* JADX INFO: renamed from: a */
    public void m94684a(C1072a c1072a) throws a, C19659c {
        String str = c1072a.f4704o;
        int iM85621j = C17549a0.m85621j(str);
        C18598a.m90013b(iM85621j == 1 || iM85621j == 2, "Unsupported track format: " + str);
        if (iM85621j == 2) {
            c1072a = c1072a.m5405b().m5488x0((c1072a.f4673A + this.f98975s) % 360).m5454P();
            if (this.f98971o == 1) {
                List<byte[]> listM94682h = m94682h(c1072a, (C1072a) C18598a.m90016e(this.f98962f));
                if (listM94682h == null) {
                    throw new a("Switching to MUXER_MODE_APPEND will fail.");
                }
                c1072a = c1072a.m5405b().m5475k0(listM94682h).m5454P();
            }
        }
        if (this.f98971o != 2) {
            int i10 = this.f98976t;
            C18598a.m90019h(i10 > 0, "The track count should be set before the formats are added.");
            C18598a.m90019h(this.f98961e.size() < i10, "All track formats have already been added.");
            C18598a.m90019h(!C18643w0.m90440p(this.f98961e, iM85621j), "There is already a track of type " + iM85621j);
            m94688e();
            this.f98961e.put(iM85621j, new c(c1072a, this.f98970n.mo94077k1(c1072a)));
            C19874l.m94510f("Muxer", "InputFormat", -9223372036854775807L, "%s:%s", C18643w0.m90437n0(iM85621j), c1072a);
            if (c1072a.f4701l != null) {
                for (int i11 = 0; i11 < c1072a.f4701l.m85987e(); i11++) {
                    this.f98970n.mo94078n0(c1072a.f4701l.m85986d(i11));
                }
            }
            if (this.f98961e.size() == i10) {
                this.f98964h = true;
                return;
            }
            return;
        }
        if (iM85621j != 2) {
            if (iM85621j == 1) {
                C18598a.m90018g(C18643w0.m90440p(this.f98961e, 1));
                C1072a c1072a2 = this.f98961e.get(1).f98977a;
                if (!Objects.equals(c1072a2.f4704o, c1072a.f4704o)) {
                    throw new a("Audio format mismatch - sampleMimeType: " + c1072a2.f4704o + " != " + c1072a.f4704o);
                }
                if (c1072a2.f4679G != c1072a.f4679G) {
                    throw new a("Audio format mismatch - channelCount: " + c1072a2.f4679G + " != " + c1072a.f4679G);
                }
                if (c1072a2.f4680H == c1072a.f4680H) {
                    if (!c1072a2.m5408f(c1072a)) {
                        throw new a("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new a("Audio format mismatch - sampleRate: " + c1072a2.f4680H + " != " + c1072a.f4680H);
            }
            return;
        }
        C18598a.m90018g(C18643w0.m90440p(this.f98961e, 2));
        C1072a c1072a3 = this.f98961e.get(2).f98977a;
        if (!Objects.equals(c1072a3.f4704o, c1072a.f4704o)) {
            throw new a("Video format mismatch - sampleMimeType: " + c1072a3.f4704o + " != " + c1072a.f4704o);
        }
        if (c1072a3.f4711v != c1072a.f4711v) {
            throw new a("Video format mismatch - width: " + c1072a3.f4711v + " != " + c1072a.f4711v);
        }
        if (c1072a3.f4712w != c1072a.f4712w) {
            throw new a("Video format mismatch - height: " + c1072a3.f4712w + " != " + c1072a.f4712w);
        }
        if (c1072a3.f4673A == c1072a.f4673A) {
            if (!c1072a.m5408f((C1072a) C18598a.m90016e(this.f98962f))) {
                throw new a("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new a("Video format mismatch - rotationDegrees: " + c1072a3.f4673A + " != " + c1072a.f4673A);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m94685b(int i10, long j10) {
        if ((this.f98960d && i10 != 2 && C18643w0.m90440p(this.f98961e, 2) && this.f98974r == -9223372036854775807L) || !this.f98964h) {
            return false;
        }
        if (this.f98961e.size() == 1) {
            return true;
        }
        long j11 = j10 - this.f98961e.get(i10).f98982f;
        long j12 = f98956u;
        if (j11 > j12 && C17549a0.m85621j(((c) C18598a.m90016e(m94683j(this.f98961e))).f98977a.f4704o) == i10) {
            return true;
        }
        if (i10 != this.f98966j) {
            this.f98967k = ((c) C18598a.m90016e(m94683j(this.f98961e))).f98982f;
        }
        return j10 - this.f98967k <= j12;
    }

    /* JADX INFO: renamed from: c */
    public void m94686c() {
        C18598a.m90018g(this.f98971o == 1);
        this.f98971o = 2;
    }

    /* JADX INFO: renamed from: d */
    public void m94687d(int i10) {
        if (this.f98964h && C18643w0.m90440p(this.f98961e, i10)) {
            c cVar = this.f98961e.get(i10);
            this.f98968l = Math.max(0L, Math.min(this.f98968l, cVar.f98979c));
            this.f98969m = Math.max(this.f98969m, cVar.f98982f);
            this.f98959c.mo94697b(i10, cVar.f98977a, cVar.m94700a(), cVar.f98981e);
            C19874l.m94510f("Muxer", "InputEnded", cVar.f98982f, "%s", C18643w0.m90437n0(i10));
            if (this.f98971o != 1) {
                this.f98961e.delete(i10);
                if (this.f98961e.size() == 0) {
                    this.f98965i = true;
                    C19874l.m94509e("Muxer", "OutputEnded", this.f98969m);
                }
            } else if (i10 == 2) {
                this.f98972p = true;
            } else if (i10 == 1) {
                this.f98973q = true;
            }
            long jM90425h1 = C18643w0.m90425h1(this.f98969m - this.f98968l);
            if (this.f98971o == 1 && this.f98972p && (this.f98973q || this.f98976t == 1)) {
                this.f98959c.mo94699e(jM90425h1, m94690g());
            } else if (this.f98965i) {
                this.f98959c.mo94699e(jM90425h1, m94690g());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m94688e() throws C19659c {
        if (this.f98970n == null) {
            this.f98970n = this.f98958b.mo94081c(this.f98957a);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m94689f(int i10) throws C19659c {
        if (i10 == 0 && this.f98971o == 1) {
            return;
        }
        this.f98964h = false;
        InterfaceC19658b interfaceC19658b = this.f98970n;
        if (interfaceC19658b != null) {
            try {
                interfaceC19658b.close();
            } catch (C19659c e10) {
                if (i10 != 1 || !((String) C18598a.m90016e(e10.getMessage())).equals("Failed to stop the MediaMuxer")) {
                    throw e10;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m94690g() {
        long length = new File(this.f98957a).length();
        if (length > 0) {
            return length;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC15407z<String> m94691i(int i10) {
        return this.f98958b.mo94079a(i10);
    }

    /* JADX INFO: renamed from: k */
    public boolean m94692k() {
        if (!this.f98965i) {
            if (this.f98971o != 1 || !this.f98972p) {
                return false;
            }
            if (!this.f98973q && this.f98976t != 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public void m94693l(int i10) {
        C18598a.m90019h(this.f98961e.size() == 0 || this.f98975s == i10, "The additional rotation cannot be changed after adding track formats.");
        this.f98975s = i10;
    }

    /* JADX INFO: renamed from: m */
    public void m94694m(int i10) {
        if (this.f98971o == 2) {
            return;
        }
        C18598a.m90019h(this.f98961e.size() == 0, "The track count cannot be changed after adding track formats.");
        this.f98976t = i10;
    }

    /* JADX INFO: renamed from: n */
    public boolean m94695n(String str) {
        return m94691i(C17549a0.m85621j(str)).contains(str);
    }

    /* JADX INFO: renamed from: o */
    public boolean m94696o(int i10, ByteBuffer byteBuffer, boolean z10, long j10) throws C19659c {
        long j11;
        long j12;
        C18598a.m90012a(C18643w0.m90440p(this.f98961e, i10));
        c cVar = this.f98961e.get(i10);
        boolean zM94685b = m94685b(i10, j10);
        C19874l.m94510f("Muxer", "CanWriteSample", j10, "%s:%s", C18643w0.m90437n0(i10), Boolean.valueOf(zM94685b));
        if (i10 == 2) {
            if (this.f98974r == -9223372036854775807L) {
                this.f98974r = j10;
            }
        } else if (i10 == 1 && this.f98960d && C18643w0.m90440p(this.f98961e, 2)) {
            long j13 = this.f98974r;
            if (j13 != -9223372036854775807L && j10 < j13) {
                this.f98959c.mo94698d();
                return true;
            }
        }
        if (!zM94685b) {
            return false;
        }
        if (cVar.f98981e == 0) {
            if (i10 != 2 || !C18643w0.m90440p(this.f98961e, 1) || this.f98960d || (this.f98963g && j10 <= 0)) {
                j12 = j10;
            } else {
                C18598a.m90018g(this.f98974r != -9223372036854775807L);
                C18642w.m90344i("MuxerWrapper", "Applying workarounds for edit list: shifting only the first video timestamp to zero.");
                j12 = 0;
            }
            cVar.f98979c = j12;
            j11 = j12;
        } else {
            j11 = j10;
        }
        cVar.f98981e++;
        cVar.f98980d += (long) byteBuffer.remaining();
        cVar.f98982f = Math.max(cVar.f98982f, j11);
        this.f98959c.mo94698d();
        C18598a.m90020i(this.f98970n);
        this.f98970n.mo94076O0(cVar.f98978b, byteBuffer, new C19657a(j11, byteBuffer.remaining(), z10 ? 1 : 0));
        C19874l.m94510f("Muxer", "AcceptedInput", j11, "%s", C18643w0.m90437n0(i10));
        this.f98966j = i10;
        return true;
    }
}
