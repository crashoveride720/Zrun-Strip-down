package mc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p437kc.AbstractC15291e;
import p437kc.C15289c;
import p456ld.C15678a;
import p456ld.C15681b0;

/* JADX INFO: renamed from: mc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C15950a extends AbstractC15291e {
    @Override // p437kc.AbstractC15291e
    /* JADX INFO: renamed from: b */
    public Metadata mo79136b(C15289c c15289c, ByteBuffer byteBuffer) {
        return new Metadata(m81460c(new C15681b0(byteBuffer.array(), byteBuffer.limit())));
    }

    /* JADX INFO: renamed from: c */
    public EventMessage m81460c(C15681b0 c15681b0) {
        return new EventMessage((String) C15678a.m80393e(c15681b0.m80459x()), (String) C15678a.m80393e(c15681b0.m80459x()), c15681b0.m80458w(), c15681b0.m80458w(), Arrays.copyOfRange(c15681b0.m80439d(), c15681b0.m80440e(), c15681b0.m80441f()));
    }
}
