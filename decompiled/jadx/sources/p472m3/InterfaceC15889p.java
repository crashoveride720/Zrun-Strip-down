package p472m3;

import java.io.IOException;
import java.util.List;
import kg.AbstractC15407z;

/* JADX INFO: renamed from: m3.p */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15889p {
    /* JADX INFO: renamed from: a */
    void mo71439a(long j10, long j11);

    /* JADX INFO: renamed from: g */
    void mo71441g(InterfaceC15893r interfaceC15893r);

    /* JADX INFO: renamed from: i */
    boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException;

    /* JADX INFO: renamed from: j */
    default InterfaceC15889p m81269j() {
        return this;
    }

    /* JADX INFO: renamed from: k */
    default List<InterfaceC15886n0> mo73443k() {
        return AbstractC15407z.m79719C();
    }

    /* JADX INFO: renamed from: l */
    int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException;

    void release();
}
