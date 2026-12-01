package p516oe;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8624b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC8669c;
import com.google.android.gms.common.internal.C8692l;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.util.VisibleForTesting;
import p306ef.AbstractC13350i;
import p306ef.InterfaceC13346e;
import se.C18463b;

/* JADX INFO: renamed from: oe.j0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16802j0<T> implements InterfaceC13346e<T> {

    /* JADX INFO: renamed from: a */
    public final C16786e f87148a;

    /* JADX INFO: renamed from: b */
    public final int f87149b;

    /* JADX INFO: renamed from: c */
    public final C16777b<?> f87150c;

    /* JADX INFO: renamed from: d */
    public final long f87151d;

    /* JADX INFO: renamed from: e */
    public final long f87152e;

    @VisibleForTesting
    public C16802j0(C16786e c16786e, int i10, C16777b<?> c16777b, long j10, long j11, String str, String str2) {
        this.f87148a = c16786e;
        this.f87149b = i10;
        this.f87150c = c16777b;
        this.f87151d = j10;
        this.f87152e = j11;
    }

    /* JADX INFO: renamed from: b */
    public static <T> C16802j0<T> m84098b(C16786e c16786e, int i10, C16777b<?> c16777b) {
        boolean methodTimingTelemetryEnabled;
        if (!c16786e.m84052f()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationM45804a = C8692l.m45803b().m45804a();
        if (rootTelemetryConfigurationM45804a == null) {
            methodTimingTelemetryEnabled = true;
        } else {
            if (!rootTelemetryConfigurationM45804a.getMethodInvocationTelemetryEnabled()) {
                return null;
            }
            methodTimingTelemetryEnabled = rootTelemetryConfigurationM45804a.getMethodTimingTelemetryEnabled();
            C16775a0 c16775a0M84059w = c16786e.m84059w(c16777b);
            if (c16775a0M84059w != null) {
                if (!(c16775a0M84059w.m84000s() instanceof AbstractC8669c)) {
                    return null;
                }
                AbstractC8669c abstractC8669c = (AbstractC8669c) c16775a0M84059w.m84000s();
                if (abstractC8669c.m45695E() && !abstractC8669c.isConnecting()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationM84099c = m84099c(c16775a0M84059w, abstractC8669c, i10);
                    if (connectionTelemetryConfigurationM84099c == null) {
                        return null;
                    }
                    c16775a0M84059w.m83972D();
                    methodTimingTelemetryEnabled = connectionTelemetryConfigurationM84099c.getMethodTimingTelemetryEnabled();
                }
            }
        }
        return new C16802j0<>(c16786e, i10, c16777b, methodTimingTelemetryEnabled ? System.currentTimeMillis() : 0L, methodTimingTelemetryEnabled ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    /* JADX INFO: renamed from: c */
    public static ConnectionTelemetryConfiguration m84099c(C16775a0<?> c16775a0, AbstractC8669c<?> abstractC8669c, int i10) {
        int[] methodInvocationMethodKeyAllowlist;
        int[] methodInvocationMethodKeyDisallowlist;
        ConnectionTelemetryConfiguration connectionTelemetryConfigurationM45693C = abstractC8669c.m45693C();
        if (connectionTelemetryConfigurationM45693C == null || !connectionTelemetryConfigurationM45693C.getMethodInvocationTelemetryEnabled() || ((methodInvocationMethodKeyAllowlist = connectionTelemetryConfigurationM45693C.getMethodInvocationMethodKeyAllowlist()) != null ? !C18463b.m89615a(methodInvocationMethodKeyAllowlist, i10) : !((methodInvocationMethodKeyDisallowlist = connectionTelemetryConfigurationM45693C.getMethodInvocationMethodKeyDisallowlist()) == null || !C18463b.m89615a(methodInvocationMethodKeyDisallowlist, i10))) || c16775a0.m83998p() >= connectionTelemetryConfigurationM45693C.getMaxMethodInvocationsLogged()) {
            return null;
        }
        return connectionTelemetryConfigurationM45693C;
    }

    @Override // p306ef.InterfaceC13346e
    /* JADX INFO: renamed from: a */
    public final void mo58760a(AbstractC13350i<T> abstractC13350i) {
        C16775a0 c16775a0M84059w;
        int version;
        int i10;
        int i11;
        int errorCode;
        long j10;
        long j11;
        if (this.f87148a.m84052f()) {
            RootTelemetryConfiguration rootTelemetryConfigurationM45804a = C8692l.m45803b().m45804a();
            if ((rootTelemetryConfigurationM45804a == null || rootTelemetryConfigurationM45804a.getMethodInvocationTelemetryEnabled()) && (c16775a0M84059w = this.f87148a.m84059w(this.f87150c)) != null && (c16775a0M84059w.m84000s() instanceof AbstractC8669c)) {
                AbstractC8669c abstractC8669c = (AbstractC8669c) c16775a0M84059w.m84000s();
                int i12 = 0;
                boolean methodTimingTelemetryEnabled = this.f87151d > 0;
                int iM45738u = abstractC8669c.m45738u();
                if (rootTelemetryConfigurationM45804a != null) {
                    methodTimingTelemetryEnabled &= rootTelemetryConfigurationM45804a.getMethodTimingTelemetryEnabled();
                    int batchPeriodMillis = rootTelemetryConfigurationM45804a.getBatchPeriodMillis();
                    int maxMethodInvocationsInBatch = rootTelemetryConfigurationM45804a.getMaxMethodInvocationsInBatch();
                    version = rootTelemetryConfigurationM45804a.getVersion();
                    if (abstractC8669c.m45695E() && !abstractC8669c.isConnecting()) {
                        ConnectionTelemetryConfiguration connectionTelemetryConfigurationM84099c = m84099c(c16775a0M84059w, abstractC8669c, this.f87149b);
                        if (connectionTelemetryConfigurationM84099c == null) {
                            return;
                        }
                        boolean z10 = connectionTelemetryConfigurationM84099c.getMethodTimingTelemetryEnabled() && this.f87151d > 0;
                        maxMethodInvocationsInBatch = connectionTelemetryConfigurationM84099c.getMaxMethodInvocationsLogged();
                        methodTimingTelemetryEnabled = z10;
                    }
                    i11 = batchPeriodMillis;
                    i10 = maxMethodInvocationsInBatch;
                } else {
                    version = 0;
                    i10 = 100;
                    i11 = 5000;
                }
                C16786e c16786e = this.f87148a;
                int iElapsedRealtime = -1;
                if (abstractC13350i.mo71765m()) {
                    errorCode = 0;
                } else {
                    if (abstractC13350i.mo71763k()) {
                        i12 = 100;
                    } else {
                        Exception excMo71761i = abstractC13350i.mo71761i();
                        if (excMo71761i instanceof C8624b) {
                            Status statusM45616a = ((C8624b) excMo71761i).m45616a();
                            int statusCode = statusM45616a.getStatusCode();
                            ConnectionResult connectionResult = statusM45616a.getConnectionResult();
                            errorCode = connectionResult == null ? -1 : connectionResult.getErrorCode();
                            i12 = statusCode;
                        } else {
                            i12 = 101;
                        }
                    }
                    errorCode = -1;
                }
                if (methodTimingTelemetryEnabled) {
                    long j12 = this.f87151d;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f87152e);
                    j10 = j12;
                    j11 = jCurrentTimeMillis;
                } else {
                    j10 = 0;
                    j11 = 0;
                }
                c16786e.m84046E(new MethodInvocation(this.f87149b, i12, errorCode, j10, j11, null, null, iM45738u, iElapsedRealtime), version, i11, i10);
            }
        }
    }
}
