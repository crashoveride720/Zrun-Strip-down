package p567q2;

import java.util.List;
import p631t2.C18617j0;

/* JADX INFO: renamed from: q2.p0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17579p0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC17579p0 f89701a = new a();

    /* JADX INFO: renamed from: q2.p0$a */
    public class a implements InterfaceC17579p0 {

        /* JADX INFO: renamed from: q2.p0$a$a, reason: collision with other inner class name */
        public class C21759a implements InterfaceC17553c0 {
            public C21759a() {
            }
        }

        @Override // p567q2.InterfaceC17579p0
        /* JADX INFO: renamed from: a */
        public InterfaceC17553c0 mo85836a(int i10, long j10) {
            return new C21759a();
        }

        @Override // p567q2.InterfaceC17579p0
        /* JADX INFO: renamed from: b */
        public C18617j0 mo85837b(List<C18617j0> list) {
            return list.get(0);
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC17553c0 mo85836a(int i10, long j10);

    /* JADX INFO: renamed from: b */
    C18617j0 mo85837b(List<C18617j0> list);
}
