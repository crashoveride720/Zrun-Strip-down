package com.baidu.platform.comapi.walknavi.p186g.p187i;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.npc.ArBridge;
import com.baidu.p055ar.npc.BaiduArView;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p189f.InterfaceC7723a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p193i.C7733a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7740a;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7719c implements ArBridge.MessageHandler {

    /* JADX INFO: renamed from: a */
    private Context f37458a;

    /* JADX INFO: renamed from: b */
    private BaiduArView f37459b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7723a f37460c;

    /* JADX INFO: renamed from: d */
    private boolean f37461d = false;

    /* JADX INFO: renamed from: e */
    private boolean f37462e = false;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.c$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(200L);
                C7733a.m41397b().m41398a();
            } catch (Exception e10) {
                C7740a.m41416a("statistic exception when destroy: " + e10.getMessage());
            }
        }
    }

    public C7719c(Context context, InterfaceC7723a interfaceC7723a) {
        this.f37458a = context.getApplicationContext();
        this.f37460c = interfaceC7723a;
    }

    /* JADX INFO: renamed from: a */
    public void m41308a(float f10) {
        C7740a.m41416a("setFrustum, mIsPaused=" + this.f37461d + ", mInitCompleted=" + this.f37462e);
        if (this.f37461d || !this.f37462e) {
            return;
        }
        float width = (m41311b().getWidth() == 0 || m41311b().getHeight() == 0) ? LlmConfig.TEMPERATURE_MIN : m41311b().getWidth() / m41311b().getHeight();
        C7740a.m41416a("setFrustum, aspect=" + width);
        ArBridge.getInstance().setFrustum(f10, width);
    }

    /* JADX INFO: renamed from: b */
    public BaiduArView m41311b() {
        if (this.f37459b == null) {
            this.f37459b = new BaiduArView(this.f37458a);
        }
        return this.f37459b;
    }

    /* JADX INFO: renamed from: c */
    public void m41312c() {
        C7740a.m41416a("pause");
        this.f37461d = true;
        BaiduArView baiduArView = this.f37459b;
        if (baiduArView != null) {
            baiduArView.onPause();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m41313d() {
        C7740a.m41416a("pauseByUser");
        this.f37461d = true;
        ArBridge.getInstance().onPauseByUser();
    }

    /* JADX INFO: renamed from: e */
    public void m41314e() {
        C7740a.m41416a("resume");
        this.f37461d = false;
        BaiduArView baiduArView = this.f37459b;
        if (baiduArView != null) {
            baiduArView.onResume();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m41315f() {
        C7740a.m41416a("resumeByUser");
        this.f37461d = false;
        ArBridge.getInstance().onResumeByUser();
    }

    @Override // com.baidu.ar.npc.ArBridge.MessageHandler
    public void handleMessage(int i10, int i11, HashMap<String, Object> map) {
        C7740a.m41416a("aMessageType = " + i10 + ", aParams = " + map);
        InterfaceC7723a interfaceC7723a = this.f37460c;
        if (interfaceC7723a == null) {
            C7740a.m41416a("ARCallback is null");
            return;
        }
        if (i10 == 9) {
            if (map != null) {
                try {
                    if (Integer.parseInt(String.valueOf(map.get("succeeded"))) == 1) {
                        this.f37462e = true;
                    }
                } catch (Exception e10) {
                    C7740a.m41416a("MSG_CASE_INIT_COMPLETED error: " + e10.getMessage());
                }
            }
            this.f37460c.mo41239a(1, map);
            return;
        }
        if (i10 == 1001) {
            interfaceC7723a.mo41239a(4, map);
            return;
        }
        if (i10 == 1003) {
            interfaceC7723a.mo41239a(5, map);
            return;
        }
        if (i10 == 1005) {
            interfaceC7723a.mo41239a(6, map);
            return;
        }
        if (i10 == 1007) {
            interfaceC7723a.mo41239a(7, map);
            return;
        }
        if (i10 != 1901) {
            return;
        }
        if ("animation_end".equalsIgnoreCase(map.get("action_type").toString())) {
            this.f37460c.mo41239a(2, map);
        } else if ("click".equalsIgnoreCase(map.get("action_type").toString())) {
            this.f37460c.mo41239a(3, map);
        } else if ("animation_failed".equalsIgnoreCase(map.get("action_type").toString())) {
            this.f37460c.mo41239a(8, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41310a(String str, String str2) {
        C7740a.m41416a("runScript, mIsPaused=" + this.f37461d + ", mInitCompleted=" + this.f37462e);
        if (this.f37461d || !this.f37462e) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C7740a.m41416a("lua is null");
            return;
        }
        C7740a.m41416a("runScript, lua: " + str);
        ArBridge.getInstance().sendLuaScriptToEngine(str.replace("dfk7fghdsf7d33e", str2));
    }

    /* JADX INFO: renamed from: a */
    public void m41309a(float f10, float f11, float f12, String str) {
        C7740a.m41416a("setEuler, mIsPaused=" + this.f37461d + ", mInitCompleted=" + this.f37462e);
        if (this.f37461d || !this.f37462e) {
            return;
        }
        ArBridge.getInstance().setEuler(f10, f11, f12, str);
    }

    /* JADX INFO: renamed from: a */
    public void m41307a() {
        C7740a.m41416a("destroy");
        this.f37461d = true;
        BaiduArView baiduArView = this.f37459b;
        if (baiduArView != null) {
            baiduArView.onPause();
        }
        ArBridge.getInstance().removeMessageHandeler(this);
        ArBridge.getInstance().destroyCase();
        C7733a.m41397b().m41399a("end_ar");
        new Thread(new a()).start();
    }
}
