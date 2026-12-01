package p510o8;

import android.util.Log;
import androidx.room.C1207l0;
import com.baidu.p055ar.C2968b0;
import com.baidu.p055ar.C3119f0;
import com.bumptech.glide.C8202d;
import com.bumptech.glide.C8206h;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import com.bumptech.glide.load.data.InterfaceC8218e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p365h9.C14192g;
import p390i9.AbstractC14575c;
import p390i9.C14573a;
import p390i9.C14574b;
import p477m8.C15926h;
import p477m8.C15927i;
import p477m8.EnumC15919a;
import p477m8.EnumC15921c;
import p477m8.InterfaceC15924f;
import p477m8.InterfaceC15930l;
import p477m8.InterfaceC15931m;
import p573q8.InterfaceC17637a;
import p630t1.InterfaceC18591e;
import p677v8.C19259o;

/* JADX INFO: renamed from: o8.h */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC16709h<R> implements InterfaceC16707f.a, Runnable, Comparable<RunnableC16709h<?>>, C14573a.f {

    /* JADX INFO: renamed from: A */
    public EnumC15919a f86724A;

    /* JADX INFO: renamed from: B */
    public InterfaceC8217d<?> f86725B;

    /* JADX INFO: renamed from: C */
    public volatile InterfaceC16707f f86726C;

    /* JADX INFO: renamed from: D */
    public volatile boolean f86727D;

    /* JADX INFO: renamed from: E */
    public volatile boolean f86728E;

    /* JADX INFO: renamed from: F */
    public boolean f86729F;

    /* JADX INFO: renamed from: d */
    public final e f86733d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC18591e<RunnableC16709h<?>> f86734e;

    /* JADX INFO: renamed from: h */
    public C8202d f86737h;

    /* JADX INFO: renamed from: i */
    public InterfaceC15924f f86738i;

    /* JADX INFO: renamed from: j */
    public EnumC8205g f86739j;

    /* JADX INFO: renamed from: k */
    public C16715n f86740k;

    /* JADX INFO: renamed from: l */
    public int f86741l;

    /* JADX INFO: renamed from: m */
    public int f86742m;

    /* JADX INFO: renamed from: n */
    public AbstractC16711j f86743n;

    /* JADX INFO: renamed from: o */
    public C15927i f86744o;

    /* JADX INFO: renamed from: p */
    public b<R> f86745p;

    /* JADX INFO: renamed from: q */
    public int f86746q;

    /* JADX INFO: renamed from: r */
    public h f86747r;

    /* JADX INFO: renamed from: s */
    public g f86748s;

    /* JADX INFO: renamed from: t */
    public long f86749t;

    /* JADX INFO: renamed from: u */
    public boolean f86750u;

    /* JADX INFO: renamed from: v */
    public Object f86751v;

    /* JADX INFO: renamed from: w */
    public Thread f86752w;

    /* JADX INFO: renamed from: x */
    public InterfaceC15924f f86753x;

    /* JADX INFO: renamed from: y */
    public InterfaceC15924f f86754y;

    /* JADX INFO: renamed from: z */
    public Object f86755z;

    /* JADX INFO: renamed from: a */
    public final C16708g<R> f86730a = new C16708g<>();

    /* JADX INFO: renamed from: b */
    public final List<Throwable> f86731b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final AbstractC14575c f86732c = AbstractC14575c.m75887a();

    /* JADX INFO: renamed from: f */
    public final d<?> f86735f = new d<>();

    /* JADX INFO: renamed from: g */
    public final f f86736g = new f();

    /* JADX INFO: renamed from: o8.h$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f86756a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f86757b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f86758c;

        static {
            int[] iArr = new int[EnumC15921c.values().length];
            f86758c = iArr;
            try {
                iArr[EnumC15921c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86758c[EnumC15921c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.values().length];
            f86757b = iArr2;
            try {
                iArr2[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86757b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86757b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86757b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86757b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f86756a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86756a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86756a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: o8.h$b */
    public interface b<R> {
        /* JADX INFO: renamed from: a */
        void mo83639a(RunnableC16709h<?> runnableC16709h);

        /* JADX INFO: renamed from: b */
        void mo83640b(C16718q c16718q);

        /* JADX INFO: renamed from: c */
        void mo83641c(InterfaceC16723v<R> interfaceC16723v, EnumC15919a enumC15919a, boolean z10);
    }

    /* JADX INFO: renamed from: o8.h$c */
    public final class c<Z> implements C16710i.a<Z> {

        /* JADX INFO: renamed from: a */
        public final EnumC15919a f86759a;

        public c(EnumC15919a enumC15919a) {
            this.f86759a = enumC15919a;
        }

        @Override // p510o8.C16710i.a
        /* JADX INFO: renamed from: a */
        public InterfaceC16723v<Z> mo83642a(InterfaceC16723v<Z> interfaceC16723v) {
            return RunnableC16709h.this.m83637y(this.f86759a, interfaceC16723v);
        }
    }

    /* JADX INFO: renamed from: o8.h$d */
    public static class d<Z> {

        /* JADX INFO: renamed from: a */
        public InterfaceC15924f f86761a;

        /* JADX INFO: renamed from: b */
        public InterfaceC15930l<Z> f86762b;

        /* JADX INFO: renamed from: c */
        public C16722u<Z> f86763c;

        /* JADX INFO: renamed from: a */
        public void m83643a() {
            this.f86761a = null;
            this.f86762b = null;
            this.f86763c = null;
        }

        /* JADX INFO: renamed from: b */
        public void m83644b(e eVar, C15927i c15927i) {
            C14574b.m75881a("DecodeJob.encode");
            try {
                eVar.mo83647a().mo86139b(this.f86761a, new C16706e(this.f86762b, this.f86763c, c15927i));
            } finally {
                this.f86763c.m83730g();
                C14574b.m75885e();
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m83645c() {
            return this.f86763c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: d */
        public <X> void m83646d(InterfaceC15924f interfaceC15924f, InterfaceC15930l<X> interfaceC15930l, C16722u<X> c16722u) {
            this.f86761a = interfaceC15924f;
            this.f86762b = interfaceC15930l;
            this.f86763c = c16722u;
        }
    }

    /* JADX INFO: renamed from: o8.h$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        InterfaceC17637a mo83647a();
    }

    /* JADX INFO: renamed from: o8.h$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public boolean f86764a;

        /* JADX INFO: renamed from: b */
        public boolean f86765b;

        /* JADX INFO: renamed from: c */
        public boolean f86766c;

        /* JADX INFO: renamed from: a */
        public final boolean m83648a(boolean z10) {
            return (this.f86766c || z10 || this.f86765b) && this.f86764a;
        }

        /* JADX INFO: renamed from: b */
        public synchronized boolean m83649b() {
            this.f86765b = true;
            return m83648a(false);
        }

        /* JADX INFO: renamed from: c */
        public synchronized boolean m83650c() {
            this.f86766c = true;
            return m83648a(false);
        }

        /* JADX INFO: renamed from: d */
        public synchronized boolean m83651d(boolean z10) {
            this.f86764a = true;
            return m83648a(z10);
        }

        /* JADX INFO: renamed from: e */
        public synchronized void m83652e() {
            this.f86765b = false;
            this.f86764a = false;
            this.f86766c = false;
        }
    }

    /* JADX INFO: renamed from: o8.h$g */
    public enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: o8.h$h */
    public enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public RunnableC16709h(e eVar, InterfaceC18591e<RunnableC16709h<?>> interfaceC18591e) {
        this.f86733d = eVar;
        this.f86734e = interfaceC18591e;
    }

    /* JADX INFO: renamed from: A */
    public final void m83614A() {
        this.f86736g.m83652e();
        this.f86735f.m83643a();
        this.f86730a.m83589a();
        this.f86727D = false;
        this.f86737h = null;
        this.f86738i = null;
        this.f86744o = null;
        this.f86739j = null;
        this.f86740k = null;
        this.f86745p = null;
        this.f86747r = null;
        this.f86726C = null;
        this.f86752w = null;
        this.f86753x = null;
        this.f86755z = null;
        this.f86724A = null;
        this.f86725B = null;
        this.f86749t = 0L;
        this.f86728E = false;
        this.f86751v = null;
        this.f86731b.clear();
        this.f86734e.mo75878a(this);
    }

    /* JADX INFO: renamed from: B */
    public final void m83615B(g gVar) {
        this.f86748s = gVar;
        this.f86745p.mo83639a(this);
    }

    /* JADX INFO: renamed from: C */
    public final void m83616C() {
        this.f86752w = Thread.currentThread();
        this.f86749t = C14192g.m74640b();
        boolean zMo83584a = false;
        while (!this.f86728E && this.f86726C != null && !(zMo83584a = this.f86726C.mo83584a())) {
            this.f86747r = m83626m(this.f86747r);
            this.f86726C = m83625l();
            if (this.f86747r == h.SOURCE) {
                m83615B(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f86747r == h.FINISHED || this.f86728E) && !zMo83584a) {
            m83634v();
        }
    }

    /* JADX INFO: renamed from: D */
    public final <Data, ResourceType> InterfaceC16723v<R> m83617D(Data data, EnumC15919a enumC15919a, C16721t<Data, ResourceType, R> c16721t) throws C16718q {
        C15927i c15927iM83627n = m83627n(enumC15919a);
        InterfaceC8218e<Data> interfaceC8218eM43591l = this.f86737h.m43574i().m43591l(data);
        try {
            return c16721t.m83725a(interfaceC8218eM43591l, c15927iM83627n, this.f86741l, this.f86742m, new c(enumC15919a));
        } finally {
            interfaceC8218eM43591l.mo43678b();
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m83618E() {
        int i10 = a.f86756a[this.f86748s.ordinal()];
        if (i10 == 1) {
            this.f86747r = m83626m(h.INITIALIZE);
            this.f86726C = m83625l();
            m83616C();
        } else if (i10 == 2) {
            m83616C();
        } else if (i10 == 3) {
            m83624h();
        } else {
            C1207l0.m6522a("Unrecognized run reason: ", this.f86748s);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m83619F() {
        Throwable th2;
        this.f86732c.mo75889c();
        if (!this.f86727D) {
            this.f86727D = true;
            return;
        }
        if (this.f86731b.isEmpty()) {
            th2 = null;
        } else {
            List<Throwable> list = this.f86731b;
            th2 = list.get(list.size() - 1);
        }
        C3119f0.m13693a("Already notified", th2);
    }

    /* JADX INFO: renamed from: G */
    public boolean m83620G() {
        h hVarM83626m = m83626m(h.INITIALIZE);
        return hVarM83626m == h.RESOURCE_CACHE || hVarM83626m == h.DATA_CACHE;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(RunnableC16709h<?> runnableC16709h) {
        int iM83628o = m83628o() - runnableC16709h.m83628o();
        return iM83628o == 0 ? this.f86746q - runnableC16709h.f86746q : iM83628o;
    }

    @Override // p510o8.InterfaceC16707f.a
    /* JADX INFO: renamed from: b */
    public void mo83586b(InterfaceC15924f interfaceC15924f, Exception exc, InterfaceC8217d<?> interfaceC8217d, EnumC15919a enumC15919a) {
        interfaceC8217d.mo43688b();
        C16718q c16718q = new C16718q("Fetching data failed", exc);
        c16718q.m83717j(interfaceC15924f, enumC15919a, interfaceC8217d.mo43683a());
        this.f86731b.add(c16718q);
        if (Thread.currentThread() != this.f86752w) {
            m83615B(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            m83616C();
        }
    }

    @Override // p510o8.InterfaceC16707f.a
    /* JADX INFO: renamed from: c */
    public void mo83587c() {
        m83615B(g.SWITCH_TO_SOURCE_SERVICE);
    }

    public void cancel() {
        this.f86728E = true;
        InterfaceC16707f interfaceC16707f = this.f86726C;
        if (interfaceC16707f != null) {
            interfaceC16707f.cancel();
        }
    }

    @Override // p390i9.C14573a.f
    /* JADX INFO: renamed from: d */
    public AbstractC14575c mo75880d() {
        return this.f86732c;
    }

    @Override // p510o8.InterfaceC16707f.a
    /* JADX INFO: renamed from: e */
    public void mo83588e(InterfaceC15924f interfaceC15924f, Object obj, InterfaceC8217d<?> interfaceC8217d, EnumC15919a enumC15919a, InterfaceC15924f interfaceC15924f2) {
        this.f86753x = interfaceC15924f;
        this.f86755z = obj;
        this.f86725B = interfaceC8217d;
        this.f86724A = enumC15919a;
        this.f86754y = interfaceC15924f2;
        this.f86729F = interfaceC15924f != this.f86730a.m83591c().get(0);
        if (Thread.currentThread() != this.f86752w) {
            m83615B(g.DECODE_DATA);
            return;
        }
        C14574b.m75881a("DecodeJob.decodeFromRetrievedData");
        try {
            m83624h();
        } finally {
            C14574b.m75885e();
        }
    }

    /* JADX INFO: renamed from: f */
    public final <Data> InterfaceC16723v<R> m83622f(InterfaceC8217d<?> interfaceC8217d, Data data, EnumC15919a enumC15919a) throws C16718q {
        if (data == null) {
            interfaceC8217d.mo43688b();
            return null;
        }
        try {
            long jM74640b = C14192g.m74640b();
            InterfaceC16723v<R> interfaceC16723vM83623g = m83623g(data, enumC15919a);
            if (Log.isLoggable("DecodeJob", 2)) {
                m83630r("Decoded result " + interfaceC16723vM83623g, jM74640b);
            }
            return interfaceC16723vM83623g;
        } finally {
            interfaceC8217d.mo43688b();
        }
    }

    /* JADX INFO: renamed from: g */
    public final <Data> InterfaceC16723v<R> m83623g(Data data, EnumC15919a enumC15919a) throws C16718q {
        return m83617D(data, enumC15919a, this.f86730a.m83596h(data.getClass()));
    }

    /* JADX INFO: renamed from: h */
    public final void m83624h() {
        InterfaceC16723v<R> interfaceC16723vM83622f;
        if (Log.isLoggable("DecodeJob", 2)) {
            m83631s("Retrieved data", this.f86749t, "data: " + this.f86755z + ", cache key: " + this.f86753x + ", fetcher: " + this.f86725B);
        }
        try {
            interfaceC16723vM83622f = m83622f(this.f86725B, this.f86755z, this.f86724A);
        } catch (C16718q e10) {
            e10.m83716i(this.f86754y, this.f86724A);
            this.f86731b.add(e10);
            interfaceC16723vM83622f = null;
        }
        if (interfaceC16723vM83622f != null) {
            m83633u(interfaceC16723vM83622f, this.f86724A, this.f86729F);
        } else {
            m83616C();
        }
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC16707f m83625l() {
        int i10 = a.f86757b[this.f86747r.ordinal()];
        if (i10 == 1) {
            return new C16724w(this.f86730a, this);
        }
        if (i10 == 2) {
            return new C16704c(this.f86730a, this);
        }
        if (i10 == 3) {
            return new C16727z(this.f86730a, this);
        }
        if (i10 == 4) {
            return null;
        }
        C1207l0.m6522a("Unrecognized stage: ", this.f86747r);
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final h m83626m(h hVar) {
        int i10 = a.f86757b[hVar.ordinal()];
        if (i10 == 1) {
            return this.f86743n.mo83658a() ? h.DATA_CACHE : m83626m(h.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f86750u ? h.FINISHED : h.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return h.FINISHED;
        }
        if (i10 == 5) {
            return this.f86743n.mo83659b() ? h.RESOURCE_CACHE : m83626m(h.RESOURCE_CACHE);
        }
        C2968b0.m13077a("Unrecognized stage: ", hVar);
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final C15927i m83627n(EnumC15919a enumC15919a) {
        C15927i c15927i = this.f86744o;
        boolean z10 = enumC15919a == EnumC15919a.RESOURCE_DISK_CACHE || this.f86730a.m83612x();
        C15926h<Boolean> c15926h = C19259o.f97274j;
        Boolean bool = (Boolean) c15927i.m81374a(c15926h);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return c15927i;
        }
        C15927i c15927i2 = new C15927i();
        c15927i2.m81375b(this.f86744o);
        c15927i2.m81377d(c15926h, Boolean.valueOf(z10));
        return c15927i2;
    }

    /* JADX INFO: renamed from: o */
    public final int m83628o() {
        return this.f86739j.ordinal();
    }

    /* JADX INFO: renamed from: q */
    public RunnableC16709h<R> m83629q(C8202d c8202d, Object obj, C16715n c16715n, InterfaceC15924f interfaceC15924f, int i10, int i11, Class<?> cls, Class<R> cls2, EnumC8205g enumC8205g, AbstractC16711j abstractC16711j, Map<Class<?>, InterfaceC15931m<?>> map, boolean z10, boolean z11, boolean z12, C15927i c15927i, b<R> bVar, int i12) {
        this.f86730a.m83610v(c8202d, obj, interfaceC15924f, i10, i11, abstractC16711j, cls, cls2, enumC8205g, c15927i, map, z10, z11, this.f86733d);
        this.f86737h = c8202d;
        this.f86738i = interfaceC15924f;
        this.f86739j = enumC8205g;
        this.f86740k = c16715n;
        this.f86741l = i10;
        this.f86742m = i11;
        this.f86743n = abstractC16711j;
        this.f86750u = z12;
        this.f86744o = c15927i;
        this.f86745p = bVar;
        this.f86746q = i12;
        this.f86748s = g.INITIALIZE;
        this.f86751v = obj;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final void m83630r(String str, long j10) {
        m83631s(str, j10, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        C14574b.m75883c("DecodeJob#run(reason=%s, model=%s)", this.f86748s, this.f86751v);
        InterfaceC8217d<?> interfaceC8217d = this.f86725B;
        try {
            try {
                if (this.f86728E) {
                    m83634v();
                    if (interfaceC8217d != null) {
                        interfaceC8217d.mo43688b();
                    }
                    C14574b.m75885e();
                    return;
                }
                m83618E();
                if (interfaceC8217d != null) {
                    interfaceC8217d.mo43688b();
                }
                C14574b.m75885e();
            } catch (Throwable th2) {
                if (interfaceC8217d != null) {
                    interfaceC8217d.mo43688b();
                }
                C14574b.m75885e();
                throw th2;
            }
        } catch (C16703b e10) {
            throw e10;
        } catch (Throwable th3) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f86728E + ", stage: " + this.f86747r, th3);
            }
            if (this.f86747r != h.ENCODE) {
                this.f86731b.add(th3);
                m83634v();
            }
            if (!this.f86728E) {
                throw th3;
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m83631s(String str, long j10, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(C14192g.m74639a(j10));
        sb2.append(", load key: ");
        sb2.append(this.f86740k);
        sb2.append(str2 != null ? ", ".concat(str2) : "");
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    /* JADX INFO: renamed from: t */
    public final void m83632t(InterfaceC16723v<R> interfaceC16723v, EnumC15919a enumC15919a, boolean z10) {
        m83619F();
        this.f86745p.mo83641c(interfaceC16723v, enumC15919a, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m83633u(InterfaceC16723v<R> interfaceC16723v, EnumC15919a enumC15919a, boolean z10) {
        C16722u c16722u;
        C14574b.m75881a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (interfaceC16723v instanceof InterfaceC16719r) {
                ((InterfaceC16719r) interfaceC16723v).mo83720b();
            }
            if (this.f86735f.m83645c()) {
                interfaceC16723v = C16722u.m83727e(interfaceC16723v);
                c16722u = interfaceC16723v;
            } else {
                c16722u = 0;
            }
            m83632t(interfaceC16723v, enumC15919a, z10);
            this.f86747r = h.ENCODE;
            try {
                if (this.f86735f.m83645c()) {
                    this.f86735f.m83644b(this.f86733d, this.f86744o);
                }
                if (c16722u != 0) {
                    c16722u.m83730g();
                }
                m83635w();
                C14574b.m75885e();
            } catch (Throwable th2) {
                if (c16722u != 0) {
                    c16722u.m83730g();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            C14574b.m75885e();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m83634v() {
        m83619F();
        this.f86745p.mo83640b(new C16718q("Failed to load resource", new ArrayList(this.f86731b)));
        m83636x();
    }

    /* JADX INFO: renamed from: w */
    public final void m83635w() {
        if (this.f86736g.m83649b()) {
            m83614A();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m83636x() {
        if (this.f86736g.m83650c()) {
            m83614A();
        }
    }

    /* JADX INFO: renamed from: y */
    public <Z> InterfaceC16723v<Z> m83637y(EnumC15919a enumC15919a, InterfaceC16723v<Z> interfaceC16723v) {
        InterfaceC16723v<Z> interfaceC16723vTransform;
        InterfaceC15931m<Z> interfaceC15931m;
        EnumC15921c enumC15921cMo81381b;
        InterfaceC15924f c16705d;
        Class<?> cls = interfaceC16723v.get().getClass();
        InterfaceC15930l<Z> interfaceC15930lM83602n = null;
        if (enumC15919a != EnumC15919a.RESOURCE_DISK_CACHE) {
            InterfaceC15931m<Z> interfaceC15931mM83607s = this.f86730a.m83607s(cls);
            interfaceC15931m = interfaceC15931mM83607s;
            interfaceC16723vTransform = interfaceC15931mM83607s.transform(this.f86737h, interfaceC16723v, this.f86741l, this.f86742m);
        } else {
            interfaceC16723vTransform = interfaceC16723v;
            interfaceC15931m = null;
        }
        if (!interfaceC16723v.equals(interfaceC16723vTransform)) {
            interfaceC16723v.mo83702a();
        }
        if (this.f86730a.m83611w(interfaceC16723vTransform)) {
            interfaceC15930lM83602n = this.f86730a.m83602n(interfaceC16723vTransform);
            enumC15921cMo81381b = interfaceC15930lM83602n.mo81381b(this.f86744o);
        } else {
            enumC15921cMo81381b = EnumC15921c.NONE;
        }
        InterfaceC15930l interfaceC15930l = interfaceC15930lM83602n;
        if (!this.f86743n.mo83661d(!this.f86730a.m83613y(this.f86753x), enumC15919a, enumC15921cMo81381b)) {
            return interfaceC16723vTransform;
        }
        if (interfaceC15930l == null) {
            throw new C8206h.d(interfaceC16723vTransform.get().getClass());
        }
        int i10 = a.f86758c[enumC15921cMo81381b.ordinal()];
        if (i10 == 1) {
            c16705d = new C16705d(this.f86753x, this.f86738i);
        } else {
            if (i10 != 2) {
                C2968b0.m13077a("Unknown strategy: ", enumC15921cMo81381b);
                return null;
            }
            c16705d = new C16725x(this.f86730a.m83590b(), this.f86753x, this.f86738i, this.f86741l, this.f86742m, interfaceC15931m, cls, this.f86744o);
        }
        C16722u c16722uM83727e = C16722u.m83727e(interfaceC16723vTransform);
        this.f86735f.m83646d(c16705d, interfaceC15930l, c16722uM83727e);
        return c16722uM83727e;
    }

    /* JADX INFO: renamed from: z */
    public void m83638z(boolean z10) {
        if (this.f86736g.m83651d(z10)) {
            m83614A();
        }
    }
}
