package p346g5;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import kotlinx.coroutines.sync.Mutex;
import p378hp.C14410g;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p687vo.C19614g0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p743y0.C20373k;
import p765yn.C20771a0;

/* JADX INFO: renamed from: g5.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13860j implements InterfaceC15633b, Mutex {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15633b f77064a;

    /* JADX INFO: renamed from: b */
    public final Mutex f77065b;

    /* JADX INFO: renamed from: c */
    public InterfaceC2018i f77066c;

    /* JADX INFO: renamed from: d */
    public Throwable f77067d;

    /* JADX INFO: renamed from: e */
    public final b f77068e;

    /* JADX INFO: renamed from: g5.j$a */
    public static final class a implements InterfaceC15635d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15635d f77069a;

        public a(InterfaceC15635d interfaceC15635d) {
            interfaceC15635d.getClass();
            this.f77069a = interfaceC15635d;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: G */
        public void mo73563G(int i10, String str) {
            str.getClass();
            this.f77069a.mo73563G(i10, str);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: P0 */
        public boolean mo73564P0(int i10) {
            return this.f77069a.mo73564P0(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: a1 */
        public String mo73565a1(int i10) {
            return this.f77069a.mo73565a1(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: b */
        public void mo73566b(int i10, double d10) {
            this.f77069a.mo73566b(i10, d10);
        }

        @Override // p451l5.InterfaceC15635d, java.lang.AutoCloseable
        public void close() {
            this.f77069a.reset();
            this.f77069a.mo73570u();
        }

        @Override // p451l5.InterfaceC15635d
        public int getColumnCount() {
            return this.f77069a.getColumnCount();
        }

        @Override // p451l5.InterfaceC15635d
        public String getColumnName(int i10) {
            return this.f77069a.getColumnName(i10);
        }

        @Override // p451l5.InterfaceC15635d
        public double getDouble(int i10) {
            return this.f77069a.getDouble(i10);
        }

        @Override // p451l5.InterfaceC15635d
        public long getLong(int i10) {
            return this.f77069a.getLong(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: i */
        public void mo73567i(int i10, long j10) {
            this.f77069a.mo73567i(i10, j10);
        }

        @Override // p451l5.InterfaceC15635d
        public boolean isNull(int i10) {
            return this.f77069a.isNull(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: r1 */
        public boolean mo73568r1() {
            return this.f77069a.mo73568r1();
        }

        @Override // p451l5.InterfaceC15635d
        public void reset() {
            this.f77069a.reset();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: s */
        public void mo73569s(int i10) {
            this.f77069a.mo73569s(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: u */
        public void mo73570u() {
            this.f77069a.mo73570u();
        }
    }

    /* JADX INFO: renamed from: g5.j$b */
    public final class b extends C20373k<String, InterfaceC15635d> {
        public b(int i10) {
            super(i10);
        }

        @Override // p743y0.C20373k
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public InterfaceC15635d mo73571a(String str) {
            str.getClass();
            return C13860j.this.f77064a.mo73562t1(str);
        }

        @Override // p743y0.C20373k
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo73572b(boolean z10, String str, InterfaceC15635d interfaceC15635d, InterfaceC15635d interfaceC15635d2) {
            str.getClass();
            interfaceC15635d.getClass();
            interfaceC15635d.close();
            super.mo73572b(z10, str, interfaceC15635d, interfaceC15635d2);
        }
    }

    public C13860j(InterfaceC15633b interfaceC15633b, Mutex mutex, int i10) {
        interfaceC15633b.getClass();
        mutex.getClass();
        this.f77064a = interfaceC15633b;
        this.f77065b = mutex;
        this.f77068e = i10 > 0 ? new b(i10) : null;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* JADX INFO: renamed from: c */
    public Object mo73556c(Object obj, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return this.f77065b.mo73556c(obj, interfaceC2014e);
    }

    @Override // p451l5.InterfaceC15633b, java.lang.AutoCloseable
    public void close() {
        b bVar = this.f77068e;
        if (bVar != null) {
            bVar.m96034c();
        }
        this.f77064a.close();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* JADX INFO: renamed from: d */
    public void mo73557d(Object obj) {
        this.f77065b.mo73557d(obj);
    }

    /* JADX INFO: renamed from: g */
    public final void m73558g(StringBuilder sb2) {
        sb2.getClass();
        if (this.f77066c == null && this.f77067d == null) {
            sb2.append("\t\tStatus: Free connection");
            sb2.append('\n');
        } else {
            sb2.append("\t\tStatus: Acquired connection");
            sb2.append('\n');
            InterfaceC2018i interfaceC2018i = this.f77066c;
            if (interfaceC2018i != null) {
                sb2.append("\t\tCoroutine: " + interfaceC2018i);
                sb2.append('\n');
            }
            Throwable th2 = this.f77067d;
            if (th2 != null) {
                sb2.append("\t\tAcquired:");
                sb2.append('\n');
                Iterator it = C20771a0.m97527S(C19614g0.m93931v0(C20220e.m95599b(th2)), 1).iterator();
                while (it.hasNext()) {
                    sb2.append("\t\t" + ((String) it.next()));
                    sb2.append('\n');
                }
            }
        }
        if (this.f77068e != null) {
            sb2.append("\t\tPrepared Statement Cache Size: " + this.f77068e.m96038g());
            sb2.append('\n');
        }
    }

    /* JADX INFO: renamed from: j */
    public final C13860j m73559j(InterfaceC2018i interfaceC2018i) {
        interfaceC2018i.getClass();
        this.f77066c = interfaceC2018i;
        this.f77067d = new Throwable();
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final C13860j m73560k() {
        this.f77066c = null;
        this.f77067d = null;
        return this;
    }

    @Override // p451l5.InterfaceC15633b
    /* JADX INFO: renamed from: t */
    public boolean mo73561t() {
        return this.f77064a.mo73561t();
    }

    @Override // p451l5.InterfaceC15633b
    /* JADX INFO: renamed from: t1 */
    public InterfaceC15635d mo73562t1(String str) {
        str.getClass();
        b bVar = this.f77068e;
        if (bVar == null) {
            return this.f77064a.mo73562t1(str);
        }
        InterfaceC15635d interfaceC15635dM96035d = bVar.m96035d(str);
        interfaceC15635dM96035d.getClass();
        return new a(interfaceC15635dM96035d);
    }

    public String toString() {
        return this.f77064a.toString();
    }

    public /* synthetic */ C13860j(InterfaceC15633b interfaceC15633b, Mutex mutex, int i10, int i11, C15509j c15509j) {
        this(interfaceC15633b, (i11 & 2) != 0 ? C14410g.m75290b(false, 1, null) : mutex, i10);
    }
}
