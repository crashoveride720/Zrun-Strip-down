package p633t4;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18627o0;

/* JADX INFO: renamed from: t4.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18654c0 implements InterfaceC15889p {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC15898u f94599l = new InterfaceC15898u() { // from class: t4.b0
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C18654c0.m90521b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final C18627o0 f94600a;

    /* JADX INFO: renamed from: b */
    public final SparseArray<a> f94601b;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f94602c;

    /* JADX INFO: renamed from: d */
    public final C18650a0 f94603d;

    /* JADX INFO: renamed from: e */
    public boolean f94604e;

    /* JADX INFO: renamed from: f */
    public boolean f94605f;

    /* JADX INFO: renamed from: g */
    public boolean f94606g;

    /* JADX INFO: renamed from: h */
    public long f94607h;

    /* JADX INFO: renamed from: i */
    public C18689z f94608i;

    /* JADX INFO: renamed from: j */
    public InterfaceC15893r f94609j;

    /* JADX INFO: renamed from: k */
    public boolean f94610k;

    /* JADX INFO: renamed from: t4.c0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18673m f94611a;

        /* JADX INFO: renamed from: b */
        public final C18627o0 f94612b;

        /* JADX INFO: renamed from: c */
        public final C18613h0 f94613c = new C18613h0(new byte[64]);

        /* JADX INFO: renamed from: d */
        public boolean f94614d;

        /* JADX INFO: renamed from: e */
        public boolean f94615e;

        /* JADX INFO: renamed from: f */
        public boolean f94616f;

        /* JADX INFO: renamed from: g */
        public int f94617g;

        /* JADX INFO: renamed from: h */
        public long f94618h;

        public a(InterfaceC18673m interfaceC18673m, C18627o0 c18627o0) {
            this.f94611a = interfaceC18673m;
            this.f94612b = c18627o0;
        }

        /* JADX INFO: renamed from: a */
        public void m90523a(C18615i0 c18615i0) throws C17555d0 {
            c18615i0.m90128q(this.f94613c.f94447a, 0, 3);
            this.f94613c.m90073p(0);
            m90524b();
            c18615i0.m90128q(this.f94613c.f94447a, 0, this.f94617g);
            this.f94613c.m90073p(0);
            m90525c();
            this.f94611a.mo90516d(this.f94618h, 4);
            this.f94611a.mo90515c(c18615i0);
            this.f94611a.mo90517e(false);
        }

        /* JADX INFO: renamed from: b */
        public final void m90524b() {
            this.f94613c.m90075r(8);
            this.f94614d = this.f94613c.m90064g();
            this.f94615e = this.f94613c.m90064g();
            this.f94613c.m90075r(6);
            this.f94617g = this.f94613c.m90065h(8);
        }

        /* JADX INFO: renamed from: c */
        public final void m90525c() {
            this.f94618h = 0L;
            if (this.f94614d) {
                this.f94613c.m90075r(4);
                long jM90065h = ((long) this.f94613c.m90065h(3)) << 30;
                this.f94613c.m90075r(1);
                long jM90065h2 = jM90065h | ((long) (this.f94613c.m90065h(15) << 15));
                this.f94613c.m90075r(1);
                long jM90065h3 = jM90065h2 | ((long) this.f94613c.m90065h(15));
                this.f94613c.m90075r(1);
                if (!this.f94616f && this.f94615e) {
                    this.f94613c.m90075r(4);
                    long jM90065h4 = ((long) this.f94613c.m90065h(3)) << 30;
                    this.f94613c.m90075r(1);
                    long jM90065h5 = jM90065h4 | ((long) (this.f94613c.m90065h(15) << 15));
                    this.f94613c.m90075r(1);
                    long jM90065h6 = jM90065h5 | ((long) this.f94613c.m90065h(15));
                    this.f94613c.m90075r(1);
                    this.f94612b.m90226b(jM90065h6);
                    this.f94616f = true;
                }
                this.f94618h = this.f94612b.m90226b(jM90065h3);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m90526d() {
            this.f94616f = false;
            this.f94611a.mo90513a();
        }
    }

    public C18654c0(C18627o0 c18627o0) {
        this.f94600a = c18627o0;
        this.f94602c = new C18615i0(4096);
        this.f94601b = new SparseArray<>();
        this.f94603d = new C18650a0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m90521b() {
        return new InterfaceC15889p[]{new C18654c0()};
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        boolean z10 = this.f94600a.m90230f() == -9223372036854775807L;
        if (!z10) {
            long jM90228d = this.f94600a.m90228d();
            z10 = (jM90228d == -9223372036854775807L || jM90228d == 0 || jM90228d == j11) ? false : true;
        }
        if (z10) {
            this.f94600a.m90232i(j11);
        }
        C18689z c18689z = this.f94608i;
        if (c18689z != null) {
            c18689z.m81145h(j11);
        }
        for (int i10 = 0; i10 < this.f94601b.size(); i10++) {
            this.f94601b.valueAt(i10).m90526d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m90522c(long j10) {
        if (this.f94610k) {
            return;
        }
        this.f94610k = true;
        if (this.f94603d.m90503c() == -9223372036854775807L) {
            this.f94609j.mo72505u(new InterfaceC15878j0.b(this.f94603d.m90503c()));
            return;
        }
        C18689z c18689z = new C18689z(this.f94603d.m90504d(), this.f94603d.m90503c(), j10);
        this.f94608i = c18689z;
        this.f94609j.mo72505u(c18689z.m81139b());
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f94609j = interfaceC15893r;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        byte[] bArr = new byte[14];
        interfaceC15891q.mo81226k(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & CommandCode.COMMAND_REQ_UPDATE_CON) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC15891q.mo81222g(bArr[13] & 7);
        interfaceC15891q.mo81226k(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        InterfaceC18673m c18675n;
        C18598a.m90020i(this.f94609j);
        long length = interfaceC15891q.getLength();
        if (length != -1 && !this.f94603d.m90505e()) {
            return this.f94603d.m90507g(interfaceC15891q, c15876i0);
        }
        m90522c(length);
        C18689z c18689z = this.f94608i;
        if (c18689z != null && c18689z.m81141d()) {
            return this.f94608i.m81140c(interfaceC15891q, c15876i0);
        }
        interfaceC15891q.mo81219d();
        long jMo81221f = length != -1 ? length - interfaceC15891q.mo81221f() : -1L;
        if ((jMo81221f != -1 && jMo81221f < 4) || !interfaceC15891q.mo81218b(this.f94602c.m90119f(), 0, 4, true)) {
            return -1;
        }
        this.f94602c.m90112a0(0);
        int iM90132u = this.f94602c.m90132u();
        if (iM90132u == 441) {
            return -1;
        }
        if (iM90132u == 442) {
            interfaceC15891q.mo81226k(this.f94602c.m90119f(), 0, 10);
            this.f94602c.m90112a0(9);
            interfaceC15891q.mo81224i((this.f94602c.m90096L() & 7) + 14);
            return 0;
        }
        if (iM90132u == 443) {
            interfaceC15891q.mo81226k(this.f94602c.m90119f(), 0, 2);
            this.f94602c.m90112a0(0);
            interfaceC15891q.mo81224i(this.f94602c.m90104T() + 6);
            return 0;
        }
        if (((iM90132u & (-256)) >> 8) != 1) {
            interfaceC15891q.mo81224i(1);
            return 0;
        }
        int i10 = iM90132u & 255;
        a aVar = this.f94601b.get(i10);
        if (!this.f94604e) {
            if (aVar == null) {
                if (i10 == 189) {
                    c18675n = new C18653c("video/mp2p");
                    this.f94605f = true;
                    this.f94607h = interfaceC15891q.getPosition();
                } else if ((iM90132u & 224) == 192) {
                    c18675n = new C18683t("video/mp2p");
                    this.f94605f = true;
                    this.f94607h = interfaceC15891q.getPosition();
                } else if ((iM90132u & 240) == 224) {
                    c18675n = new C18675n("video/mp2p");
                    this.f94606g = true;
                    this.f94607h = interfaceC15891q.getPosition();
                } else {
                    c18675n = null;
                }
                if (c18675n != null) {
                    c18675n.mo90518f(this.f94609j, new InterfaceC18672l0.d(i10, 256));
                    aVar = new a(c18675n, this.f94600a);
                    this.f94601b.put(i10, aVar);
                }
            }
            if (interfaceC15891q.getPosition() > ((this.f94605f && this.f94606g) ? this.f94607h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f94604e = true;
                this.f94609j.mo72500j();
            }
        }
        interfaceC15891q.mo81226k(this.f94602c.m90119f(), 0, 2);
        this.f94602c.m90112a0(0);
        int iM90104T = this.f94602c.m90104T() + 6;
        if (aVar == null) {
            interfaceC15891q.mo81224i(iM90104T);
        } else {
            this.f94602c.m90107W(iM90104T);
            interfaceC15891q.readFully(this.f94602c.m90119f(), 0, iM90104T);
            this.f94602c.m90112a0(6);
            aVar.m90523a(this.f94602c);
            C18615i0 c18615i0 = this.f94602c;
            c18615i0.m90110Z(c18615i0.m90113b());
        }
        return 0;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }

    public C18654c0() {
        this(new C18627o0(0L));
    }
}
