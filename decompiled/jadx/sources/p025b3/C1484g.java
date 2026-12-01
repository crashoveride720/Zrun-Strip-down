package p025b3;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import com.baidu.p055ar.C3119f0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p321f3.C13499a0;
import p321f3.C13556x;
import p384i3.InterfaceC14472j;
import p567q2.C17562h;
import p631t2.C18598a;
import p631t2.C18626o;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;
import p692w2.InterfaceC19648b;
import p771z2.C20942a4;

/* JADX INFO: renamed from: b3.g */
/* JADX INFO: loaded from: classes.dex */
public class C1484g implements InterfaceC1496m {

    /* JADX INFO: renamed from: a */
    public final List<DrmInitData.SchemeData> f6864a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1473a0 f6865b;

    /* JADX INFO: renamed from: c */
    public final a f6866c;

    /* JADX INFO: renamed from: d */
    public final b f6867d;

    /* JADX INFO: renamed from: e */
    public final int f6868e;

    /* JADX INFO: renamed from: f */
    public final boolean f6869f;

    /* JADX INFO: renamed from: g */
    public final boolean f6870g;

    /* JADX INFO: renamed from: h */
    public final HashMap<String, String> f6871h;

    /* JADX INFO: renamed from: i */
    public final C18626o<InterfaceC1507t.a> f6872i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC14472j f6873j;

    /* JADX INFO: renamed from: k */
    public final C20942a4 f6874k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC1497m0 f6875l;

    /* JADX INFO: renamed from: m */
    public final UUID f6876m;

    /* JADX INFO: renamed from: n */
    public final Looper f6877n;

    /* JADX INFO: renamed from: o */
    public final e f6878o;

    /* JADX INFO: renamed from: p */
    public int f6879p;

    /* JADX INFO: renamed from: q */
    public int f6880q;

    /* JADX INFO: renamed from: r */
    public HandlerThread f6881r;

    /* JADX INFO: renamed from: s */
    public c f6882s;

    /* JADX INFO: renamed from: t */
    public InterfaceC19648b f6883t;

    /* JADX INFO: renamed from: u */
    public InterfaceC1496m.a f6884u;

    /* JADX INFO: renamed from: v */
    public byte[] f6885v;

    /* JADX INFO: renamed from: w */
    public byte[] f6886w;

    /* JADX INFO: renamed from: x */
    public InterfaceC1473a0.a f6887x;

    /* JADX INFO: renamed from: y */
    public InterfaceC1473a0.d f6888y;

    /* JADX INFO: renamed from: b3.g$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7869a(Exception exc, boolean z10);

        /* JADX INFO: renamed from: b */
        void mo7870b();

        /* JADX INFO: renamed from: c */
        void mo7871c(C1484g c1484g);
    }

    /* JADX INFO: renamed from: b3.g$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7872a(C1484g c1484g, int i10);

        /* JADX INFO: renamed from: b */
        void mo7873b(C1484g c1484g, int i10);
    }

    /* JADX INFO: renamed from: b3.g$c */
    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {

        /* JADX INFO: renamed from: a */
        public boolean f6889a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m7874a(Message message, C1499n0 c1499n0) {
            d dVar = (d) message.obj;
            if (!dVar.f6892b) {
                return false;
            }
            int i10 = dVar.f6895e + 1;
            dVar.f6895e = i10;
            if (i10 > C1484g.this.f6873j.mo75733a(3)) {
                return false;
            }
            long jMo75734c = C1484g.this.f6873j.mo75734c(new InterfaceC14472j.a(new C13556x(dVar.f6891a, c1499n0.f6961a, c1499n0.f6962b, c1499n0.f6963c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f6893c, c1499n0.f6964d), new C13499a0(3), c1499n0.getCause() instanceof IOException ? (IOException) c1499n0.getCause() : new f(c1499n0.getCause()), dVar.f6895e));
            if (jMo75734c == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f6889a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo75734c);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m7875b(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(C13556x.m72555a(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m7876c() {
            removeCallbacksAndMessages(null);
            this.f6889a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objMo7943a;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    objMo7943a = C1484g.this.f6875l.mo7943a(C1484g.this.f6876m, (InterfaceC1473a0.d) dVar.f6894d);
                } else {
                    if (i10 != 2) {
                        throw new RuntimeException();
                    }
                    objMo7943a = C1484g.this.f6875l.mo7944b(C1484g.this.f6876m, (InterfaceC1473a0.a) dVar.f6894d);
                }
            } catch (C1499n0 e10) {
                boolean zM7874a = m7874a(message, e10);
                objMo7943a = e10;
                if (zM7874a) {
                    return;
                }
            } catch (Exception e11) {
                C18642w.m90345j("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objMo7943a = e11;
            }
            C1484g.this.f6873j.m75735b(dVar.f6891a);
            synchronized (this) {
                try {
                    if (!this.f6889a) {
                        C1484g.this.f6878o.obtainMessage(message.what, Pair.create(dVar.f6894d, objMo7943a)).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b3.g$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final long f6891a;

        /* JADX INFO: renamed from: b */
        public final boolean f6892b;

        /* JADX INFO: renamed from: c */
        public final long f6893c;

        /* JADX INFO: renamed from: d */
        public final Object f6894d;

        /* JADX INFO: renamed from: e */
        public int f6895e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f6891a = j10;
            this.f6892b = z10;
            this.f6893c = j11;
            this.f6894d = obj;
        }
    }

    /* JADX INFO: renamed from: b3.g$e */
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
            if (i10 == 1) {
                C1484g.this.m7846C(obj, obj2);
            } else {
                if (i10 != 2) {
                    return;
                }
                C1484g.this.m7865w(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: b3.g$f */
    public static final class f extends IOException {
        public f(Throwable th2) {
            super(th2);
        }
    }

    public C1484g(UUID uuid, InterfaceC1473a0 interfaceC1473a0, a aVar, b bVar, List<DrmInitData.SchemeData> list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap<String, String> map, InterfaceC1497m0 interfaceC1497m0, Looper looper, InterfaceC14472j interfaceC14472j, C20942a4 c20942a4) {
        if (i10 == 1 || i10 == 3) {
            C18598a.m90016e(bArr);
        }
        this.f6876m = uuid;
        this.f6866c = aVar;
        this.f6867d = bVar;
        this.f6865b = interfaceC1473a0;
        this.f6868e = i10;
        this.f6869f = z10;
        this.f6870g = z11;
        if (bArr != null) {
            this.f6886w = bArr;
            this.f6864a = null;
        } else {
            this.f6864a = Collections.unmodifiableList((List) C18598a.m90016e(list));
        }
        this.f6871h = map;
        this.f6875l = interfaceC1497m0;
        this.f6872i = new C18626o<>();
        this.f6873j = interfaceC14472j;
        this.f6874k = c20942a4;
        this.f6879p = 2;
        this.f6877n = looper;
        this.f6878o = new e(looper);
    }

    /* JADX INFO: renamed from: A */
    public void m7844A() {
        if (m7847D()) {
            m7860r(true);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m7845B(Exception exc, boolean z10) {
        m7864v(exc, z10 ? 1 : 3);
    }

    /* JADX INFO: renamed from: C */
    public final void m7846C(Object obj, Object obj2) {
        if (obj == this.f6888y) {
            if (this.f6879p == 2 || m7863u()) {
                this.f6888y = null;
                if (obj2 instanceof Exception) {
                    this.f6866c.mo7869a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f6865b.mo7819e((byte[]) obj2);
                    this.f6866c.mo7870b();
                } catch (Exception e10) {
                    this.f6866c.mo7869a(e10, true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX INFO: renamed from: D */
    public final boolean m7847D() {
        if (m7863u()) {
            return true;
        }
        try {
            byte[] bArrMo7817c = this.f6865b.mo7817c();
            this.f6885v = bArrMo7817c;
            this.f6865b.mo7827m(bArrMo7817c, this.f6874k);
            this.f6883t = this.f6865b.mo7821g(this.f6885v);
            final int i10 = 3;
            this.f6879p = 3;
            m7859q(new InterfaceC18624n() { // from class: b3.b
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    ((InterfaceC1507t.a) obj).m7967k(i10);
                }
            });
            C18598a.m90016e(this.f6885v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f6866c.mo7871c(this);
            return false;
        } catch (Exception e10) {
            e = e10;
            if (C1511x.m7976d(e)) {
                this.f6866c.mo7871c(this);
                return false;
            }
            m7864v(e, 1);
            return false;
        } catch (NoSuchMethodError e11) {
            e = e11;
            if (C1511x.m7976d(e)) {
                this.f6866c.mo7871c(this);
                return false;
            }
            m7864v(e, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m7848E(byte[] bArr, int i10, boolean z10) {
        try {
            this.f6887x = this.f6865b.mo7825k(bArr, this.f6864a, i10, this.f6871h);
            ((c) C18643w0.m90423h(this.f6882s)).m7875b(2, C18598a.m90016e(this.f6887x), z10);
        } catch (Exception | NoSuchMethodError e10) {
            m7866x(e10, true);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m7849F() {
        this.f6888y = this.f6865b.mo7816b();
        ((c) C18643w0.m90423h(this.f6882s)).m7875b(1, C18598a.m90016e(this.f6888y), true);
    }

    /* JADX INFO: renamed from: G */
    public final boolean m7850G() {
        try {
            this.f6865b.mo7818d(this.f6885v, this.f6886w);
            return true;
        } catch (Exception | NoSuchMethodError e10) {
            m7864v(e10, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m7851H() {
        if (Thread.currentThread() != this.f6877n.getThread()) {
            C18642w.m90345j("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f6877n.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // p025b3.InterfaceC1496m
    /* JADX INFO: renamed from: a */
    public final UUID mo7852a() {
        m7851H();
        return this.f6876m;
    }

    @Override // p025b3.InterfaceC1496m
    /* JADX INFO: renamed from: b */
    public boolean mo7853b() {
        m7851H();
        return this.f6869f;
    }

    @Override // p025b3.InterfaceC1496m
    /* JADX INFO: renamed from: c */
    public final InterfaceC19648b mo7854c() {
        m7851H();
        return this.f6883t;
    }

    @Override // p025b3.InterfaceC1496m
    /* JADX INFO: renamed from: d */
    public Map<String, String> mo7855d() {
        m7851H();
        byte[] bArr = this.f6885v;
        if (bArr == null) {
            return null;
        }
        return this.f6865b.mo7815a(bArr);
    }

    @Override // p025b3.InterfaceC1496m
    /* JADX INFO: renamed from: e */
    public boolean mo7856e(String str) {
        m7851H();
        return this.f6865b.mo7822h((byte[]) C18598a.m90020i(this.f6885v), str);
    }

    @Override // p025b3.InterfaceC1496m
    /* JADX INFO: renamed from: g */
    public void mo7857g(InterfaceC1507t.a aVar) {
        m7851H();
        int i10 = this.f6880q;
        if (i10 <= 0) {
            C18642w.m90339d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f6880q = i11;
        if (i11 == 0) {
            this.f6879p = 0;
            ((e) C18643w0.m90423h(this.f6878o)).removeCallbacksAndMessages(null);
            ((c) C18643w0.m90423h(this.f6882s)).m7876c();
            this.f6882s = null;
            ((HandlerThread) C18643w0.m90423h(this.f6881r)).quit();
            this.f6881r = null;
            this.f6883t = null;
            this.f6884u = null;
            this.f6887x = null;
            this.f6888y = null;
            byte[] bArr = this.f6885v;
            if (bArr != null) {
                this.f6865b.mo7823i(bArr);
                this.f6885v = null;
            }
        }
        if (aVar != null) {
            this.f6872i.m90221h(aVar);
            if (this.f6872i.m90220g(aVar) == 0) {
                aVar.m7969m();
            }
        }
        this.f6867d.mo7872a(this, this.f6880q);
    }

    @Override // p025b3.InterfaceC1496m
    public final InterfaceC1496m.a getError() {
        m7851H();
        if (this.f6879p == 1) {
            return this.f6884u;
        }
        return null;
    }

    @Override // p025b3.InterfaceC1496m
    public final int getState() {
        m7851H();
        return this.f6879p;
    }

    @Override // p025b3.InterfaceC1496m
    /* JADX INFO: renamed from: h */
    public void mo7858h(InterfaceC1507t.a aVar) {
        m7851H();
        if (this.f6880q < 0) {
            C18642w.m90339d("DefaultDrmSession", "Session reference count less than zero: " + this.f6880q);
            this.f6880q = 0;
        }
        if (aVar != null) {
            this.f6872i.m90219e(aVar);
        }
        int i10 = this.f6880q + 1;
        this.f6880q = i10;
        if (i10 == 1) {
            C18598a.m90018g(this.f6879p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f6881r = handlerThread;
            handlerThread.start();
            this.f6882s = new c(this.f6881r.getLooper());
            if (m7847D()) {
                m7860r(true);
            }
        } else if (aVar != null && m7863u() && this.f6872i.m90220g(aVar) == 1) {
            aVar.m7967k(this.f6879p);
        }
        this.f6867d.mo7873b(this, this.f6880q);
    }

    /* JADX INFO: renamed from: q */
    public final void m7859q(InterfaceC18624n<InterfaceC1507t.a> interfaceC18624n) {
        Iterator<InterfaceC1507t.a> it = this.f6872i.m90222l().iterator();
        while (it.hasNext()) {
            interfaceC18624n.accept(it.next());
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m7860r(boolean z10) {
        if (this.f6870g) {
            return;
        }
        byte[] bArr = (byte[]) C18643w0.m90423h(this.f6885v);
        int i10 = this.f6868e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f6886w == null || m7850G()) {
                    m7848E(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            C18598a.m90016e(this.f6886w);
            C18598a.m90016e(this.f6885v);
            m7848E(this.f6886w, 3, z10);
            return;
        }
        if (this.f6886w == null) {
            m7848E(bArr, 1, z10);
            return;
        }
        if (this.f6879p == 4 || m7850G()) {
            long jM7861s = m7861s();
            if (this.f6868e == 0 && jM7861s <= 60) {
                C18642w.m90337b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jM7861s);
                m7848E(bArr, 2, z10);
                return;
            }
            if (jM7861s <= 0) {
                m7864v(new C1495l0(), 2);
            } else {
                this.f6879p = 4;
                m7859q(new InterfaceC18624n() { // from class: b3.f
                    @Override // p631t2.InterfaceC18624n
                    public final void accept(Object obj) {
                        ((InterfaceC1507t.a) obj).m7966j();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final long m7861s() {
        if (!C17562h.f89474d.equals(this.f6876m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C18598a.m90016e(C1503p0.m7950b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* JADX INFO: renamed from: t */
    public boolean m7862t(byte[] bArr) {
        m7851H();
        return Arrays.equals(this.f6885v, bArr);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m7863u() {
        int i10 = this.f6879p;
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: v */
    public final void m7864v(final Throwable th2, int i10) {
        this.f6884u = new InterfaceC1496m.a(th2, C1511x.m7974b(th2, i10));
        C18642w.m90340e("DefaultDrmSession", "DRM session error", th2);
        if (th2 instanceof Exception) {
            m7859q(new InterfaceC18624n() { // from class: b3.e
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    ((InterfaceC1507t.a) obj).m7968l((Exception) th2);
                }
            });
        } else if (!(th2 instanceof Error)) {
            C3119f0.m13693a("Unexpected Throwable subclass", th2);
            return;
        } else if (!C1511x.m7977e(th2) && !C1511x.m7976d(th2)) {
            throw ((Error) th2);
        }
        if (this.f6879p != 4) {
            this.f6879p = 1;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m7865w(Object obj, Object obj2) {
        if (obj == this.f6887x && m7863u()) {
            this.f6887x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                m7866x((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                int i10 = this.f6868e;
                InterfaceC1473a0 interfaceC1473a0 = this.f6865b;
                if (i10 == 3) {
                    interfaceC1473a0.mo7824j((byte[]) C18643w0.m90423h(this.f6886w), bArr);
                    m7859q(new InterfaceC18624n() { // from class: b3.c
                        @Override // p631t2.InterfaceC18624n
                        public final void accept(Object obj3) {
                            ((InterfaceC1507t.a) obj3).m7965i();
                        }
                    });
                    return;
                }
                byte[] bArrMo7824j = interfaceC1473a0.mo7824j(this.f6885v, bArr);
                int i11 = this.f6868e;
                if ((i11 == 2 || (i11 == 0 && this.f6886w != null)) && bArrMo7824j != null && bArrMo7824j.length != 0) {
                    this.f6886w = bArrMo7824j;
                }
                this.f6879p = 4;
                m7859q(new InterfaceC18624n() { // from class: b3.d
                    @Override // p631t2.InterfaceC18624n
                    public final void accept(Object obj3) {
                        ((InterfaceC1507t.a) obj3).m7964h();
                    }
                });
            } catch (Exception e10) {
                e = e10;
                m7866x(e, true);
            } catch (NoSuchMethodError e11) {
                e = e11;
                m7866x(e, true);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m7866x(Throwable th2, boolean z10) {
        if ((th2 instanceof NotProvisionedException) || C1511x.m7976d(th2)) {
            this.f6866c.mo7871c(this);
        } else {
            m7864v(th2, z10 ? 1 : 2);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m7867y() {
        if (this.f6868e == 0 && this.f6879p == 4) {
            C18643w0.m90423h(this.f6885v);
            m7860r(false);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m7868z(int i10) {
        if (i10 != 2) {
            return;
        }
        m7867y();
    }
}
