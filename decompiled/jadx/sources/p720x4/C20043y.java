package p720x4;

import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import kg.AbstractC15407z;
import p567q2.C17593z;
import p694w4.C19657a;
import p694w4.C19659c;
import p694w4.InterfaceC19658b;

/* JADX INFO: renamed from: x4.y */
/* JADX INFO: loaded from: classes.dex */
public final class C20043y implements InterfaceC19658b {

    /* JADX INFO: renamed from: b */
    public static final String f99513b = C20033v1.f99478h;

    /* JADX INFO: renamed from: a */
    public final InterfaceC19658b f99514a;

    /* JADX INFO: renamed from: x4.y$b */
    public static final class b implements InterfaceC19658b.a {

        /* JADX INFO: renamed from: a */
        public final C20033v1.b f99515a = new C20033v1.b();

        @Override // p694w4.InterfaceC19658b.a
        /* JADX INFO: renamed from: a */
        public AbstractC15407z<String> mo94079a(int i10) {
            return this.f99515a.mo94079a(i10);
        }

        @Override // p694w4.InterfaceC19658b.a
        /* JADX INFO: renamed from: c */
        public InterfaceC19658b mo94081c(String str) throws C19659c {
            return new C20043y(this.f99515a.mo94081c(str));
        }
    }

    public C20043y(InterfaceC19658b interfaceC19658b) {
        this.f99514a = interfaceC19658b;
    }

    @Override // p694w4.InterfaceC19658b
    /* JADX INFO: renamed from: O0 */
    public void mo94076O0(int i10, ByteBuffer byteBuffer, C19657a c19657a) throws C19659c {
        this.f99514a.mo94076O0(i10, byteBuffer, c19657a);
    }

    @Override // p694w4.InterfaceC19658b, java.lang.AutoCloseable
    public void close() throws C19659c {
        this.f99514a.close();
    }

    @Override // p694w4.InterfaceC19658b
    /* JADX INFO: renamed from: k1 */
    public int mo94077k1(C1072a c1072a) throws C19659c {
        return this.f99514a.mo94077k1(c1072a);
    }

    @Override // p694w4.InterfaceC19658b
    /* JADX INFO: renamed from: n0 */
    public void mo94078n0(C17593z.a aVar) {
        this.f99514a.mo94078n0(aVar);
    }
}
