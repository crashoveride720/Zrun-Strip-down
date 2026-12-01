package com.baidu.tts.aop.tts;

import com.baidu.tts.aop.AInterceptor;
import com.baidu.tts.aop.AInterceptorHandler;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class StatisticsInterceptor extends AInterceptor {
    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public void mo42846a() {
        this.f38519a.add("speak");
        this.f38519a.add("synthesize");
    }

    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public Object mo42845a(Object obj, Method method, Object[] objArr) {
        LoggerProxy.m42870d("StatisticsInterceptor", "statistics");
        return AInterceptorHandler.DEFAULT;
    }
}
