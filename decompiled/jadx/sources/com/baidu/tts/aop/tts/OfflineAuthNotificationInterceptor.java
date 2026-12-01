package com.baidu.tts.aop.tts;

import android.text.TextUtils;
import com.baidu.tts.C8006d5;
import com.baidu.tts.C8042j;
import com.baidu.tts.C8061m;
import com.baidu.tts.C8139y4;
import com.baidu.tts.C8145z4;
import com.baidu.tts.EnumC8123w2;
import com.baidu.tts.aop.AInterceptor;
import com.baidu.tts.aop.AInterceptorHandler;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class OfflineAuthNotificationInterceptor extends AInterceptor {

    /* JADX INFO: renamed from: b */
    public AtomicInteger f38523b = new AtomicInteger(-1);

    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public Object mo42845a(Object obj, Method method, Object[] objArr) {
        C8006d5 c8006d5 = (C8006d5) obj;
        if (c8006d5.f38697g != c8006d5.f38695e) {
            c8006d5.m42886b();
            return AInterceptorHandler.END;
        }
        EnumC8123w2 enumC8123w2 = c8006d5.f38695e.f38551a.f38693c;
        if (enumC8123w2 == null) {
            c8006d5.m42886b();
            return AInterceptorHandler.END;
        }
        int iOrdinal = enumC8123w2.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            int iIncrementAndGet = this.f38523b.incrementAndGet();
            LoggerProxy.m42870d("OfflineAuthNotificationInterceptor", "currentCount=" + iIncrementAndGet);
            if (iIncrementAndGet % 20 == 0) {
                C8139y4 c8139y4 = (C8139y4) objArr[0];
                C8145z4 ttsParams = c8006d5.getTtsParams();
                if (ttsParams != null) {
                    return m42847a(ttsParams, c8139y4);
                }
                c8006d5.m42886b();
                return AInterceptorHandler.END;
            }
        }
        return AInterceptorHandler.DEFAULT;
    }

    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public void mo42846a() {
        this.f38519a.add("speak");
    }

    /* JADX INFO: renamed from: a */
    public final Object m42847a(C8145z4 c8145z4, C8139y4 c8139y4) {
        C8061m.a aVarM42958a = C8042j.m42957a().m42958a(c8145z4.f39499a.f39215b);
        int i10 = aVarM42958a.f39007a;
        if (i10 >= 10000) {
            c8139y4.f39486e = String.format(Locale.US, "百度语音试用服务%d天后到期，", Integer.valueOf(i10 >= 10000 ? i10 - 10000 : 0));
        }
        int i11 = aVarM42958a.f39007a;
        if (i11 == -5 || i11 == -6) {
            c8139y4.f39486e = "百度语音试用服务已经到期，请及时更新授权，";
        }
        if (!TextUtils.isEmpty(c8139y4.f39486e)) {
            c8139y4.f39482a = c8139y4.f39486e + c8139y4.f39482a;
        }
        return AInterceptorHandler.DEFAULT;
    }
}
