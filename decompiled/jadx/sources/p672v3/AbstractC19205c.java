package p672v3;

import java.nio.ByteBuffer;
import p567q2.C17593z;
import p631t2.C18598a;

/* JADX INFO: renamed from: v3.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19205c implements InterfaceC19203a {
    @Override // p672v3.InterfaceC19203a
    /* JADX INFO: renamed from: a */
    public final C17593z mo92739a(C19204b c19204b) {
        ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c19204b.f98245d);
        C18598a.m90012a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return mo687b(c19204b, byteBuffer);
    }

    /* JADX INFO: renamed from: b */
    public abstract C17593z mo687b(C19204b c19204b, ByteBuffer byteBuffer);
}
