package ro;

import java.io.Serializable;
import kotlin.jvm.internal.C15509j;
import p354go.C14073b;

/* JADX INFO: renamed from: ro.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC18202c {

    /* JADX INFO: renamed from: a */
    public static final a f93315a = new a(null);

    /* JADX INFO: renamed from: b */
    public static final AbstractC18202c f93316b = C14073b.f77661a.mo74040b();

    /* JADX INFO: renamed from: b */
    public abstract int mo88496b(int i10);

    /* JADX INFO: renamed from: c */
    public abstract float mo88497c();

    /* JADX INFO: renamed from: d */
    public abstract int mo88498d();

    /* JADX INFO: renamed from: e */
    public abstract int mo88499e(int i10);

    /* JADX INFO: renamed from: f */
    public int mo88504f(int i10, int i11) {
        int iMo88498d;
        int i12;
        int iMo88496b;
        C18204e.m88507b(i10, i11);
        int i13 = i11 - i10;
        if (i13 > 0 || i13 == Integer.MIN_VALUE) {
            if (((-i13) & i13) == i13) {
                iMo88496b = mo88496b(C18204e.m88508c(i13));
            } else {
                do {
                    iMo88498d = mo88498d() >>> 1;
                    i12 = iMo88498d % i13;
                } while ((iMo88498d - i12) + (i13 - 1) < 0);
                iMo88496b = i12;
            }
            return i10 + iMo88496b;
        }
        while (true) {
            int iMo88498d2 = mo88498d();
            if (i10 <= iMo88498d2 && iMo88498d2 < i11) {
                return iMo88498d2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract long mo88500g();

    /* JADX INFO: renamed from: ro.c$a */
    public static final class a extends AbstractC18202c implements Serializable {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        @Override // ro.AbstractC18202c
        /* JADX INFO: renamed from: b */
        public int mo88496b(int i10) {
            return AbstractC18202c.f93316b.mo88496b(i10);
        }

        @Override // ro.AbstractC18202c
        /* JADX INFO: renamed from: c */
        public float mo88497c() {
            return AbstractC18202c.f93316b.mo88497c();
        }

        @Override // ro.AbstractC18202c
        /* JADX INFO: renamed from: d */
        public int mo88498d() {
            return AbstractC18202c.f93316b.mo88498d();
        }

        @Override // ro.AbstractC18202c
        /* JADX INFO: renamed from: e */
        public int mo88499e(int i10) {
            return AbstractC18202c.f93316b.mo88499e(i10);
        }

        @Override // ro.AbstractC18202c
        /* JADX INFO: renamed from: f */
        public int mo88504f(int i10, int i11) {
            return AbstractC18202c.f93316b.mo88504f(i10, i11);
        }

        @Override // ro.AbstractC18202c
        /* JADX INFO: renamed from: g */
        public long mo88500g() {
            return AbstractC18202c.f93316b.mo88500g();
        }

        public a() {
        }
    }
}
