package com.baidu.tts.aop;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AInterceptorHandler implements IInterceptorHandler {
    public static final Object DEFAULT = 0;
    public static final Object END = 1;

    /* JADX INFO: renamed from: a */
    public List<IInterceptor> f38520a;

    /* JADX INFO: renamed from: b */
    public Object f38521b;

    /* JADX INFO: renamed from: c */
    public List<String> f38522c = new ArrayList();

    @Override // com.baidu.tts.aop.IInterceptorHandler
    public Object bind(Object obj, List<IInterceptor> list) {
        this.f38521b = obj;
        this.f38520a = list;
        Class<?> cls = obj.getClass();
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), cls.getInterfaces(), this);
        LoggerProxy.m42870d("AInterceptorHandler", "proxy=" + objNewProxyInstance);
        return objNewProxyInstance;
    }

    @Override // com.baidu.tts.aop.IInterceptorHandler
    public boolean canIntercept(String str) {
        return this.f38522c.contains(str);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        boolean zCanIntercept = canIntercept(method.getName());
        Object obj2 = this.f38521b;
        if (!zCanIntercept) {
            return method.invoke(obj2, objArr);
        }
        Object objBefore = DEFAULT;
        int size = this.f38520a.size();
        for (int i10 = 0; i10 < size; i10++) {
            objBefore = this.f38520a.get(i10).before(obj2, method, objArr);
            if (objBefore.equals(END)) {
                break;
            }
        }
        if (objBefore.equals(END)) {
            return null;
        }
        Object objInvoke = method.invoke(this.f38521b, objArr);
        Object obj3 = this.f38521b;
        for (int size2 = this.f38520a.size() - 1; size2 >= 0; size2--) {
            this.f38520a.get(size2).after(obj3, method, objArr, objInvoke);
        }
        return objInvoke;
    }

    @Override // com.baidu.tts.aop.IInterceptorHandler
    public void registerMethod(String str) {
        if (str != null) {
            this.f38522c.add(str);
        }
    }

    @Override // com.baidu.tts.aop.IInterceptorHandler
    public void unregisterMethod(String str) {
        if (str != null) {
            this.f38522c.remove(str);
        }
    }
}
