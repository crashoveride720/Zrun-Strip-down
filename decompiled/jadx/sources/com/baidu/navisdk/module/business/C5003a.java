package com.baidu.navisdk.module.business;

import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNICloudDataInterface;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.listener.C7354a;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.zijun.baidu.location.BaiduLocationProvider;

/* JADX INFO: renamed from: com.baidu.navisdk.module.business.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5003a {

    /* JADX INFO: renamed from: c */
    private static final String f23872c = "a";

    /* JADX INFO: renamed from: d */
    private static C5003a f23873d;

    /* JADX INFO: renamed from: e */
    private static final Object f23874e = new Object();

    /* JADX INFO: renamed from: a */
    private boolean f23875a;

    /* JADX INFO: renamed from: b */
    private final HandlerC7426a f23876b;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.business.a$a */
    public class a implements IBNTTSPlayerListener.InterfaceC4611a {
        public a(C5003a c5003a) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.business.a$b */
    public class b extends HandlerC7426a {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            Object obj;
            Object obj2;
            int i10 = message.what;
            if (100 == i10 && (obj2 = message.obj) != null && (obj2 instanceof String)) {
                if (message.arg1 != 2 || C4666b.m20978P()) {
                    C5003a.this.m22867a((String) message.obj);
                    return;
                } else {
                    LogUtil.m37974e(C5003a.f23872c, "handleMessage()1 return for background.");
                    return;
                }
            }
            if (101 == i10 && (obj = message.obj) != null && (obj instanceof String)) {
                if (message.arg1 != 2 || C4666b.m20978P()) {
                    C5003a.this.m22868a((String) message.obj, message.arg1);
                    return;
                } else {
                    LogUtil.m37974e(C5003a.f23872c, "handleMessage()2 return for background.");
                    return;
                }
            }
            if (102 == i10) {
                C5003a.this.f23875a = false;
                C5003a.this.m22872a();
            } else if (5556 == i10) {
                int i11 = message.arg1;
                if (i11 == 1 || i11 == 2) {
                    C5003a.this.m22872a();
                }
            }
        }
    }

    private C5003a() {
        b bVar = new b("BAPM");
        this.f23876b = bVar;
        C7354a.m38622a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22868a(String str, int i10) {
        m22872a();
        if (TTSPlayerControl.getTTSState() != 1) {
            Message messageObtainMessage = this.f23876b.obtainMessage(101);
            messageObtainMessage.arg1 = i10;
            messageObtainMessage.obj = str;
            this.f23876b.sendMessageDelayed(messageObtainMessage, 1000L);
            return;
        }
        String str2 = f23872c;
        LogUtil.m37974e(str2, "playAudio() audio play true 1");
        try {
            TTSPlayerControl.stopVoiceTTSOutput();
            TTSPlayerControl.playAudio(str, new a(this));
            LogUtil.m37974e(str2, "playAudio() audio play true 2");
            if (this.f23876b.hasMessages(102)) {
                this.f23876b.removeMessages(102);
            }
            this.f23876b.sendEmptyMessageDelayed(102, BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static C5003a m22871f() {
        if (f23873d == null) {
            synchronized (f23874e) {
                try {
                    if (f23873d == null) {
                        f23873d = new C5003a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f23873d;
    }

    /* JADX INFO: renamed from: b */
    public void m22873b() {
        if (this.f23876b.hasMessages(101)) {
            this.f23876b.removeMessages(101);
        }
        if (this.f23876b.hasMessages(100)) {
            this.f23876b.removeMessages(100);
        }
        m22872a();
    }

    /* JADX INFO: renamed from: c */
    public void m22874c() {
        if (!TextUtils.isEmpty(C4929a.m22560i().m22568a().f23600t) && !TextUtils.isEmpty(C4929a.m22560i().m22568a().f23602u)) {
            m22868a(C4929a.m22560i().m22568a().f23602u, 3);
            LogUtil.m37974e(f23872c, "playContentWhenShowActivity() play audio");
        } else {
            if (TextUtils.isEmpty(C4929a.m22560i().m22568a().f23598s)) {
                return;
            }
            m22867a(C4929a.m22560i().m22568a().f23598s);
            LogUtil.m37974e(f23872c, "playContentWhenShowActivity() play text");
        }
    }

    /* JADX INFO: renamed from: d */
    public void m22875d() {
        if (!TextUtils.isEmpty(C4929a.m22560i().m22568a().f23572f) && !TextUtils.isEmpty(C4929a.m22560i().m22568a().f23574g)) {
            Message messageObtainMessage = this.f23876b.obtainMessage(101);
            messageObtainMessage.arg1 = 1;
            messageObtainMessage.obj = C4929a.m22560i().m22568a().f23574g;
            this.f23876b.sendMessageDelayed(messageObtainMessage, JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI);
            LogUtil.m37974e(f23872c, "playNaviStartContent() play audio");
            return;
        }
        if (TextUtils.isEmpty(C4929a.m22560i().m22568a().f23570e)) {
            return;
        }
        Message messageObtainMessage2 = this.f23876b.obtainMessage(100);
        messageObtainMessage2.obj = C4929a.m22560i().m22568a().f23570e;
        this.f23876b.sendMessageDelayed(messageObtainMessage2, JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI);
        LogUtil.m37974e(f23872c, "playNaviStartContent() play text");
    }

    /* JADX INFO: renamed from: a */
    public void m22872a() {
        LogUtil.m37974e(f23872c, "cancelPlayAudio");
        if (this.f23876b.hasMessages(102)) {
            this.f23876b.removeMessages(102);
        }
        TTSPlayerControl.cancelAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22867a(String str) {
        if (TTSPlayerControl.getTTSState() == 1) {
            TTSPlayerControl.playTTS(str, 0);
            return;
        }
        Message messageObtainMessage = this.f23876b.obtainMessage(100);
        messageObtainMessage.obj = str;
        this.f23876b.sendMessageDelayed(messageObtainMessage, 1000L);
    }
}
