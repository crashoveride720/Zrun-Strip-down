package com.efs.sdk.base.core.p240b;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.cache.C8293f;
import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.cache.IFileFilter;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p244d.C8305e;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.concurrent.C8318a;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.base.core.b.e */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC8272e extends Handler {

    /* JADX INFO: renamed from: a */
    public int f40083a;

    /* JADX INFO: renamed from: b */
    public int f40084b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8271d f40085c;

    /* JADX INFO: renamed from: d */
    public IFileFilter f40086d;

    /* JADX INFO: renamed from: e */
    private InterfaceC8271d f40087e;

    /* JADX INFO: renamed from: f */
    private InterfaceC8271d f40088f;

    /* JADX INFO: renamed from: g */
    private List<String> f40089g;

    /* JADX INFO: renamed from: h */
    private List<String> f40090h;

    /* JADX INFO: renamed from: i */
    private AtomicInteger f40091i;

    /* JADX INFO: renamed from: j */
    private AtomicInteger f40092j;

    /* JADX INFO: renamed from: k */
    private IFileFilter f40093k;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.b.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final HandlerC8272e f40094a = new HandlerC8272e(0);
    }

    private HandlerC8272e() {
        super(C8318a.f40248a.getLooper());
        this.f40083a = 5;
        this.f40084b = 1000;
        this.f40089g = new ArrayList();
        this.f40090h = new ArrayList();
        this.f40091i = new AtomicInteger(0);
        this.f40092j = new AtomicInteger(0);
        this.f40085c = new C8268a();
        this.f40087e = new C8269b();
        this.f40088f = new C8305e();
        this.f40093k = new C8293f();
    }

    /* JADX INFO: renamed from: a */
    public final void m43939a(Object obj, int i10) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = obj;
        messageObtain.arg1 = i10;
        sendMessage(messageObtain);
    }

    /* JADX INFO: renamed from: b */
    public final void m43940b(Object obj, int i10) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.obj = obj;
        messageObtain.arg1 = i10;
        sendMessage(messageObtain);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        if (C8275h.a.f40105a.m43943a()) {
            int i10 = message.what;
            if (i10 == 0) {
                String netStatus = GlobalInfoManager.getInstance().getNetStatus();
                if (NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(netStatus) || NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(netStatus)) {
                    Log.m44029i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(netStatus)));
                    sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                    return;
                }
                List<LogDto> logDto = Collections.EMPTY_LIST;
                try {
                    logDto = CacheManager.getInstance().getLogDto(this.f40083a, this.f40093k);
                } catch (Throwable unused) {
                }
                for (LogDto logDto2 : logDto) {
                    if ("wa".equals(logDto2.getLogType()) || HandlerC8270c.m43930a().m43936a(logDto2.getLogType(), logDto2.getBodySize())) {
                        InterfaceC8271d interfaceC8271d = this.f40085c;
                        if ("wa".equals(logDto2.getLogType())) {
                            interfaceC8271d = this.f40088f;
                        }
                        String string = UUID.randomUUID().toString();
                        this.f40089g.add(string);
                        if (WorkThreadUtil.submit(new RunnableC8273f(logDto2, interfaceC8271d, string)) == null) {
                            m43939a(string, -1);
                        }
                    }
                }
                if (this.f40089g.size() <= 0) {
                    sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                    return;
                }
                return;
            }
            if (i10 == 1) {
                Object obj = message.obj;
                if (obj != null) {
                    this.f40089g.remove(obj.toString());
                }
                int iIncrementAndGet = message.arg1 != 0 ? this.f40091i.incrementAndGet() : 0;
                if (this.f40089g.isEmpty()) {
                    if (iIncrementAndGet < 5) {
                        sendEmptyMessage(0);
                        return;
                    }
                    this.f40091i.set(0);
                    sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                    Log.m44029i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                    return;
                }
                return;
            }
            if (i10 != 10) {
                if (i10 != 11) {
                    return;
                }
                Object obj2 = message.obj;
                if (obj2 != null) {
                    this.f40090h.remove(obj2.toString());
                }
                int iIncrementAndGet2 = message.arg1 != 0 ? this.f40092j.incrementAndGet() : 0;
                if (this.f40090h.isEmpty()) {
                    if (iIncrementAndGet2 == 0) {
                        Log.m44029i("efs.send_log", "send secess.");
                        this.f40086d.finish();
                    }
                    if (iIncrementAndGet2 < 5) {
                        sendEmptyMessage(10);
                        return;
                    }
                    this.f40092j.set(0);
                    sendEmptyMessageDelayed(10, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                    Log.m44029i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                    return;
                }
                return;
            }
            if (!this.f40086d.hasTask()) {
                Log.m44029i("efs.send_log", "-> none task. return.");
                return;
            }
            String netStatus2 = GlobalInfoManager.getInstance().getNetStatus();
            if (NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(netStatus2) || NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(netStatus2)) {
                Log.m44029i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(netStatus2)));
                Log.m44029i("efs.send_log", "-> none net. over.");
                sendEmptyMessageDelayed(10, 300000L);
                return;
            }
            List<LogDto> logDtoCodeLog = Collections.EMPTY_LIST;
            try {
                logDtoCodeLog = CacheManager.getInstance().getLogDtoCodeLog(this.f40084b, this.f40086d);
            } catch (Throwable unused2) {
            }
            for (LogDto logDto3 : logDtoCodeLog) {
                InterfaceC8271d interfaceC8271d2 = this.f40087e;
                String string2 = UUID.randomUUID().toString();
                this.f40090h.add(string2);
                if (WorkThreadUtil.submit(new RunnableC8274g(logDto3, interfaceC8271d2, string2)) == null) {
                    m43940b(string2, -1);
                }
            }
            if (this.f40090h.size() <= 0) {
                if (CacheManager.getInstance().getCodeLogList() == null || CacheManager.getInstance().getCodeLogList().isEmpty()) {
                    Log.m44029i("efs.send_log", "-> deal done and none log. return.");
                    sendEmptyMessageDelayed(10, 300000L);
                } else {
                    if (!this.f40086d.hasTask()) {
                        Log.m44029i("efs.send_log", "-> deal done and none task. return.");
                        return;
                    }
                    Log.m44029i("efs.send_log", "-> deal done and has task. next interval.");
                    this.f40086d.finish();
                    sendEmptyMessageDelayed(10, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static HandlerC8272e m43938a() {
        return a.f40094a;
    }

    public /* synthetic */ HandlerC8272e(byte b10) {
        this();
    }
}
