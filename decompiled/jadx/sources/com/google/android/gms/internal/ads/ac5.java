package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3007c0;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
public final class ac5 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f42688a;

    /* JADX INFO: renamed from: b */
    public static final Class f42689b;

    /* JADX INFO: renamed from: c */
    public static final boolean f42690c;

    /* JADX INFO: renamed from: d */
    public static final zb5 f42691d;

    /* JADX INFO: renamed from: e */
    public static final boolean f42692e;

    /* JADX INFO: renamed from: f */
    public static final boolean f42693f;

    static {
        boolean z10;
        zb5 zb5Var;
        Unsafe unsafeM46182n = m46182n();
        f42688a = unsafeM46182n;
        int i10 = o75.f53717a;
        f42689b = Memory.class;
        Class cls = Long.TYPE;
        boolean zM46183o = m46183o(cls);
        f42690c = zM46183o;
        Class cls2 = Integer.TYPE;
        boolean zM46183o2 = m46183o(cls2);
        zb5 xb5Var = null;
        if (unsafeM46182n != null) {
            if (zM46183o) {
                xb5Var = new yb5(unsafeM46182n);
            } else if (zM46183o2) {
                xb5Var = new xb5(unsafeM46182n);
            }
        }
        f42691d = xb5Var;
        if (xb5Var != null) {
            try {
                Class<?> cls3 = xb5Var.f60980a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                m46191w();
            } catch (Throwable th2) {
                m46188t(th2);
            }
        }
        zb5 zb5Var2 = f42691d;
        if (zb5Var2 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = zb5Var2.f60980a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z10 = true;
            } catch (Throwable th3) {
                m46188t(th3);
                z10 = false;
            }
        }
        f42692e = z10;
        m46189u(byte[].class);
        m46189u(boolean[].class);
        m46190v(boolean[].class);
        m46189u(int[].class);
        m46190v(int[].class);
        m46189u(long[].class);
        m46190v(long[].class);
        m46189u(float[].class);
        m46190v(float[].class);
        m46189u(double[].class);
        m46190v(double[].class);
        m46189u(Object[].class);
        m46190v(Object[].class);
        Field fieldM46191w = m46191w();
        if (fieldM46191w != null && (zb5Var = f42691d) != null) {
            zb5Var.f60980a.objectFieldOffset(fieldM46191w);
        }
        f42693f = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static Object m46169a(Class cls) {
        try {
            return f42688a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m46170b(Object obj, long j10) {
        return f42691d.f60980a.getInt(obj, j10);
    }

    /* JADX INFO: renamed from: c */
    public static void m46171c(Object obj, long j10, int i10) {
        f42691d.f60980a.putInt(obj, j10, i10);
    }

    /* JADX INFO: renamed from: d */
    public static long m46172d(Object obj, long j10) {
        return f42691d.f60980a.getLong(obj, j10);
    }

    /* JADX INFO: renamed from: e */
    public static void m46173e(Object obj, long j10, long j11) {
        f42691d.f60980a.putLong(obj, j10, j11);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m46174f(Object obj, long j10) {
        return f42691d.mo57795a(obj, j10);
    }

    /* JADX INFO: renamed from: g */
    public static void m46175g(Object obj, long j10, boolean z10) {
        f42691d.mo57796b(obj, j10, z10);
    }

    /* JADX INFO: renamed from: h */
    public static float m46176h(Object obj, long j10) {
        return f42691d.mo57797c(obj, j10);
    }

    /* JADX INFO: renamed from: i */
    public static void m46177i(Object obj, long j10, float f10) {
        f42691d.mo57798d(obj, j10, f10);
    }

    /* JADX INFO: renamed from: j */
    public static double m46178j(Object obj, long j10) {
        return f42691d.mo57799e(obj, j10);
    }

    /* JADX INFO: renamed from: k */
    public static void m46179k(Object obj, long j10, double d10) {
        f42691d.mo57800f(obj, j10, d10);
    }

    /* JADX INFO: renamed from: l */
    public static Object m46180l(Object obj, long j10) {
        return f42691d.f60980a.getObject(obj, j10);
    }

    /* JADX INFO: renamed from: m */
    public static void m46181m(Object obj, long j10, Object obj2) {
        f42691d.f60980a.putObject(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: n */
    public static Unsafe m46182n() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new wb5());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(ac5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m46183o(Class cls) {
        int i10 = o75.f53717a;
        try {
            Class cls2 = f42689b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ boolean m46184p(Object obj, long j10) {
        return ((byte) ((f42691d.f60980a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ boolean m46185q(Object obj, long j10) {
        return ((byte) ((f42691d.f60980a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m46186r(Object obj, long j10, boolean z10) {
        Unsafe unsafe = f42691d.f60980a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i11) | ((~(255 << i11)) & i10));
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m46187s(Object obj, long j10, boolean z10) {
        Unsafe unsafe = f42691d.f60980a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i10) | ((~(255 << i10)) & unsafe.getInt(obj, j11)));
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m46188t(Throwable th2) {
        Logger.getLogger(ac5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    /* JADX INFO: renamed from: u */
    public static int m46189u(Class cls) {
        if (f42692e) {
            return f42691d.f60980a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: v */
    public static int m46190v(Class cls) {
        if (f42692e) {
            return f42691d.f60980a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: w */
    public static Field m46191w() {
        int i10 = o75.f53717a;
        Field fieldM46192x = m46192x(Buffer.class, "effectiveDirectAddress");
        if (fieldM46192x != null) {
            return fieldM46192x;
        }
        Field fieldM46192x2 = m46192x(Buffer.class, "address");
        if (fieldM46192x2 == null || fieldM46192x2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM46192x2;
    }

    /* JADX INFO: renamed from: x */
    public static Field m46192x(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
