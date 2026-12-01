package com.baidu.navisdk.context.support.service;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.context.support.service.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4639b implements InterfaceC4638a {

    /* JADX INFO: renamed from: c */
    private static final Object f22140c = new Object();

    /* JADX INFO: renamed from: a */
    private final HashMap<String, Object> f22141a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<Class<?>, String> f22142b = new HashMap<>();

    /* JADX INFO: renamed from: a */
    private String m20797a(Class<?> cls) {
        String str;
        synchronized (f22140c) {
            try {
                str = this.f22142b.containsKey(cls) ? this.f22142b.get(cls) : "";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            LogUtil.printException("get model IllegalArgumentException!", new IllegalArgumentException("Local and anonymous classes can not be BaseModel"));
        }
        return "com.baidu.navisdk.context.support.service.ServiceManager.DefaultKey:" + canonicalName;
    }

    @Override // com.baidu.navisdk.context.support.service.InterfaceC4638a
    public void clear() {
        synchronized (f22140c) {
            this.f22141a.clear();
            this.f22142b.clear();
        }
    }

    @Override // com.baidu.navisdk.context.support.service.InterfaceC4638a
    public <T> T getService(Class<T> cls) {
        return (T) m20798a(m20797a(cls), cls);
    }

    /* JADX INFO: renamed from: a */
    public <T> T m20798a(String str, Class<T> cls) {
        Object obj;
        synchronized (f22140c) {
            obj = this.f22141a.get(str);
        }
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }
}
