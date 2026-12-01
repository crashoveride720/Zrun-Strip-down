package p438kd;

import java.io.IOException;
import p603rc.C18070l;
import p603rc.C18076o;

/* JADX INFO: renamed from: kd.d0 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15299d0 {

    /* JADX INFO: renamed from: kd.d0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C18070l f82714a;

        /* JADX INFO: renamed from: b */
        public final C18076o f82715b;

        /* JADX INFO: renamed from: c */
        public final IOException f82716c;

        /* JADX INFO: renamed from: d */
        public final int f82717d;

        public a(C18070l c18070l, C18076o c18076o, IOException iOException, int i10) {
            this.f82714a = c18070l;
            this.f82715b = c18076o;
            this.f82716c = iOException;
            this.f82717d = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    int mo79154a(int i10);

    /* JADX INFO: renamed from: b */
    default void m79155b(long j10) {
    }

    /* JADX INFO: renamed from: c */
    long mo79156c(a aVar);
}
