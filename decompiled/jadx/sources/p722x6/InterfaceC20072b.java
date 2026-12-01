package p722x6;

import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p029b7.C1536q;
import p749y6.C20554a;

/* JADX INFO: renamed from: x6.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20072b {

    /* JADX INFO: renamed from: a */
    public static final a f99625a = a.f99627a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20072b f99626b = new C20554a();

    /* JADX INFO: renamed from: x6.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f99627a = new a();
    }

    /* JADX INFO: renamed from: x6.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C20085o f99628a = null;

        /* JADX INFO: renamed from: b */
        public final C20087q f99629b;

        public b(C20087q c20087q) {
            this.f99629b = c20087q;
        }

        /* JADX INFO: renamed from: a */
        public final C20085o m95189a() {
            return this.f99628a;
        }

        /* JADX INFO: renamed from: b */
        public final C20087q m95190b() {
            return this.f99629b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f99628a, bVar.f99628a) && C15526s.m79938b(this.f99629b, bVar.f99629b);
        }

        public int hashCode() {
            C20085o c20085o = this.f99628a;
            int iHashCode = (c20085o != null ? c20085o.hashCode() : 0) * 31;
            C20087q c20087q = this.f99629b;
            return iHashCode + (c20087q != null ? c20087q.hashCode() : 0);
        }

        public String toString() {
            return "ReadResult(request=" + this.f99628a + ", response=" + this.f99629b + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo95187a(C20087q c20087q, C20085o c20085o, C1536q c1536q, InterfaceC2014e<? super b> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    Object mo95188b(C20087q c20087q, C20085o c20085o, C20087q c20087q2, C1536q c1536q, InterfaceC2014e<? super c> interfaceC2014e);

    /* JADX INFO: renamed from: x6.b$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final a f99630b = new a(null);

        /* JADX INFO: renamed from: c */
        public static final c f99631c = new c();

        /* JADX INFO: renamed from: a */
        public final C20087q f99632a;

        public c() {
            this.f99632a = null;
        }

        /* JADX INFO: renamed from: a */
        public final C20087q m95191a() {
            return this.f99632a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C15526s.m79938b(this.f99632a, ((c) obj).f99632a);
        }

        public int hashCode() {
            C20087q c20087q = this.f99632a;
            if (c20087q != null) {
                return c20087q.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "WriteResult(response=" + this.f99632a + ')';
        }

        /* JADX INFO: renamed from: x6.b$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            public a() {
            }
        }

        public c(C20087q c20087q) {
            this.f99632a = c20087q;
        }
    }
}
