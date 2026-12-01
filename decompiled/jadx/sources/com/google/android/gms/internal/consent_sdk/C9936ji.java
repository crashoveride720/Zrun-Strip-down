package com.google.android.gms.internal.consent_sdk;

import com.baidu.p055ar.C3007c0;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ji */
/* JADX INFO: loaded from: classes4.dex */
public final class C9936ji {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f61876a;

    /* JADX INFO: renamed from: b */
    public static final Class f61877b;

    /* JADX INFO: renamed from: c */
    public static final boolean f61878c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC9916ii f61879d;

    /* JADX INFO: renamed from: e */
    public static final boolean f61880e;

    /* JADX INFO: renamed from: f */
    public static final boolean f61881f;

    /* JADX INFO: renamed from: g */
    public static final long f61882g;

    /* JADX INFO: renamed from: h */
    public static final boolean f61883h;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z10;
        boolean z11;
        AbstractC9916ii abstractC9916ii;
        Unsafe unsafeM59152l = m59152l();
        f61876a = unsafeM59152l;
        int i10 = C9992me.f61934a;
        f61877b = Memory.class;
        Class cls = Long.TYPE;
        boolean zM59136A = m59136A(cls);
        f61878c = zM59136A;
        Class cls2 = Integer.TYPE;
        boolean zM59136A2 = m59136A(cls2);
        AbstractC9916ii c9877gi = null;
        if (unsafeM59152l != null) {
            if (zM59136A) {
                c9877gi = new C9897hi(unsafeM59152l);
            } else if (zM59136A2) {
                c9877gi = new C9877gi(unsafeM59152l);
            }
        }
        f61879d = c9877gi;
        if (c9877gi == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = c9877gi.f61853a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (m59142b() == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th2) {
                m59153m(th2);
            }
        }
        f61880e = z10;
        AbstractC9916ii abstractC9916ii2 = f61879d;
        if (abstractC9916ii2 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = abstractC9916ii2.f61853a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z11 = true;
            } catch (Throwable th3) {
                m59153m(th3);
                z11 = false;
            }
        }
        f61881f = z11;
        f61882g = m59140E(byte[].class);
        m59140E(boolean[].class);
        m59141a(boolean[].class);
        m59140E(int[].class);
        m59141a(int[].class);
        m59140E(long[].class);
        m59141a(long[].class);
        m59140E(float[].class);
        m59141a(float[].class);
        m59140E(double[].class);
        m59141a(double[].class);
        m59140E(Object[].class);
        m59141a(Object[].class);
        Field fieldM59142b = m59142b();
        if (fieldM59142b != null && (abstractC9916ii = f61879d) != null) {
            abstractC9916ii.f61853a.objectFieldOffset(fieldM59142b);
        }
        f61883h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m59136A(Class cls) {
        int i10 = C9992me.f61934a;
        try {
            Class cls2 = f61877b;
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

    /* JADX INFO: renamed from: B */
    public static boolean m59137B(Object obj, long j10) {
        return f61879d.mo59106g(obj, j10);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m59138C() {
        return f61881f;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m59139D() {
        return f61880e;
    }

    /* JADX INFO: renamed from: E */
    public static int m59140E(Class cls) {
        if (f61881f) {
            return f61879d.f61853a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static int m59141a(Class cls) {
        if (f61881f) {
            return f61879d.f61853a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static Field m59142b() {
        int i10 = C9992me.f61934a;
        Field fieldM59143c = m59143c(Buffer.class, "effectiveDirectAddress");
        if (fieldM59143c != null) {
            return fieldM59143c;
        }
        Field fieldM59143c2 = m59143c(Buffer.class, "address");
        if (fieldM59143c2 == null || fieldM59143c2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM59143c2;
    }

    /* JADX INFO: renamed from: c */
    public static Field m59143c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m59144d(Object obj, long j10, byte b10) {
        Unsafe unsafe = f61879d.f61853a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(255 << i11))));
    }

    /* JADX INFO: renamed from: e */
    public static void m59145e(Object obj, long j10, byte b10) {
        Unsafe unsafe = f61879d.f61853a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b10) << i10) | (unsafe.getInt(obj, j11) & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: f */
    public static double m59146f(Object obj, long j10) {
        return f61879d.mo59100a(obj, j10);
    }

    /* JADX INFO: renamed from: g */
    public static float m59147g(Object obj, long j10) {
        return f61879d.mo59101b(obj, j10);
    }

    /* JADX INFO: renamed from: h */
    public static int m59148h(Object obj, long j10) {
        return f61879d.f61853a.getInt(obj, j10);
    }

    /* JADX INFO: renamed from: i */
    public static long m59149i(Object obj, long j10) {
        return f61879d.f61853a.getLong(obj, j10);
    }

    /* JADX INFO: renamed from: j */
    public static Object m59150j(Class cls) {
        try {
            return f61876a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static Object m59151k(Object obj, long j10) {
        return f61879d.f61853a.getObject(obj, j10);
    }

    /* JADX INFO: renamed from: l */
    public static Unsafe m59152l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C9856fi());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* bridge */ /* synthetic */ void m59153m(Throwable th2) {
        Logger.getLogger(C9936ji.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    /* JADX INFO: renamed from: r */
    public static void m59158r(Object obj, long j10, boolean z10) {
        f61879d.mo59102c(obj, j10, z10);
    }

    /* JADX INFO: renamed from: s */
    public static void m59159s(byte[] bArr, long j10, byte b10) {
        f61879d.mo59103d(bArr, f61882g + j10, b10);
    }

    /* JADX INFO: renamed from: t */
    public static void m59160t(Object obj, long j10, double d10) {
        f61879d.mo59104e(obj, j10, d10);
    }

    /* JADX INFO: renamed from: u */
    public static void m59161u(Object obj, long j10, float f10) {
        f61879d.mo59105f(obj, j10, f10);
    }

    /* JADX INFO: renamed from: v */
    public static void m59162v(Object obj, long j10, int i10) {
        f61879d.f61853a.putInt(obj, j10, i10);
    }

    /* JADX INFO: renamed from: w */
    public static void m59163w(Object obj, long j10, long j11) {
        f61879d.f61853a.putLong(obj, j10, j11);
    }

    /* JADX INFO: renamed from: x */
    public static void m59164x(Object obj, long j10, Object obj2) {
        f61879d.f61853a.putObject(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: y */
    public static /* bridge */ /* synthetic */ boolean m59165y(Object obj, long j10) {
        return ((byte) ((f61879d.f61853a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: z */
    public static /* bridge */ /* synthetic */ boolean m59166z(Object obj, long j10) {
        return ((byte) ((f61879d.f61853a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }
}
