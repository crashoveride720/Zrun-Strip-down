package p405j4;

import androidx.media3.common.C1072a;
import java.util.Objects;
import kg.AbstractC15407z;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: j4.s */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC14753s {

    /* JADX INFO: renamed from: j4.s$a */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final a f80380a = new C21718a();

        /* JADX INFO: renamed from: j4.s$a$a, reason: collision with other inner class name */
        public class C21718a implements a {
            @Override // p405j4.InterfaceC14753s.a
            /* JADX INFO: renamed from: a */
            public int mo76469a(C1072a c1072a) {
                return 1;
            }

            @Override // p405j4.InterfaceC14753s.a
            /* JADX INFO: renamed from: b */
            public boolean mo76470b(C1072a c1072a) {
                return false;
            }

            @Override // p405j4.InterfaceC14753s.a
            /* JADX INFO: renamed from: c */
            public InterfaceC14753s mo76471c(C1072a c1072a) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        /* JADX INFO: renamed from: a */
        int mo76469a(C1072a c1072a);

        /* JADX INFO: renamed from: b */
        boolean mo76470b(C1072a c1072a);

        /* JADX INFO: renamed from: c */
        InterfaceC14753s mo76471c(C1072a c1072a);
    }

    /* JADX INFO: renamed from: j4.s$b */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final b f80381c = new b(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a */
        public final long f80382a;

        /* JADX INFO: renamed from: b */
        public final boolean f80383b;

        public b(long j10, boolean z10) {
            this.f80382a = j10;
            this.f80383b = z10;
        }

        /* JADX INFO: renamed from: b */
        public static b m76495b() {
            return f80381c;
        }

        /* JADX INFO: renamed from: c */
        public static b m76496c(long j10) {
            return new b(j10, true);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo76491a(byte[] bArr, int i10, int i11, b bVar, InterfaceC18624n<C14739e> interfaceC18624n);

    /* JADX INFO: renamed from: b */
    default InterfaceC14745k mo76492b(byte[] bArr, int i10, int i11) {
        final AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        b bVar = b.f80381c;
        Objects.requireNonNull(aVarM79731s);
        mo76491a(bArr, i10, i11, bVar, new InterfaceC18624n() { // from class: j4.r
            @Override // p631t2.InterfaceC18624n
            public final void accept(Object obj) {
                aVarM79731s.mo79454a((C14739e) obj);
            }
        });
        return new C14741g(aVarM79731s.m79747m());
    }

    /* JADX INFO: renamed from: c */
    int mo76493c();

    default void reset() {
    }
}
