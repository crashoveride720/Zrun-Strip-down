package androidx.lifecycle;

import com.baidu.p057b.p065d.C3573d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p278d8.C13026c;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.lifecycle.b */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C1016b {

    /* JADX INFO: renamed from: c */
    public static C1016b f4466c = new C1016b();

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, a> f4467a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, Boolean> f4468b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.b$a */
    @Deprecated
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Map<AbstractC1035j.a, List<b>> f4469a = new HashMap();

        /* JADX INFO: renamed from: b */
        public final Map<b, AbstractC1035j.a> f4470b;

        public a(Map<b, AbstractC1035j.a> map) {
            this.f4470b = map;
            for (Map.Entry<b, AbstractC1035j.a> entry : map.entrySet()) {
                AbstractC1035j.a value = entry.getValue();
                List<b> arrayList = this.f4469a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f4469a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m5257b(List<b> list, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m5259a(lifecycleOwner, aVar, obj);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m5258a(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, Object obj) {
            m5257b(this.f4469a.get(aVar), lifecycleOwner, aVar, obj);
            m5257b(this.f4469a.get(AbstractC1035j.a.ON_ANY), lifecycleOwner, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b */
    @Deprecated
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f4471a;

        /* JADX INFO: renamed from: b */
        public final Method f4472b;

        public b(int i10, Method method) {
            this.f4471a = i10;
            this.f4472b = method;
            method.setAccessible(true);
        }

        /* JADX INFO: renamed from: a */
        public void m5259a(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, Object obj) {
            try {
                int i10 = this.f4471a;
                if (i10 == 0) {
                    this.f4472b.invoke(obj, null);
                } else if (i10 == 1) {
                    this.f4472b.invoke(obj, lifecycleOwner);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f4472b.invoke(obj, lifecycleOwner, aVar);
                }
            } catch (IllegalAccessException e10) {
                C3573d.m15456a(e10);
            } catch (InvocationTargetException e11) {
                C13026c.m70180a("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f4471a == bVar.f4471a && this.f4472b.getName().equals(bVar.f4472b.getName());
        }

        public int hashCode() {
            return (this.f4471a * 31) + this.f4472b.getName().hashCode();
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m5252a(Class<?> cls, Method[] methodArr) {
        int i10;
        a aVarM5254c;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarM5254c = m5254c(superclass)) != null) {
            map.putAll(aVarM5254c.f4470b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, AbstractC1035j.a> entry : m5254c(cls2).f4470b.entrySet()) {
                m5256e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m5253b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            InterfaceC1020c0 interfaceC1020c0 = (InterfaceC1020c0) method.getAnnotation(InterfaceC1020c0.class);
            if (interfaceC1020c0 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!LifecycleOwner.class.isAssignableFrom(parameterTypes[0])) {
                        C16412h0.m82600a("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i10 = 1;
                }
                AbstractC1035j.a aVarValue = interfaceC1020c0.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC1035j.a.class.isAssignableFrom(parameterTypes[1])) {
                        C16412h0.m82600a("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (aVarValue != AbstractC1035j.a.ON_ANY) {
                        C16412h0.m82600a("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    C16412h0.m82600a("cannot have more than 2 params");
                    return null;
                }
                m5256e(map, new b(i10, method), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f4467a.put(cls, aVar);
        this.f4468b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public final Method[] m5253b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public a m5254c(Class<?> cls) {
        a aVar = this.f4467a.get(cls);
        return aVar != null ? aVar : m5252a(cls, null);
    }

    /* JADX INFO: renamed from: d */
    public boolean m5255d(Class<?> cls) {
        Boolean bool = this.f4468b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrM5253b = m5253b(cls);
        for (Method method : methodArrM5253b) {
            if (((InterfaceC1020c0) method.getAnnotation(InterfaceC1020c0.class)) != null) {
                m5252a(cls, methodArrM5253b);
                return true;
            }
        }
        this.f4468b.put(cls, Boolean.FALSE);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m5256e(Map<b, AbstractC1035j.a> map, b bVar, AbstractC1035j.a aVar, Class<?> cls) {
        AbstractC1035j.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f4472b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }
}
