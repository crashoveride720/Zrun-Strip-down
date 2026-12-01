package p720x4;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import androidx.media3.common.C1072a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.google.gson.C10590a;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15407z;
import p567q2.C17549a0;
import p567q2.C17590w;
import p567q2.C17591x;
import p567q2.InterfaceC17570l;
import p567q2.InterfaceC17583r0;
import p631t2.C18598a;
import p631t2.C18620l;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18624n;
import p631t2.InterfaceC18634s;
import p694w4.C19659c;
import p718x2.C19874l;

/* JADX INFO: renamed from: x4.a3 */
/* JADX INFO: loaded from: classes.dex */
public final class C19941a3 {

    /* JADX INFO: renamed from: A */
    public RuntimeException f98877A;

    /* JADX INFO: renamed from: B */
    public int f98878B;

    /* JADX INFO: renamed from: C */
    public int f98879C;

    /* JADX INFO: renamed from: D */
    public boolean f98880D;

    /* JADX INFO: renamed from: a */
    public final Context f98881a;

    /* JADX INFO: renamed from: b */
    public final C19991l f98882b;

    /* JADX INFO: renamed from: c */
    public final boolean f98883c;

    /* JADX INFO: renamed from: d */
    public final C19972h f98884d;

    /* JADX INFO: renamed from: e */
    public final b f98885e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18634s f98886f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18614i f98887g;

    /* JADX INFO: renamed from: h */
    public final long f98888h;

    /* JADX INFO: renamed from: i */
    public final HandlerThread f98889i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC18634s f98890j;

    /* JADX INFO: renamed from: k */
    public final List<C19994l2> f98891k;

    /* JADX INFO: renamed from: l */
    public final Object f98892l;

    /* JADX INFO: renamed from: m */
    public final a f98893m;

    /* JADX INFO: renamed from: n */
    public final List<AbstractC19970g2> f98894n;

    /* JADX INFO: renamed from: o */
    public final C19950c2 f98895o;

    /* JADX INFO: renamed from: p */
    public final C18620l f98896p;

    /* JADX INFO: renamed from: q */
    public final Object f98897q;

    /* JADX INFO: renamed from: r */
    public final Object f98898r;

    /* JADX INFO: renamed from: s */
    public final C19960e2 f98899s;

    /* JADX INFO: renamed from: t */
    public final Object f98900t;

    /* JADX INFO: renamed from: u */
    public final AbstractC15407z<Integer> f98901u;

    /* JADX INFO: renamed from: v */
    public final int f98902v;

    /* JADX INFO: renamed from: w */
    public final boolean f98903w;

    /* JADX INFO: renamed from: x */
    public boolean f98904x;

    /* JADX INFO: renamed from: y */
    public long f98905y;

    /* JADX INFO: renamed from: z */
    public int f98906z;

    /* JADX INFO: renamed from: x4.a3$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final List<C21788a> f98907a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final SparseArray<AbstractC19970g2> f98908b;

        /* JADX INFO: renamed from: c */
        public final SparseArray<Boolean> f98909c;

        /* JADX INFO: renamed from: d */
        public final SparseArray<Integer> f98910d;

        /* JADX INFO: renamed from: x4.a3$a$a, reason: collision with other inner class name */
        public static final class C21788a {

            /* JADX INFO: renamed from: a */
            public final SparseArray<C1072a> f98911a = new SparseArray<>();

            /* JADX INFO: renamed from: b */
            public int f98912b = -1;
        }

        public a(C19991l c19991l) {
            for (int i10 = 0; i10 < c19991l.f99146a.size(); i10++) {
                this.f98907a.add(new C21788a());
            }
            this.f98908b = new SparseArray<>();
            this.f98909c = new SparseArray<>();
            this.f98910d = new SparseArray<>();
        }

        /* JADX INFO: renamed from: a */
        public C1072a m94642a(int i10, int i11) {
            SparseArray<C1072a> sparseArray = this.f98907a.get(i10).f98911a;
            C18598a.m90018g(C18643w0.m90440p(sparseArray, i11));
            return sparseArray.get(i11);
        }

        /* JADX INFO: renamed from: b */
        public int m94643b(int i10) {
            C18598a.m90019h(m94649h(), "Primary track can only be queried after all tracks are added.");
            for (int i11 = 0; i11 < this.f98907a.size(); i11++) {
                if (C18643w0.m90440p(this.f98907a.get(i11).f98911a, i10)) {
                    return i11;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: c */
        public int m94644c() {
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < this.f98907a.size(); i12++) {
                SparseArray<C1072a> sparseArray = this.f98907a.get(i12).f98911a;
                if (C18643w0.m90440p(sparseArray, 1)) {
                    i10 = 1;
                }
                if (C18643w0.m90440p(sparseArray, 2)) {
                    i11 = 1;
                }
            }
            return i10 + i11;
        }

        /* JADX INFO: renamed from: d */
        public AbstractC19970g2 m94645d(int i10) {
            return this.f98908b.get(i10);
        }

        /* JADX INFO: renamed from: e */
        public boolean m94646e() {
            for (int i10 = 0; i10 < this.f98907a.size(); i10++) {
                if (this.f98907a.get(i10).f98912b == -1) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: f */
        public boolean m94647f(int i10) {
            int i11 = 0;
            for (int i12 = 0; i12 < this.f98907a.size(); i12++) {
                if (C18643w0.m90440p(this.f98907a.get(i12).f98911a, i10)) {
                    i11++;
                }
            }
            return this.f98910d.get(i10).intValue() == i11;
        }

        /* JADX INFO: renamed from: g */
        public boolean m94648g() {
            if (this.f98907a.size() < 2) {
                return false;
            }
            int i10 = 0;
            for (int i11 = 0; i11 < this.f98907a.size(); i11++) {
                if (C18643w0.m90440p(this.f98907a.get(i11).f98911a, 2)) {
                    i10++;
                }
            }
            return i10 > 1;
        }

        /* JADX INFO: renamed from: h */
        public boolean m94649h() {
            if (!m94646e()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f98907a.size(); i10++) {
                C21788a c21788a = this.f98907a.get(i10);
                if (c21788a.f98912b != c21788a.f98911a.size()) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: i */
        public void m94650i(int i10) {
            this.f98910d.put(i10, Integer.valueOf(C18643w0.m90440p(this.f98910d, i10) ? 1 + this.f98910d.get(i10).intValue() : 1));
        }

        /* JADX INFO: renamed from: j */
        public void m94651j(int i10, AbstractC19970g2 abstractC19970g2) {
            C18598a.m90019h(!C18643w0.m90440p(this.f98908b, i10), "Exactly one SampleExporter can be added for each track type.");
            this.f98908b.put(i10, abstractC19970g2);
        }

        /* JADX INFO: renamed from: k */
        public void m94652k(int i10, C1072a c1072a) {
            int iM94736g = C19961e3.m94736g(c1072a.f4704o);
            SparseArray<C1072a> sparseArray = this.f98907a.get(i10).f98911a;
            C18598a.m90018g(!C18643w0.m90440p(sparseArray, iM94736g));
            sparseArray.put(iM94736g, c1072a);
        }

        /* JADX INFO: renamed from: l */
        public boolean m94653l(int i10) {
            return this.f98907a.get(i10).f98911a.size() > 1;
        }

        /* JADX INFO: renamed from: m */
        public void m94654m(int i10, boolean z10) {
            boolean zM90440p = C18643w0.m90440p(this.f98909c, i10);
            SparseArray<Boolean> sparseArray = this.f98909c;
            if (zM90440p) {
                C18598a.m90018g(z10 == sparseArray.get(i10).booleanValue());
            } else {
                sparseArray.put(i10, Boolean.valueOf(z10));
            }
        }

        /* JADX INFO: renamed from: n */
        public void m94655n(int i10, int i11) {
            this.f98907a.get(i10).f98912b = i11;
        }

        /* JADX INFO: renamed from: o */
        public boolean m94656o(int i10) {
            C18598a.m90018g(C18643w0.m90440p(this.f98909c, i10));
            return this.f98909c.get(i10).booleanValue();
        }
    }

    /* JADX INFO: renamed from: x4.a3$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo94657a(AbstractC15407z<C20017r1.c> abstractC15407z, String str, String str2);

        /* JADX INFO: renamed from: c */
        void mo94658c(AbstractC15407z<C20017r1.c> abstractC15407z, String str, String str2, C20013q1 c20013q1);
    }

    /* JADX INFO: renamed from: x4.a3$c */
    public final class c implements InterfaceC19937a.c {

        /* JADX INFO: renamed from: a */
        public final int f98913a;

        /* JADX INFO: renamed from: b */
        public final C20047z f98914b;

        /* JADX INFO: renamed from: c */
        public final C19991l f98915c;

        /* JADX INFO: renamed from: d */
        public final C20010p2 f98916d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC19957e.a f98917e;

        /* JADX INFO: renamed from: f */
        public final InterfaceC17583r0.b f98918f;

        /* JADX INFO: renamed from: g */
        public final C20029u1 f98919g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC17570l f98920h;

        /* JADX INFO: renamed from: i */
        public final LogSessionId f98921i;

        /* JADX INFO: renamed from: j */
        public long f98922j;

        public c(int i10, C19991l c19991l, C20010p2 c20010p2, InterfaceC19957e.a aVar, InterfaceC17583r0.b bVar, C20029u1 c20029u1, InterfaceC17570l interfaceC17570l, LogSessionId logSessionId) {
            this.f98913a = i10;
            this.f98914b = c19991l.f99146a.get(i10).f98846a.get(0);
            this.f98915c = c19991l;
            this.f98916d = c20010p2;
            this.f98917e = aVar;
            this.f98918f = bVar;
            this.f98919g = c20029u1;
            this.f98920h = interfaceC17570l;
            this.f98921i = logSessionId;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m94659d(c cVar, int i10, InterfaceC20037w1 interfaceC20037w1, C20047z c20047z, long j10, C1072a c1072a, boolean z10) {
            cVar.m94662i(i10, j10, z10);
            interfaceC20037w1.mo94668e(c20047z, j10, c1072a, z10);
        }

        @Override // p720x4.InterfaceC19937a.c
        /* JADX INFO: renamed from: a */
        public InterfaceC19965f2 mo94571a(C1072a c1072a) throws C20013q1 {
            synchronized (C19941a3.this.f98892l) {
                try {
                    if (!C19941a3.this.f98893m.m94649h()) {
                        return null;
                    }
                    final int iM94736g = C19961e3.m94736g(c1072a.f4704o);
                    if (!C19941a3.this.f98893m.m94656o(iM94736g)) {
                        m94661h(iM94736g);
                    } else if (C19941a3.this.f98893m.m94643b(iM94736g) == this.f98913a) {
                        m94660g(c1072a);
                    }
                    AbstractC19970g2 abstractC19970g2M94645d = C19941a3.this.f98893m.m94645d(iM94736g);
                    if (abstractC19970g2M94645d == null) {
                        return null;
                    }
                    final InterfaceC20037w1 interfaceC20037w1Mo94745k = abstractC19970g2M94645d.mo94745k(this.f98914b, c1072a, this.f98913a);
                    ((C19994l2) C19941a3.this.f98891k.get(this.f98913a)).m94917L(new InterfaceC19955d2() { // from class: x4.b3
                        @Override // p720x4.InterfaceC19955d2
                        /* JADX INFO: renamed from: e */
                        public final void mo94668e(C20047z c20047z, long j10, C1072a c1072a2, boolean z10) {
                            C19941a3.c.m94659d(this.f98942a, iM94736g, interfaceC20037w1Mo94745k, c20047z, j10, c1072a2, z10);
                        }
                    }, iM94736g);
                    C19941a3.this.f98893m.m94650i(iM94736g);
                    if (C19941a3.this.f98893m.m94647f(iM94736g)) {
                        C19941a3.this.m94637J();
                        C19941a3.this.f98890j.mo90194d(2, abstractC19970g2M94645d).mo90204a();
                    }
                    return interfaceC20037w1Mo94745k;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p720x4.InterfaceC19937a.c
        /* JADX INFO: renamed from: b */
        public boolean mo94572b(C1072a c1072a, int i10) {
            boolean zM94663j;
            int iM94736g = C19961e3.m94736g(c1072a.f4704o);
            synchronized (C19941a3.this.f98892l) {
                try {
                    C19941a3.this.f98893m.m94652k(this.f98913a, c1072a);
                    if (C19941a3.this.f98893m.m94649h()) {
                        int iM94644c = C19941a3.this.f98893m.m94644c();
                        C19941a3.this.f98895o.m94694m(iM94644c);
                        this.f98919g.m95043d(iM94644c);
                    }
                    zM94663j = m94663j(c1072a, i10);
                    if (!zM94663j && C19961e3.m94736g(c1072a.f4704o) == 2) {
                        C19961e3.m94740k(C19941a3.this.f98895o, this.f98914b.f99528g.f99018b, c1072a);
                    }
                    C19941a3.this.f98893m.m94654m(iM94736g, zM94663j);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zM94663j;
        }

        @Override // p720x4.InterfaceC19937a.c
        /* JADX INFO: renamed from: c */
        public void mo94573c(int i10) {
            if (i10 <= 0) {
                mo94575f(C20013q1.m95009a(new IllegalStateException("AssetLoader instances must provide at least 1 track."), 1001));
                return;
            }
            synchronized (C19941a3.this.f98892l) {
                C19941a3.this.f98893m.m94655n(this.f98913a, i10);
            }
        }

        @Override // p720x4.InterfaceC19937a.c
        /* JADX INFO: renamed from: e */
        public void mo94574e(long j10) {
        }

        @Override // p720x4.InterfaceC19937a.c
        /* JADX INFO: renamed from: f */
        public void mo94575f(C20013q1 c20013q1) {
            C19941a3.this.m94629B(c20013q1);
        }

        /* JADX INFO: renamed from: g */
        public final void m94660g(C1072a c1072a) throws C20013q1 {
            C1072a c1072aM5454P;
            int iM94736g = C19961e3.m94736g(c1072a.f4704o);
            C18598a.m90018g(C19941a3.this.f98893m.m94645d(iM94736g) == null);
            C1072a c1072aM94642a = C19941a3.this.f98893m.m94642a(this.f98913a, iM94736g);
            if (C17549a0.m85623l(c1072a.f4704o)) {
                C19941a3.this.f98893m.m94651j(1, new C19962f(c1072aM94642a, c1072a, this.f98916d, this.f98914b, this.f98915c.f99148c.f99017a, this.f98917e, C19941a3.this.f98884d, C19941a3.this.f98895o, this.f98919g, this.f98921i));
                return;
            }
            if (C17549a0.m85626o(c1072a.f4704o)) {
                c1072aM5454P = c1072aM94642a.m5405b().m5460V(C19961e3.m94732c(C19961e3.m94737h(c1072aM94642a.f4677E), this.f98916d.f99313d == 1)).m5454P();
            } else {
                if (!C17549a0.m85624m(c1072a.f4704o)) {
                    throw C20013q1.m95013e(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
                }
                c1072aM5454P = c1072a.m5405b().m5460V(C19961e3.m94737h(c1072a.f4677E)).m5454P();
            }
            C1072a c1072a2 = c1072aM5454P;
            a aVar = C19941a3.this.f98893m;
            Context context = C19941a3.this.f98881a;
            C20010p2 c20010p2 = this.f98916d;
            C19991l c19991l = this.f98915c;
            aVar.m94651j(2, new C19976h3(context, c1072a2, c20010p2, c19991l.f99147b, c19991l.f99148c.f99018b, this.f98918f, C19941a3.this.f98884d, C19941a3.this.f98895o, new InterfaceC18624n() { // from class: x4.c3
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    this.f98983a.mo94575f((C20013q1) obj);
                }
            }, this.f98919g, this.f98920h, C19941a3.this.f98888h, C19941a3.this.f98893m.m94648g(), C19941a3.this.f98901u, C19941a3.this.f98902v, this.f98921i));
        }

        /* JADX INFO: renamed from: h */
        public final void m94661h(int i10) {
            C18598a.m90018g(C19941a3.this.f98893m.m94645d(i10) == null);
            C18598a.m90013b(!this.f98915c.f99146a.get(this.f98913a).m94577b(), "Gaps can not be transmuxed.");
            C19941a3.this.f98893m.m94651j(i10, new C19969g1(C19941a3.this.f98893m.m94642a(this.f98913a, i10), this.f98916d, C19941a3.this.f98895o, this.f98919g, C19941a3.this.f98888h));
        }

        /* JADX INFO: renamed from: i */
        public final void m94662i(int i10, long j10, boolean z10) {
            if (C19941a3.this.f98883c) {
                synchronized (C19941a3.this.f98892l) {
                    try {
                        if (C19941a3.this.f98893m.m94653l(this.f98913a) && i10 == 2) {
                            return;
                        }
                        if (this.f98915c.f99146a.get(this.f98913a).f98847b) {
                            return;
                        }
                        boolean z11 = true;
                        C18598a.m90019h(j10 != -9223372036854775807L, "MediaItem duration required for sequence looping could not be extracted.");
                        this.f98922j += j10;
                        synchronized (C19941a3.this.f98897q) {
                            if (z10) {
                                try {
                                    C19941a3.m94615j(C19941a3.this);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (C19941a3.this.f98906z != 0) {
                                z11 = false;
                            }
                            if (this.f98922j > C19941a3.this.f98905y || z11) {
                                C19941a3 c19941a3 = C19941a3.this;
                                c19941a3.f98905y = Math.max(this.f98922j, c19941a3.f98905y);
                                for (int i11 = 0; i11 < C19941a3.this.f98891k.size(); i11++) {
                                    ((C19994l2) C19941a3.this.f98891k.get(i11)).m94923S(C19941a3.this.f98905y, z11);
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public final boolean m94663j(C1072a c1072a, int i10) {
            boolean zM94741l;
            boolean z10 = (i10 & 2) != 0;
            boolean z11 = (i10 & 1) != 0;
            C18598a.m90012a(z10 || z11);
            int iM94736g = C19961e3.m94736g(c1072a.f4704o);
            if (!z11) {
                zM94741l = true;
            } else if (iM94736g == 1) {
                zM94741l = C19961e3.m94741l(c1072a, this.f98915c, this.f98913a, this.f98916d, C19941a3.this.f98884d, C19941a3.this.f98895o);
            } else if (iM94736g == 2) {
                zM94741l = C19961e3.m94742m(c1072a, this.f98915c, this.f98913a, this.f98916d, C19941a3.this.f98884d, C19941a3.this.f98895o) || C19941a3.this.m94639x(this.f98914b.f99522a);
                C18598a.m90019h((C19941a3.this.f98903w && zM94741l) ? false : true, String.format("Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", c1072a));
            } else {
                zM94741l = false;
            }
            C18598a.m90018g(!zM94741l || z10);
            return zM94741l;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, x4.a3] */
    public C19941a3(Context context, C19991l c19991l, C20010p2 c20010p2, InterfaceC19937a.b bVar, InterfaceC19957e.a aVar, InterfaceC17583r0.b bVar2, InterfaceC19977i.b bVar3, AbstractC15407z<Integer> abstractC15407z, int i10, C19950c2 c19950c2, b bVar4, C20029u1 c20029u1, InterfaceC18634s interfaceC18634s, InterfaceC17570l interfaceC17570l, InterfaceC18614i interfaceC18614i, long j10, LogSessionId logSessionId, boolean z10) {
        C19991l c19991l2 = c19991l;
        InterfaceC18614i interfaceC18614i2 = interfaceC18614i;
        ?? obj = new Object();
        obj.f98881a = context;
        obj.f98882b = c19991l2;
        obj.f98884d = new C19972h(bVar3);
        obj.f98901u = abstractC15407z;
        obj.f98902v = i10;
        obj.f98885e = bVar4;
        obj.f98886f = interfaceC18634s;
        obj.f98887g = interfaceC18614i2;
        obj.f98888h = j10;
        obj.f98895o = c19950c2;
        obj.f98903w = z10;
        Log.i("TransformerInternal", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.8.0] [" + C18643w0.f94551e + "]");
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        obj.f98889i = handlerThread;
        handlerThread.start();
        obj.f98891k = new ArrayList();
        Looper looper = handlerThread.getLooper();
        obj.f98892l = new Object();
        obj.f98893m = new a(c19991l2);
        int i11 = 0;
        C19941a3 c19941a3 = obj;
        while (i11 < c19991l2.f99146a.size()) {
            c cVar = c19941a3.new c(i11, c19991l2, c20010p2, aVar, bVar2, c20029u1, interfaceC17570l, logSessionId);
            C19941a3 c19941a4 = c19941a3;
            int i12 = i11;
            C19991l c19991l3 = c19991l2;
            C19938a0 c19938a0 = c19991l3.f99146a.get(i12);
            InterfaceC18614i interfaceC18614i3 = interfaceC18614i2;
            Looper looper2 = looper;
            c19941a4.f98891k.add(new C19994l2(c19938a0, bVar, new InterfaceC19937a.a(c20010p2.f99313d, c19991l3.f99153h), cVar, interfaceC18614i3, looper2));
            if (!c19938a0.f98847b) {
                c19941a4.f98906z++;
            }
            i11 = i12 + 1;
            interfaceC18614i2 = interfaceC18614i3;
            looper = looper2;
            c19941a3 = c19941a4;
            c19991l2 = c19991l3;
        }
        final C19941a3 c19941a5 = c19941a3;
        InterfaceC18614i interfaceC18614i4 = interfaceC18614i2;
        Looper looper3 = looper;
        c19941a5.f98883c = c19941a5.f98906z != c19991l2.f99146a.size();
        c19941a5.f98897q = new Object();
        c19941a5.f98896p = new C18620l();
        c19941a5.f98898r = new Object();
        c19941a5.f98899s = new C19960e2();
        c19941a5.f98900t = new Object();
        c19941a5.f98894n = new ArrayList();
        c19941a5.f98890j = interfaceC18614i4.mo90080d(looper3, new Handler.Callback() { // from class: x4.w2
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f99491a.m94632E(message);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int m94615j(C19941a3 c19941a3) {
        int i10 = c19941a3.f98906z;
        c19941a3.f98906z = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: A */
    public void m94628A() {
        m94637J();
        this.f98890j.mo90193c(4, 0, 0, null).mo90204a();
    }

    /* JADX INFO: renamed from: B */
    public void m94629B(C20013q1 c20013q1) {
        synchronized (this.f98900t) {
            try {
                if (this.f98880D) {
                    Log.w("TransformerInternal", "Export error after export ended", c20013q1);
                } else {
                    m94637J();
                    this.f98890j.mo90193c(4, 2, 0, c20013q1).mo90204a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final int m94630C(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 2;
        }
        C10590a.m61652a("Unexpected end reason ", i10);
        return 0;
    }

    /* JADX INFO: renamed from: D */
    public int m94631D(C19960e2 c19960e2) {
        int i10;
        synchronized (this.f98898r) {
            try {
                i10 = this.f98878B;
                if (i10 == 2) {
                    c19960e2.f99006a = this.f98879C;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m94632E(Message message) {
        if (this.f98880D && message.what != 4) {
            return true;
        }
        try {
            int i10 = message.what;
            if (i10 == 1) {
                m94635H();
            } else if (i10 == 2) {
                m94633F((AbstractC19970g2) message.obj);
            } else if (i10 == 3) {
                m94640y();
            } else {
                if (i10 != 4) {
                    return false;
                }
                m94641z(message.arg1, (C20013q1) message.obj);
            }
        } catch (RuntimeException e10) {
            m94641z(2, C20013q1.m95013e(e10));
        } catch (C20013q1 e11) {
            m94641z(2, e11);
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    public final void m94633F(AbstractC19970g2 abstractC19970g2) {
        this.f98894n.add(abstractC19970g2);
        if (this.f98904x) {
            return;
        }
        this.f98890j.mo90198h(3);
        this.f98904x = true;
    }

    /* JADX INFO: renamed from: G */
    public void m94634G() {
        m94637J();
        this.f98890j.mo90198h(1);
        synchronized (this.f98898r) {
            this.f98878B = 1;
            this.f98879C = 0;
        }
        C19874l.m94510f("TransformerInternal", "Start", -9223372036854775807L, "%s", C18643w0.f94551e);
    }

    /* JADX INFO: renamed from: H */
    public final void m94635H() {
        for (int i10 = 0; i10 < this.f98891k.size(); i10++) {
            this.f98891k.get(i10).start();
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m94636I() {
        if (this.f98880D) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f98891k.size(); i12++) {
            if (!this.f98882b.f99146a.get(i12).f98847b) {
                this.f98899s.f99006a = 0;
                int iMo94568d = this.f98891k.get(i12).mo94568d(this.f98899s);
                if (iMo94568d != 2) {
                    synchronized (this.f98898r) {
                        this.f98878B = iMo94568d;
                        this.f98879C = 0;
                    }
                    return;
                }
                i10 += this.f98899s.f99006a;
                i11++;
            }
        }
        synchronized (this.f98898r) {
            this.f98878B = 2;
            this.f98879C = i10 / i11;
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m94637J() {
        C18598a.m90019h(this.f98889i.isAlive(), "Internal thread is dead.");
    }

    /* JADX INFO: renamed from: w */
    public void m94638w() {
        synchronized (this.f98900t) {
            try {
                if (this.f98880D) {
                    return;
                }
                m94637J();
                this.f98890j.mo90193c(4, 1, 0, null).mo90204a();
                this.f98887g.mo90081e();
                this.f98896p.m90180b();
                this.f98896p.m90182d();
                RuntimeException runtimeException = this.f98877A;
                if (runtimeException != null) {
                    throw runtimeException;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m94639x(C17590w c17590w) {
        if (this.f98903w) {
            return false;
        }
        C17590w.d dVar = c17590w.f89740f;
        return dVar.f89765a > 0 && !dVar.f89771g;
    }

    /* JADX INFO: renamed from: y */
    public final void m94640y() throws C20013q1 {
        for (int i10 = 0; i10 < this.f98894n.size(); i10++) {
            while (this.f98894n.get(i10).m94774o()) {
            }
        }
        m94636I();
        if (this.f98895o.m94692k()) {
            return;
        }
        this.f98890j.mo90202l(3, 10);
    }

    /* JADX INFO: renamed from: z */
    public final void m94641z(int i10, final C20013q1 c20013q1) {
        final AbstractC15407z.a aVar = new AbstractC15407z.a();
        for (int i11 = 0; i11 < this.f98891k.size(); i11++) {
            aVar.m79745k(this.f98891k.get(i11).m94918N());
        }
        boolean z10 = i10 == 1;
        boolean z11 = this.f98880D;
        C20013q1 c20013q1M95012d = null;
        if (!z11) {
            synchronized (this.f98900t) {
                this.f98880D = true;
            }
            Log.i("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + C18643w0.f94551e + "] [" + C17591x.m85907b() + "]");
            for (int i12 = 0; i12 < this.f98894n.size(); i12++) {
                try {
                    this.f98894n.get(i12).mo94750q();
                } catch (RuntimeException e10) {
                    if (c20013q1M95012d == null) {
                        c20013q1M95012d = C20013q1.m95013e(e10);
                        this.f98877A = e10;
                    }
                }
            }
            for (int i13 = 0; i13 < this.f98891k.size(); i13++) {
                try {
                    this.f98891k.get(i13).release();
                } catch (RuntimeException e11) {
                    if (c20013q1M95012d == null) {
                        c20013q1M95012d = C20013q1.m95013e(e11);
                        this.f98877A = e11;
                    }
                }
            }
            try {
                this.f98895o.m94689f(m94630C(i10));
            } catch (RuntimeException e12) {
                if (c20013q1M95012d == null) {
                    C20013q1 c20013q1M95013e = C20013q1.m95013e(e12);
                    this.f98877A = e12;
                    c20013q1M95012d = c20013q1M95013e;
                }
            } catch (C19659c e13) {
                if (c20013q1M95012d == null) {
                    c20013q1M95012d = C20013q1.m95012d(e13, ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE);
                }
            }
            InterfaceC18634s interfaceC18634s = this.f98890j;
            final HandlerThread handlerThread = this.f98889i;
            Objects.requireNonNull(handlerThread);
            interfaceC18634s.mo90197g(new Runnable() { // from class: x4.x2
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quitSafely();
                }
            });
        }
        if (z10) {
            this.f98896p.m90184f();
            return;
        }
        if (c20013q1 == null) {
            c20013q1 = c20013q1M95012d;
        }
        if (c20013q1 == null) {
            if (z11) {
                return;
            }
            C18598a.m90018g(this.f98886f.mo90197g(new Runnable() { // from class: x4.z2
                @Override // java.lang.Runnable
                public final void run() {
                    C19941a3 c19941a3 = this.f99540a;
                    c19941a3.f98885e.mo94657a(aVar.m79747m(), c19941a3.f98884d.m94785e(), c19941a3.f98884d.m94786f());
                }
            }));
        } else if (z11) {
            Log.w("TransformerInternal", "Export error after export ended", c20013q1);
        } else {
            C18598a.m90018g(this.f98886f.mo90197g(new Runnable() { // from class: x4.y2
                @Override // java.lang.Runnable
                public final void run() {
                    C19941a3 c19941a3 = this.f99519a;
                    c19941a3.f98885e.mo94658c(aVar.m79747m(), c19941a3.f98884d.m94785e(), c19941a3.f98884d.m94786f(), c20013q1);
                }
            }));
        }
    }
}
