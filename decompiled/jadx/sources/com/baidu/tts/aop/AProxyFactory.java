package com.baidu.tts.aop;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AProxyFactory implements IProxyFactory {
    @Override // com.baidu.tts.aop.IProxyFactory
    public Object makeProxy() {
        Object objCreateProxied = createProxied();
        IInterceptorHandler iInterceptorHandlerCreateInterceptorHandler = createInterceptorHandler();
        List<IInterceptor> listCreateInterceptors = createInterceptors();
        return (iInterceptorHandlerCreateInterceptorHandler == null || listCreateInterceptors == null) ? objCreateProxied : iInterceptorHandlerCreateInterceptorHandler.bind(objCreateProxied, listCreateInterceptors);
    }
}
