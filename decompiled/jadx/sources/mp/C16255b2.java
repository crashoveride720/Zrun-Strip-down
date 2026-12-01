package mp;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import jp.C15114a;
import kotlin.jvm.internal.C15495c;
import kotlin.jvm.internal.C15497d;
import kotlin.jvm.internal.C15501f;
import kotlin.jvm.internal.C15511k;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15513l;
import kotlin.jvm.internal.C15516m0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15525r;
import kotlin.jvm.internal.C15526s;
import kotlin.jvm.internal.C15529v;
import kotlin.reflect.InterfaceC15538d;
import mo.C16245a;
import p399ip.C14680g;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14677d;
import p399ip.InterfaceC14683j;
import p687vo.C19606c0;
import p713wo.C19779a;
import p713wo.C19785g;
import p739xn.C20215b0;
import p739xn.C20217c0;
import p739xn.C20221e0;
import p739xn.C20224g;
import p739xn.C20239u;
import p739xn.C20240v;
import p739xn.C20241w;
import p739xn.C20242x;
import p739xn.C20243y;
import p739xn.C20244z;
import p740xo.C20245a;
import p765yn.C20793l0;

/* JADX INFO: renamed from: mp.b2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16255b2 {
    /* JADX INFO: renamed from: a */
    public static final Object m82204a(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC14675b<T> m82205b(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        return m82207d(interfaceC15538d, new InterfaceC14675b[0]);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC14675b<T> m82206c(Class<T> cls, InterfaceC14675b<Object>... interfaceC14675bArr) throws IllegalAccessException, InvocationTargetException {
        cls.getClass();
        interfaceC14675bArr.getClass();
        if (cls.isEnum() && m82216m(cls)) {
            return m82208e(cls);
        }
        InterfaceC14675b<T> interfaceC14675bM82214k = m82214k(cls, (InterfaceC14675b[]) Arrays.copyOf(interfaceC14675bArr, interfaceC14675bArr.length));
        if (interfaceC14675bM82214k != null) {
            return interfaceC14675bM82214k;
        }
        InterfaceC14675b<T> interfaceC14675bM82211h = m82211h(cls);
        if (interfaceC14675bM82211h != null) {
            return interfaceC14675bM82211h;
        }
        InterfaceC14675b<T> interfaceC14675bM82209f = m82209f(cls, (InterfaceC14675b[]) Arrays.copyOf(interfaceC14675bArr, interfaceC14675bArr.length));
        if (interfaceC14675bM82209f != null) {
            return interfaceC14675bM82209f;
        }
        if (m82217n(cls)) {
            return new C14680g(C16245a.m82147c(cls));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC14675b<T> m82207d(InterfaceC15538d<T> interfaceC15538d, InterfaceC14675b<Object>... interfaceC14675bArr) {
        interfaceC15538d.getClass();
        interfaceC14675bArr.getClass();
        return m82206c(C16245a.m82145a(interfaceC15538d), (InterfaceC14675b[]) Arrays.copyOf(interfaceC14675bArr, interfaceC14675bArr.length));
    }

    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC14675b<T> m82208e(Class<T> cls) {
        T[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        enumConstants.getClass();
        return new C16288i0(canonicalName, (Enum[]) enumConstants);
    }

    /* JADX INFO: renamed from: f */
    public static final <T> InterfaceC14675b<T> m82209f(Class<T> cls, InterfaceC14675b<Object>... interfaceC14675bArr) {
        Field field;
        InterfaceC14675b<T> interfaceC14675bM82213j;
        Object objM82210g = m82210g(cls);
        if (objM82210g != null && (interfaceC14675bM82213j = m82213j(objM82210g, (InterfaceC14675b[]) Arrays.copyOf(interfaceC14675bArr, interfaceC14675bArr.length))) != null) {
            return interfaceC14675bM82213j;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            declaredClasses.getClass();
            int length = declaredClasses.length;
            int i10 = 0;
            Class<?> cls2 = null;
            boolean z10 = false;
            while (true) {
                if (i10 >= length) {
                    if (z10) {
                        break;
                    }
                } else {
                    Class<?> cls3 = declaredClasses[i10];
                    if (C15526s.m79938b(cls3.getSimpleName(), "$serializer")) {
                        if (!z10) {
                            z10 = true;
                            cls2 = cls3;
                        }
                    }
                    i10++;
                }
                cls2 = null;
                break;
            }
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof InterfaceC14675b) {
                return (InterfaceC14675b) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    /* JADX INFO: renamed from: g */
    public static final <T> Object m82210g(Class<T> cls) {
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        declaredClasses.getClass();
        for (Class<?> cls2 : declaredClasses) {
            if (cls2.getAnnotation(InterfaceC16319o1.class) != null) {
                if (cls2 == null) {
                    return null;
                }
                return m82204a(cls, cls2.getSimpleName());
            }
        }
        cls2 = null;
        if (cls2 == null) {
            return null;
        }
        return m82204a(cls, cls2.getSimpleName());
    }

    /* JADX INFO: renamed from: h */
    public static final <T> InterfaceC14675b<T> m82211h(Class<T> cls) throws IllegalAccessException, InvocationTargetException {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            int i10 = 0;
            if (!C19606c0.m93828U(canonicalName, "java.", false, 2, null) && !C19606c0.m93828U(canonicalName, "kotlin.", false, 2, null)) {
                Field[] declaredFields = cls.getDeclaredFields();
                declaredFields.getClass();
                int length = declaredFields.length;
                Field field = null;
                int i11 = 0;
                boolean z10 = false;
                while (true) {
                    if (i11 >= length) {
                        if (!z10) {
                            break;
                        }
                        break;
                    }
                    Field field2 = declaredFields[i11];
                    if (C15526s.m79938b(field2.getName(), "INSTANCE") && C15526s.m79938b(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                        if (!z10) {
                            z10 = true;
                            field = field2;
                        }
                    }
                    i11++;
                    field = null;
                    break;
                }
                if (field == null) {
                    return null;
                }
                Object obj = field.get(null);
                Method[] methods = cls.getMethods();
                methods.getClass();
                int length2 = methods.length;
                Method method = null;
                boolean z11 = false;
                while (true) {
                    if (i10 >= length2) {
                        if (!z11) {
                            break;
                        }
                        break;
                    }
                    Method method2 = methods[i10];
                    if (C15526s.m79938b(method2.getName(), "serializer")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        parameterTypes.getClass();
                        if (parameterTypes.length == 0 && C15526s.m79938b(method2.getReturnType(), InterfaceC14675b.class)) {
                            if (!z11) {
                                method = method2;
                                z11 = true;
                            }
                        }
                    }
                    i10++;
                    method = null;
                    break;
                }
                if (method == null) {
                    return null;
                }
                Object objInvoke = method.invoke(obj, null);
                if (objInvoke instanceof InterfaceC14675b) {
                    return (InterfaceC14675b) objInvoke;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final Map<InterfaceC15538d<?>, InterfaceC14675b<?>> m82212i() {
        Map mapM97637c = C20793l0.m97637c();
        mapM97637c.put(C15512k0.m79893b(String.class), C15114a.m78145C(C15518n0.f83341a));
        mapM97637c.put(C15512k0.m79893b(Character.TYPE), C15114a.m78176w(C15501f.f83326a));
        mapM97637c.put(C15512k0.m79893b(char[].class), C15114a.m78157d());
        mapM97637c.put(C15512k0.m79893b(Double.TYPE), C15114a.m78177x(C15511k.f83336a));
        mapM97637c.put(C15512k0.m79893b(double[].class), C15114a.m78158e());
        mapM97637c.put(C15512k0.m79893b(Float.TYPE), C15114a.m78178y(C15513l.f83339a));
        mapM97637c.put(C15512k0.m79893b(float[].class), C15114a.m78159f());
        mapM97637c.put(C15512k0.m79893b(Long.TYPE), C15114a.m78143A(C15529v.f83350a));
        mapM97637c.put(C15512k0.m79893b(long[].class), C15114a.m78162i());
        mapM97637c.put(C15512k0.m79893b(C20243y.class), C15114a.m78150H(C20243y.f100042b));
        mapM97637c.put(C15512k0.m79893b(Integer.TYPE), C15114a.m78179z(C15525r.f83349a));
        mapM97637c.put(C15512k0.m79893b(int[].class), C15114a.m78160g());
        mapM97637c.put(C15512k0.m79893b(C20241w.class), C15114a.m78149G(C20241w.f100037b));
        mapM97637c.put(C15512k0.m79893b(Short.TYPE), C15114a.m78144B(C15516m0.f83340a));
        mapM97637c.put(C15512k0.m79893b(short[].class), C15114a.m78167n());
        mapM97637c.put(C15512k0.m79893b(C20215b0.class), C15114a.m78151I(C20215b0.f99998b));
        mapM97637c.put(C15512k0.m79893b(Byte.TYPE), C15114a.m78175v(C15497d.f83324a));
        mapM97637c.put(C15512k0.m79893b(byte[].class), C15114a.m78156c());
        mapM97637c.put(C15512k0.m79893b(C20239u.class), C15114a.m78148F(C20239u.f100032b));
        mapM97637c.put(C15512k0.m79893b(Boolean.TYPE), C15114a.m78174u(C15495c.f83323a));
        mapM97637c.put(C15512k0.m79893b(boolean[].class), C15114a.m78155b());
        mapM97637c.put(C15512k0.m79893b(C20221e0.class), C15114a.m78152J(C20221e0.f100007a));
        mapM97637c.put(C15512k0.m79893b(Void.class), C15114a.m78165l());
        try {
            mapM97637c.put(C15512k0.m79893b(C19779a.class), C15114a.m78146D(C19779a.f98543b));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapM97637c.put(C15512k0.m79893b(C20244z.class), C15114a.m78171r());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapM97637c.put(C15512k0.m79893b(C20242x.class), C15114a.m78170q());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapM97637c.put(C15512k0.m79893b(C20217c0.class), C15114a.m78172s());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapM97637c.put(C15512k0.m79893b(C20240v.class), C15114a.m78169p());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapM97637c.put(C15512k0.m79893b(C20245a.class), C15114a.m78153K(C20245a.f100047c));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            mapM97637c.put(C15512k0.m79893b(C19785g.class), C15114a.m78147E(C19785g.f98560c));
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        return C20793l0.m97636b(mapM97637c);
    }

    /* JADX INFO: renamed from: j */
    public static final <T> InterfaceC14675b<T> m82213j(Object obj, InterfaceC14675b<Object>... interfaceC14675bArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (interfaceC14675bArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = interfaceC14675bArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = InterfaceC14675b.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(interfaceC14675bArr, interfaceC14675bArr.length));
            if (objInvoke instanceof InterfaceC14675b) {
                return (InterfaceC14675b) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                throw e10;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e10.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final <T> InterfaceC14675b<T> m82214k(Class<?> cls, InterfaceC14675b<Object>... interfaceC14675bArr) {
        Object objM82204a = m82204a(cls, "Companion");
        if (objM82204a == null) {
            return null;
        }
        return m82213j(objM82204a, (InterfaceC14675b[]) Arrays.copyOf(interfaceC14675bArr, interfaceC14675bArr.length));
    }

    /* JADX INFO: renamed from: l */
    public static final <T> boolean m82215l(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        return C16245a.m82145a(interfaceC15538d).isInterface();
    }

    /* JADX INFO: renamed from: m */
    public static final <T> boolean m82216m(Class<T> cls) {
        return cls.getAnnotation(InterfaceC14683j.class) == null && cls.getAnnotation(InterfaceC14677d.class) == null;
    }

    /* JADX INFO: renamed from: n */
    public static final <T> boolean m82217n(Class<T> cls) {
        if (cls.getAnnotation(InterfaceC14677d.class) != null) {
            return true;
        }
        InterfaceC14683j interfaceC14683j = (InterfaceC14683j) cls.getAnnotation(InterfaceC14683j.class);
        return interfaceC14683j != null && C15526s.m79938b(C15512k0.m79893b(interfaceC14683j.with()), C15512k0.m79893b(C14680g.class));
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m82218o(InterfaceC15538d<Object> interfaceC15538d) {
        interfaceC15538d.getClass();
        return C16245a.m82145a(interfaceC15538d).isArray();
    }

    /* JADX INFO: renamed from: p */
    public static final Void m82219p(InterfaceC15538d<?> interfaceC15538d) {
        interfaceC15538d.getClass();
        C16260c2.m82230f(interfaceC15538d);
        throw new C20224g();
    }

    /* JADX INFO: renamed from: q */
    public static final <T, E extends T> E[] m82220q(ArrayList<E> arrayList, InterfaceC15538d<T> interfaceC15538d) {
        arrayList.getClass();
        interfaceC15538d.getClass();
        Object objNewInstance = Array.newInstance((Class<?>) C16245a.m82145a(interfaceC15538d), arrayList.size());
        objNewInstance.getClass();
        E[] eArr = (E[]) arrayList.toArray((Object[]) objNewInstance);
        eArr.getClass();
        return eArr;
    }
}
