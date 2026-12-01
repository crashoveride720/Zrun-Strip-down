package p718x2;

import android.content.Context;
import androidx.media3.effect.AbstractC1076a;
import kg.AbstractC15407z;
import p567q2.C17581q0;
import p631t2.C18617j0;

/* JADX INFO: renamed from: x2.x1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19924x1 extends InterfaceC19920w1 {
    @Override // p718x2.InterfaceC19920w1
    /* JADX INFO: renamed from: a */
    default AbstractC1076a mo94516a(Context context, boolean z10) throws C17581q0 {
        return C19906t.m94527q(context, AbstractC15407z.m79720D(this), AbstractC15407z.m79719C(), z10);
    }

    /* JADX INFO: renamed from: b */
    float[] mo94544b(long j10);

    /* JADX INFO: renamed from: c */
    default int mo94503c() {
        return 9729;
    }

    /* JADX INFO: renamed from: d */
    default C18617j0 mo5744d(int i10, int i11) {
        return new C18617j0(i10, i11);
    }
}
