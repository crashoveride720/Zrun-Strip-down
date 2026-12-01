package com.zijun.voicelib.retry;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.voicelib.common.VoiceError;
import com.zijun.voicelib.common.VoiceErrorException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import no.InterfaceC16572q;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: loaded from: classes5.dex */
public final class RetryPolicy {
    public static final Companion Companion = new Companion(null);
    private final long initialDelayMs;
    private final long maxDelayMs;
    private final int maxRetries;
    private final double multiplier;

    /* JADX INFO: renamed from: com.zijun.voicelib.retry.RetryPolicy$execute$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.retry.RetryPolicy", m71961f = "RetryPolicy.kt", m71962l = {38, 46}, m71963m = "execute")
    public static final class C123381<T> extends AbstractC13433d {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C123381(InterfaceC2014e<? super C123381> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RetryPolicy.this.execute(null, null, null, this);
        }
    }

    public RetryPolicy(int i10, long j10, long j11, double d10) {
        this.maxRetries = i10;
        this.initialDelayMs = j10;
        this.maxDelayMs = j11;
        this.multiplier = d10;
        if (i10 < 0) {
            C16412h0.m82600a("maxRetries must be non-negative");
            throw null;
        }
        if (j10 <= 0) {
            C16412h0.m82600a("initialDelayMs must be positive");
            throw null;
        }
        if (j11 < j10) {
            C16412h0.m82600a("maxDelayMs must be >= initialDelayMs");
            throw null;
        }
        if (d10 >= 1.0d) {
            return;
        }
        C16412h0.m82600a("multiplier must be >= 1.0");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66862a(Throwable th2) {
        th2.getClass();
        return Companion.isRetryableError(th2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object execute$default(RetryPolicy retryPolicy, InterfaceC16567l interfaceC16567l, InterfaceC16572q interfaceC16572q, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: com.zijun.voicelib.retry.a
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(RetryPolicy.m66862a((Throwable) obj2));
                }
            };
        }
        if ((i10 & 2) != 0) {
            interfaceC16572q = null;
        }
        return retryPolicy.execute(interfaceC16567l, interfaceC16572q, interfaceC16567l2, interfaceC2014e);
    }

    public final long calculateDelay(int i10) {
        if (i10 >= 1) {
            return Math.min((long) (this.initialDelayMs * Math.pow(this.multiplier, i10 - 1)), this.maxDelayMs);
        }
        C16412h0.m82600a("attempt must be >= 1");
        return 0L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:43|51|23|(1:26)|40) */
    /* JADX WARN: Code duplicated, block: B:26:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x010f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
    
        r16 = r9;
        r9 = r0;
        r0 = r8;
        r8 = r11;
        r11 = r2;
        r2 = r16;
        r16 = r10;
        r10 = r4;
        r4 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d4, code lost:
    
        r12 = r8 + 1;
        r13 = calculateDelay(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
    
        if (r10 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        r10.invoke(p314eo.C13431b.m71958e(r12), r9, p314eo.C13431b.m71959f(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e7, code lost:
    
        r2.L$0 = r11;
        r2.L$1 = r10;
        r2.L$2 = r0;
        r2.L$3 = r9;
        r2.L$4 = p314eo.C13441l.m71974a(r9);
        r2.I$0 = r8;
        r2.I$1 = r4;
        r2.J$0 = r13;
        r2.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0101, code lost:
    
        if (p766yo.C20917x0.m98062a(r13, r2) != r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0104, code lost:
    
        r16 = r10;
        r10 = r0;
        r0 = r9;
        r9 = r2;
        r2 = r11;
        r11 = r4;
        r4 = r16;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0104 -> B:42:0x010d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object execute(InterfaceC16567l<? super Throwable, Boolean> interfaceC16567l, InterfaceC16572q<? super Integer, ? super Throwable, ? super Long, C20221e0> interfaceC16572q, InterfaceC16567l<? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16567l2, InterfaceC2014e<? super RetryResult<? extends T>> interfaceC2014e) throws Throwable {
        C123381 c123381;
        InterfaceC16567l<? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16567l3;
        int i10;
        C123381 c123382;
        int i11;
        Throwable th2;
        InterfaceC16567l<? super Throwable, Boolean> interfaceC16567l4;
        InterfaceC16572q<? super Integer, ? super Throwable, ? super Long, C20221e0> interfaceC16572q2;
        InterfaceC16567l<? super Throwable, Boolean> interfaceC16567l5;
        InterfaceC16572q<? super Integer, ? super Throwable, ? super Long, C20221e0> interfaceC16572q3;
        int i12;
        int i13;
        InterfaceC16567l<? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16567l6;
        if (interfaceC2014e instanceof C123381) {
            c123381 = (C123381) interfaceC2014e;
            int i14 = c123381.label;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c123381.label = i14 - Integer.MIN_VALUE;
            } else {
                c123381 = new C123381(interfaceC2014e);
            }
        } else {
            c123381 = new C123381(interfaceC2014e);
        }
        Object objInvoke = c123381.result;
        Object objM10689f = C2524c.m10689f();
        int i15 = c123381.label;
        Throwable illegalStateException = null;
        if (i15 == 0) {
            C20234p.m95621b(objInvoke);
            int i16 = this.maxRetries;
            if (i16 >= 0) {
                interfaceC16567l3 = interfaceC16567l2;
                i10 = i16;
                c123382 = c123381;
                i11 = 0;
                th2 = null;
                interfaceC16567l4 = interfaceC16567l;
                interfaceC16572q2 = interfaceC16572q;
                c123382.L$0 = interfaceC16567l4;
                c123382.L$1 = interfaceC16572q2;
                c123382.L$2 = interfaceC16567l3;
                c123382.L$3 = C13441l.m71974a(th2);
                c123382.L$4 = null;
                c123382.I$0 = i11;
                c123382.I$1 = i10;
                c123382.label = 1;
                objInvoke = interfaceC16567l3.invoke(c123382);
                if (objInvoke != objM10689f) {
                    int i17 = i11;
                    interfaceC16567l5 = interfaceC16567l4;
                    c123381 = c123382;
                    interfaceC16567l6 = interfaceC16567l3;
                    i12 = i17;
                    int i18 = i10;
                    interfaceC16572q3 = interfaceC16572q2;
                    i13 = i18;
                    return new RetryResult.Success(objInvoke, i12);
                }
                return objM10689f;
            }
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Unknown error");
            }
            return new RetryResult.Failure(illegalStateException, this.maxRetries + 1, true);
        }
        if (i15 != 1) {
            if (i15 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i19 = c123381.I$1;
            i12 = c123381.I$0;
            Throwable th3 = (Throwable) c123381.L$3;
            InterfaceC16567l<? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16567l7 = (InterfaceC16567l) c123381.L$2;
            InterfaceC16572q<? super Integer, ? super Throwable, ? super Long, C20221e0> interfaceC16572q4 = (InterfaceC16572q) c123381.L$1;
            InterfaceC16567l<? super Throwable, Boolean> interfaceC16567l8 = (InterfaceC16567l) c123381.L$0;
            C20234p.m95621b(objInvoke);
            int i20 = i19;
            interfaceC16572q2 = interfaceC16572q4;
            th2 = th3;
            c123382 = c123381;
            interfaceC16567l4 = interfaceC16567l8;
            if (i12 == i20) {
                illegalStateException = th2;
                if (illegalStateException == null) {
                    illegalStateException = new IllegalStateException("Unknown error");
                }
                return new RetryResult.Failure(illegalStateException, this.maxRetries + 1, true);
            }
            int i21 = i20;
            i11 = i12 + 1;
            interfaceC16567l3 = interfaceC16567l7;
            i10 = i21;
            c123382.L$0 = interfaceC16567l4;
            c123382.L$1 = interfaceC16572q2;
            c123382.L$2 = interfaceC16567l3;
            c123382.L$3 = C13441l.m71974a(th2);
            c123382.L$4 = null;
            c123382.I$0 = i11;
            c123382.I$1 = i10;
            c123382.label = 1;
            objInvoke = interfaceC16567l3.invoke(c123382);
            if (objInvoke != objM10689f) {
                int i110 = i11;
                interfaceC16567l5 = interfaceC16567l4;
                c123381 = c123382;
                interfaceC16567l6 = interfaceC16567l3;
                i12 = i110;
                int i111 = i10;
                interfaceC16572q3 = interfaceC16572q2;
                i13 = i111;
            }
            return objM10689f;
        }
        i13 = c123381.I$1;
        i12 = c123381.I$0;
        interfaceC16567l6 = (InterfaceC16567l) c123381.L$2;
        interfaceC16572q3 = (InterfaceC16572q) c123381.L$1;
        interfaceC16567l5 = (InterfaceC16567l) c123381.L$0;
        try {
            C20234p.m95621b(objInvoke);
        } catch (Throwable th4) {
            InterfaceC16567l<? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16567l9 = interfaceC16567l6;
            Throwable th5 = th4;
            InterfaceC16567l<? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16567l10 = interfaceC16567l9;
            if (i12 < this.maxRetries) {
            }
            illegalStateException = th5;
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Unknown error");
            }
            return new RetryResult.Failure(illegalStateException, this.maxRetries + 1, true);
        }
        return new RetryResult.Success(objInvoke, i12);
    }

    public final long getInitialDelayMs() {
        return this.initialDelayMs;
    }

    public final long getMaxDelayMs() {
        return this.maxDelayMs;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final double getMultiplier() {
        return this.multiplier;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final boolean isRetryableError(Throwable th2) {
            th2.getClass();
            if (th2 instanceof VoiceError) {
                return isRetryableErrorCode(((VoiceError) th2).getCode());
            }
            if (th2 instanceof VoiceErrorException) {
                return isRetryableErrorCode(((VoiceErrorException) th2).getCode());
            }
            return (th2 instanceof SocketTimeoutException) || (th2 instanceof UnknownHostException) || (th2 instanceof ConnectException) || (th2 instanceof IOException);
        }

        public final boolean isRetryableErrorCode(int i10) {
            return i10 == 1003 || i10 == 1004 || i10 == 3004;
        }

        private Companion() {
        }
    }

    public RetryPolicy() {
        this(0, 0L, 0L, 0.0d, 15, null);
    }

    public /* synthetic */ RetryPolicy(int i10, long j10, long j11, double d10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 3 : i10, (i11 & 2) != 0 ? 1000L : j10, (i11 & 4) != 0 ? 10000L : j11, (i11 & 8) != 0 ? 2.0d : d10);
    }
}
