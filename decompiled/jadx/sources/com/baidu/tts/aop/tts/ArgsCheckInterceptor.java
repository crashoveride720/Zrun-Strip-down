package com.baidu.tts.aop.tts;

import com.baidu.tts.C7997c3;
import com.baidu.tts.C8006d5;
import com.baidu.tts.C8133x4;
import com.baidu.tts.C8139y4;
import com.baidu.tts.EnumC8131x2;
import com.baidu.tts.aop.AInterceptor;
import com.baidu.tts.aop.AInterceptorHandler;
import com.baidu.tts.aop.ttslistener.TtsListener;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.ResourceTools;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class ArgsCheckInterceptor extends AInterceptor {
    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public Object mo42845a(Object obj, Method method, Object[] objArr) {
        C8139y4 c8139y4 = (C8139y4) objArr[0];
        String str = c8139y4.f39482a;
        LoggerProxy.m42870d("ArgsCheckInterceptor", "text=" + str);
        if (ResourceTools.isTextValid(str) == null) {
            return AInterceptorHandler.DEFAULT;
        }
        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39408v0;
        C8133x4 c8133x4M43048a = C8133x4.m43048a(c8139y4);
        c8133x4M43048a.f39444j = C7997c3.m42859a().m42860a(enumC8131x2);
        TtsListener ttsListener = ((C8006d5) obj).f38695e.f38551a.f38692b;
        if (ttsListener != null) {
            ttsListener.onError(c8133x4M43048a);
        }
        return AInterceptorHandler.END;
    }

    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public void mo42846a() {
        this.f38519a.add("speak");
        this.f38519a.add("synthesize");
    }
}
