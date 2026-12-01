package p321f3;

import android.os.Handler;
import java.io.IOException;
import p025b3.InterfaceC1507t;
import p025b3.InterfaceC1510w;
import p384i3.InterfaceC14464b;
import p384i3.InterfaceC14467e;
import p384i3.InterfaceC14472j;
import p405j4.InterfaceC14753s;
import p567q2.AbstractC17569k0;
import p567q2.C17590w;
import p671v2.InterfaceC19176a0;
import p771z2.C20942a4;

/* JADX INFO: renamed from: f3.c0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13505c0 {

    /* JADX INFO: renamed from: f3.c0$a */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final a f75576a = InterfaceC13529k0.f75725b;

        /* JADX INFO: renamed from: c */
        default a mo72287c(InterfaceC14753s.a aVar) {
            return this;
        }

        /* JADX INFO: renamed from: d */
        default a mo72288d(int i10) {
            return this;
        }

        /* JADX INFO: renamed from: e */
        a mo72289e(InterfaceC14472j interfaceC14472j);

        /* JADX INFO: renamed from: f */
        InterfaceC13505c0 mo72290f(C17590w c17590w);

        /* JADX INFO: renamed from: g */
        a mo72291g(InterfaceC1510w interfaceC1510w);

        /* JADX INFO: renamed from: h */
        default a mo72292h(InterfaceC14467e interfaceC14467e) {
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: i */
        default a mo72293i(boolean z10) {
            return this;
        }
    }

    /* JADX INFO: renamed from: f3.c0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo72296a(InterfaceC13505c0 interfaceC13505c0, AbstractC17569k0 abstractC17569k0);
    }

    /* JADX INFO: renamed from: a */
    C17590w mo72280a();

    /* JADX INFO: renamed from: b */
    void mo72281b() throws IOException;

    /* JADX INFO: renamed from: c */
    default boolean mo72282c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    default AbstractC17569k0 mo72283d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    void mo72233e(InterfaceC1507t interfaceC1507t);

    /* JADX INFO: renamed from: f */
    void mo72284f(InterfaceC13502b0 interfaceC13502b0);

    /* JADX INFO: renamed from: g */
    void mo72234g(Handler handler, InterfaceC13526j0 interfaceC13526j0);

    /* JADX INFO: renamed from: i */
    void mo72235i(InterfaceC13526j0 interfaceC13526j0);

    /* JADX INFO: renamed from: j */
    void mo72236j(c cVar);

    /* JADX INFO: renamed from: k */
    InterfaceC13502b0 mo72285k(b bVar, InterfaceC14464b interfaceC14464b, long j10);

    /* JADX INFO: renamed from: l */
    void mo72237l(c cVar, InterfaceC19176a0 interfaceC19176a0, C20942a4 c20942a4);

    /* JADX INFO: renamed from: m */
    void mo72238m(c cVar);

    /* JADX INFO: renamed from: n */
    void mo72239n(Handler handler, InterfaceC1507t interfaceC1507t);

    /* JADX INFO: renamed from: o */
    default void mo72286o(C17590w c17590w) {
    }

    /* JADX INFO: renamed from: p */
    void mo72240p(c cVar);

    /* JADX INFO: renamed from: f3.c0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Object f75577a;

        /* JADX INFO: renamed from: b */
        public final int f75578b;

        /* JADX INFO: renamed from: c */
        public final int f75579c;

        /* JADX INFO: renamed from: d */
        public final long f75580d;

        /* JADX INFO: renamed from: e */
        public final int f75581e;

        public b(Object obj, int i10, int i11, long j10, int i12) {
            this.f75577a = obj;
            this.f75578b = i10;
            this.f75579c = i11;
            this.f75580d = j10;
            this.f75581e = i12;
        }

        /* JADX INFO: renamed from: a */
        public b m72294a(Object obj) {
            return this.f75577a.equals(obj) ? this : new b(obj, this.f75578b, this.f75579c, this.f75580d, this.f75581e);
        }

        /* JADX INFO: renamed from: b */
        public boolean m72295b() {
            return this.f75578b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f75577a.equals(bVar.f75577a) && this.f75578b == bVar.f75578b && this.f75579c == bVar.f75579c && this.f75580d == bVar.f75580d && this.f75581e == bVar.f75581e;
        }

        public int hashCode() {
            return ((((((((527 + this.f75577a.hashCode()) * 31) + this.f75578b) * 31) + this.f75579c) * 31) + ((int) this.f75580d)) * 31) + this.f75581e;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            this(obj, i10, i11, j10, -1);
        }

        public b(Object obj) {
            this(obj, -1L);
        }
    }
}
