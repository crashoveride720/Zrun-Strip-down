package com.baidu.p055ar;

import android.content.Context;
import android.content.IntentFilter;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera;
import com.baidu.p055ar.arplay.core.engine3d.ARPCamera;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.baidu.p055ar.vpas.VpasAR;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.baidu.ar.ls */
/* JADX INFO: loaded from: classes.dex */
public class C3307ls implements C3306lr.a, InterfaceC3310lv, C3313ly.a, InterfaceC3514w {

    /* JADX INFO: renamed from: EA */
    private VpasAR f15633EA;

    /* JADX INFO: renamed from: EB */
    private Timer f15634EB;

    /* JADX INFO: renamed from: EC */
    private boolean f15635EC;

    /* JADX INFO: renamed from: EE */
    private boolean f15637EE;

    /* JADX INFO: renamed from: EF */
    private float f15638EF;

    /* JADX INFO: renamed from: EH */
    private int f15640EH;

    /* JADX INFO: renamed from: EI */
    private float f15641EI;

    /* JADX INFO: renamed from: EK */
    private a f15643EK;

    /* JADX INFO: renamed from: EL */
    private long f15644EL;

    /* JADX INFO: renamed from: EM */
    private boolean f15645EM;

    /* JADX INFO: renamed from: EN */
    private long f15646EN;

    /* JADX INFO: renamed from: EQ */
    private C3308lt f15649EQ;

    /* JADX INFO: renamed from: ER */
    private boolean f15650ER;

    /* JADX INFO: renamed from: ES */
    private float[] f15651ES;

    /* JADX INFO: renamed from: ET */
    private float[] f15652ET;

    /* JADX INFO: renamed from: Es */
    private C3313ly f15653Es;

    /* JADX INFO: renamed from: Ez */
    private boolean f15654Ez;

    /* JADX INFO: renamed from: fk */
    private TimerTask f15655fk;
    private Context mContext;
    private float mScale;

    /* JADX INFO: renamed from: ED */
    private int f15636ED = 0;

    /* JADX INFO: renamed from: EG */
    private float[] f15639EG = new float[12];

    /* JADX INFO: renamed from: EJ */
    private float f15642EJ = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: EO */
    private int f15647EO = 0;

    /* JADX INFO: renamed from: EP */
    private C3306lr f15648EP = null;

    /* JADX INFO: renamed from: com.baidu.ar.ls$a */
    public static class a extends Handler {

        /* JADX INFO: renamed from: EV */
        WeakReference<C3307ls> f15657EV;

        public a(C3307ls c3307ls) {
            this.f15657EV = new WeakReference<>(c3307ls);
        }

        public void detach() {
            WeakReference<C3307ls> weakReference = this.f15657EV;
            if (weakReference != null) {
                weakReference.clear();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1 && this.f15657EV.get() != null) {
                this.f15657EV.get().m14623ab(12);
            }
        }
    }

    public C3307ls(Context context, VpasAR vpasAR, C3313ly c3313ly, C3308lt c3308lt) {
        this.mContext = context;
        this.f15633EA = vpasAR;
        this.f15653Es = c3313ly;
        this.f15649EQ = c3308lt;
        c3313ly.m14665a((C3313ly.a) this);
        if (this.f15643EK == null) {
            this.f15643EK = new a(this);
        }
        this.f15649EQ.m14657cv(ARConfig.getARKey());
        this.f15653Es.setUserID(new C3269kk(context).m14471hg().toString());
        this.f15653Es.m14666a((InterfaceC3514w) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ab */
    public void m14623ab(int i10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "vps_toast_gather");
        map.put("event_data", Integer.valueOf(i10));
        this.f15633EA.senMsg2Lua(map);
    }

    /* JADX INFO: renamed from: ac */
    private void m14624ac(int i10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "vps_cut_back_return");
        map.put("event_data", Integer.valueOf(i10));
        this.f15633EA.senMsg2Lua(map);
    }

    /* JADX INFO: renamed from: hW */
    private void m14632hW() {
        this.f15647EO = -1;
    }

    /* JADX INFO: renamed from: hX */
    private void m14633hX() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "vps_cut_back");
        this.f15633EA.senMsg2Lua(map);
    }

    /* JADX INFO: renamed from: hY */
    private void m14634hY() {
        C3313ly c3313ly = this.f15653Es;
        if (c3313ly != null) {
            c3313ly.resetVPSAlgo();
        }
    }

    /* JADX INFO: renamed from: ib */
    private void m14635ib() {
        if (this.f15645EM) {
            return;
        }
        if (this.f15648EP == null) {
            C3306lr c3306lr = new C3306lr();
            this.f15648EP = c3306lr;
            c3306lr.m14617a(this);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.mContext.registerReceiver(this.f15648EP, intentFilter);
        this.f15645EM = true;
    }

    /* JADX INFO: renamed from: ic */
    private void m14636ic() {
        C3306lr c3306lr;
        if (!this.f15645EM || (c3306lr = this.f15648EP) == null) {
            return;
        }
        c3306lr.removeAllCallback();
        this.mContext.unregisterReceiver(this.f15648EP);
        this.f15648EP = null;
        this.f15645EM = false;
    }

    /* JADX INFO: renamed from: id */
    private void m14637id() {
        if (this.f15654Ez) {
            this.f15636ED = 0;
            m14638ie();
            this.f15638EF = LlmConfig.TEMPERATURE_MIN;
            if (this.f15634EB == null) {
                this.f15634EB = new Timer();
            }
            if (this.f15655fk == null) {
                this.f15655fk = new TimerTask() { // from class: com.baidu.ar.ls.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        C3307ls.m14620a(C3307ls.this);
                        if (C3307ls.this.f15635EC) {
                            Log.e("time", "mTimerTask runner = " + C3307ls.this.f15636ED);
                            if (C3307ls.this.f15636ED != 10 && C3307ls.this.f15636ED != 20 && C3307ls.this.f15636ED != 30) {
                                if (C3307ls.this.f15636ED == 40) {
                                    C3307ls.this.m14623ab(4);
                                    C3307ls.this.f15635EC = false;
                                    C3307ls.this.m14638ie();
                                    return;
                                }
                                return;
                            }
                            int i10 = C3307ls.this.f15640EH;
                            C3307ls c3307ls = C3307ls.this;
                            if (i10 == 0) {
                                c3307ls.m14638ie();
                                return;
                            }
                            c3307ls.f15641EI = c3307ls.f15638EF / C3307ls.this.f15642EJ;
                            float f10 = C3307ls.this.f15641EI;
                            C3307ls c3307ls2 = C3307ls.this;
                            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                                c3307ls2.m14623ab(3);
                                return;
                            }
                            c3307ls2.m14623ab(2);
                            C3307ls.this.f15635EC = false;
                            C3307ls.this.m14638ie();
                        }
                    }
                };
            }
            this.f15634EB.schedule(this.f15655fk, 0L, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ie */
    public void m14638ie() {
        TimerTask timerTask = this.f15655fk;
        if (timerTask != null) {
            timerTask.cancel();
            this.f15655fk = null;
            this.f15634EB.cancel();
            this.f15634EB.purge();
            this.f15634EB = null;
        }
    }

    /* JADX INFO: renamed from: if */
    private void m14639if() {
        this.f15654Ez = false;
        m14646ia();
        m14638ie();
    }

    /* JADX INFO: renamed from: a */
    public void m14641a(C3316ma c3316ma) {
        this.f15640EH = c3316ma.m14677ih().isTracked() ? 0 : -1;
        int i10 = this.f15647EO;
        int i11 = this.f15640EH;
        if (i10 != i11) {
            if (i11 == 0) {
                this.f15650ER = true;
                StatisticApi.onEvent(StatisticConstants.VPS_SDKRECALL_SUCCESS);
                m14623ab(1);
                m14638ie();
            } else if (this.f15650ER) {
                m14623ab(5);
                m14637id();
            }
        }
        this.f15647EO = this.f15640EH;
        m14647l(c3316ma.m14677ih().m14685ii().getPose());
    }

    @Override // com.baidu.p055ar.C3306lr.a
    /* JADX INFO: renamed from: aa */
    public void mo14618aa(int i10) {
        if (i10 == 2) {
            m14623ab(6);
            a aVar = this.f15643EK;
            if (aVar != null) {
                aVar.removeMessages(1);
            }
        }
    }

    /* JADX INFO: renamed from: hV */
    public void m14644hV() {
        C3313ly c3313ly;
        float[] fArr;
        float[] fArr2;
        if (this.f15654Ez || (c3313ly = this.f15653Es) == null) {
            return;
        }
        this.f15654Ez = true;
        if (c3313ly.start()) {
            Log.e("VpasController", " algo system create success");
            if (this.f15653Es.addTrackingVPS("")) {
                Log.e("VpasController", " vps create success");
                this.f15635EC = true;
                m14637id();
                m14645hZ();
                if (this.f15637EE || (fArr = this.f15651ES) == null || (fArr2 = this.f15652ET) == null) {
                    return;
                }
                this.f15637EE = true;
                float f10 = this.mScale;
                Matrixf4x4 matrixf4x4 = new Matrixf4x4();
                Matrix.scaleM(matrixf4x4.getMatrix(), 0, f10, f10, f10);
                Matrixf4x4 matrixf4x5 = new Matrixf4x4();
                matrixf4x5.setMatrix(new float[]{fArr[0], fArr[3], fArr[6], LlmConfig.TEMPERATURE_MIN, fArr[1], fArr[4], fArr[7], LlmConfig.TEMPERATURE_MIN, fArr[2], fArr[5], fArr[8], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f});
                Matrixf4x4 matrixf4x6 = new Matrixf4x4();
                Matrix.translateM(matrixf4x6.getMatrix(), 0, fArr2[0], fArr2[1], fArr2[2]);
                Matrixf4x4 matrixf4x7 = new Matrixf4x4();
                Matrix.multiplyMM(matrixf4x7.getMatrix(), 0, matrixf4x5.getMatrix(), 0, matrixf4x4.getMatrix(), 0);
                Matrixf4x4 matrixf4x8 = new Matrixf4x4();
                Matrix.multiplyMM(matrixf4x8.getMatrix(), 0, matrixf4x6.getMatrix(), 0, matrixf4x7.getMatrix(), 0);
                HashMap<String, Object> map = new HashMap<>();
                map.put("event_name", "vps_get_rts");
                map.put("event_data", matrixf4x8);
                this.f15633EA.senMsg2Lua(map);
            }
        }
    }

    /* JADX INFO: renamed from: hZ */
    public void m14645hZ() {
        this.f15653Es.m14669hV();
    }

    /* JADX INFO: renamed from: ia */
    public void m14646ia() {
        this.f15653Es.m14670if();
    }

    /* JADX INFO: renamed from: l */
    public void m14647l(float[] fArr) {
        if (fArr == null || fArr.length < 12) {
            return;
        }
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        matrixf4x4.setMatrix(new float[]{fArr[0], fArr[3], fArr[6], LlmConfig.TEMPERATURE_MIN, fArr[1], fArr[4], fArr[7], LlmConfig.TEMPERATURE_MIN, fArr[2], fArr[5], fArr[8], LlmConfig.TEMPERATURE_MIN, fArr[9], fArr[10], fArr[11], 1.0f});
        Matrixf4x4 matrixf4x5 = new Matrixf4x4();
        matrixf4x5.setMatrix(new float[]{LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f});
        Matrixf4x4 matrixf4x6 = new Matrixf4x4();
        com.baidu.p055ar.arplay.representation.Matrix.multiplyMM(matrixf4x6.getMatrix(), 0, matrixf4x5.getMatrix(), 0, matrixf4x4.getMatrix(), 0);
        try {
            int i10 = ARPCamera.f14099a;
            ((IARPCamera) ARPCamera.class.getMethod("getDefaultCamera", null).invoke(ARPCamera.class, null)).setViewMatrix(matrixf4x6.getMatrix());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3310lv
    /* JADX INFO: renamed from: m */
    public void mo14648m(float[] fArr) {
        this.f15651ES = fArr;
    }

    @Override // com.baidu.p055ar.InterfaceC3310lv
    /* JADX INFO: renamed from: n */
    public void mo14649n(float[] fArr) {
        this.f15652ET = fArr;
    }

    @Override // com.baidu.p055ar.InterfaceC3310lv
    /* JADX INFO: renamed from: o */
    public void mo14650o(byte[] bArr) {
        a aVar;
        C3313ly c3313ly = this.f15653Es;
        if (c3313ly != null && bArr != null) {
            c3313ly.m14671r(bArr);
        }
        if (((System.currentTimeMillis() - this.f15644EL) / 1000) % 60 > 6 || (aVar = this.f15643EK) == null) {
            return;
        }
        aVar.removeMessages(1);
    }

    public void onLuaMessage(HashMap<String, Object> map) {
        if (map.containsKey("event_name")) {
            if (map.get("event_name").equals("vps_open_algorithm")) {
                m14644hV();
                return;
            }
            if (map.get("event_name").equals("vps_close_algorithm")) {
                m14639if();
            } else {
                if (!map.get("event_name").equals("vps_recreate_session") || this.f15649EQ == null || TextUtils.isEmpty(ARConfig.getARKey())) {
                    return;
                }
                this.f15649EQ.m14657cv(ARConfig.getARKey());
            }
        }
    }

    public void onPause() {
        m14636ic();
        this.f15646EN = System.currentTimeMillis();
        m14633hX();
        m14639if();
        m14632hW();
    }

    public void onResume() {
        m14635ib();
        m14634hY();
        m14645hZ();
        m14637id();
        if (this.f15646EN <= 0) {
            return;
        }
        m14624ac((Math.abs(System.currentTimeMillis() - this.f15646EN) / 1000) % 60 >= 30 ? 1 : 0);
    }

    @Override // com.baidu.p055ar.C3313ly.a
    /* JADX INFO: renamed from: p */
    public void mo14651p(byte[] bArr) {
        this.f15649EQ.m14658q(bArr);
        this.f15644EL = System.currentTimeMillis();
        a aVar = this.f15643EK;
        if (aVar != null) {
            aVar.sendEmptyMessageDelayed(1, 6000L);
        }
    }

    public void release() {
        C3313ly c3313ly = this.f15653Es;
        if (c3313ly != null) {
            c3313ly.releaseVPS();
        }
        a aVar = this.f15643EK;
        if (aVar != null) {
            aVar.detach();
            this.f15643EK = null;
        }
        this.f15637EE = false;
    }

    @Override // com.baidu.p055ar.InterfaceC3310lv
    /* JADX INFO: renamed from: f */
    public void mo14643f(float f10) {
        this.mScale = f10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m14620a(C3307ls c3307ls) {
        int i10 = c3307ls.f15636ED;
        c3307ls.f15636ED = i10 + 1;
        return i10;
    }

    @Override // com.baidu.p055ar.InterfaceC3514w
    /* JADX INFO: renamed from: a */
    public void mo14640a(int i10, Object obj) {
        if (i10 != 1) {
            if (i10 == 2) {
                m14623ab(11);
            }
        } else if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f15635EC) {
                this.f15642EJ += 1.0f;
                this.f15638EF += iIntValue;
            }
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3310lv
    /* JADX INFO: renamed from: a */
    public void mo14642a(boolean z10, String str) {
        C3313ly c3313ly = this.f15653Es;
        if (c3313ly != null) {
            c3313ly.setSession(str);
        }
        m14623ab(z10 ? 13 : 14);
    }
}
