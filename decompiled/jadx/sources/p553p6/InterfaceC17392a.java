package p553p6;

import bo.C2019j;
import bo.InterfaceC2018i;
import p348g7.C13889l;
import p348g7.C13890m;
import p614rp.AbstractC18249s;
import p614rp.C18238m0;
import p614rp.C18248r0;
import to.C18912h;

/* JADX INFO: renamed from: p6.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17392a {

    /* JADX INFO: renamed from: p6.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C18238m0 f88864a;

        /* JADX INFO: renamed from: f */
        public long f88869f;

        /* JADX INFO: renamed from: b */
        public AbstractC18249s f88865b = C13890m.m73671a();

        /* JADX INFO: renamed from: c */
        public double f88866c = 0.02d;

        /* JADX INFO: renamed from: d */
        public long f88867d = 10485760;

        /* JADX INFO: renamed from: e */
        public long f88868e = 262144000;

        /* JADX INFO: renamed from: g */
        public InterfaceC2018i f88870g = C2019j.f9277a;

        /* JADX INFO: renamed from: a */
        public final InterfaceC17392a m85075a() {
            long jM91901m;
            C18238m0 c18238m0 = this.f88864a;
            if (c18238m0 == null) {
                C18248r0.m88772a("directory == null");
                return null;
            }
            double d10 = this.f88866c;
            if (d10 > 0.0d) {
                try {
                    jM91901m = C18912h.m91901m((long) (d10 * C13889l.m73670a(this.f88865b, c18238m0)), this.f88867d, this.f88868e);
                } catch (Exception unused) {
                    jM91901m = this.f88867d;
                }
            } else {
                jM91901m = this.f88869f;
            }
            return new C17397f(jM91901m, c18238m0, this.f88865b, this.f88870g);
        }

        /* JADX INFO: renamed from: b */
        public final a m85076b(C18238m0 c18238m0) {
            this.f88864a = c18238m0;
            return this;
        }
    }

    /* JADX INFO: renamed from: p6.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        c mo85077a();

        void abort();

        C18238m0 getData();

        /* JADX INFO: renamed from: r */
        C18238m0 mo85078r();
    }

    /* JADX INFO: renamed from: p6.a$c */
    public interface c extends AutoCloseable {
        /* JADX INFO: renamed from: R0 */
        b mo85079R0();

        C18238m0 getData();

        /* JADX INFO: renamed from: r */
        C18238m0 mo85080r();
    }

    /* JADX INFO: renamed from: a */
    b mo85073a(String str);

    /* JADX INFO: renamed from: b */
    c mo85074b(String str);

    AbstractC18249s getFileSystem();
}
