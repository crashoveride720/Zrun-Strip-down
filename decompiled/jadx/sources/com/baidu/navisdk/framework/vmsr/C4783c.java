package com.baidu.navisdk.framework.vmsr;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4783c extends AbstractC4784d {

    /* JADX INFO: renamed from: j0 */
    private volatile boolean f22523j0;

    /* JADX INFO: renamed from: k0 */
    private volatile boolean f22524k0;

    /* JADX INFO: renamed from: l0 */
    private SensorManager f22525l0;

    /* JADX INFO: renamed from: m0 */
    private SensorEventListener f22526m0;

    /* JADX INFO: renamed from: n0 */
    private Timer f22527n0;

    /* JADX INFO: renamed from: o0 */
    private TimerTask f22528o0;

    /* JADX INFO: renamed from: p0 */
    private int f22529p0;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.c$a */
    public class a implements SensorEventListener {
        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            int type = sensorEvent.sensor.getType();
            if (type == 1) {
                C4783c c4783c = C4783c.this;
                float[] fArr = sensorEvent.values;
                c4783c.f22557Z = fArr[0] / (-9.81f);
                c4783c.f22559a0 = fArr[1] / (-9.81f);
                c4783c.f22561b0 = fArr[2] / (-9.81f);
                return;
            }
            if (type != 9) {
                if (type != 15) {
                    return;
                }
                float[] fArr2 = C4783c.this.f22555X;
                float[] fArr3 = sensorEvent.values;
                fArr2[0] = fArr3[0];
                fArr2[1] = fArr3[1];
                fArr2[2] = fArr3[2];
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C4783c c4783c2 = C4783c.this;
            if (jElapsedRealtime - c4783c2.f22542K > 200) {
                c4783c2.f22542K = jElapsedRealtime;
                c4783c2.f22543L[0] = (int) Math.floor(Math.toDegrees(Math.acos(sensorEvent.values[0] / 9.81f)));
                C4783c.this.f22543L[1] = (int) Math.floor(Math.toDegrees(Math.acos(sensorEvent.values[1] / 9.81f)));
                C4783c.this.f22543L[2] = (int) Math.floor(Math.toDegrees(Math.acos(sensorEvent.values[2] / 9.81f)));
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "monitorAngle angleX:" + C4783c.this.f22543L[0] + ", angleY:" + C4783c.this.f22543L[1] + ", angleZ:" + C4783c.this.f22543L[2]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.c$b */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C4783c.this.m21528F();
        }
    }

    public C4783c(Context context) {
        super(context);
        this.f22523j0 = false;
        this.f22524k0 = false;
        this.f22526m0 = new a();
        this.f22527n0 = null;
        this.f22528o0 = null;
        this.f22529p0 = 0;
        this.f22525l0 = (SensorManager) context.getSystemService(C11807bt.f67045ac);
    }

    /* JADX INFO: renamed from: A */
    private void m21523A() {
        if (LogUtil.LOGGABLE) {
            AbstractC4784d.m21553a(this.f22553V, "Aux_" + Math.round(m21568f()) + JNISearchConst.LAYER_ID_DIVIDER, 100);
        }
        if (m21570h()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "Aux isOnInterruptTime");
                return;
            }
            return;
        }
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (!m21560b()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "Aux predict angle change over max value");
                LogUtil.m37974e("Vmsr", "Aux mStartPoseDiff angleX:" + this.f22545N[0] + ", angleY:" + this.f22545N[1] + ", angleZ:" + this.f22545N[2]);
            }
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21585a(4);
                interfaceC4793m.mo21587a(0, "aux pose diff over max value");
            }
            m21534L();
        }
        int iM21541y = m21541y();
        int iM21555a = m21555a(iM21541y);
        m21566e(iM21555a);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "Auxiliary stop:" + this.f22536E + WatchConstant.FAT_FS_ROOT + this.f22535D + WatchConstant.FAT_FS_ROOT + this.f22537F);
            StringBuilder sb2 = new StringBuilder("Auxiliary curModel:");
            sb2.append(this.f22592z);
            sb2.append(WatchConstant.FAT_FS_ROOT);
            sb2.append(this.f22591y);
            LogUtil.m37974e("Vmsr", sb2.toString());
        }
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21585a(iM21555a);
        }
        if (!m21550v()) {
            this.f22523j0 = false;
            this.f22583q++;
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21588a(6, this.f22591y + "", null, null);
            }
            m21534L();
            m21526D();
            mo21546p();
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "auxiliary result : " + iM21541y + ", speed:" + m21568f());
            LogUtil.m37974e("Vmsr", "auxiliary result : " + iM21541y + ", isStop:" + C4800t.m21667d(m21568f()));
        }
        m21556a(iM21541y, 1.0f);
    }

    /* JADX INFO: renamed from: B */
    private void m21524B() {
        float[][] fArr;
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        boolean zM21570h = m21570h();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux handleAutoTrainData onTouchMode:" + zM21570h);
        }
        if (zM21570h) {
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21588a(1, null, "3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                interfaceC4793m.mo21587a(0, "onTouchMode");
            }
            m21536N();
            return;
        }
        if (!m21564d()) {
            m21576n();
            this.f22581o++;
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21588a(1, null, "3", "1");
                interfaceC4793m.mo21587a(0, "aux pose diff too large : " + this.f22581o);
            }
            m21536N();
            return;
        }
        if (!m21563c(3)) {
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21588a(1, null, "3", "4");
                interfaceC4793m.mo21587a(0, "aux speed not 3 zero");
            }
            m21536N();
            return;
        }
        if (!m21562c()) {
            this.f22581o++;
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21588a(1, null, "3", "3");
                interfaceC4793m.mo21587a(0, "aux Stop Data too large : " + this.f22581o);
            }
            m21536N();
            return;
        }
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21588a(1, null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        }
        if (LogUtil.LOGGABLE) {
            AbstractC4784d.m21553a(this.f22553V, "Aux_Train_" + Math.round(m21568f()) + JNISearchConst.LAYER_ID_DIVIDER, 300);
        }
        int i10 = 0;
        while (true) {
            fArr = this.f22553V;
            if (i10 >= 100) {
                break;
            }
            System.arraycopy(fArr[i10 + 100], 0, fArr[i10], 0, 2);
            i10++;
        }
        C4782b.m21521c(fArr, 300, 3);
        this.f22554W[0] = C4782b.m21522d(this.f22553V, 300, 0);
        this.f22554W[1] = C4782b.m21522d(this.f22553V, 300, 1);
        this.f22554W[2] = C4782b.m21522d(this.f22553V, 300, 2);
        this.f22556Y[0] = C4782b.m21520b(this.f22553V, 300, 0);
        this.f22556Y[1] = C4782b.m21520b(this.f22553V, 300, 1);
        this.f22556Y[2] = C4782b.m21520b(this.f22553V, 300, 2);
        int[] iArr = this.f22546O;
        int[] iArr2 = this.f22544M;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        iArr[2] = iArr2[2];
        this.f22523j0 = true;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux mStopGyroscope:" + this.f22554W[0] + SystemInfoUtil.COMMA + this.f22554W[1] + SystemInfoUtil.COMMA + this.f22554W[2]);
            LogUtil.m37974e("Vmsr", "aux mStopStandardDiviation:" + this.f22556Y[0] + SystemInfoUtil.COMMA + this.f22556Y[1] + SystemInfoUtil.COMMA + this.f22556Y[0]);
            LogUtil.m37974e("Vmsr", "aux ready:");
        }
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21587a(0, "aux mStopGyroscope = " + this.f22554W[0] + SystemInfoUtil.COMMA + this.f22554W[1] + SystemInfoUtil.COMMA + this.f22554W[2]);
            interfaceC4793m.mo21587a(0, "aux div = " + this.f22556Y[0] + SystemInfoUtil.COMMA + this.f22556Y[1] + SystemInfoUtil.COMMA + this.f22556Y[2]);
        }
        float[] fArr2 = this.f22554W;
        fArr2[0] = Math.max(this.f22558a, fArr2[0]);
        float[] fArr3 = this.f22554W;
        fArr3[1] = Math.max(this.f22558a, fArr3[1]);
        float[] fArr4 = this.f22554W;
        fArr4[2] = Math.max(this.f22558a, fArr4[2]);
        float[] fArr5 = this.f22556Y;
        fArr5[0] = Math.max(0.001f, fArr5[0]);
        float[] fArr6 = this.f22556Y;
        fArr6[1] = Math.max(0.001f, fArr6[1]);
        float[] fArr7 = this.f22556Y;
        fArr7[2] = Math.max(0.001f, fArr7[2]);
        m21538a(this.f22554W, this.f22556Y, this.f22546O);
        mo21548r();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux auto train end:");
        }
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21591b(3);
        }
        if (this.f22547P) {
            m21532J();
        } else {
            m21536N();
        }
    }

    /* JADX INFO: renamed from: C */
    private boolean m21525C() throws Throwable {
        if (this.f22552U == null) {
            this.f22552U = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, 300, 4);
        }
        if (this.f22553V == null) {
            this.f22553V = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, 300, 3);
        }
        try {
            String strM38317d = C7294v.m38317d(m21542z());
            if (!TextUtils.isEmpty(strM38317d)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "cacheStr:" + strM38317d);
                }
                JSONObject jSONObject = new JSONObject(strM38317d);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("gyroscope");
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    this.f22554W[i10] = Float.valueOf(jSONArrayOptJSONArray.optString(i10)).floatValue();
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdiviation");
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    this.f22556Y[i11] = Float.valueOf(jSONArrayOptJSONArray2.optString(i11)).floatValue();
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("angle");
                int length3 = jSONArrayOptJSONArray3.length();
                for (int i12 = 0; i12 < length3; i12++) {
                    this.f22546O[i12] = jSONArrayOptJSONArray3.optInt(i12);
                }
                return true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    private void m21526D() {
        this.f22523j0 = false;
        m21536N();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux invalidSys");
        }
        try {
            C7294v.m38312a(m21542z());
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("aux invalidSys", e10);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private void m21527E() {
        if (this.f22529p0 == 300) {
            this.f22529p0 = 0;
            this.f22563c0 = LlmConfig.TEMPERATURE_MIN;
            m21524B();
        } else {
            m21572j();
            m21540g(this.f22529p0);
            m21539f(this.f22529p0);
            this.f22529p0++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m21528F() {
        if (this.f22548Q) {
            m21527E();
        } else {
            m21529G();
        }
    }

    /* JADX INFO: renamed from: G */
    private void m21529G() {
        if (this.f22529p0 > 100) {
            this.f22529p0 = 0;
            this.f22563c0 = LlmConfig.TEMPERATURE_MIN;
        }
        if (this.f22529p0 == 100) {
            this.f22529p0 = 0;
            this.f22563c0 = LlmConfig.TEMPERATURE_MIN;
            m21523A();
        } else {
            m21572j();
            m21540g(this.f22529p0);
            m21539f(this.f22529p0);
            this.f22529p0++;
        }
    }

    /* JADX INFO: renamed from: H */
    private void m21530H() {
        if (this.f22524k0) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux registerSensor");
        }
        try {
            this.f22524k0 = true;
            this.f22525l0.registerListener(this.f22526m0, this.f22525l0.getDefaultSensor(1), 0, C4796p.m21649d().m38199a());
            this.f22525l0.registerListener(this.f22526m0, this.f22525l0.getDefaultSensor(15), 0, C4796p.m21649d().m38199a());
            this.f22525l0.registerListener(this.f22526m0, this.f22525l0.getDefaultSensor(9), 3, C4796p.m21649d().m38199a());
            m21533K();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("registerSensor", e10);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private void m21531I() {
        if (this.f22581o >= 20 || this.f22580n >= 5) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "aux model train mStopSampleFailTimes:" + this.f22581o);
                LogUtil.m37974e("Vmsr", "aux model train mModelTrainTimes:" + this.f22580n);
            }
            mo21548r();
            m21534L();
            m21526D();
            return;
        }
        boolean zM21570h = m21570h();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux mAutoTrainRunnable onTouchMode: " + zM21570h);
        }
        if (zM21570h) {
            return;
        }
        if (this.f22524k0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "aux mAutoTrainRunnable hasRegisterSensor: " + this.f22524k0);
                return;
            }
            return;
        }
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (m21563c(2)) {
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21588a(1, null, "1", null);
            }
            m21530H();
        }
    }

    /* JADX INFO: renamed from: J */
    private void m21532J() {
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (!this.f22523j0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "aux startPredictInner return not ready");
            }
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21585a(1);
                return;
            }
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux startPredictInner");
        }
        m21530H();
        m21576n();
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21591b(22);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m21533K() {
        Timer timer = this.f22527n0;
        if (timer != null) {
            timer.cancel();
        }
        this.f22527n0 = new Timer("BNav_AuxiliaryRecognizeSys");
        b bVar = new b();
        this.f22528o0 = bVar;
        this.f22527n0.schedule(bVar, 1000L, 10L);
    }

    /* JADX INFO: renamed from: L */
    private void m21534L() {
        m21536N();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux stopPredict");
        }
    }

    /* JADX INFO: renamed from: M */
    private void m21535M() {
        Timer timer = this.f22527n0;
        if (timer != null) {
            try {
                timer.cancel();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f22527n0 = null;
        }
    }

    /* JADX INFO: renamed from: N */
    private void m21536N() {
        if (this.f22524k0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "aux unRegisterSensor");
            }
            m21535M();
            this.f22524k0 = false;
            this.f22525l0.unregisterListener(this.f22526m0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21538a(float[] fArr, float[] fArr2, int[] iArr) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int length = fArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                jSONArray.put(i10, String.valueOf(fArr[i10]));
            }
            jSONObject.put("gyroscope", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            int length2 = fArr2.length;
            for (int i11 = 0; i11 < length2; i11++) {
                jSONArray2.put(i11, String.valueOf(fArr2[i11]));
            }
            jSONObject.put("sdiviation", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            int length3 = iArr.length;
            for (int i12 = 0; i12 < length3; i12++) {
                jSONArray3.put(i12, iArr[i12]);
            }
            jSONObject.put("angle", jSONArray3);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("storeData", e10);
            }
        }
        C7294v.m38314b(m21542z(), jSONObject.toString());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "storeData");
        }
    }

    /* JADX INFO: renamed from: f */
    private void m21539f(int i10) {
        float[] fArr = this.f22552U[i10];
        float f10 = this.f22563c0;
        fArr[0] = f10;
        fArr[1] = this.f22557Z;
        fArr[2] = this.f22559a0;
        fArr[3] = this.f22561b0;
        this.f22563c0 = f10 + 0.01f;
    }

    /* JADX INFO: renamed from: g */
    private void m21540g(int i10) {
        float[] fArr = this.f22553V[i10];
        float[] fArr2 = this.f22555X;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
    }

    /* JADX INFO: renamed from: y */
    private int m21541y() {
        C4782b.m21521c(this.f22553V, 100, 3);
        float fM21522d = C4782b.m21522d(this.f22553V, 100, 0);
        float fM21522d2 = C4782b.m21522d(this.f22553V, 100, 1);
        float fM21522d3 = C4782b.m21522d(this.f22553V, 100, 2);
        float[] fArr = this.f22554W;
        float f10 = fM21522d / fArr[0];
        float f11 = fM21522d2 / fArr[1];
        float f12 = fM21522d3 / fArr[2];
        int i10 = (f10 > 2.0f || f11 > 2.0f || f12 > 2.0f) ? 8 : 32;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux calcResult maxValue, x:" + fM21522d + ", y:" + fM21522d2 + ", z:" + fM21522d3);
            LogUtil.m37974e("Vmsr", "aux calcResult factor, x:" + f10 + ", y:" + f11 + ", z:" + f12 + ", max:" + Math.max(f10, Math.max(f11, f12)));
            InterfaceC4793m interfaceC4793m = this.f22569f0;
            if (interfaceC4793m != null && i10 == 32 && !C4800t.m21667d(m21568f())) {
                interfaceC4793m.mo21587a(0, "aux stop err F=" + String.format("%.2f", Float.valueOf(f10)) + " , " + String.format("%.2f", Float.valueOf(f11)) + " , " + String.format("%.2f", Float.valueOf(f12)));
                StringBuilder sb2 = new StringBuilder("aux cm : ");
                sb2.append(this.f22592z);
                sb2.append(WatchConstant.FAT_FS_ROOT);
                sb2.append(this.f22591y);
                interfaceC4793m.mo21587a(0, sb2.toString());
                return i10;
            }
            if (interfaceC4793m != null && i10 == 8 && C4800t.m21667d(m21568f())) {
                interfaceC4793m.mo21587a(0, "aux move err F=" + String.format("%.2f", Float.valueOf(f10)) + " , " + String.format("%.2f", Float.valueOf(f11)) + " , " + String.format("%.2f", Float.valueOf(f12)));
                StringBuilder sb3 = new StringBuilder("aux cm : ");
                sb3.append(this.f22592z);
                sb3.append(WatchConstant.FAT_FS_ROOT);
                sb3.append(this.f22591y);
                interfaceC4793m.mo21587a(0, sb3.toString());
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: z */
    private String m21542z() {
        return this.f22567e0.getFilesDir().getPath() + "/vmsr/config_aux.png";
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: o */
    public boolean mo21545o() throws Throwable {
        super.mo21545o();
        boolean zM21525C = m21525C();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux start ret:" + zM21525C);
        }
        if (zM21525C) {
            this.f22523j0 = true;
        } else {
            mo21546p();
        }
        return true;
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: p */
    public void mo21546p() {
        super.mo21546p();
        m21576n();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux startAutoTrain");
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: q */
    public void mo21547q() {
        super.mo21547q();
        m21532J();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux startPredict");
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: r */
    public void mo21548r() {
        super.mo21548r();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux stopAutoTrain");
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: s */
    public void mo21549s() {
        super.mo21549s();
        if (this.f22523j0) {
            m21534L();
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m21550v() {
        if (this.f22565d0) {
            return true;
        }
        if (this.f22591y <= 50) {
            return this.f22592z < 10;
        }
        if (this.f22532A <= 0.2d) {
            return true;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "checkSuccessRate fail:" + this.f22532A);
            LogUtil.m37974e("Vmsr", "Auxiliary stop:" + this.f22536E + WatchConstant.FAT_FS_ROOT + this.f22535D);
            LogUtil.m37974e("Vmsr", "Auxiliary curModel:" + this.f22592z + WatchConstant.FAT_FS_ROOT + this.f22591y);
        }
        try {
            InterfaceC4793m interfaceC4793m = this.f22569f0;
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21591b(20);
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("checkSuccessRate error", e10);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public boolean m21551w() {
        String[] strArr = this.f22578l;
        if (strArr == null || strArr.length == 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "mBlackList is Empty");
            }
            return false;
        }
        String strM21554u = AbstractC4784d.m21554u();
        if (TextUtils.isEmpty(strM21554u)) {
            return false;
        }
        for (String str : this.f22578l) {
            if (strM21554u.contains(str)) {
                if (!LogUtil.LOGGABLE) {
                    return true;
                }
                LogUtil.m37974e("Vmsr", "isInBlackList mb: " + str);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public boolean m21552x() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "aux stop");
        }
        mo21549s();
        mo21548r();
        return true;
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4792l
    /* JADX INFO: renamed from: a */
    public boolean mo21544a() {
        return this.f22523j0;
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: a */
    public void mo21543a(float f10, float f11, int i10) {
        super.mo21543a(f10, f11, i10);
        if (this.f22548Q && m21563c(2)) {
            m21531I();
        }
    }
}
