package com.baidu.navisdk.util.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.artillery.wechat.model.ResultKt;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.motorbike.preferences.C5114a;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.debug.BNDebugUtils;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.nplatform.comjni.engine.JNIEngine;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class DebugReceiver extends BroadcastReceiver {
    /* JADX INFO: renamed from: a */
    private boolean m37972a(String str) {
        try {
            Integer.valueOf(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        LogUtil.m37973d("DebugReceiver", "action=" + action);
        if ("com.baidu.BaiduMap.VMsgDispatcher".equals(action)) {
            String stringExtra = intent.getStringExtra("msgId");
            String stringExtra2 = intent.getStringExtra("arg1");
            String stringExtra3 = intent.getStringExtra("arg2");
            if (m37972a(stringExtra) && m37972a(stringExtra2) && m37972a(stringExtra3)) {
                C7439b.m39154a(Integer.valueOf(stringExtra).intValue(), Integer.valueOf(stringExtra2).intValue(), Integer.valueOf(stringExtra3).intValue());
                TipTool.onCreateToastDialog(context, "msgId=" + stringExtra + ", arg1=" + stringExtra2 + ", arg2=" + stringExtra3);
                return;
            }
            return;
        }
        if ("com.baidu.BaiduMap.LogSwitcher".equals(action)) {
            String stringExtra4 = intent.getStringExtra("javaLog");
            if (SpeechSynthesizer.PARAM_OPEN_UPLOG.equals(stringExtra4) || SpeechSynthesizer.PARAM_CLOSE_UPLOG.equals(stringExtra4)) {
                LogUtil.setLoggable(Boolean.valueOf(stringExtra4).booleanValue());
                EnumC7268i.m38103b(Boolean.valueOf(stringExtra4).booleanValue());
                BNSettingManager.setShowJavaLog(LogUtil.LOGGABLE);
                if (LogUtil.LOGGABLE) {
                    TipTool.onCreateToastDialog(context, "Java日志开关已打开");
                } else {
                    TipTool.onCreateToastDialog(context, "Java日志开关已关闭");
                }
            }
            String stringExtra5 = intent.getStringExtra("nativeLog");
            if (SpeechSynthesizer.PARAM_OPEN_UPLOG.equals(stringExtra5) || SpeechSynthesizer.PARAM_CLOSE_UPLOG.equals(stringExtra5)) {
                boolean zBooleanValue = Boolean.valueOf(stringExtra5).booleanValue();
                JNIEngine.setOpenLog(zBooleanValue);
                BNSettingManager.setShowNativeLog(zBooleanValue);
                if (zBooleanValue) {
                    TipTool.onCreateToastDialog(context, "Native日志开关已打开");
                    return;
                } else {
                    TipTool.onCreateToastDialog(context, "Native日志开关已关闭");
                    return;
                }
            }
            return;
        }
        if ("com.baidu.BaiduMap.VdrLocation".equals(action)) {
            String stringExtra6 = intent.getStringExtra("command");
            String stringExtra7 = intent.getStringExtra("roadType");
            if ("1".equals(stringExtra6)) {
                if (C4666b.m21018a(C5367a.m25742a(Integer.parseInt(stringExtra7)))) {
                    return;
                }
                JNIGuidanceControl.getInstance().setStartVDRFailed();
                return;
            } else {
                if ("0".equals(stringExtra6)) {
                    C4666b.m21075j0();
                    return;
                }
                return;
            }
        }
        if ("com.baidu.BaiduMap.PlayTTS".equals(action)) {
            TTSPlayerControl.playTTS(intent.getStringExtra("speech"), Integer.valueOf(intent.getStringExtra("preempt")).intValue());
            return;
        }
        if ("com.baidu.BaiduMap.EngMode".equals(action)) {
            BNDebugUtils.checkFactoryMode(intent.getStringExtra("type"));
            return;
        }
        if ("com.baidu.BaiduMap.UI".equals(action)) {
            intent.getStringExtra("viewType");
            return;
        }
        if ("com.baidu.BaiduMap.LocationShare".equals(action)) {
            String stringExtra8 = intent.getStringExtra("type");
            InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
            if (interfaceC4706aM21159i != null) {
                if ("0".equals(stringExtra8)) {
                    interfaceC4706aM21159i.m21234c();
                    return;
                }
                if (SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(stringExtra8)) {
                    interfaceC4706aM21159i.m21244m();
                    return;
                }
                if ("7".equals(stringExtra8)) {
                    interfaceC4706aM21159i.m21240i();
                    return;
                }
                if (ResultKt.QUERY_DEVICE_TYPE.equals(stringExtra8)) {
                    interfaceC4706aM21159i.m21236e();
                    return;
                } else if ("9".equals(stringExtra8)) {
                    interfaceC4706aM21159i.m21235d();
                    return;
                } else {
                    if ("10".equals(stringExtra8)) {
                        interfaceC4706aM21159i.m21233b();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (!"com.baidu.BaiduMap.setting".equals(action)) {
            if ("com.baidu.BaiduMap.resetSP".equals(action)) {
                String stringExtra9 = intent.getStringExtra("op");
                String stringExtra10 = intent.getStringExtra("keyS");
                if (TextUtils.equals("removeAll", stringExtra9)) {
                    C7269i0.m38129a(context).m38133a().edit().clear().commit();
                    return;
                }
                BNSettingManager.removeKey(stringExtra10);
                C5114a.m23500p0().m23552c(stringExtra10);
                C5352a.m25551m0().m25600c(stringExtra10);
                return;
            }
            return;
        }
        String stringExtra11 = intent.getStringExtra("keyS");
        if (TextUtils.isEmpty(stringExtra11)) {
            return;
        }
        if (intent.hasExtra("valB")) {
            BNSettingManager.putBoolean(stringExtra11, intent.getBooleanExtra("valB", false));
        }
        if (intent.hasExtra("valS")) {
            BNSettingManager.putString(stringExtra11, intent.getStringExtra("valS"));
        }
        if (intent.hasExtra("valI")) {
            BNSettingManager.putInt(stringExtra11, intent.getIntExtra("valI", -999));
        }
        if (intent.hasExtra("valL")) {
            BNSettingManager.putLong(stringExtra11, intent.getLongExtra("valL", 0L));
        }
        if (intent.hasExtra("valF")) {
            BNSettingManager.putFloat(stringExtra11, intent.getFloatExtra("valF", LlmConfig.TEMPERATURE_MIN));
        }
    }
}
