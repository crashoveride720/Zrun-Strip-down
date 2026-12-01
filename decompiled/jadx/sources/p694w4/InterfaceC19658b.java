package p694w4;

import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import kg.AbstractC15407z;
import p567q2.C17593z;

/* JADX INFO: renamed from: w4.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19658b extends AutoCloseable {

    /* JADX INFO: renamed from: w4.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        AbstractC15407z<String> mo94079a(int i10);

        /* JADX INFO: renamed from: b */
        default boolean m94080b() {
            return false;
        }

        /* JADX INFO: renamed from: c */
        InterfaceC19658b mo94081c(String str) throws C19659c;
    }

    /* JADX INFO: renamed from: O0 */
    void mo94076O0(int i10, ByteBuffer byteBuffer, C19657a c19657a) throws C19659c;

    @Override // java.lang.AutoCloseable
    void close() throws C19659c;

    /* JADX INFO: renamed from: k1 */
    int mo94077k1(C1072a c1072a) throws C19659c;

    /* JADX INFO: renamed from: n0 */
    void mo94078n0(C17593z.a aVar);
}
