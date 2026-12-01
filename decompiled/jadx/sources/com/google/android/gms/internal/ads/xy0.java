package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public interface xy0 {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f59964a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: G0 */
    ByteBuffer mo48069G0();

    @Deprecated
    /* JADX INFO: renamed from: H0 */
    default void mo58018H0() {
        throw new IllegalStateException("AudioProcessor must implement at least one #flush() overload.");
    }

    /* JADX INFO: renamed from: I0 */
    void mo48070I0();

    /* JADX INFO: renamed from: a */
    default long mo48071a(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: b */
    void mo48072b(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: c */
    default void mo48073c(vw0 vw0Var) {
        mo58018H0();
    }

    /* JADX INFO: renamed from: d */
    tu0 mo48074d(tu0 tu0Var) throws wx0;

    /* JADX INFO: renamed from: e */
    boolean mo48075e();

    /* JADX INFO: renamed from: i */
    void mo48079i();

    boolean zzc();
}
