package androidx.lifecycle;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p057b.p065d.C3573d;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p687vo.C19606c0;
import p765yn.C20802q;

/* JADX INFO: renamed from: androidx.lifecycle.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1059v {

    /* JADX INFO: renamed from: a */
    public static final C1059v f4592a = new C1059v();

    /* JADX INFO: renamed from: b */
    public static final Map<Class<?>, Integer> f4593b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static final Map<Class<?>, List<Constructor<? extends InterfaceC1029g>>> f4594c = new HashMap();

    /* JADX INFO: renamed from: c */
    public static final String m5360c(String str) {
        str.getClass();
        return C19606c0.m93824Q(str, ".", JNISearchConst.LAYER_ID_DIVIDER, false, 4, null) + "_LifecycleAdapter";
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC1043n m5361f(Object obj) {
        obj.getClass();
        boolean z10 = obj instanceof InterfaceC1043n;
        boolean z11 = obj instanceof InterfaceC1022d;
        if (z10 && z11) {
            return new C1025e((InterfaceC1022d) obj, (InterfaceC1043n) obj);
        }
        if (z11) {
            return new C1025e((InterfaceC1022d) obj, null);
        }
        if (z10) {
            return (InterfaceC1043n) obj;
        }
        Class<?> cls = obj.getClass();
        C1059v c1059v = f4592a;
        if (c1059v.m5364d(cls) != 2) {
            return new C1028f0(obj);
        }
        List<Constructor<? extends InterfaceC1029g>> list = f4594c.get(cls);
        list.getClass();
        List<Constructor<? extends InterfaceC1029g>> list2 = list;
        if (list2.size() == 1) {
            return new C1058u0(c1059v.m5362a(list2.get(0), obj));
        }
        int size = list2.size();
        InterfaceC1029g[] interfaceC1029gArr = new InterfaceC1029g[size];
        for (int i10 = 0; i10 < size; i10++) {
            interfaceC1029gArr[i10] = f4592a.m5362a(list2.get(i10), obj);
        }
        return new C1019c(interfaceC1029gArr);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1029g m5362a(Constructor<? extends InterfaceC1029g> constructor, Object obj) {
        try {
            InterfaceC1029g interfaceC1029gNewInstance = constructor.newInstance(obj);
            interfaceC1029gNewInstance.getClass();
            return interfaceC1029gNewInstance;
        } catch (IllegalAccessException e10) {
            C3573d.m15456a(e10);
            return null;
        } catch (InstantiationException e11) {
            C3573d.m15456a(e11);
            return null;
        } catch (InvocationTargetException e12) {
            C3573d.m15456a(e12);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Constructor<? extends InterfaceC1029g> m5363b(Class<?> cls) {
        try {
            Package r10 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r10 != null ? r10.getName() : "";
            name.getClass();
            if (name.length() != 0) {
                canonicalName.getClass();
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            canonicalName.getClass();
            String strM5360c = m5360c(canonicalName);
            if (name.length() != 0) {
                strM5360c = name + '.' + strM5360c;
            }
            Constructor declaredConstructor = Class.forName(strM5360c).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m5364d(Class<?> cls) {
        Map<Class<?>, Integer> map = f4593b;
        Integer num = map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iM5366g = m5366g(cls);
        map.put(cls, Integer.valueOf(iM5366g));
        return iM5366g;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5365e(Class<?> cls) {
        return cls != null && InterfaceC1047p.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: g */
    public final int m5366g(Class<?> cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends InterfaceC1029g> constructorM5363b = m5363b(cls);
        if (constructorM5363b != null) {
            f4594c.put(cls, C20802q.m97718e(constructorM5363b));
            return 2;
        }
        if (C1016b.f4466c.m5255d(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (m5365e(superclass)) {
            superclass.getClass();
            if (m5364d(superclass) == 1) {
                return 1;
            }
            List<Constructor<? extends InterfaceC1029g>> list = f4594c.get(superclass);
            list.getClass();
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        interfaces.getClass();
        for (Class<?> cls2 : interfaces) {
            if (m5365e(cls2)) {
                cls2.getClass();
                if (m5364d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<Constructor<? extends InterfaceC1029g>> list2 = f4594c.get(cls2);
                list2.getClass();
                arrayList.addAll(list2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f4594c.put(cls, arrayList);
        return 2;
    }
}
