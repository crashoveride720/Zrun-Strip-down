package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class be4<V> extends pg4 implements InterfaceFutureC16850n<V> {

    /* JADX INFO: renamed from: d */
    public static final Object f44418d = new Object();

    /* JADX INFO: renamed from: e */
    public static final rf4 f44419e = new rf4(td4.class);

    /* JADX INFO: renamed from: f */
    public static final boolean f44420f;

    /* JADX INFO: renamed from: g */
    public static final vd4 f44421g;

    /* JADX INFO: renamed from: a */
    public volatile Object f44422a;

    /* JADX INFO: renamed from: b */
    public volatile qd4 f44423b;

    /* JADX INFO: renamed from: c */
    public volatile ae4 f44424c;

    static {
        boolean z10;
        Throwable th2;
        Throwable th3;
        vd4 xd4Var;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", SpeechSynthesizer.PARAM_CLOSE_UPLOG));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f44420f = z10;
        String property = System.getProperty("java.runtime.name", "");
        byte[] bArr = null;
        if (property == null || property.contains(AnalyticsConstants.SDK_TYPE)) {
            try {
                xd4Var = new zd4(bArr);
            } catch (Error | Exception e10) {
                try {
                    xd4Var = new wd4(bArr);
                    th2 = null;
                    th3 = e10;
                } catch (Error | Exception e11) {
                    th2 = e11;
                    th3 = e10;
                    xd4Var = new xd4(bArr);
                }
            }
        } else {
            try {
                xd4Var = new wd4(bArr);
            } catch (NoClassDefFoundError unused2) {
                xd4Var = new xd4(bArr);
            }
        }
        th2 = null;
        th3 = null;
        f44421g = xd4Var;
        if (th2 != null) {
            rf4 rf4Var = f44419e;
            Logger loggerM55114a = rf4Var.m55114a();
            Level level = Level.SEVERE;
            loggerM55114a.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            rf4Var.m55114a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m46932f(be4 be4Var, Object obj, Object obj2) {
        return f44421g.mo56941g(be4Var, obj, obj2);
    }

    /* JADX INFO: renamed from: b */
    public final void m46934b(ae4 ae4Var) {
        ae4Var.f42721a = null;
        while (true) {
            ae4 ae4Var2 = this.f44424c;
            if (ae4Var2 != ae4.f42720c) {
                ae4 ae4Var3 = null;
                while (ae4Var2 != null) {
                    ae4 ae4Var4 = ae4Var2.f42722b;
                    if (ae4Var2.f42721a != null) {
                        ae4Var3 = ae4Var2;
                    } else if (ae4Var3 != null) {
                        ae4Var3.f42722b = ae4Var4;
                        if (ae4Var3.f42721a == null) {
                        }
                    } else if (!f44421g.mo56937c(this, ae4Var2, ae4Var4)) {
                    }
                    ae4Var2 = ae4Var4;
                }
                return;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m46935c(qd4 qd4Var, qd4 qd4Var2) {
        return f44421g.mo56938d(this, qd4Var, qd4Var2);
    }

    /* JADX INFO: renamed from: d */
    public final qd4 m46936d(qd4 qd4Var) {
        return f44421g.mo56940f(this, qd4Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m46937g() {
        for (ae4 ae4VarMo56939e = f44421g.mo56939e(this, ae4.f42720c); ae4VarMo56939e != null; ae4VarMo56939e = ae4VarMo56939e.f42722b) {
            Thread thread = ae4VarMo56939e.f42721a;
            if (thread != null) {
                ae4VarMo56939e.f42721a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final Object m46938h(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f44422a;
        if ((obj != null) && td4.m56101r(obj)) {
            return td4.m56100q(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            ae4 ae4Var = this.f44424c;
            if (ae4Var != ae4.f42720c) {
                ae4 ae4Var2 = new ae4();
                while (true) {
                    vd4 vd4Var = f44421g;
                    vd4Var.mo56936b(ae4Var2, ae4Var);
                    if (vd4Var.mo56937c(this, ae4Var, ae4Var2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m46934b(ae4Var2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f44422a;
                            if ((obj2 != null) && td4.m56101r(obj2)) {
                                return td4.m56100q(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m46934b(ae4Var2);
                        break;
                    }
                    ae4Var = this.f44424c;
                    if (ae4Var == ae4.f42720c) {
                    }
                }
            }
            Object obj3 = this.f44422a;
            Objects.requireNonNull(obj3);
            return td4.m56100q(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f44422a;
            if ((obj4 != null) && td4.m56101r(obj4)) {
                return td4.m56100q(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 8 + String.valueOf(lowerCase2).length());
        sb2.append("Waited ");
        sb2.append(j10);
        sb2.append(" ");
        sb2.append(lowerCase2);
        String string3 = sb2.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                StringBuilder sb3 = new StringBuilder(strConcat.length() + String.valueOf(jConvert).length() + 1 + String.valueOf(lowerCase).length());
                sb3.append(strConcat);
                sb3.append(jConvert);
                sb3.append(" ");
                sb3.append(lowerCase);
                String string4 = sb3.toString();
                if (z10) {
                    string4 = string4.concat(SystemInfoUtil.COMMA);
                }
                strConcat = string4.concat(" ");
            }
            if (z10) {
                StringBuilder sb4 = new StringBuilder(strConcat.length() + String.valueOf(nanos2).length() + 13);
                sb4.append(strConcat);
                sb4.append(nanos2);
                sb4.append(" nanoseconds ");
                strConcat = sb4.toString();
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        StringBuilder sb5 = new StringBuilder(string3.length() + 5 + String.valueOf(string).length());
        sb5.append(string3);
        sb5.append(" for ");
        sb5.append(string);
        throw new TimeoutException(sb5.toString());
    }

    /* JADX INFO: renamed from: i */
    public final Object m46939i() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f44422a;
        if ((obj2 != null) && td4.m56101r(obj2)) {
            return td4.m56100q(obj2);
        }
        ae4 ae4Var = this.f44424c;
        if (ae4Var != ae4.f42720c) {
            ae4 ae4Var2 = new ae4();
            do {
                vd4 vd4Var = f44421g;
                vd4Var.mo56936b(ae4Var2, ae4Var);
                if (vd4Var.mo56937c(this, ae4Var, ae4Var2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m46934b(ae4Var2);
                            throw new InterruptedException();
                        }
                        obj = this.f44422a;
                    } while (!((obj != null) & td4.m56101r(obj)));
                    return td4.m56100q(obj);
                }
                ae4Var = this.f44424c;
            } while (ae4Var != ae4.f42720c);
        }
        Object obj3 = this.f44422a;
        Objects.requireNonNull(obj3);
        return td4.m56100q(obj3);
    }
}
