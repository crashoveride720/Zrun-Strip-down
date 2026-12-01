package p696w6;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p348g7.C13875c;
import p348g7.C13879e;
import p490n6.C16412h0;
import p490n6.InterfaceC16420n;
import p614rp.C18248r0;

/* JADX INFO: renamed from: w6.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19670d {

    /* JADX INFO: renamed from: w6.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC16556a<Long> f98285a;

        /* JADX INFO: renamed from: b */
        public boolean f98286b = true;

        /* JADX INFO: renamed from: c */
        public boolean f98287c = true;

        /* JADX INFO: renamed from: a */
        public static long m94107a(double d10, Context context) {
            return (long) (d10 * C13879e.m73630g(context));
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ a m94108d(a aVar, Context context, double d10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                d10 = C13879e.m73624a(context);
            }
            return aVar.m94110c(context, d10);
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC19670d m94109b() {
            InterfaceC19675i c19667a;
            InterfaceC19676j c19674h = this.f98287c ? new C19674h() : new C19668b();
            if (this.f98286b) {
                InterfaceC16556a<Long> interfaceC16556a = this.f98285a;
                if (interfaceC16556a == null) {
                    C18248r0.m88772a("maxSizeBytesFactory == null");
                    return null;
                }
                long jLongValue = interfaceC16556a.invoke().longValue();
                c19667a = jLongValue > 0 ? new C19673g(jLongValue, c19674h) : new C19667a(c19674h);
            } else {
                c19667a = new C19667a(c19674h);
            }
            return new C19672f(c19667a, c19674h);
        }

        /* JADX INFO: renamed from: c */
        public final a m94110c(final Context context, final double d10) {
            if (0.0d > d10 || d10 > 1.0d) {
                C16412h0.m82600a("percent must be in the range [0.0, 1.0].");
                return null;
            }
            this.f98285a = new InterfaceC16556a() { // from class: w6.c
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return Long.valueOf(InterfaceC19670d.a.m94107a(d10, context));
                }
            };
            return this;
        }
    }

    /* JADX INFO: renamed from: w6.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f98288a;

        /* JADX INFO: renamed from: b */
        public final Map<String, String> f98289b;

        public b(String str, Map<String, String> map) {
            this.f98288a = str;
            this.f98289b = C13875c.m73621d(map);
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, String> m94111a() {
            return this.f98289b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f98288a, bVar.f98288a) && C15526s.m79938b(this.f98289b, bVar.f98289b);
        }

        public int hashCode() {
            return (this.f98288a.hashCode() * 31) + this.f98289b.hashCode();
        }

        public String toString() {
            return "Key(key=" + this.f98288a + ", extras=" + this.f98289b + ')';
        }
    }

    /* JADX INFO: renamed from: w6.d$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final InterfaceC16420n f98290a;

        /* JADX INFO: renamed from: b */
        public final Map<String, Object> f98291b;

        public c(InterfaceC16420n interfaceC16420n, Map<String, ? extends Object> map) {
            this.f98290a = interfaceC16420n;
            this.f98291b = C13875c.m73621d(map);
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, Object> m94112a() {
            return this.f98291b;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC16420n m94113b() {
            return this.f98290a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f98290a, cVar.f98290a) && C15526s.m79938b(this.f98291b, cVar.f98291b);
        }

        public int hashCode() {
            return (this.f98290a.hashCode() * 31) + this.f98291b.hashCode();
        }

        public String toString() {
            return "Value(image=" + this.f98290a + ", extras=" + this.f98291b + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    c mo94104a(b bVar);

    /* JADX INFO: renamed from: c */
    void mo94105c(long j10);

    void clear();

    /* JADX INFO: renamed from: d */
    void mo94106d(b bVar, c cVar);

    long getSize();
}
