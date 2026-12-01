package p437kc;

import com.google.android.exoplayer2.metadata.Metadata;
import java.nio.ByteBuffer;
import p456ld.C15678a;

/* JADX INFO: renamed from: kc.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15291e implements InterfaceC15287a {
    @Override // p437kc.InterfaceC15287a
    /* JADX INFO: renamed from: a */
    public final Metadata mo79133a(C15289c c15289c) {
        ByteBuffer byteBuffer = (ByteBuffer) C15678a.m80393e(c15289c.f98371c);
        C15678a.m80389a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (c15289c.m94173m()) {
            return null;
        }
        return mo79136b(c15289c, byteBuffer);
    }

    /* JADX INFO: renamed from: b */
    public abstract Metadata mo79136b(C15289c c15289c, ByteBuffer byteBuffer);
}
