package com.google.android.gms.internal.ads;

import com.baidu.p057b.p065d.C3573d;
import com.umeng.analytics.pro.C11807bt;
import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import p278d8.C13026c;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
public final class zd4 extends vd4 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f61018a;

    /* JADX INFO: renamed from: b */
    public static final long f61019b;

    /* JADX INFO: renamed from: c */
    public static final long f61020c;

    /* JADX INFO: renamed from: d */
    public static final long f61021d;

    /* JADX INFO: renamed from: e */
    public static final long f61022e;

    /* JADX INFO: renamed from: f */
    public static final long f61023f;

    static {
        Unsafe unsafeM58661i;
        try {
            try {
                unsafeM58661i = Unsafe.getUnsafe();
            } catch (Exception e10) {
                C13026c.m70180a("Could not initialize intrinsics", e10);
                return;
            }
        } catch (SecurityException unused) {
            try {
                unsafeM58661i = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.ads.ce4
                    @Override // java.security.PrivilegedExceptionAction
                    public final /* synthetic */ Object run() {
                        return zd4.m58661i();
                    }
                });
            } catch (Exception unused2) {
                unsafeM58661i = m58661i();
                Unsafe unsafe = unsafeM58661i;
            }
        }
        try {
            f61020c = unsafeM58661i.objectFieldOffset(be4.class.getDeclaredField(C11807bt.f67028aL));
            f61019b = unsafeM58661i.objectFieldOffset(be4.class.getDeclaredField("b"));
            f61021d = unsafeM58661i.objectFieldOffset(be4.class.getDeclaredField(C11807bt.f67018aB));
            f61022e = unsafeM58661i.objectFieldOffset(ae4.class.getDeclaredField(C11807bt.f67018aB));
            f61023f = unsafeM58661i.objectFieldOffset(ae4.class.getDeclaredField("b"));
            f61018a = unsafeM58661i;
        } catch (NoSuchFieldException e11) {
            C3573d.m15456a(e11);
        }
    }

    public /* synthetic */ zd4(byte[] bArr) {
        super(null);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Unsafe m58661i() throws Exception {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: a */
    public final void mo56935a(ae4 ae4Var, Thread thread) {
        f61018a.putObject(ae4Var, f61022e, thread);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: b */
    public final void mo56936b(ae4 ae4Var, ae4 ae4Var2) {
        f61018a.putObject(ae4Var, f61023f, ae4Var2);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: c */
    public final boolean mo56937c(be4 be4Var, ae4 ae4Var, ae4 ae4Var2) {
        return yd4.m58205a(f61018a, be4Var, f61020c, ae4Var, ae4Var2);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: d */
    public final boolean mo56938d(be4 be4Var, qd4 qd4Var, qd4 qd4Var2) {
        return yd4.m58205a(f61018a, be4Var, f61019b, qd4Var, qd4Var2);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: e */
    public final ae4 mo56939e(be4 be4Var, ae4 ae4Var) {
        ae4 ae4Var2;
        do {
            ae4Var2 = be4Var.f44424c;
            if (ae4Var == ae4Var2) {
                break;
            }
        } while (!mo56937c(be4Var, ae4Var2, ae4Var));
        return ae4Var2;
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: f */
    public final qd4 mo56940f(be4 be4Var, qd4 qd4Var) {
        qd4 qd4Var2;
        do {
            qd4Var2 = be4Var.f44423b;
            if (qd4Var == qd4Var2) {
                break;
            }
        } while (!mo56938d(be4Var, qd4Var2, qd4Var));
        return qd4Var2;
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: g */
    public final boolean mo56941g(be4 be4Var, Object obj, Object obj2) {
        return yd4.m58205a(f61018a, be4Var, f61021d, obj, obj2);
    }
}
