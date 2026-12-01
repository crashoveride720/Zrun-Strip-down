package p321f3;

import android.content.Context;
import androidx.media3.common.C1072a;
import com.baidu.p055ar.C3007c0;
import com.baidu.p055ar.C3091e0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kg.AbstractC15407z;
import p025b3.InterfaceC1510w;
import p384i3.InterfaceC14467e;
import p384i3.InterfaceC14472j;
import p405j4.C14742h;
import p405j4.C14749o;
import p405j4.InterfaceC14753s;
import p416jg.InterfaceC14897t;
import p472m3.C15876i0;
import p472m3.C15883m;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17590w;
import p631t2.C18598a;
import p631t2.C18643w0;
import p671v2.C19190n;
import p671v2.InterfaceC19182f;

/* JADX INFO: renamed from: f3.q */
/* JADX INFO: loaded from: classes.dex */
public final class C13542q implements InterfaceC13529k0 {

    /* JADX INFO: renamed from: c */
    public final a f75769c;

    /* JADX INFO: renamed from: d */
    public InterfaceC19182f.a f75770d;

    /* JADX INFO: renamed from: e */
    public InterfaceC14753s.a f75771e;

    /* JADX INFO: renamed from: f */
    public InterfaceC13505c0.a f75772f;

    /* JADX INFO: renamed from: g */
    public InterfaceC13546s f75773g;

    /* JADX INFO: renamed from: h */
    public InterfaceC14472j f75774h;

    /* JADX INFO: renamed from: i */
    public long f75775i;

    /* JADX INFO: renamed from: j */
    public long f75776j;

    /* JADX INFO: renamed from: k */
    public long f75777k;

    /* JADX INFO: renamed from: l */
    public float f75778l;

    /* JADX INFO: renamed from: m */
    public float f75779m;

    /* JADX INFO: renamed from: n */
    public boolean f75780n;

    /* JADX INFO: renamed from: f3.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15898u f75781a;

        /* JADX INFO: renamed from: d */
        public InterfaceC19182f.a f75784d;

        /* JADX INFO: renamed from: f */
        public InterfaceC14753s.a f75786f;

        /* JADX INFO: renamed from: g */
        public int f75787g;

        /* JADX INFO: renamed from: h */
        public InterfaceC14467e f75788h;

        /* JADX INFO: renamed from: i */
        public InterfaceC1510w f75789i;

        /* JADX INFO: renamed from: j */
        public InterfaceC14472j f75790j;

        /* JADX INFO: renamed from: b */
        public final Map<Integer, InterfaceC14897t<InterfaceC13505c0.a>> f75782b = new HashMap();

        /* JADX INFO: renamed from: c */
        public final Map<Integer, InterfaceC13505c0.a> f75783c = new HashMap();

        /* JADX INFO: renamed from: e */
        public boolean f75785e = true;

        public a(InterfaceC15898u interfaceC15898u, InterfaceC14753s.a aVar) {
            this.f75781a = interfaceC15898u;
            this.f75786f = aVar;
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ InterfaceC13505c0.a m72439c(a aVar, InterfaceC19182f.a aVar2) {
            aVar.getClass();
            return new C13551u0.b(aVar2, aVar.f75781a);
        }

        /* JADX INFO: renamed from: f */
        public InterfaceC13505c0.a m72442f(int i10) throws ClassNotFoundException {
            InterfaceC13505c0.a aVar = this.f75783c.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            InterfaceC13505c0.a aVar2 = m72443g(i10).get();
            InterfaceC14467e interfaceC14467e = this.f75788h;
            if (interfaceC14467e != null) {
                aVar2.mo72292h(interfaceC14467e);
            }
            InterfaceC1510w interfaceC1510w = this.f75789i;
            if (interfaceC1510w != null) {
                aVar2.mo72291g(interfaceC1510w);
            }
            InterfaceC14472j interfaceC14472j = this.f75790j;
            if (interfaceC14472j != null) {
                aVar2.mo72289e(interfaceC14472j);
            }
            aVar2.mo72287c(this.f75786f);
            aVar2.mo72293i(this.f75785e);
            aVar2.mo72288d(this.f75787g);
            this.f75783c.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        /* JADX INFO: renamed from: g */
        public final InterfaceC14897t<InterfaceC13505c0.a> m72443g(int i10) throws ClassNotFoundException {
            InterfaceC14897t<InterfaceC13505c0.a> interfaceC14897t;
            InterfaceC14897t<InterfaceC13505c0.a> interfaceC14897t2;
            InterfaceC14897t<InterfaceC13505c0.a> interfaceC14897t3 = this.f75782b.get(Integer.valueOf(i10));
            if (interfaceC14897t3 != null) {
                return interfaceC14897t3;
            }
            final InterfaceC19182f.a aVar = (InterfaceC19182f.a) C18598a.m90016e(this.f75784d);
            if (i10 == 0) {
                final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(InterfaceC13505c0.a.class);
                interfaceC14897t = new InterfaceC14897t() { // from class: f3.l
                    @Override // p416jg.InterfaceC14897t
                    public final Object get() {
                        return C13542q.m72429p(clsAsSubclass, aVar);
                    }
                };
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(InterfaceC13505c0.a.class);
                        interfaceC14897t = new InterfaceC14897t() { // from class: f3.n
                            @Override // p416jg.InterfaceC14897t
                            public final Object get() {
                                return C13542q.m72429p(clsAsSubclass2, aVar);
                            }
                        };
                    } else if (i10 == 3) {
                        final Class<? extends U> clsAsSubclass3 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(InterfaceC13505c0.a.class);
                        interfaceC14897t2 = new InterfaceC14897t() { // from class: f3.o
                            @Override // p416jg.InterfaceC14897t
                            public final Object get() {
                                return C13542q.m72428o(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i10 != 4) {
                            C3091e0.m13616a("Unrecognized contentType: ", i10);
                            return null;
                        }
                        interfaceC14897t2 = new InterfaceC14897t() { // from class: f3.p
                            @Override // p416jg.InterfaceC14897t
                            public final Object get() {
                                return C13542q.a.m72439c(this.f75766a, aVar);
                            }
                        };
                    }
                    this.f75782b.put(Integer.valueOf(i10), interfaceC14897t2);
                    return interfaceC14897t2;
                }
                final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(InterfaceC13505c0.a.class);
                interfaceC14897t = new InterfaceC14897t() { // from class: f3.m
                    @Override // p416jg.InterfaceC14897t
                    public final Object get() {
                        return C13542q.m72429p(clsAsSubclass4, aVar);
                    }
                };
            }
            interfaceC14897t2 = interfaceC14897t;
            this.f75782b.put(Integer.valueOf(i10), interfaceC14897t2);
            return interfaceC14897t2;
        }

        /* JADX INFO: renamed from: h */
        public void m72444h(InterfaceC14467e interfaceC14467e) {
            this.f75788h = interfaceC14467e;
            Iterator<InterfaceC13505c0.a> it = this.f75783c.values().iterator();
            while (it.hasNext()) {
                it.next().mo72292h(interfaceC14467e);
            }
        }

        /* JADX INFO: renamed from: i */
        public void m72445i(int i10) {
            this.f75787g = i10;
            this.f75781a.mo81243d(i10);
        }

        /* JADX INFO: renamed from: j */
        public void m72446j(InterfaceC19182f.a aVar) {
            if (aVar != this.f75784d) {
                this.f75784d = aVar;
                this.f75782b.clear();
                this.f75783c.clear();
            }
        }

        /* JADX INFO: renamed from: k */
        public void m72447k(InterfaceC1510w interfaceC1510w) {
            this.f75789i = interfaceC1510w;
            Iterator<InterfaceC13505c0.a> it = this.f75783c.values().iterator();
            while (it.hasNext()) {
                it.next().mo72291g(interfaceC1510w);
            }
        }

        /* JADX INFO: renamed from: l */
        public void m72448l(int i10) {
            InterfaceC15898u interfaceC15898u = this.f75781a;
            if (interfaceC15898u instanceof C15883m) {
                ((C15883m) interfaceC15898u).m81248n(i10);
            }
        }

        /* JADX INFO: renamed from: m */
        public void m72449m(InterfaceC14472j interfaceC14472j) {
            this.f75790j = interfaceC14472j;
            Iterator<InterfaceC13505c0.a> it = this.f75783c.values().iterator();
            while (it.hasNext()) {
                it.next().mo72289e(interfaceC14472j);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m72450n(boolean z10) {
            this.f75785e = z10;
            this.f75781a.mo81244e(z10);
            Iterator<InterfaceC13505c0.a> it = this.f75783c.values().iterator();
            while (it.hasNext()) {
                it.next().mo72293i(z10);
            }
        }

        /* JADX INFO: renamed from: o */
        public void m72451o(InterfaceC14753s.a aVar) {
            this.f75786f = aVar;
            this.f75781a.mo81242c(aVar);
            Iterator<InterfaceC13505c0.a> it = this.f75783c.values().iterator();
            while (it.hasNext()) {
                it.next().mo72287c(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: f3.q$b */
    public static final class b implements InterfaceC15889p {

        /* JADX INFO: renamed from: a */
        public final C1072a f75791a;

        public b(C1072a c1072a) {
            this.f75791a = c1072a;
        }

        @Override // p472m3.InterfaceC15889p
        /* JADX INFO: renamed from: a */
        public void mo71439a(long j10, long j11) {
        }

        @Override // p472m3.InterfaceC15889p
        /* JADX INFO: renamed from: g */
        public void mo71441g(InterfaceC15893r interfaceC15893r) {
            InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(0, 3);
            interfaceC15893r.mo72505u(new InterfaceC15878j0.b(-9223372036854775807L));
            interfaceC15893r.mo72500j();
            interfaceC15888o0Mo72503l.mo72592a(this.f75791a.m5405b().m5489y0("text/x-unknown").m5459U(this.f75791a.f4704o).m5454P());
        }

        @Override // p472m3.InterfaceC15889p
        /* JADX INFO: renamed from: i */
        public boolean mo71443i(InterfaceC15891q interfaceC15891q) {
            return true;
        }

        @Override // p472m3.InterfaceC15889p
        /* JADX INFO: renamed from: l */
        public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
            return interfaceC15891q.mo81217a(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // p472m3.InterfaceC15889p
        public void release() {
        }
    }

    public C13542q(InterfaceC19182f.a aVar, InterfaceC15898u interfaceC15898u) {
        this.f75770d = aVar;
        C14742h c14742h = new C14742h();
        this.f75771e = c14742h;
        a aVar2 = new a(interfaceC15898u, c14742h);
        this.f75769c = aVar2;
        aVar2.m72446j(aVar);
        this.f75775i = -9223372036854775807L;
        this.f75776j = -9223372036854775807L;
        this.f75777k = -9223372036854775807L;
        this.f75778l = -3.4028235E38f;
        this.f75779m = -3.4028235E38f;
        this.f75780n = true;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC15889p[] m72424a(C13542q c13542q, C1072a c1072a) {
        return new InterfaceC15889p[]{c13542q.f75771e.mo76470b(c1072a) ? new C14749o(c13542q.f75771e.mo76471c(c1072a), null) : new b(c1072a)};
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC13505c0 m72427m(C17590w c17590w, InterfaceC13505c0 interfaceC13505c0) {
        C17590w.d dVar = c17590w.f89740f;
        return (dVar.f89766b == 0 && dVar.f89768d == Long.MIN_VALUE && !dVar.f89770f) ? interfaceC13505c0 : new C13510e.b(interfaceC13505c0).m72346n(c17590w.f89740f.f89766b).m72344l(c17590w.f89740f.f89768d).m72343k(!c17590w.f89740f.f89771g).m72341i(c17590w.f89740f.f89769e).m72345m(c17590w.f89740f.f89770f).m72342j(c17590w.f89740f.f89772h).m72340h();
    }

    /* JADX INFO: renamed from: o */
    public static InterfaceC13505c0.a m72428o(Class<? extends InterfaceC13505c0.a> cls) {
        try {
            return cls.getConstructor(null).newInstance(null);
        } catch (Exception e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static InterfaceC13505c0.a m72429p(Class<? extends InterfaceC13505c0.a> cls, InterfaceC19182f.a aVar) {
        try {
            return cls.getConstructor(InterfaceC19182f.a.class).newInstance(aVar);
        } catch (Exception e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    @Override // p321f3.InterfaceC13505c0.a
    /* JADX INFO: renamed from: f */
    public InterfaceC13505c0 mo72290f(C17590w c17590w) {
        C18598a.m90016e(c17590w.f89736b);
        String scheme = c17590w.f89736b.f89831a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((InterfaceC13505c0.a) C18598a.m90016e(this.f75772f)).mo72290f(c17590w);
        }
        boolean zEquals = Objects.equals(c17590w.f89736b.f89832b, "application/x-image-uri");
        C17590w.h hVar = c17590w.f89736b;
        if (zEquals) {
            return new C13550u.b(C18643w0.m90371K0(hVar.f89839i), (InterfaceC13546s) C18598a.m90016e(this.f75773g)).mo72290f(c17590w);
        }
        int iM90445r0 = C18643w0.m90445r0(hVar.f89831a, hVar.f89832b);
        if (c17590w.f89736b.f89839i != -9223372036854775807L) {
            this.f75769c.m72448l(1);
        }
        try {
            InterfaceC13505c0.a aVarM72442f = this.f75769c.m72442f(iM90445r0);
            C17590w.g.a aVarM85880a = c17590w.f89738d.m85880a();
            if (c17590w.f89738d.f89813a == -9223372036854775807L) {
                aVarM85880a.m85891k(this.f75775i);
            }
            if (c17590w.f89738d.f89816d == -3.4028235E38f) {
                aVarM85880a.m85890j(this.f75778l);
            }
            if (c17590w.f89738d.f89817e == -3.4028235E38f) {
                aVarM85880a.m85888h(this.f75779m);
            }
            if (c17590w.f89738d.f89814b == -9223372036854775807L) {
                aVarM85880a.m85889i(this.f75776j);
            }
            if (c17590w.f89738d.f89815c == -9223372036854775807L) {
                aVarM85880a.m85887g(this.f75777k);
            }
            C17590w.g gVarM85886f = aVarM85880a.m85886f();
            if (!gVarM85886f.equals(c17590w.f89738d)) {
                c17590w = c17590w.m85842a().m85846d(gVarM85886f).m85843a();
            }
            InterfaceC13505c0 interfaceC13505c0Mo72290f = aVarM72442f.mo72290f(c17590w);
            AbstractC15407z<C17590w.k> abstractC15407z = ((C17590w.h) C18643w0.m90423h(c17590w.f89736b)).f89836f;
            if (!abstractC15407z.isEmpty()) {
                InterfaceC13505c0[] interfaceC13505c0Arr = new InterfaceC13505c0[abstractC15407z.size() + 1];
                interfaceC13505c0Arr[0] = interfaceC13505c0Mo72290f;
                for (int i10 = 0; i10 < abstractC15407z.size(); i10++) {
                    if (this.f75780n) {
                        final C1072a c1072aM5454P = new C1072a.b().m5489y0(abstractC15407z.get(i10).f89858b).m5478n0(abstractC15407z.get(i10).f89859c).m5450A0(abstractC15407z.get(i10).f89860d).m5487w0(abstractC15407z.get(i10).f89861e).m5476l0(abstractC15407z.get(i10).f89862f).m5474j0(abstractC15407z.get(i10).f89863g).m5454P();
                        C13551u0.b bVar = new C13551u0.b(this.f75770d, new InterfaceC15898u() { // from class: f3.k
                            @Override // p472m3.InterfaceC15898u
                            /* JADX INFO: renamed from: b */
                            public final InterfaceC15889p[] mo71418b() {
                                return C13542q.m72424a(this.f75723b, c1072aM5454P);
                            }
                        });
                        if (this.f75771e.mo76470b(c1072aM5454P)) {
                            c1072aM5454P = c1072aM5454P.m5405b().m5489y0("application/x-media3-cues").m5459U(c1072aM5454P.f4704o).m5463Y(this.f75771e.mo76469a(c1072aM5454P)).m5454P();
                        }
                        C13551u0.b bVarM72522j = bVar.m72522j(0, c1072aM5454P);
                        InterfaceC14472j interfaceC14472j = this.f75774h;
                        if (interfaceC14472j != null) {
                            bVarM72522j.mo72289e(interfaceC14472j);
                        }
                        interfaceC13505c0Arr[i10 + 1] = bVarM72522j.mo72290f(C17590w.m85841b(abstractC15407z.get(i10).f89857a.toString()));
                    } else {
                        C13512e1.b bVar2 = new C13512e1.b(this.f75770d);
                        InterfaceC14472j interfaceC14472j2 = this.f75774h;
                        if (interfaceC14472j2 != null) {
                            bVar2.m72349b(interfaceC14472j2);
                        }
                        interfaceC13505c0Arr[i10 + 1] = bVar2.m72348a(abstractC15407z.get(i10), -9223372036854775807L);
                    }
                }
                interfaceC13505c0Mo72290f = new C13537n0(interfaceC13505c0Arr);
            }
            return m72432n(c17590w, m72427m(c17590w, interfaceC13505c0Mo72290f));
        } catch (ClassNotFoundException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    @Override // p321f3.InterfaceC13505c0.a
    @Deprecated
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C13542q mo72293i(boolean z10) {
        this.f75780n = z10;
        this.f75769c.m72450n(z10);
        return this;
    }

    @Override // p321f3.InterfaceC13505c0.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C13542q mo72288d(int i10) {
        this.f75769c.m72445i(i10);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC13505c0 m72432n(C17590w c17590w, InterfaceC13505c0 interfaceC13505c0) {
        C18598a.m90016e(c17590w.f89736b);
        c17590w.f89736b.getClass();
        return interfaceC13505c0;
    }

    @Override // p321f3.InterfaceC13505c0.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public C13542q mo72292h(InterfaceC14467e interfaceC14467e) {
        this.f75769c.m72444h((InterfaceC14467e) C18598a.m90016e(interfaceC14467e));
        return this;
    }

    @Override // p321f3.InterfaceC13505c0.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C13542q mo72291g(InterfaceC1510w interfaceC1510w) {
        this.f75769c.m72447k((InterfaceC1510w) C18598a.m90017f(interfaceC1510w, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // p321f3.InterfaceC13505c0.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C13542q mo72289e(InterfaceC14472j interfaceC14472j) {
        this.f75774h = (InterfaceC14472j) C18598a.m90017f(interfaceC14472j, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f75769c.m72449m(interfaceC14472j);
        return this;
    }

    @Override // p321f3.InterfaceC13505c0.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C13542q mo72287c(InterfaceC14753s.a aVar) {
        this.f75771e = (InterfaceC14753s.a) C18598a.m90016e(aVar);
        this.f75769c.m72451o(aVar);
        return this;
    }

    public C13542q(Context context, InterfaceC15898u interfaceC15898u) {
        this(new C19190n.a(context), interfaceC15898u);
    }
}
