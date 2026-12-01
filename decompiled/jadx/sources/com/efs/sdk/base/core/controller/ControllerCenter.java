package com.efs.sdk.base.core.controller;

import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.baidu.location.LocationConst;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.controller.p243a.RunnableC8300a;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p240b.C8275h;
import com.efs.sdk.base.core.p240b.HandlerC8272e;
import com.efs.sdk.base.core.p241c.C8285d;
import com.efs.sdk.base.core.p244d.C8302b;
import com.efs.sdk.base.core.p244d.C8303c;
import com.efs.sdk.base.core.p244d.C8306f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C8318a;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ControllerCenter implements Handler.Callback {

    /* JADX INFO: renamed from: h */
    private static GlobalEnvStruct f40174h;

    /* JADX INFO: renamed from: a */
    private int f40175a = 0;

    /* JADX INFO: renamed from: b */
    private final int f40176b = 0;

    /* JADX INFO: renamed from: c */
    private final int f40177c = 1;

    /* JADX INFO: renamed from: d */
    private final int f40178d = 2;

    /* JADX INFO: renamed from: e */
    private final int f40179e = 3;

    /* JADX INFO: renamed from: f */
    private volatile boolean f40180f = false;

    /* JADX INFO: renamed from: g */
    private RunnableC8300a f40181g;

    /* JADX INFO: renamed from: i */
    private boolean f40182i;

    /* JADX INFO: renamed from: j */
    private Handler f40183j;

    public ControllerCenter(EfsReporter.Builder builder) {
        this.f40182i = false;
        GlobalEnvStruct globalEnvStruct = builder.getGlobalEnvStruct();
        f40174h = globalEnvStruct;
        this.f40182i = globalEnvStruct.isOpenCodeLog();
        Handler handler = new Handler(C8318a.f40248a.getLooper(), this);
        this.f40183j = handler;
        handler.sendEmptyMessage(0);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m44006a(ILogProtocol iLogProtocol) {
        for (ValueCallback<Pair<Message, Message>> valueCallback : getGlobalEnvStruct().getCallback(9)) {
            HashMap map = new HashMap(4);
            map.put("log_type", iLogProtocol.getLogType());
            map.put("log_data", iLogProtocol.generateString());
            map.put("link_key", iLogProtocol.getLinkKey());
            map.put(LocationConst.HDYawConst.KEY_HD_YAW_LINK_ID, iLogProtocol.getLinkId());
            Message messageObtain = Message.obtain(null, 9, map);
            Message messageObtain2 = Message.obtain();
            valueCallback.onReceiveValue(new Pair<>(messageObtain, messageObtain2));
            messageObtain.recycle();
            messageObtain2.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m44007b(final ILogProtocol iLogProtocol) {
        if (iLogProtocol == null) {
            return;
        }
        WorkThreadUtil.submit(new Runnable() { // from class: com.efs.sdk.base.core.controller.ControllerCenter.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    iLogProtocol.insertGlobal(GlobalInfoManager.getInstance().getGlobalInfo());
                    if (!"wa".equalsIgnoreCase(iLogProtocol.getLogType())) {
                        ControllerCenter.m44006a(iLogProtocol);
                    }
                    if (ControllerCenter.getGlobalEnvStruct().isEnableSendLog()) {
                        final LogDto logDtoBuildLogDto = LogDto.buildLogDto(iLogProtocol);
                        final C8285d c8285d = C8285d.a.f40112a;
                        WorkThreadUtil.submit(new Runnable() { // from class: com.efs.sdk.base.core.c.d.1

                            /* JADX INFO: renamed from: a */
                            final /* synthetic */ LogDto f40110a;

                            public AnonymousClass1() {
                                logDto = logDtoBuildLogDto;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                C8285d.this.f40109a.m43946a(logDto);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    Log.m44026e("efs.base", "log send error", th2);
                }
            }
        });
    }

    public static GlobalEnvStruct getGlobalEnvStruct() {
        return f40174h;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            GlobalInfoManager.getInstance().initGlobalInfo();
            C8275h unused = C8275h.a.f40105a;
            C8296b.m43978a().m43994b();
            m44005a();
            C8306f c8306f = C8306f.a.f40205a;
            boolean zIsIntl = f40174h.isIntl();
            C8303c c8303c = c8306f.f40201a;
            if (zIsIntl) {
                c8303c.f40193a = "https://errnewlogos.umeng.com/api/crashsdk/logcollect";
                c8303c.f40194b = "4ea4e41a3993";
            } else {
                c8303c.f40193a = "https://errnewlog.umeng.com/api/crashsdk/logcollect";
                c8303c.f40194b = "28ef1713347d";
            }
            c8306f.f40202b = this;
            c8306f.f40203c.f40186a = this;
            c8306f.f40204d.f40186a = this;
            this.f40180f = true;
            HandlerC8272e.m43938a().sendEmptyMessageDelayed(0, f40174h.getLogSendDelayMills());
            if (this.f40182i) {
                HandlerC8272e.m43938a().sendEmptyMessageDelayed(10, f40174h.getLogSendDelayMills());
            }
            C8306f c8306f2 = C8306f.a.f40205a;
            if (c8306f2.f40202b != null && getGlobalEnvStruct().isEnableWaStat()) {
                c8306f2.f40202b.send(new C8302b("efs_core", "pvuv", c8306f2.f40201a.f40195c));
            }
        } else if (i10 == 1) {
            Object obj = message.obj;
            if (obj != null && (obj instanceof ILogProtocol)) {
                m44007b((ILogProtocol) obj);
            }
        } else if (i10 == 3) {
            m44005a();
        }
        return true;
    }

    public void send(ILogProtocol iLogProtocol) {
        if (this.f40180f) {
            m44007b(iLogProtocol);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = iLogProtocol;
        this.f40183j.sendMessage(messageObtain);
    }

    public HttpResponse sendSyncImmediately(String str, int i10, String str2, boolean z10, File file) {
        LogDto logDto = new LogDto(str, (byte) 2);
        logDto.setLogBodyType(1);
        logDto.setFile(file);
        logDto.setCp(str2);
        logDto.setDe(i10);
        logDto.setLimitByFlow(z10);
        logDto.setSendImediately(true);
        C8285d.a.f40112a.f40109a.m43946a(logDto);
        return logDto.getResponseDto();
    }

    /* JADX INFO: renamed from: a */
    private void m44005a() {
        if (this.f40181g == null) {
            this.f40181g = new RunnableC8300a();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            f40174h.mAppContext.registerReceiver(this.f40181g, intentFilter);
        } catch (Throwable th2) {
            Log.m44038w("efs.base", "register network change receiver error", th2);
            int i10 = this.f40175a + 1;
            this.f40175a = i10;
            if (i10 < 3) {
                this.f40183j.sendEmptyMessageDelayed(3, 6000L);
            }
        }
    }
}
