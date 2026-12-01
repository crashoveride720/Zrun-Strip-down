package com.baidu.navisdk.p159ui.voice;

import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.voice.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7096a {

    /* JADX INFO: renamed from: a */
    public static C7096a f34597a = new C7096a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.voice.a$a */
    public class a extends HandlerC7426a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f34598a;

        public a(String str) {
            this.f34598a = str;
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.what;
            if (i10 == 3) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNVoiceAutoDownload", "taskId download failed!");
                }
            } else {
                if (i10 != 4) {
                    return;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNVoiceAutoDownload", "taskId download success!");
                }
                C7096a.this.m37876b(this.f34598a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m37876b(String str) {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNVoiceAutoDownload", "handleVoiceDownloadSuccess" + str);
        }
        if (!str.equals(C5044f.m23195c().f24119c.f24273U) || (voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o()) == null) {
            return;
        }
        voiceInterfaceImplProxyM21165o.setLowPerfVoicePath(voiceInterfaceImplProxyM21165o.getVoiceSetPath(str, true));
    }

    /* JADX INFO: renamed from: c */
    private boolean m37877c(String str) {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        boolean zIsTaskDownloadFinish = voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.isTaskDownloadFinish(str) : false;
        boolean zM38018e = C7257c0.m38018e(C4665a.m20958c().m20959a());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNVoiceAutoDownload", "isSatisfy isExist" + zIsTaskDownloadFinish + ", isWifiConnected = " + zM38018e);
        }
        return !zIsTaskDownloadFinish && zM38018e;
    }

    /* JADX INFO: renamed from: d */
    private void m37878d(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNVoiceAutoDownload", "startDownload() ID = " + str);
        }
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o != null) {
            voiceInterfaceImplProxyM21165o.registDownloadCallback(new a(str));
            voiceInterfaceImplProxyM21165o.downloadVoice(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m37879a(String str) {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o == null) {
            return false;
        }
        String currentVoice = voiceInterfaceImplProxyM21165o.getCurrentVoice();
        boolean zIsTaskDownloadFinish = voiceInterfaceImplProxyM21165o.isTaskDownloadFinish(str);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNVoiceAutoDownload", "getVoiceName， ttsId=" + currentVoice + ", isExist=" + zIsTaskDownloadFinish);
        }
        if (!zIsTaskDownloadFinish) {
            m37874a();
        }
        if (currentVoice != null && !"putonghua99".equals(currentVoice)) {
            return false;
        }
        int iM23101a = C5032a.m23099b().m23101a("device_perf_level", -1);
        int i10 = C5044f.m23195c().f24119c.f24274V;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNVoiceAutoDownload", "checkAndDownload()" + str + ", level=" + iM23101a + ",maxLevel=" + i10);
        }
        if (iM23101a == -1 || iM23101a > i10 || TextUtils.isEmpty(str)) {
            m37874a();
            return false;
        }
        if (zIsTaskDownloadFinish) {
            m37876b(str);
            return true;
        }
        boolean zM37877c = m37877c(str);
        if (zM37877c) {
            m37878d(str);
        }
        return zM37877c;
    }

    /* JADX INFO: renamed from: a */
    private void m37874a() {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o != null) {
            voiceInterfaceImplProxyM21165o.setLowPerfVoicePath("");
        }
    }
}
