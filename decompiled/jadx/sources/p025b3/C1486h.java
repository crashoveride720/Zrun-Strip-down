package p025b3;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import kg.AbstractC15357e0;
import kg.AbstractC15379l1;
import kg.AbstractC15407z;
import kg.C15361f1;
import p384i3.C14471i;
import p384i3.InterfaceC14472j;
import p567q2.C17549a0;
import p567q2.C17562h;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p771z2.C20942a4;

/* JADX INFO: renamed from: b3.h */
/* JADX INFO: loaded from: classes.dex */
public class C1486h implements InterfaceC1508u {

    /* JADX INFO: renamed from: b */
    public final UUID f6897b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1473a0.c f6898c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1497m0 f6899d;

    /* JADX INFO: renamed from: e */
    public final HashMap<String, String> f6900e;

    /* JADX INFO: renamed from: f */
    public final boolean f6901f;

    /* JADX INFO: renamed from: g */
    public final int[] f6902g;

    /* JADX INFO: renamed from: h */
    public final boolean f6903h;

    /* JADX INFO: renamed from: i */
    public final g f6904i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC14472j f6905j;

    /* JADX INFO: renamed from: k */
    public final h f6906k;

    /* JADX INFO: renamed from: l */
    public final long f6907l;

    /* JADX INFO: renamed from: m */
    public final List<C1484g> f6908m;

    /* JADX INFO: renamed from: n */
    public final Set<f> f6909n;

    /* JADX INFO: renamed from: o */
    public final Set<C1484g> f6910o;

    /* JADX INFO: renamed from: p */
    public int f6911p;

    /* JADX INFO: renamed from: q */
    public InterfaceC1473a0 f6912q;

    /* JADX INFO: renamed from: r */
    public C1484g f6913r;

    /* JADX INFO: renamed from: s */
    public C1484g f6914s;

    /* JADX INFO: renamed from: t */
    public Looper f6915t;

    /* JADX INFO: renamed from: u */
    public Handler f6916u;

    /* JADX INFO: renamed from: v */
    public int f6917v;

    /* JADX INFO: renamed from: w */
    public byte[] f6918w;

    /* JADX INFO: renamed from: x */
    public C20942a4 f6919x;

    /* JADX INFO: renamed from: y */
    public volatile d f6920y;

    /* JADX INFO: renamed from: b3.h$b */
    public static final class b {

        /* JADX INFO: renamed from: d */
        public boolean f6924d;

        /* JADX INFO: renamed from: a */
        public final HashMap<String, String> f6921a = new HashMap<>();

        /* JADX INFO: renamed from: b */
        public UUID f6922b = C17562h.f89474d;

        /* JADX INFO: renamed from: c */
        public InterfaceC1473a0.c f6923c = C1491j0.f6942d;

        /* JADX INFO: renamed from: e */
        public int[] f6925e = new int[0];

        /* JADX INFO: renamed from: f */
        public boolean f6926f = true;

        /* JADX INFO: renamed from: g */
        public InterfaceC14472j f6927g = new C14471i();

        /* JADX INFO: renamed from: h */
        public long f6928h = 300000;

        /* JADX INFO: renamed from: a */
        public C1486h m7912a(InterfaceC1497m0 interfaceC1497m0) {
            return new C1486h(this.f6922b, this.f6923c, interfaceC1497m0, this.f6921a, this.f6924d, this.f6925e, this.f6926f, this.f6927g, this.f6928h);
        }

        /* JADX INFO: renamed from: b */
        public b m7913b(InterfaceC14472j interfaceC14472j) {
            this.f6927g = (InterfaceC14472j) C18598a.m90016e(interfaceC14472j);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m7914c(boolean z10) {
            this.f6924d = z10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m7915d(boolean z10) {
            this.f6926f = z10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m7916e(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                C18598a.m90012a(z10);
            }
            this.f6925e = (int[]) iArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m7917f(UUID uuid, InterfaceC1473a0.c cVar) {
            this.f6922b = (UUID) C18598a.m90016e(uuid);
            this.f6923c = (InterfaceC1473a0.c) C18598a.m90016e(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: b3.h$c */
    public class c implements InterfaceC1473a0.b {
        public c() {
        }

        @Override // p025b3.InterfaceC1473a0.b
        /* JADX INFO: renamed from: a */
        public void mo7830a(InterfaceC1473a0 interfaceC1473a0, byte[] bArr, int i10, int i11, byte[] bArr2) {
            ((d) C18598a.m90016e(C1486h.this.f6920y)).obtainMessage(i10, bArr).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: b3.h$d */
    @SuppressLint({"HandlerLeak"})
    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C1484g c1484g : C1486h.this.f6908m) {
                if (c1484g.m7862t(bArr)) {
                    c1484g.m7868z(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b3.h$e */
    public static final class e extends Exception {
        public e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* JADX INFO: renamed from: b3.h$f */
    public class f implements InterfaceC1508u.b {

        /* JADX INFO: renamed from: b */
        public final InterfaceC1507t.a f6931b;

        /* JADX INFO: renamed from: c */
        public InterfaceC1496m f6932c;

        /* JADX INFO: renamed from: d */
        public boolean f6933d;

        public f(InterfaceC1507t.a aVar) {
            this.f6931b = aVar;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m7918b(f fVar, C1072a c1072a) {
            if (C1486h.this.f6911p == 0 || fVar.f6933d) {
                return;
            }
            C1486h c1486h = C1486h.this;
            fVar.f6932c = c1486h.m7907t((Looper) C18598a.m90016e(c1486h.f6915t), fVar.f6931b, c1072a, false);
            C1486h.this.f6909n.add(fVar);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m7919c(f fVar) {
            if (fVar.f6933d) {
                return;
            }
            InterfaceC1496m interfaceC1496m = fVar.f6932c;
            if (interfaceC1496m != null) {
                interfaceC1496m.mo7857g(fVar.f6931b);
            }
            C1486h.this.f6909n.remove(fVar);
            fVar.f6933d = true;
        }

        /* JADX INFO: renamed from: d */
        public void m7920d(final C1072a c1072a) {
            ((Handler) C18598a.m90016e(C1486h.this.f6916u)).post(new Runnable() { // from class: b3.i
                @Override // java.lang.Runnable
                public final void run() {
                    C1486h.f.m7918b(this.f6939a, c1072a);
                }
            });
        }

        @Override // p025b3.InterfaceC1508u.b
        public void release() {
            C18643w0.m90387S0((Handler) C18598a.m90016e(C1486h.this.f6916u), new Runnable() { // from class: b3.j
                @Override // java.lang.Runnable
                public final void run() {
                    C1486h.f.m7919c(this.f6941a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b3.h$g */
    public class g implements C1484g.a {

        /* JADX INFO: renamed from: a */
        public final Set<C1484g> f6935a = new HashSet();

        /* JADX INFO: renamed from: b */
        public C1484g f6936b;

        public g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p025b3.C1484g.a
        /* JADX INFO: renamed from: a */
        public void mo7869a(Exception exc, boolean z10) {
            this.f6936b = null;
            AbstractC15407z abstractC15407zM79735w = AbstractC15407z.m79735w(this.f6935a);
            this.f6935a.clear();
            AbstractC15379l1 it = abstractC15407zM79735w.iterator();
            while (it.hasNext()) {
                ((C1484g) it.next()).m7845B(exc, z10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p025b3.C1484g.a
        /* JADX INFO: renamed from: b */
        public void mo7870b() {
            this.f6936b = null;
            AbstractC15407z abstractC15407zM79735w = AbstractC15407z.m79735w(this.f6935a);
            this.f6935a.clear();
            AbstractC15379l1 it = abstractC15407zM79735w.iterator();
            while (it.hasNext()) {
                ((C1484g) it.next()).m7844A();
            }
        }

        @Override // p025b3.C1484g.a
        /* JADX INFO: renamed from: c */
        public void mo7871c(C1484g c1484g) {
            this.f6935a.add(c1484g);
            if (this.f6936b != null) {
                return;
            }
            this.f6936b = c1484g;
            c1484g.m7849F();
        }

        /* JADX INFO: renamed from: d */
        public void m7921d(C1484g c1484g) {
            this.f6935a.remove(c1484g);
            if (this.f6936b == c1484g) {
                this.f6936b = null;
                if (this.f6935a.isEmpty()) {
                    return;
                }
                C1484g next = this.f6935a.iterator().next();
                this.f6936b = next;
                next.m7849F();
            }
        }
    }

    /* JADX INFO: renamed from: b3.h$h */
    public class h implements C1484g.b {
        public h() {
        }

        @Override // p025b3.C1484g.b
        /* JADX INFO: renamed from: a */
        public void mo7872a(final C1484g c1484g, int i10) {
            if (i10 == 1 && C1486h.this.f6911p > 0 && C1486h.this.f6907l != -9223372036854775807L) {
                C1486h.this.f6910o.add(c1484g);
                ((Handler) C18598a.m90016e(C1486h.this.f6916u)).postAtTime(new Runnable() { // from class: b3.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        c1484g.mo7857g(null);
                    }
                }, c1484g, SystemClock.uptimeMillis() + C1486h.this.f6907l);
            } else if (i10 == 0) {
                C1486h.this.f6908m.remove(c1484g);
                if (C1486h.this.f6913r == c1484g) {
                    C1486h.this.f6913r = null;
                }
                if (C1486h.this.f6914s == c1484g) {
                    C1486h.this.f6914s = null;
                }
                C1486h.this.f6904i.m7921d(c1484g);
                if (C1486h.this.f6907l != -9223372036854775807L) {
                    ((Handler) C18598a.m90016e(C1486h.this.f6916u)).removeCallbacksAndMessages(c1484g);
                    C1486h.this.f6910o.remove(c1484g);
                }
            }
            C1486h.this.m7896C();
        }

        @Override // p025b3.C1484g.b
        /* JADX INFO: renamed from: b */
        public void mo7873b(C1484g c1484g, int i10) {
            if (C1486h.this.f6907l != -9223372036854775807L) {
                C1486h.this.f6910o.remove(c1484g);
                ((Handler) C18598a.m90016e(C1486h.this.f6916u)).removeCallbacksAndMessages(c1484g);
            }
        }
    }

    public C1486h(UUID uuid, InterfaceC1473a0.c cVar, InterfaceC1497m0 interfaceC1497m0, HashMap<String, String> map, boolean z10, int[] iArr, boolean z11, InterfaceC14472j interfaceC14472j, long j10) {
        C18598a.m90016e(uuid);
        C18598a.m90013b(!C17562h.f89472b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f6897b = uuid;
        this.f6898c = cVar;
        this.f6899d = interfaceC1497m0;
        this.f6900e = map;
        this.f6901f = z10;
        this.f6902g = iArr;
        this.f6903h = z11;
        this.f6905j = interfaceC14472j;
        this.f6904i = new g();
        this.f6906k = new h();
        this.f6917v = 0;
        this.f6908m = new ArrayList();
        this.f6909n = C15361f1.m79470h();
        this.f6910o = C15361f1.m79470h();
        this.f6907l = j10;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m7892u(InterfaceC1496m interfaceC1496m) {
        if (interfaceC1496m.getState() != 1) {
            return false;
        }
        Throwable cause = ((InterfaceC1496m.a) C18598a.m90016e(interfaceC1496m.getError())).getCause();
        return (cause instanceof ResourceBusyException) || C1511x.m7977e(cause);
    }

    /* JADX INFO: renamed from: y */
    public static List<DrmInitData.SchemeData> m7893y(DrmInitData drmInitData, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(drmInitData.schemeDataCount);
        for (int i10 = 0; i10 < drmInitData.schemeDataCount; i10++) {
            DrmInitData.SchemeData schemeData = drmInitData.get(i10);
            if ((schemeData.matches(uuid) || (C17562h.f89473c.equals(uuid) && schemeData.matches(C17562h.f89472b))) && (schemeData.data != null || z10)) {
                arrayList.add(schemeData);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC1496m m7894A(int i10, boolean z10) {
        InterfaceC1473a0 interfaceC1473a0 = (InterfaceC1473a0) C18598a.m90016e(this.f6912q);
        if ((interfaceC1473a0.mo7820f() == 2 && C1475b0.f6857d) || C18643w0.m90359E0(this.f6902g, i10) == -1 || interfaceC1473a0.mo7820f() == 1) {
            return null;
        }
        C1484g c1484g = this.f6913r;
        if (c1484g == null) {
            C1484g c1484gM7910x = m7910x(AbstractC15407z.m79719C(), true, null, z10);
            this.f6908m.add(c1484gM7910x);
            this.f6913r = c1484gM7910x;
        } else {
            c1484g.mo7858h(null);
        }
        return this.f6913r;
    }

    /* JADX INFO: renamed from: B */
    public final void m7895B(Looper looper) {
        if (this.f6920y == null) {
            this.f6920y = new d(looper);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m7896C() {
        if (this.f6912q != null && this.f6911p == 0 && this.f6908m.isEmpty() && this.f6909n.isEmpty()) {
            ((InterfaceC1473a0) C18598a.m90016e(this.f6912q)).release();
            this.f6912q = null;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m7897D() {
        AbstractC15379l1 it = AbstractC15357e0.m79450u(this.f6910o).iterator();
        while (it.hasNext()) {
            ((InterfaceC1496m) it.next()).mo7857g(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public final void m7898E() {
        AbstractC15379l1 it = AbstractC15357e0.m79450u(this.f6909n).iterator();
        while (it.hasNext()) {
            ((f) it.next()).release();
        }
    }

    /* JADX INFO: renamed from: F */
    public void m7899F(int i10, byte[] bArr) {
        C18598a.m90018g(this.f6908m.isEmpty());
        if (i10 == 1 || i10 == 3) {
            C18598a.m90016e(bArr);
        }
        this.f6917v = i10;
        this.f6918w = bArr;
    }

    /* JADX INFO: renamed from: G */
    public final void m7900G(InterfaceC1496m interfaceC1496m, InterfaceC1507t.a aVar) {
        interfaceC1496m.mo7857g(aVar);
        if (this.f6907l != -9223372036854775807L) {
            interfaceC1496m.mo7857g(null);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m7901H(boolean z10) {
        if (z10 && this.f6915t == null) {
            C18642w.m90345j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) C18598a.m90016e(this.f6915t)).getThread()) {
            C18642w.m90345j("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f6915t.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // p025b3.InterfaceC1508u
    /* JADX INFO: renamed from: a */
    public final void mo7902a() {
        m7901H(true);
        int i10 = this.f6911p;
        this.f6911p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f6912q == null) {
            InterfaceC1473a0 interfaceC1473a0Mo7831a = this.f6898c.mo7831a(this.f6897b);
            this.f6912q = interfaceC1473a0Mo7831a;
            interfaceC1473a0Mo7831a.mo7826l(new c());
        } else if (this.f6907l != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f6908m.size(); i11++) {
                this.f6908m.get(i11).mo7858h(null);
            }
        }
    }

    @Override // p025b3.InterfaceC1508u
    /* JADX INFO: renamed from: b */
    public void mo7903b(Looper looper, C20942a4 c20942a4) {
        m7911z(looper);
        this.f6919x = c20942a4;
    }

    @Override // p025b3.InterfaceC1508u
    /* JADX INFO: renamed from: c */
    public InterfaceC1496m mo7904c(InterfaceC1507t.a aVar, C1072a c1072a) {
        m7901H(false);
        C18598a.m90018g(this.f6911p > 0);
        C18598a.m90020i(this.f6915t);
        return m7907t(this.f6915t, aVar, c1072a, true);
    }

    @Override // p025b3.InterfaceC1508u
    /* JADX INFO: renamed from: d */
    public InterfaceC1508u.b mo7905d(InterfaceC1507t.a aVar, C1072a c1072a) {
        C18598a.m90018g(this.f6911p > 0);
        C18598a.m90020i(this.f6915t);
        f fVar = new f(aVar);
        fVar.m7920d(c1072a);
        return fVar;
    }

    @Override // p025b3.InterfaceC1508u
    /* JADX INFO: renamed from: e */
    public int mo7906e(C1072a c1072a) {
        m7901H(false);
        int iMo7820f = ((InterfaceC1473a0) C18598a.m90016e(this.f6912q)).mo7820f();
        DrmInitData drmInitData = c1072a.f4708s;
        if (drmInitData == null) {
            if (C18643w0.m90359E0(this.f6902g, C17549a0.m85621j(c1072a.f4704o)) == -1) {
                return 0;
            }
        } else if (!m7908v(drmInitData)) {
            return 1;
        }
        return iMo7820f;
    }

    @Override // p025b3.InterfaceC1508u
    public final void release() {
        m7901H(true);
        int i10 = this.f6911p - 1;
        this.f6911p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f6907l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f6908m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((C1484g) arrayList.get(i11)).mo7857g(null);
            }
        }
        m7898E();
        m7896C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final InterfaceC1496m m7907t(Looper looper, InterfaceC1507t.a aVar, C1072a c1072a, boolean z10) {
        List<DrmInitData.SchemeData> listM7893y;
        m7895B(looper);
        DrmInitData drmInitData = c1072a.f4708s;
        if (drmInitData == null) {
            return m7894A(C17549a0.m85621j(c1072a.f4704o), z10);
        }
        C1484g c1484g = null;
        Object[] objArr = 0;
        if (this.f6918w == null) {
            listM7893y = m7893y((DrmInitData) C18598a.m90016e(drmInitData), this.f6897b, false);
            if (listM7893y.isEmpty()) {
                e eVar = new e(this.f6897b);
                C18642w.m90340e("DefaultDrmSessionMgr", "DRM error", eVar);
                if (aVar != null) {
                    aVar.m7968l(eVar);
                }
                return new C1513z(new InterfaceC1496m.a(eVar, 6003));
            }
        } else {
            listM7893y = null;
        }
        if (this.f6901f) {
            for (C1484g c1484g2 : this.f6908m) {
                if (Objects.equals(c1484g2.f6864a, listM7893y)) {
                    c1484g = c1484g2;
                    break;
                }
            }
        } else {
            c1484g = this.f6914s;
        }
        if (c1484g != null) {
            c1484g.mo7858h(aVar);
            return c1484g;
        }
        C1484g c1484gM7910x = m7910x(listM7893y, false, aVar, z10);
        if (!this.f6901f) {
            this.f6914s = c1484gM7910x;
        }
        this.f6908m.add(c1484gM7910x);
        return c1484gM7910x;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m7908v(DrmInitData drmInitData) {
        if (this.f6918w != null) {
            return true;
        }
        if (m7893y(drmInitData, this.f6897b, true).isEmpty()) {
            if (drmInitData.schemeDataCount != 1 || !drmInitData.get(0).matches(C17562h.f89472b)) {
                return false;
            }
            C18642w.m90344i("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f6897b);
        }
        String str = drmInitData.schemeType;
        if (str == null || "cenc".equals(str) || "cbcs".equals(str)) {
            return true;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public final C1484g m7909w(List<DrmInitData.SchemeData> list, boolean z10, InterfaceC1507t.a aVar) {
        C18598a.m90016e(this.f6912q);
        C1484g c1484g = new C1484g(this.f6897b, this.f6912q, this.f6904i, this.f6906k, list, this.f6917v, this.f6903h | z10, z10, this.f6918w, this.f6900e, this.f6899d, (Looper) C18598a.m90016e(this.f6915t), this.f6905j, (C20942a4) C18598a.m90016e(this.f6919x));
        c1484g.mo7858h(aVar);
        if (this.f6907l != -9223372036854775807L) {
            c1484g.mo7858h(null);
        }
        return c1484g;
    }

    /* JADX INFO: renamed from: x */
    public final C1484g m7910x(List<DrmInitData.SchemeData> list, boolean z10, InterfaceC1507t.a aVar, boolean z11) {
        C1484g c1484gM7909w = m7909w(list, z10, aVar);
        if (m7892u(c1484gM7909w) && !this.f6910o.isEmpty()) {
            m7897D();
            m7900G(c1484gM7909w, aVar);
            c1484gM7909w = m7909w(list, z10, aVar);
        }
        if (!m7892u(c1484gM7909w) || !z11 || this.f6909n.isEmpty()) {
            return c1484gM7909w;
        }
        m7898E();
        if (!this.f6910o.isEmpty()) {
            m7897D();
        }
        m7900G(c1484gM7909w, aVar);
        return m7909w(list, z10, aVar);
    }

    /* JADX INFO: renamed from: z */
    public final synchronized void m7911z(Looper looper) {
        try {
            Looper looper2 = this.f6915t;
            if (looper2 == null) {
                this.f6915t = looper;
                this.f6916u = new Handler(looper);
            } else {
                C18598a.m90018g(looper2 == looper);
                C18598a.m90016e(this.f6916u);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
