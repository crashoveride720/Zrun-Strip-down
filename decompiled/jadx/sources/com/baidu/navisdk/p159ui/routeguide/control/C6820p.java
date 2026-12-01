package com.baidu.navisdk.p159ui.routeguide.control;

import android.app.Activity;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7080b;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.p */
/* JADX INFO: loaded from: classes3.dex */
public class C6820p {

    /* JADX INFO: renamed from: b */
    private static C6820p f32349b;

    /* JADX INFO: renamed from: c */
    private static Object f32350c = new Object();

    /* JADX INFO: renamed from: a */
    private int f32351a = 0;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.p$a */
    public class a implements Runnable {
        public a(C6820p c6820p) {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6823s.m34780f0().m34854a(C7080b.m37807g(C4662R.string.nsdk_string_rg_rp_build_fail), false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34718a() {
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo20001g();
        }
        if (this.f32351a == 1) {
            TTSPlayerControl.playXDTTSText(new C4621c.a("切换失败").m20725a("1319", "切换失败").m20727a(true).m20728a());
            this.f32351a = 0;
        } else {
            Activity activityM34220c = C6784b.m34169g0().m34220c();
            if (activityM34220c != null) {
                activityM34220c.runOnUiThread(new a(this));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    /* JADX INFO: renamed from: b */
    public void m34721b(int i10) {
        String str;
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo20018m0();
        }
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if (2 == voiceMode || 3 == voiceMode) {
            str = null;
        } else if (i10 == 1) {
            str = "已为您切换至主路";
        } else if (i10 == 2) {
            str = "已为您切换至辅路";
        } else if (i10 == 3) {
            str = "已为您切换至桥上";
        } else if (i10 == 4) {
            str = "已为您切换至桥下";
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (this.f32351a == 1) {
                TTSPlayerControl.playXDTTSText(new C4621c.a(str).m20725a("1319", str).m20727a(true).m20728a());
            } else {
                TTSPlayerControl.playTTS(str, 1);
            }
        }
        this.f32351a = 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m34720a(int i10, int i11) {
        this.f32351a = i11;
        return BNRouteGuider.getInstance().onlineChangeRoute(i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m34719a(int i10) {
        this.f32351a = 0;
        return BNRouteGuider.getInstance().onlineChangeRoute(i10);
    }

    /* JADX INFO: renamed from: b */
    public static C6820p m34717b() {
        if (f32349b == null) {
            synchronized (f32350c) {
                try {
                    if (f32349b == null) {
                        f32349b = new C6820p();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32349b;
    }
}
