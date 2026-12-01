package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.drm.InterfaceC8539e;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p438kd.InterfaceC15299d0;
import p456ld.C15678a;
import p456ld.C15694i;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.InterfaceC15692h;
import p603rc.C18070l;
import p603rc.C18076o;
import p640tb.C18795j;
import p655ub.C19027o1;
import p701wb.InterfaceC19687b;
import p727xb.C20129v;
import p727xb.C20130w;
import p727xb.C20132y;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8535a implements InterfaceC8538d {

    /* JADX INFO: renamed from: a */
    public final List<DrmInitData.SchemeData> f41764a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8544j f41765b;

    /* JADX INFO: renamed from: c */
    public final a f41766c;

    /* JADX INFO: renamed from: d */
    public final b f41767d;

    /* JADX INFO: renamed from: e */
    public final int f41768e;

    /* JADX INFO: renamed from: f */
    public final boolean f41769f;

    /* JADX INFO: renamed from: g */
    public final boolean f41770g;

    /* JADX INFO: renamed from: h */
    public final HashMap<String, String> f41771h;

    /* JADX INFO: renamed from: i */
    public final C15694i<InterfaceC8539e.a> f41772i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC15299d0 f41773j;

    /* JADX INFO: renamed from: k */
    public final C19027o1 f41774k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC8547m f41775l;

    /* JADX INFO: renamed from: m */
    public final UUID f41776m;

    /* JADX INFO: renamed from: n */
    public final e f41777n;

    /* JADX INFO: renamed from: o */
    public int f41778o;

    /* JADX INFO: renamed from: p */
    public int f41779p;

    /* JADX INFO: renamed from: q */
    public HandlerThread f41780q;

    /* JADX INFO: renamed from: r */
    public c f41781r;

    /* JADX INFO: renamed from: s */
    public InterfaceC19687b f41782s;

    /* JADX INFO: renamed from: t */
    public InterfaceC8538d.a f41783t;

    /* JADX INFO: renamed from: u */
    public byte[] f41784u;

    /* JADX INFO: renamed from: v */
    public byte[] f41785v;

    /* JADX INFO: renamed from: w */
    public InterfaceC8544j.a f41786w;

    /* JADX INFO: renamed from: x */
    public InterfaceC8544j.d f41787x;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo45103a(Exception exc, boolean z10);

        /* JADX INFO: renamed from: b */
        void mo45104b();

        /* JADX INFO: renamed from: c */
        void mo45105c(C8535a c8535a);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo45106a(C8535a c8535a, int i10);

        /* JADX INFO: renamed from: b */
        void mo45107b(C8535a c8535a, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.a$c */
    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {

        /* JADX INFO: renamed from: a */
        public boolean f41788a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m45108a(Message message, C20130w c20130w) {
            d dVar = (d) message.obj;
            if (!dVar.f41791b) {
                return false;
            }
            int i10 = dVar.f41794e + 1;
            dVar.f41794e = i10;
            if (i10 > C8535a.this.f41773j.mo79154a(3)) {
                return false;
            }
            long jMo79156c = C8535a.this.f41773j.mo79156c(new InterfaceC15299d0.a(new C18070l(dVar.f41790a, c20130w.f99746a, c20130w.f99747b, c20130w.f99748c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f41792c, c20130w.f99749d), new C18076o(3), c20130w.getCause() instanceof IOException ? (IOException) c20130w.getCause() : new f(c20130w.getCause()), dVar.f41794e));
            if (jMo79156c == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f41788a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo79156c);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m45109b(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(C18070l.m88185a(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m45110c() {
            removeCallbacksAndMessages(null);
            this.f41788a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objMo45222a;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 0) {
                    C8535a c8535a = C8535a.this;
                    objMo45222a = c8535a.f41775l.mo45222a(c8535a.f41776m, (InterfaceC8544j.d) dVar.f41793d);
                } else {
                    if (i10 != 1) {
                        throw new RuntimeException();
                    }
                    C8535a c8535a2 = C8535a.this;
                    objMo45222a = c8535a2.f41775l.mo45223b(c8535a2.f41776m, (InterfaceC8544j.a) dVar.f41793d);
                }
            } catch (C20130w e10) {
                boolean zM45108a = m45108a(message, e10);
                objMo45222a = e10;
                if (zM45108a) {
                    return;
                }
            } catch (Exception e11) {
                C15710s.m80718j("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objMo45222a = e11;
            }
            C8535a.this.f41773j.m79155b(dVar.f41790a);
            synchronized (this) {
                try {
                    if (!this.f41788a) {
                        C8535a.this.f41777n.obtainMessage(message.what, Pair.create(dVar.f41793d, objMo45222a)).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.a$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final long f41790a;

        /* JADX INFO: renamed from: b */
        public final boolean f41791b;

        /* JADX INFO: renamed from: c */
        public final long f41792c;

        /* JADX INFO: renamed from: d */
        public final Object f41793d;

        /* JADX INFO: renamed from: e */
        public int f41794e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f41790a = j10;
            this.f41791b = z10;
            this.f41792c = j11;
            this.f41793d = obj;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.a$e */
    @SuppressLint({"HandlerLeak"})
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 0) {
                C8535a.this.m45102z(obj, obj2);
            } else {
                if (i10 != 1) {
                    return;
                }
                C8535a.this.m45096t(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.a$f */
    public static final class f extends IOException {
        public f(Throwable th2) {
            super(th2);
        }
    }

    public C8535a(UUID uuid, InterfaceC8544j interfaceC8544j, a aVar, b bVar, List<DrmInitData.SchemeData> list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap<String, String> map, InterfaceC8547m interfaceC8547m, Looper looper, InterfaceC15299d0 interfaceC15299d0, C19027o1 c19027o1) {
        if (i10 == 1 || i10 == 3) {
            C15678a.m80393e(bArr);
        }
        this.f41776m = uuid;
        this.f41766c = aVar;
        this.f41767d = bVar;
        this.f41765b = interfaceC8544j;
        this.f41768e = i10;
        this.f41769f = z10;
        this.f41770g = z11;
        if (bArr != null) {
            this.f41785v = bArr;
            this.f41764a = null;
        } else {
            this.f41764a = Collections.unmodifiableList((List) C15678a.m80393e(list));
        }
        this.f41771h = map;
        this.f41775l = interfaceC8547m;
        this.f41772i = new C15694i<>();
        this.f41773j = interfaceC15299d0;
        this.f41774k = c19027o1;
        this.f41778o = 2;
        this.f41777n = new e(looper);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m45079A() {
        if (m45094r()) {
            return true;
        }
        try {
            byte[] bArrMo45189c = this.f41765b.mo45189c();
            this.f41784u = bArrMo45189c;
            this.f41765b.mo45199m(bArrMo45189c, this.f41774k);
            this.f41782s = this.f41765b.mo45193g(this.f41784u);
            final int i10 = 3;
            this.f41778o = 3;
            m45090n(new InterfaceC15692h() { // from class: xb.b
                @Override // p456ld.InterfaceC15692h
                public final void accept(Object obj) {
                    ((InterfaceC8539e.a) obj).m45175k(i10);
                }
            });
            C15678a.m80393e(this.f41784u);
            return true;
        } catch (NotProvisionedException unused) {
            this.f41766c.mo45105c(this);
            return false;
        } catch (Exception e10) {
            m45095s(e10, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m45080B(byte[] bArr, int i10, boolean z10) {
        try {
            this.f41786w = this.f41765b.mo45197k(bArr, this.f41764a, i10, this.f41771h);
            ((c) C15703m0.m80634j(this.f41781r)).m45109b(1, C15678a.m80393e(this.f41786w), z10);
        } catch (Exception e10) {
            m45097u(e10, true);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m45081C() {
        this.f41787x = this.f41765b.mo45188b();
        ((c) C15703m0.m80634j(this.f41781r)).m45109b(0, C15678a.m80393e(this.f41787x), true);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m45082D() {
        try {
            this.f41765b.mo45190d(this.f41784u, this.f41785v);
            return true;
        } catch (Exception e10) {
            m45095s(e10, 1);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: a */
    public final UUID mo45083a() {
        return this.f41776m;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: b */
    public boolean mo45084b() {
        return this.f41769f;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: c */
    public final InterfaceC19687b mo45085c() {
        return this.f41782s;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: d */
    public Map<String, String> mo45086d() {
        byte[] bArr = this.f41784u;
        if (bArr == null) {
            return null;
        }
        return this.f41765b.mo45187a(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: e */
    public boolean mo45087e(String str) {
        return this.f41765b.mo45194h((byte[]) C15678a.m80396h(this.f41784u), str);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: f */
    public void mo45088f(InterfaceC8539e.a aVar) {
        int i10 = this.f41779p;
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(51);
            sb2.append("Session reference count less than zero: ");
            sb2.append(i10);
            C15710s.m80711c("DefaultDrmSession", sb2.toString());
            this.f41779p = 0;
        }
        if (aVar != null) {
            this.f41772i.m80526e(aVar);
        }
        int i11 = this.f41779p + 1;
        this.f41779p = i11;
        if (i11 == 1) {
            C15678a.m80394f(this.f41778o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f41780q = handlerThread;
            handlerThread.start();
            this.f41781r = new c(this.f41780q.getLooper());
            if (m45079A()) {
                m45091o(true);
            }
        } else if (aVar != null && m45094r() && this.f41772i.m80527g(aVar) == 1) {
            aVar.m45175k(this.f41778o);
        }
        this.f41767d.mo45106a(this, this.f41779p);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: g */
    public void mo45089g(InterfaceC8539e.a aVar) {
        int i10 = this.f41779p;
        if (i10 <= 0) {
            C15710s.m80711c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f41779p = i11;
        if (i11 == 0) {
            this.f41778o = 0;
            ((e) C15703m0.m80634j(this.f41777n)).removeCallbacksAndMessages(null);
            ((c) C15703m0.m80634j(this.f41781r)).m45110c();
            this.f41781r = null;
            ((HandlerThread) C15703m0.m80634j(this.f41780q)).quit();
            this.f41780q = null;
            this.f41782s = null;
            this.f41783t = null;
            this.f41786w = null;
            this.f41787x = null;
            byte[] bArr = this.f41784u;
            if (bArr != null) {
                this.f41765b.mo45195i(bArr);
                this.f41784u = null;
            }
        }
        if (aVar != null) {
            this.f41772i.m80528h(aVar);
            if (this.f41772i.m80527g(aVar) == 0) {
                aVar.m45177m();
            }
        }
        this.f41767d.mo45107b(this, this.f41779p);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    public final InterfaceC8538d.a getError() {
        if (this.f41778o == 1) {
            return this.f41783t;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    public final int getState() {
        return this.f41778o;
    }

    /* JADX INFO: renamed from: n */
    public final void m45090n(InterfaceC15692h<InterfaceC8539e.a> interfaceC15692h) {
        Iterator<InterfaceC8539e.a> it = this.f41772i.m80529l().iterator();
        while (it.hasNext()) {
            interfaceC15692h.accept(it.next());
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m45091o(boolean z10) {
        if (this.f41770g) {
            return;
        }
        byte[] bArr = (byte[]) C15703m0.m80634j(this.f41784u);
        int i10 = this.f41768e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f41785v == null || m45082D()) {
                    m45080B(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            C15678a.m80393e(this.f41785v);
            C15678a.m80393e(this.f41784u);
            m45080B(this.f41785v, 3, z10);
            return;
        }
        if (this.f41785v == null) {
            m45080B(bArr, 1, z10);
            return;
        }
        if (this.f41778o == 4 || m45082D()) {
            long jM45092p = m45092p();
            if (this.f41768e != 0 || jM45092p > 60) {
                if (jM45092p <= 0) {
                    m45095s(new C20129v(), 2);
                    return;
                } else {
                    this.f41778o = 4;
                    m45090n(new InterfaceC15692h() { // from class: xb.c
                        @Override // p456ld.InterfaceC15692h
                        public final void accept(Object obj) {
                            ((InterfaceC8539e.a) obj).m45174j();
                        }
                    });
                    return;
                }
            }
            StringBuilder sb2 = new StringBuilder(88);
            sb2.append("Offline license has expired or will expire soon. Remaining seconds: ");
            sb2.append(jM45092p);
            C15710s.m80710b("DefaultDrmSession", sb2.toString());
            m45080B(bArr, 2, z10);
        }
    }

    /* JADX INFO: renamed from: p */
    public final long m45092p() {
        if (!C18795j.f95412d.equals(this.f41776m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C15678a.m80393e(C20132y.m95336b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* JADX INFO: renamed from: q */
    public boolean m45093q(byte[] bArr) {
        return Arrays.equals(this.f41784u, bArr);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m45094r() {
        int i10 = this.f41778o;
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: s */
    public final void m45095s(final Exception exc, int i10) {
        this.f41783t = new InterfaceC8538d.a(exc, C8541g.m45181a(exc, i10));
        C15710s.m80712d("DefaultDrmSession", "DRM session error", exc);
        m45090n(new InterfaceC15692h() { // from class: xb.d
            @Override // p456ld.InterfaceC15692h
            public final void accept(Object obj) {
                ((InterfaceC8539e.a) obj).m45176l(exc);
            }
        });
        if (this.f41778o != 4) {
            this.f41778o = 1;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m45096t(Object obj, Object obj2) {
        if (obj == this.f41786w && m45094r()) {
            this.f41786w = null;
            if (obj2 instanceof Exception) {
                m45097u((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                int i10 = this.f41768e;
                InterfaceC8544j interfaceC8544j = this.f41765b;
                if (i10 == 3) {
                    interfaceC8544j.mo45196j((byte[]) C15703m0.m80634j(this.f41785v), bArr);
                    m45090n(new InterfaceC15692h() { // from class: xb.e
                        @Override // p456ld.InterfaceC15692h
                        public final void accept(Object obj3) {
                            ((InterfaceC8539e.a) obj3).m45173i();
                        }
                    });
                    return;
                }
                byte[] bArrMo45196j = interfaceC8544j.mo45196j(this.f41784u, bArr);
                int i11 = this.f41768e;
                if ((i11 == 2 || (i11 == 0 && this.f41785v != null)) && bArrMo45196j != null && bArrMo45196j.length != 0) {
                    this.f41785v = bArrMo45196j;
                }
                this.f41778o = 4;
                m45090n(new InterfaceC15692h() { // from class: xb.f
                    @Override // p456ld.InterfaceC15692h
                    public final void accept(Object obj3) {
                        ((InterfaceC8539e.a) obj3).m45172h();
                    }
                });
            } catch (Exception e10) {
                m45097u(e10, true);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m45097u(Exception exc, boolean z10) {
        if (exc instanceof NotProvisionedException) {
            this.f41766c.mo45105c(this);
        } else {
            m45095s(exc, z10 ? 1 : 2);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m45098v() {
        if (this.f41768e == 0 && this.f41778o == 4) {
            C15703m0.m80634j(this.f41784u);
            m45091o(false);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m45099w(int i10) {
        if (i10 != 2) {
            return;
        }
        m45098v();
    }

    /* JADX INFO: renamed from: x */
    public void m45100x() {
        if (m45079A()) {
            m45091o(true);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m45101y(Exception exc, boolean z10) {
        m45095s(exc, z10 ? 1 : 3);
    }

    /* JADX INFO: renamed from: z */
    public final void m45102z(Object obj, Object obj2) {
        if (obj == this.f41787x) {
            if (this.f41778o == 2 || m45094r()) {
                this.f41787x = null;
                if (obj2 instanceof Exception) {
                    this.f41766c.mo45103a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f41765b.mo45191e((byte[]) obj2);
                    this.f41766c.mo45104b();
                } catch (Exception e10) {
                    this.f41766c.mo45103a(e10, true);
                }
            }
        }
    }
}
