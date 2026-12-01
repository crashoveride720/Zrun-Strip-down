package kotlin.reflect;

import com.baidu.p055ar.C2968b0;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.InterfaceC15527t;
import mo.C16245a;
import no.InterfaceC16567l;
import okhttp3.HttpUrl;
import p508o6.C16666h;
import p666uo.C19134r;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p687vo.C19606c0;
import p765yn.C20771a0;
import p765yn.C20804s;

/* JADX INFO: renamed from: kotlin.reflect.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C15552r {

    /* JADX INFO: renamed from: kotlin.reflect.r$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f83370a;

        static {
            int[] iArr = new int[EnumC15549o.values().length];
            try {
                iArr[EnumC15549o.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15549o.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15549o.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f83370a = iArr;
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.r$b */
    public static final /* synthetic */ class b extends C15521p implements InterfaceC16567l<Class<?>, Class<?>> {

        /* JADX INFO: renamed from: b */
        public static final b f83371b = new b();

        public b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke(Class<?> cls) {
            cls.getClass();
            return cls.getComponentType();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Type m79963c(InterfaceC15546l interfaceC15546l, boolean z10) {
        InterfaceC15539e interfaceC15539eMo79933e = interfaceC15546l.mo79933e();
        if (interfaceC15539eMo79933e instanceof InterfaceC15547m) {
            return new C15551q((InterfaceC15547m) interfaceC15539eMo79933e);
        }
        if (!(interfaceC15539eMo79933e instanceof InterfaceC15538d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC15546l);
        }
        InterfaceC15538d interfaceC15538d = (InterfaceC15538d) interfaceC15539eMo79933e;
        Class clsM82146b = z10 ? C16245a.m82146b(interfaceC15538d) : C16245a.m82145a(interfaceC15538d);
        List<C15548n> arguments = interfaceC15546l.getArguments();
        if (arguments.isEmpty()) {
            return clsM82146b;
        }
        if (!clsM82146b.isArray()) {
            return m79965e(clsM82146b, arguments);
        }
        if (clsM82146b.getComponentType().isPrimitive()) {
            return clsM82146b;
        }
        C15548n c15548n = (C15548n) C20771a0.m97553s0(arguments);
        if (c15548n == null) {
            C2968b0.m13077a("kotlin.Array must have exactly one type argument: ", interfaceC15546l);
            return null;
        }
        EnumC15549o enumC15549oM79954a = c15548n.m79954a();
        InterfaceC15546l interfaceC15546lM79955b = c15548n.m79955b();
        int i10 = enumC15549oM79954a == null ? -1 : a.f83370a[enumC15549oM79954a.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsM82146b;
        }
        if (i10 != 2 && i10 != 3) {
            C16666h.m83504a();
            return null;
        }
        interfaceC15546lM79955b.getClass();
        Type typeM79964d = m79964d(interfaceC15546lM79955b, false, 1, null);
        return typeM79964d instanceof Class ? clsM82146b : new C15535a(typeM79964d);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Type m79964d(InterfaceC15546l interfaceC15546l, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m79963c(interfaceC15546l, z10);
    }

    /* JADX INFO: renamed from: e */
    public static final Type m79965e(Class<?> cls, List<C15548n> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List<C15548n> list2 = list;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m79967g((C15548n) it.next()));
            }
            return new ParameterizedTypeImpl(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List<C15548n> list3 = list;
            ArrayList arrayList2 = new ArrayList(C20804s.m97735v(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m79967g((C15548n) it2.next()));
            }
            return new ParameterizedTypeImpl(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeM79965e = m79965e(declaringClass, list.subList(length, list.size()));
        List<C15548n> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(C20804s.m97735v(listSubList, 10));
        Iterator<T> it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m79967g((C15548n) it3.next()));
        }
        return new ParameterizedTypeImpl(cls, typeM79965e, arrayList3);
    }

    /* JADX INFO: renamed from: f */
    public static final Type m79966f(InterfaceC15546l interfaceC15546l) {
        Type typeM79950d;
        interfaceC15546l.getClass();
        return (!(interfaceC15546l instanceof InterfaceC15527t) || (typeM79950d = ((InterfaceC15527t) interfaceC15546l).m79950d()) == null) ? m79964d(interfaceC15546l, false, 1, null) : typeM79950d;
    }

    /* JADX INFO: renamed from: g */
    public static final Type m79967g(C15548n c15548n) {
        EnumC15549o enumC15549oM79957d = c15548n.m79957d();
        if (enumC15549oM79957d == null) {
            return C15553s.f83372c.m79971a();
        }
        InterfaceC15546l interfaceC15546lM79956c = c15548n.m79956c();
        interfaceC15546lM79956c.getClass();
        int i10 = a.f83370a[enumC15549oM79957d.ordinal()];
        if (i10 == 1) {
            return new C15553s(null, m79963c(interfaceC15546lM79956c, true));
        }
        if (i10 == 2) {
            return m79963c(interfaceC15546lM79956c, true);
        }
        if (i10 == 3) {
            return new C15553s(m79963c(interfaceC15546lM79956c, true), null);
        }
        C16666h.m83504a();
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final String m79968h(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        InterfaceC19125i interfaceC19125iM92588n = C19134r.m92588n(type, b.f83371b);
        return ((Class) C19138v.m92598F(interfaceC19125iM92588n)).getName() + C19606c0.m93820M(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, C19138v.m92605v(interfaceC19125iM92588n));
    }
}
