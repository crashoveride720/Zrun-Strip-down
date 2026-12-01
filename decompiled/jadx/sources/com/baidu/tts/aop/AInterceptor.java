package com.baidu.tts.aop;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AInterceptor implements IInterceptor {

    /* JADX INFO: renamed from: a */
    public List<String> f38519a = new ArrayList();

    public AInterceptor() {
        mo42846a();
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo42845a(Object obj, Method method, Object[] objArr);

    /* JADX INFO: renamed from: a */
    public abstract void mo42846a();

    @Override // com.baidu.tts.aop.IInterceptor
    public Object after(Object obj, Method method, Object[] objArr, Object obj2) {
        return AInterceptorHandler.DEFAULT;
    }

    @Override // com.baidu.tts.aop.IInterceptor
    public Object before(Object obj, Method method, Object[] objArr) {
        return this.f38519a.contains(method.getName()) ? mo42845a(obj, method, objArr) : AInterceptorHandler.DEFAULT;
    }
}
