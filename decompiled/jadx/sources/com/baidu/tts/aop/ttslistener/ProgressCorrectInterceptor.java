package com.baidu.tts.aop.ttslistener;

import android.text.TextUtils;
import com.baidu.tts.C8133x4;
import com.baidu.tts.aop.AInterceptor;
import com.baidu.tts.aop.AInterceptorHandler;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressCorrectInterceptor extends AInterceptor {
    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public Object mo42845a(Object obj, Method method, Object[] objArr) {
        C8133x4 c8133x4 = (C8133x4) objArr[0];
        if (c8133x4 != null) {
            String str = c8133x4.f39443i.f39486e;
            if (!TextUtils.isEmpty(str)) {
                int length = str.length();
                int i10 = c8133x4.f39440f;
                int i11 = i10 > length ? i10 - length : 0;
                LoggerProxy.m42870d("ProgressCorrectInterceptor", "prefixLength=" + length + "--progress=" + i10);
                C8133x4 c8133x5 = (C8133x4) c8133x4.m42844a();
                c8133x5.f39440f = i11;
                objArr[0] = c8133x5;
            }
        }
        return AInterceptorHandler.DEFAULT;
    }

    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public void mo42846a() {
        this.f38519a.add("onSynthesizeDataArrived");
        this.f38519a.add("onPlayProgressUpdate");
    }
}
