package com.baidu.tts.aop;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface IProxyFactory {
    IInterceptorHandler createInterceptorHandler();

    List<IInterceptor> createInterceptors();

    Object createProxied();

    Object makeProxy();
}
