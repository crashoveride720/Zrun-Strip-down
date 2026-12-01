package p745y2;

import java.util.HashMap;
import java.util.Iterator;
import p321f3.C13527j1;
import p321f3.InterfaceC13505c0;
import p359h3.InterfaceC14142y;
import p384i3.C14468f;
import p384i3.InterfaceC14464b;
import p567q2.AbstractC17569k0;
import p614rp.C18246q0;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p771z2.C20942a4;

/* JADX INFO: renamed from: y2.m */
/* JADX INFO: loaded from: classes.dex */
public class C20452m implements InterfaceC20517x2 {

    /* JADX INFO: renamed from: b */
    public final C14468f f100763b;

    /* JADX INFO: renamed from: c */
    public final long f100764c;

    /* JADX INFO: renamed from: d */
    public final long f100765d;

    /* JADX INFO: renamed from: e */
    public final long f100766e;

    /* JADX INFO: renamed from: f */
    public final long f100767f;

    /* JADX INFO: renamed from: g */
    public final int f100768g;

    /* JADX INFO: renamed from: h */
    public final boolean f100769h;

    /* JADX INFO: renamed from: i */
    public final long f100770i;

    /* JADX INFO: renamed from: j */
    public final boolean f100771j;

    /* JADX INFO: renamed from: k */
    public final HashMap<C20942a4, c> f100772k;

    /* JADX INFO: renamed from: l */
    public long f100773l;

    /* JADX INFO: renamed from: y2.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public C14468f f100774a;

        /* JADX INFO: renamed from: b */
        public int f100775b = 50000;

        /* JADX INFO: renamed from: c */
        public int f100776c = 50000;

        /* JADX INFO: renamed from: d */
        public int f100777d = 1000;

        /* JADX INFO: renamed from: e */
        public int f100778e = 2000;

        /* JADX INFO: renamed from: f */
        public int f100779f = -1;

        /* JADX INFO: renamed from: g */
        public boolean f100780g = false;

        /* JADX INFO: renamed from: h */
        public int f100781h = 0;

        /* JADX INFO: renamed from: i */
        public boolean f100782i = false;

        /* JADX INFO: renamed from: j */
        public boolean f100783j;

        /* JADX INFO: renamed from: a */
        public C20452m m96499a() {
            C18598a.m90018g(!this.f100783j);
            this.f100783j = true;
            if (this.f100774a == null) {
                this.f100774a = new C14468f(true, 65536);
            }
            return new C20452m(this.f100774a, this.f100775b, this.f100776c, this.f100777d, this.f100778e, this.f100779f, this.f100780g, this.f100781h, this.f100782i);
        }

        /* JADX INFO: renamed from: b */
        public b m96500b(int i10, int i11, int i12, int i13) {
            C18598a.m90018g(!this.f100783j);
            C20452m.m96482t(i12, 0, "bufferForPlaybackMs", "0");
            C20452m.m96482t(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
            C20452m.m96482t(i10, i12, "minBufferMs", "bufferForPlaybackMs");
            C20452m.m96482t(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            C20452m.m96482t(i11, i10, "maxBufferMs", "minBufferMs");
            this.f100775b = i10;
            this.f100776c = i11;
            this.f100777d = i12;
            this.f100778e = i13;
            return this;
        }
    }

    /* JADX INFO: renamed from: y2.m$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public boolean f100784a;

        /* JADX INFO: renamed from: b */
        public int f100785b;

        public c() {
        }
    }

    public C20452m(C14468f c14468f, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        m96482t(i12, 0, "bufferForPlaybackMs", "0");
        m96482t(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m96482t(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        m96482t(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m96482t(i11, i10, "maxBufferMs", "minBufferMs");
        m96482t(i15, 0, "backBufferDurationMs", "0");
        this.f100763b = c14468f;
        this.f100764c = C18643w0.m90371K0(i10);
        this.f100765d = C18643w0.m90371K0(i11);
        this.f100766e = C18643w0.m90371K0(i12);
        this.f100767f = C18643w0.m90371K0(i13);
        this.f100768g = i14;
        this.f100769h = z10;
        this.f100770i = C18643w0.m90371K0(i15);
        this.f100771j = z11;
        this.f100772k = new HashMap<>();
        this.f100773l = -1L;
    }

    /* JADX INFO: renamed from: t */
    public static void m96482t(int i10, int i11, String str, String str2) {
        C18598a.m90013b(i10 >= i11, str + " cannot be less than " + str2);
    }

    /* JADX INFO: renamed from: w */
    public static int m96483w(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
                return 13107200;
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
                return 131072;
            case 4:
                return 26214400;
            case 5:
            case 6:
                return 131072;
            default:
                C18246q0.m88765a();
                return 0;
        }
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: e */
    public InterfaceC14464b mo96484e() {
        return this.f100763b;
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: i */
    public void mo96485i(C20942a4 c20942a4) {
        m96496x(c20942a4);
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: j */
    public void mo96486j(C20942a4 c20942a4) {
        m96496x(c20942a4);
        if (this.f100772k.isEmpty()) {
            this.f100773l = -1L;
        }
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: k */
    public boolean mo96487k(InterfaceC20517x2.a aVar) {
        c cVar = (c) C18598a.m90016e(this.f100772k.get(aVar.f101106a));
        boolean z10 = true;
        boolean z11 = this.f100763b.m75716f() >= m96495v();
        long jMin = this.f100764c;
        float f10 = aVar.f101111f;
        if (f10 > 1.0f) {
            jMin = Math.min(C18643w0.m90403a0(jMin, f10), this.f100765d);
        }
        long jMax = Math.max(jMin, 500000L);
        long j10 = aVar.f101110e;
        if (j10 < jMax) {
            if (!this.f100769h && z11) {
                z10 = false;
            }
            cVar.f100784a = z10;
            if (!z10 && j10 < 500000) {
                C18642w.m90344i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= this.f100765d || z11) {
            cVar.f100784a = false;
        }
        return cVar.f100784a;
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: l */
    public boolean mo96488l(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar, long j10) {
        Iterator<c> it = this.f100772k.values().iterator();
        while (it.hasNext()) {
            if (it.next().f100784a) {
                return false;
            }
        }
        return true;
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: m */
    public void mo96489m(InterfaceC20517x2.a aVar, C13527j1 c13527j1, InterfaceC14142y[] interfaceC14142yArr) {
        c cVar = (c) C18598a.m90016e(this.f100772k.get(aVar.f101106a));
        int iM96494u = this.f100768g;
        if (iM96494u == -1) {
            iM96494u = m96494u(interfaceC14142yArr);
        }
        cVar.f100785b = iM96494u;
        m96498z();
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: n */
    public boolean mo96490n(C20942a4 c20942a4) {
        return this.f100771j;
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: p */
    public long mo96491p(C20942a4 c20942a4) {
        return this.f100770i;
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: q */
    public boolean mo96492q(InterfaceC20517x2.a aVar) {
        long jM90421g0 = C18643w0.m90421g0(aVar.f101110e, aVar.f101111f);
        long jMin = aVar.f101113h ? this.f100767f : this.f100766e;
        long j10 = aVar.f101114i;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(j10 / 2, jMin);
        }
        if (jMin <= 0 || jM90421g0 >= jMin) {
            return true;
        }
        return !this.f100769h && this.f100763b.m75716f() >= m96495v();
    }

    @Override // p745y2.InterfaceC20517x2
    /* JADX INFO: renamed from: r */
    public void mo96493r(C20942a4 c20942a4) {
        long id2 = Thread.currentThread().getId();
        long j10 = this.f100773l;
        C18598a.m90019h(j10 == -1 || j10 == id2, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f100773l = id2;
        if (!this.f100772k.containsKey(c20942a4)) {
            this.f100772k.put(c20942a4, new c());
        }
        m96497y(c20942a4);
    }

    /* JADX INFO: renamed from: u */
    public int m96494u(InterfaceC14142y[] interfaceC14142yArr) {
        int iM96483w = 0;
        for (InterfaceC14142y interfaceC14142y : interfaceC14142yArr) {
            if (interfaceC14142y != null) {
                iM96483w += m96483w(interfaceC14142y.mo72415h().f89558c);
            }
        }
        return Math.max(13107200, iM96483w);
    }

    /* JADX INFO: renamed from: v */
    public int m96495v() {
        Iterator<c> it = this.f100772k.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += it.next().f100785b;
        }
        return i10;
    }

    /* JADX INFO: renamed from: x */
    public final void m96496x(C20942a4 c20942a4) {
        if (this.f100772k.remove(c20942a4) != null) {
            m96498z();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m96497y(C20942a4 c20942a4) {
        c cVar = (c) C18598a.m90016e(this.f100772k.get(c20942a4));
        int i10 = this.f100768g;
        if (i10 == -1) {
            i10 = 13107200;
        }
        cVar.f100785b = i10;
        cVar.f100784a = false;
    }

    /* JADX INFO: renamed from: z */
    public final void m96498z() {
        boolean zIsEmpty = this.f100772k.isEmpty();
        C14468f c14468f = this.f100763b;
        if (zIsEmpty) {
            c14468f.m75717g();
        } else {
            c14468f.m75718h(m96495v());
        }
    }

    public C20452m() {
        this(new C14468f(true, 65536), 50000, 50000, 1000, 2000, -1, false, 0, false);
    }
}
