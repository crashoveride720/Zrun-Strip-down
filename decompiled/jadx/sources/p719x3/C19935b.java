package p719x3;

import java.nio.ByteBuffer;
import java.util.Arrays;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18615i0;
import p672v3.AbstractC19205c;
import p672v3.C19204b;

/* JADX INFO: renamed from: x3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C19935b extends AbstractC19205c {
    @Override // p672v3.AbstractC19205c
    /* JADX INFO: renamed from: b */
    public C17593z mo687b(C19204b c19204b, ByteBuffer byteBuffer) {
        return new C17593z(m94565c(new C18615i0(byteBuffer.array(), byteBuffer.limit())));
    }

    /* JADX INFO: renamed from: c */
    public C19934a m94565c(C18615i0 c18615i0) {
        return new C19934a((String) C18598a.m90016e(c18615i0.m90090F()), (String) C18598a.m90016e(c18615i0.m90090F()), c18615i0.m90089E(), c18615i0.m90089E(), Arrays.copyOfRange(c18615i0.m90119f(), c18615i0.m90120g(), c18615i0.m90121j()));
    }
}
