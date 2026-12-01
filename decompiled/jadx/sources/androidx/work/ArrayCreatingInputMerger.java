package androidx.work;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p614rp.C18246q0;
import p748y5.AbstractC20540h;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayCreatingInputMerger extends AbstractC20540h {
    @Override // p748y5.AbstractC20540h
    /* JADX INFO: renamed from: b */
    public C1285b mo6794b(List<C1285b> list) {
        C1285b.a aVar = new C1285b.a();
        HashMap map = new HashMap();
        Iterator<C1285b> it = list.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, Object> entry : it.next().m6841h().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                Class<?> cls = value.getClass();
                Object obj = map.get(key);
                if (obj != null) {
                    Class<?> cls2 = obj.getClass();
                    if (cls2.equals(cls)) {
                        value = cls2.isArray() ? m6796d(obj, value) : m6797e(obj, value);
                    } else if (cls2.isArray() && cls2.getComponentType().equals(cls)) {
                        value = m6795c(obj, value);
                    } else {
                        if (!cls.isArray() || !cls.getComponentType().equals(cls2)) {
                            C18246q0.m88765a();
                            return null;
                        }
                        value = m6795c(value, obj);
                    }
                } else if (!cls.isArray()) {
                    value = m6798f(value);
                }
                map.put(key, value);
            }
        }
        aVar.m6846c(map);
        return aVar.m6844a();
    }

    /* JADX INFO: renamed from: c */
    public final Object m6795c(Object obj, Object obj2) {
        int length = Array.getLength(obj);
        Object objNewInstance = Array.newInstance(obj2.getClass(), length + 1);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        Array.set(objNewInstance, length, obj2);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: d */
    public final Object m6796d(Object obj, Object obj2) {
        int length = Array.getLength(obj);
        int length2 = Array.getLength(obj2);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), length + length2);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        System.arraycopy(obj2, 0, objNewInstance, length, length2);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: e */
    public final Object m6797e(Object obj, Object obj2) {
        Object objNewInstance = Array.newInstance(obj.getClass(), 2);
        Array.set(objNewInstance, 0, obj);
        Array.set(objNewInstance, 1, obj2);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: f */
    public final Object m6798f(Object obj) {
        Object objNewInstance = Array.newInstance(obj.getClass(), 1);
        Array.set(objNewInstance, 0, obj);
        return objNewInstance;
    }
}
