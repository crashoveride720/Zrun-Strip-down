package p041c3;

import android.graphics.Bitmap;
import androidx.media3.common.C1072a;
import com.android.mltcode.paycertification.utils.Constant;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p321f3.InterfaceC13505c0;
import p631t2.C18598a;
import p631t2.C18633r0;
import p692w2.C19651e;
import p692w2.C19652f;
import p745y2.AbstractC20428i;
import p745y2.C20471p0;
import p745y2.C20507v2;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: c3.f */
/* JADX INFO: loaded from: classes.dex */
public class C2106f extends AbstractC20428i {

    /* JADX INFO: renamed from: A */
    public int f9691A;

    /* JADX INFO: renamed from: B */
    public int f9692B;

    /* JADX INFO: renamed from: C */
    public C1072a f9693C;

    /* JADX INFO: renamed from: D */
    public InterfaceC2102b f9694D;

    /* JADX INFO: renamed from: E */
    public C19652f f9695E;

    /* JADX INFO: renamed from: F */
    public InterfaceC2104d f9696F;

    /* JADX INFO: renamed from: G */
    public Bitmap f9697G;

    /* JADX INFO: renamed from: H */
    public boolean f9698H;

    /* JADX INFO: renamed from: I */
    public b f9699I;

    /* JADX INFO: renamed from: J */
    public b f9700J;

    /* JADX INFO: renamed from: K */
    public int f9701K;

    /* JADX INFO: renamed from: L */
    public boolean f9702L;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2102b.a f9703s;

    /* JADX INFO: renamed from: t */
    public final C19652f f9704t;

    /* JADX INFO: renamed from: u */
    public final ArrayDeque<a> f9705u;

    /* JADX INFO: renamed from: v */
    public boolean f9706v;

    /* JADX INFO: renamed from: w */
    public boolean f9707w;

    /* JADX INFO: renamed from: x */
    public a f9708x;

    /* JADX INFO: renamed from: y */
    public long f9709y;

    /* JADX INFO: renamed from: z */
    public long f9710z;

    /* JADX INFO: renamed from: c3.f$a */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public static final a f9711c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a */
        public final long f9712a;

        /* JADX INFO: renamed from: b */
        public final long f9713b;

        public a(long j10, long j11) {
            this.f9712a = j10;
            this.f9713b = j11;
        }
    }

    /* JADX INFO: renamed from: c3.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f9714a;

        /* JADX INFO: renamed from: b */
        public final long f9715b;

        /* JADX INFO: renamed from: c */
        public Bitmap f9716c;

        public b(int i10, long j10) {
            this.f9714a = i10;
            this.f9715b = j10;
        }

        /* JADX INFO: renamed from: a */
        public long m9066a() {
            return this.f9715b;
        }

        /* JADX INFO: renamed from: b */
        public Bitmap m9067b() {
            return this.f9716c;
        }

        /* JADX INFO: renamed from: c */
        public int m9068c() {
            return this.f9714a;
        }

        /* JADX INFO: renamed from: d */
        public boolean m9069d() {
            return this.f9716c != null;
        }

        /* JADX INFO: renamed from: e */
        public void m9070e(Bitmap bitmap) {
            this.f9716c = bitmap;
        }
    }

    public C2106f(InterfaceC2102b.a aVar, InterfaceC2104d interfaceC2104d) {
        super(4);
        this.f9703s = aVar;
        this.f9696F = m9049v0(interfaceC2104d);
        this.f9704t = C19652f.m94055w();
        this.f9708x = a.f9711c;
        this.f9705u = new ArrayDeque<>();
        this.f9710z = -9223372036854775807L;
        this.f9709y = -9223372036854775807L;
        this.f9691A = 0;
        this.f9692B = 1;
    }

    /* JADX INFO: renamed from: B0 */
    private void m9048B0(long j10) {
        this.f9709y = j10;
        while (!this.f9705u.isEmpty() && j10 >= this.f9705u.peek().f9712a) {
            this.f9708x = this.f9705u.removeFirst();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public static InterfaceC2104d m9049v0(InterfaceC2104d interfaceC2104d) {
        return interfaceC2104d == null ? InterfaceC2104d.f9689a : interfaceC2104d;
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m9050A0() throws C20471p0 {
        return true;
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m9051C0(long j10, long j11, Bitmap bitmap, long j12) throws C20471p0 {
        long j13 = j12 - j10;
        if (!m9054F0() && j13 >= 30000) {
            return false;
        }
        this.f9696F.mo9046b(j12 - this.f9708x.f9713b, bitmap);
        return true;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m9052D0() {
        this.f9695E = null;
        this.f9691A = 0;
        this.f9710z = -9223372036854775807L;
        InterfaceC2102b interfaceC2102b = this.f9694D;
        if (interfaceC2102b != null) {
            interfaceC2102b.release();
            this.f9694D = null;
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m9053E0(InterfaceC2104d interfaceC2104d) {
        this.f9696F = m9049v0(interfaceC2104d);
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m9054F0() {
        boolean z10 = getState() == 2;
        int i10 = this.f9692B;
        if (i10 == 0) {
            return z10;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 3) {
            return false;
        }
        C11759a0.m64510a();
        return false;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: a */
    public boolean mo629a() {
        return this.f9707w;
    }

    @Override // p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: b */
    public int mo9055b(C1072a c1072a) {
        return this.f9703s.mo9042b(c1072a);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: c */
    public boolean mo631c() {
        int i10 = this.f9692B;
        if (i10 != 3) {
            return i10 == 0 && this.f9698H;
        }
        return true;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: d0 */
    public void mo633d0() {
        this.f9693C = null;
        this.f9708x = a.f9711c;
        this.f9705u.clear();
        m9052D0();
        this.f9696F.mo9045a();
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: e0 */
    public void mo635e0(boolean z10, boolean z11) throws C20471p0 {
        this.f9692B = z11 ? 1 : 0;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: g0 */
    public void mo636g0(long j10, boolean z10) throws C20471p0 {
        m9063x0(1);
        this.f9707w = false;
        this.f9706v = false;
        this.f9697G = null;
        this.f9699I = null;
        this.f9700J = null;
        this.f9698H = false;
        this.f9695E = null;
        InterfaceC2102b interfaceC2102b = this.f9694D;
        if (interfaceC2102b != null) {
            interfaceC2102b.flush();
        }
        this.f9705u.clear();
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    public String getName() {
        return "ImageRenderer";
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: h */
    public void mo9056h(long j10, long j11) throws C20471p0 {
        if (this.f9707w) {
            return;
        }
        if (this.f9693C == null) {
            C20507v2 c20507v2M96425V = m96425V();
            this.f9704t.mo9047f();
            int iM96440o0 = m96440o0(c20507v2M96425V, this.f9704t, 2);
            if (iM96440o0 != -5) {
                if (iM96440o0 == -4) {
                    C18598a.m90018g(this.f9704t.m94044l());
                    this.f9706v = true;
                    this.f9707w = true;
                    return;
                }
                return;
            }
            this.f9693C = (C1072a) C18598a.m90020i(c20507v2M96425V.f101089b);
            this.f9702L = true;
        }
        if (this.f9694D != null || m9065z0()) {
            try {
                C18633r0.m90317a("drainAndFeedDecoder");
                while (m9060t0(j10, j11)) {
                }
                while (m9061u0(j10)) {
                }
                C18633r0.m90318b();
            } catch (C2103c e10) {
                throw m96421R(e10, null, 4003);
            }
        }
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: h0 */
    public void mo637h0() {
        m9052D0();
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: j0 */
    public void mo638j0() {
        m9052D0();
        m9063x0(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9057m0(C1072a[] c1072aArr, long j10, long j11, InterfaceC13505c0.b bVar) throws C20471p0 {
        super.mo9057m0(c1072aArr, j10, j11, bVar);
        if (this.f9708x.f9713b != -9223372036854775807L) {
            if (this.f9705u.isEmpty()) {
                long j12 = this.f9710z;
                if (j12 != -9223372036854775807L) {
                    long j13 = this.f9709y;
                    if (j13 != -9223372036854775807L) {
                    }
                }
            }
            this.f9705u.add(new a(this.f9710z, j11));
            return;
        }
        this.f9708x = new a(-9223372036854775807L, j11);
    }

    @Override // p745y2.AbstractC20428i, p745y2.C20503u3.b
    /* JADX INFO: renamed from: p */
    public void mo641p(int i10, Object obj) throws C20471p0 {
        if (i10 != 15) {
            super.mo641p(i10, obj);
        } else {
            m9053E0(obj instanceof InterfaceC2104d ? (InterfaceC2104d) obj : null);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m9058r0(C1072a c1072a) {
        int iMo9042b = this.f9703s.mo9042b(c1072a);
        return iMo9042b == InterfaceC20518x3.m96837o(4) || iMo9042b == InterfaceC20518x3.m96837o(3);
    }

    /* JADX INFO: renamed from: s0 */
    public final Bitmap m9059s0(int i10) {
        C18598a.m90020i(this.f9697G);
        int width = this.f9697G.getWidth() / ((C1072a) C18598a.m90020i(this.f9693C)).f4686N;
        int height = this.f9697G.getHeight() / ((C1072a) C18598a.m90020i(this.f9693C)).f4687O;
        int i11 = this.f9693C.f4686N;
        return Bitmap.createBitmap(this.f9697G, (i10 % i11) * width, (i10 / i11) * height, width, height);
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m9060t0(long j10, long j11) throws C20471p0, C2103c {
        if (this.f9697G != null && this.f9699I == null) {
            return false;
        }
        if (this.f9692B == 0 && getState() != 2) {
            return false;
        }
        if (this.f9697G == null) {
            C18598a.m90020i(this.f9694D);
            AbstractC2105e abstractC2105eMo9033a = this.f9694D.mo9033a();
            if (abstractC2105eMo9033a == null) {
                return false;
            }
            if (((AbstractC2105e) C18598a.m90020i(abstractC2105eMo9033a)).m94044l()) {
                if (this.f9691A == 3) {
                    m9052D0();
                    C18598a.m90020i(this.f9693C);
                    m9065z0();
                } else {
                    ((AbstractC2105e) C18598a.m90020i(abstractC2105eMo9033a)).mo9040s();
                    if (this.f9705u.isEmpty()) {
                        this.f9707w = true;
                    }
                }
                return false;
            }
            C18598a.m90021j(abstractC2105eMo9033a.f9690e, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f9697G = abstractC2105eMo9033a.f9690e;
            ((AbstractC2105e) C18598a.m90020i(abstractC2105eMo9033a)).mo9040s();
        }
        if (!this.f9698H || this.f9697G == null || this.f9699I == null) {
            return false;
        }
        C18598a.m90020i(this.f9693C);
        C1072a c1072a = this.f9693C;
        int i10 = c1072a.f4686N;
        boolean z10 = ((i10 == 1 && c1072a.f4687O == 1) || i10 == -1 || c1072a.f4687O == -1) ? false : true;
        if (!this.f9699I.m9069d()) {
            b bVar = this.f9699I;
            bVar.m9070e(z10 ? m9059s0(bVar.m9068c()) : (Bitmap) C18598a.m90020i(this.f9697G));
        }
        if (!m9051C0(j10, j11, (Bitmap) C18598a.m90020i(this.f9699I.m9067b()), this.f9699I.m9066a())) {
            return false;
        }
        m9048B0(((b) C18598a.m90020i(this.f9699I)).m9066a());
        this.f9692B = 3;
        if (!z10 || ((b) C18598a.m90020i(this.f9699I)).m9068c() == (((C1072a) C18598a.m90020i(this.f9693C)).f4687O * ((C1072a) C18598a.m90020i(this.f9693C)).f4686N) - 1) {
            this.f9697G = null;
        }
        this.f9699I = this.f9700J;
        this.f9700J = null;
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m9061u0(long j10) throws C19651e {
        if (this.f9698H && this.f9699I != null) {
            return false;
        }
        C20507v2 c20507v2M96425V = m96425V();
        InterfaceC2102b interfaceC2102b = this.f9694D;
        if (interfaceC2102b == null || this.f9691A == 3 || this.f9706v) {
            return false;
        }
        if (this.f9695E == null) {
            C19652f c19652fMo78863d = interfaceC2102b.mo78863d();
            this.f9695E = c19652fMo78863d;
            if (c19652fMo78863d == null) {
                return false;
            }
        }
        int i10 = this.f9691A;
        C19652f c19652f = this.f9695E;
        if (i10 == 2) {
            C18598a.m90020i(c19652f);
            this.f9695E.m94049r(4);
            ((InterfaceC2102b) C18598a.m90020i(this.f9694D)).m9044e(this.f9695E);
            this.f9695E = null;
            this.f9691A = 3;
            return false;
        }
        int iM96440o0 = m96440o0(c20507v2M96425V, c19652f, 0);
        if (iM96440o0 == -5) {
            this.f9693C = (C1072a) C18598a.m90020i(c20507v2M96425V.f101089b);
            this.f9702L = true;
            this.f9691A = 2;
            return true;
        }
        if (iM96440o0 != -4) {
            if (iM96440o0 == -3) {
                return false;
            }
            C11759a0.m64510a();
            return false;
        }
        this.f9695E.m94058u();
        ByteBuffer byteBuffer = this.f9695E.f98245d;
        boolean z10 = (byteBuffer != null && byteBuffer.remaining() > 0) || ((C19652f) C18598a.m90020i(this.f9695E)).m94044l();
        if (z10) {
            ((C19652f) C18598a.m90020i(this.f9695E)).f98243b = this.f9693C;
            ((InterfaceC2102b) C18598a.m90020i(this.f9694D)).m9044e((C19652f) C18598a.m90020i(this.f9695E));
            this.f9701K = 0;
        }
        m9064y0(j10, (C19652f) C18598a.m90020i(this.f9695E));
        if (((C19652f) C18598a.m90020i(this.f9695E)).m94044l()) {
            this.f9706v = true;
            this.f9695E = null;
            return false;
        }
        this.f9710z = Math.max(this.f9710z, ((C19652f) C18598a.m90020i(this.f9695E)).f98247f);
        if (z10) {
            this.f9695E = null;
        } else {
            ((C19652f) C18598a.m90020i(this.f9695E)).mo9047f();
        }
        return !this.f9698H;
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m9062w0(b bVar) {
        return ((C1072a) C18598a.m90020i(this.f9693C)).f4686N == -1 || this.f9693C.f4687O == -1 || bVar.m9068c() == (((C1072a) C18598a.m90020i(this.f9693C)).f4687O * this.f9693C.f4686N) - 1;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m9063x0(int i10) {
        this.f9692B = Math.min(this.f9692B, i10);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m9064y0(long j10, C19652f c19652f) {
        boolean z10 = true;
        if (c19652f.m94044l()) {
            this.f9698H = true;
            return;
        }
        b bVar = new b(this.f9701K, c19652f.f98247f);
        this.f9700J = bVar;
        this.f9701K++;
        if (!this.f9698H) {
            long jM9066a = bVar.m9066a();
            boolean z11 = jM9066a - 30000 <= j10 && j10 <= 30000 + jM9066a;
            b bVar2 = this.f9699I;
            boolean z12 = bVar2 != null && bVar2.m9066a() <= j10 && j10 < jM9066a;
            boolean zM9062w0 = m9062w0((b) C18598a.m90020i(this.f9700J));
            if (!z11 && !z12 && !zM9062w0) {
                z10 = false;
            }
            this.f9698H = z10;
            if (z12 && !z11) {
                return;
            }
        }
        this.f9699I = this.f9700J;
        this.f9700J = null;
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m9065z0() throws C20471p0 {
        if (!m9050A0()) {
            return false;
        }
        if (!this.f9702L) {
            return true;
        }
        if (!m9058r0((C1072a) C18598a.m90016e(this.f9693C))) {
            throw m96421R(new C2103c("Provided decoder factory can't create decoder for format."), this.f9693C, Constant.RESULT_CODE_4005);
        }
        InterfaceC2102b interfaceC2102b = this.f9694D;
        if (interfaceC2102b != null) {
            interfaceC2102b.release();
        }
        this.f9694D = this.f9703s.mo9041a();
        this.f9702L = false;
        return true;
    }
}
