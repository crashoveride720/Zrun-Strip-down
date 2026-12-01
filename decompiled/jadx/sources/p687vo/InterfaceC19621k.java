package p687vo;

import java.util.List;
import to.C18910f;

/* JADX INFO: renamed from: vo.k */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC19621k {

    /* JADX INFO: renamed from: vo.k$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static b m93947a(InterfaceC19621k interfaceC19621k) {
            return new b(interfaceC19621k);
        }
    }

    /* JADX INFO: renamed from: vo.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19621k f98183a;

        public b(InterfaceC19621k interfaceC19621k) {
            interfaceC19621k.getClass();
            this.f98183a = interfaceC19621k;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m93948a() {
            return this.f98183a.mo93945b().subList(1, this.f98183a.mo93945b().size());
        }
    }

    /* JADX INFO: renamed from: a */
    b mo93944a();

    /* JADX INFO: renamed from: b */
    List<String> mo93945b();

    /* JADX INFO: renamed from: c */
    C18910f mo93946c();

    String getValue();

    InterfaceC19621k next();
}
