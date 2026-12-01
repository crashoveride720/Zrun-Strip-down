package com.baidu.navisdk.framework.vmsr;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.process.InterfaceC11895a;
import com.umeng.ccg.C11902a;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Array;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.n */
/* JADX INFO: loaded from: classes2.dex */
public class C4794n extends AbstractC4784d {

    /* JADX INFO: renamed from: A0 */
    private C4795o f22623A0;

    /* JADX INFO: renamed from: B0 */
    private int f22624B0;

    /* JADX INFO: renamed from: C0 */
    private boolean f22625C0;

    /* JADX INFO: renamed from: D0 */
    private boolean f22626D0;

    /* JADX INFO: renamed from: E0 */
    private boolean f22627E0;

    /* JADX INFO: renamed from: F0 */
    private boolean f22628F0;

    /* JADX INFO: renamed from: G0 */
    private boolean f22629G0;

    /* JADX INFO: renamed from: H0 */
    private long f22630H0;

    /* JADX INFO: renamed from: I0 */
    private boolean f22631I0;

    /* JADX INFO: renamed from: J0 */
    private boolean f22632J0;

    /* JADX INFO: renamed from: K0 */
    private volatile boolean f22633K0;

    /* JADX INFO: renamed from: L0 */
    private SensorManager f22634L0;

    /* JADX INFO: renamed from: M0 */
    private volatile boolean f22635M0;

    /* JADX INFO: renamed from: N0 */
    private Timer f22636N0;

    /* JADX INFO: renamed from: O0 */
    private TimerTask f22637O0;

    /* JADX INFO: renamed from: P0 */
    private long f22638P0;

    /* JADX INFO: renamed from: Q0 */
    private SensorEventListener f22639Q0;

    /* JADX INFO: renamed from: j0 */
    private float f22640j0;

    /* JADX INFO: renamed from: k0 */
    private float f22641k0;

    /* JADX INFO: renamed from: l0 */
    private float f22642l0;

    /* JADX INFO: renamed from: m0 */
    private float f22643m0;

    /* JADX INFO: renamed from: n0 */
    private int f22644n0;

    /* JADX INFO: renamed from: o0 */
    private float[][] f22645o0;

    /* JADX INFO: renamed from: p0 */
    private float[][][] f22646p0;

    /* JADX INFO: renamed from: q0 */
    private boolean f22647q0;

    /* JADX INFO: renamed from: r0 */
    private boolean f22648r0;

    /* JADX INFO: renamed from: s0 */
    private boolean f22649s0;

    /* JADX INFO: renamed from: t0 */
    private boolean f22650t0;

    /* JADX INFO: renamed from: u0 */
    private boolean f22651u0;

    /* JADX INFO: renamed from: v0 */
    private volatile String f22652v0;

    /* JADX INFO: renamed from: w0 */
    private String[] f22653w0;

    /* JADX INFO: renamed from: x0 */
    private float[] f22654x0;

    /* JADX INFO: renamed from: y0 */
    private C4797q f22655y0;

    /* JADX INFO: renamed from: z0 */
    private C4786f f22656z0;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.n$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4794n.this.m21635w();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.n$b */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C4794n.this.m21634v();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.n$c */
    public class c implements SensorEventListener {
        public c() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            int type = sensorEvent.sensor.getType();
            if (type != 1) {
                if (type == 15) {
                    float[] fArr = C4794n.this.f22555X;
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = fArr2[0];
                    fArr[1] = fArr2[1];
                    fArr[2] = fArr2[2];
                    return;
                }
                if (type == 9) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - C4794n.this.f22638P0 > 200) {
                        C4794n.this.f22638P0 = jElapsedRealtime;
                        C4794n.this.f22543L[0] = (int) Math.floor(Math.toDegrees(Math.acos(sensorEvent.values[0] / 9.81f)));
                        C4794n.this.f22543L[1] = (int) Math.floor(Math.toDegrees(Math.acos(sensorEvent.values[1] / 9.81f)));
                        C4794n.this.f22543L[2] = (int) Math.floor(Math.toDegrees(Math.acos(sensorEvent.values[2] / 9.81f)));
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("Vmsr", "monitorAngle angleX:" + C4794n.this.f22543L[0] + ", angleY:" + C4794n.this.f22543L[1] + ", angleZ:" + C4794n.this.f22543L[2]);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (type != 10) {
                    return;
                }
            }
            C4794n.this.f22640j0 = sensorEvent.values[0] / (-9.81f);
            C4794n.this.f22641k0 = sensorEvent.values[1] / (-9.81f);
            C4794n.this.f22642l0 = sensorEvent.values[2] / (-9.81f);
        }
    }

    public C4794n(Context context) {
        super(context);
        this.f22640j0 = LlmConfig.TEMPERATURE_MIN;
        this.f22641k0 = LlmConfig.TEMPERATURE_MIN;
        this.f22642l0 = LlmConfig.TEMPERATURE_MIN;
        this.f22643m0 = LlmConfig.TEMPERATURE_MIN;
        this.f22644n0 = 0;
        this.f22647q0 = false;
        this.f22648r0 = false;
        this.f22649s0 = false;
        this.f22650t0 = false;
        this.f22651u0 = false;
        this.f22652v0 = "S";
        this.f22653w0 = new String[]{"S", "M"};
        this.f22654x0 = null;
        this.f22625C0 = false;
        this.f22626D0 = false;
        this.f22627E0 = true;
        this.f22628F0 = true;
        this.f22629G0 = true;
        this.f22630H0 = 0L;
        this.f22631I0 = false;
        this.f22632J0 = false;
        this.f22633K0 = false;
        this.f22635M0 = false;
        this.f22636N0 = null;
        this.f22637O0 = null;
        this.f22638P0 = 0L;
        this.f22639Q0 = new c();
    }

    /* JADX INFO: renamed from: A */
    private boolean m21592A() {
        boolean zM21570h = m21570h();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "handleAutoTrainData onTouchMode:" + zM21570h);
        }
        if (m21564d() && !zM21570h) {
            return true;
        }
        if (!zM21570h) {
            this.f22647q0 = false;
            this.f22648r0 = false;
        }
        m21576n();
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (interfaceC4793m != null) {
            String str = zM21570h ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1";
            if ("S".equals(this.f22652v0)) {
                int i10 = this.f22581o;
                if (zM21570h) {
                    interfaceC4793m.mo21587a(0, "main stop onTouch : " + i10);
                } else {
                    this.f22581o = i10 + 1;
                    interfaceC4793m.mo21587a(0, "main stop pose diff too large : " + this.f22581o);
                }
                interfaceC4793m.mo21588a(1, "3", null, str);
            } else {
                if (zM21570h) {
                    interfaceC4793m.mo21587a(0, "main move onTouch : " + this.f22581o);
                } else {
                    this.f22582p++;
                    interfaceC4793m.mo21587a(0, "main move pose diff too large : " + this.f22581o);
                }
                interfaceC4793m.mo21588a(1, "6", null, str);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    private boolean m21593B() {
        return this.f22565d0 || this.f22591y >= 100 || this.f22592z < 30;
    }

    /* JADX INFO: renamed from: C */
    private void m21594C() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "firstVerifySuccess");
        }
        m21613V();
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21588a(3, "1", null, null);
            interfaceC4793m.mo21591b(12);
            interfaceC4793m.mo21589a(1, true);
        }
        this.f22626D0 = true;
        this.f22627E0 = true;
        m21621a(this.f22654x0, this.f22653w0, this.f22546O, this.f22554W, this.f22556Y);
        m21576n();
        this.f22630H0 = SystemClock.elapsedRealtime();
        if (this.f22547P) {
            m21610S();
        }
    }

    /* JADX INFO: renamed from: D */
    private String m21595D() {
        return this.f22567e0.getFilesDir().getPath() + "/vmsr/config.png";
    }

    /* JADX INFO: renamed from: E */
    private int m21596E() {
        C4782b.m21521c(this.f22553V, 100, 3);
        float fM21522d = C4782b.m21522d(this.f22553V, 100, 0);
        float fM21522d2 = C4782b.m21522d(this.f22553V, 100, 1);
        float fM21522d3 = C4782b.m21522d(this.f22553V, 100, 2);
        float[] fArr = this.f22554W;
        float f10 = fM21522d / fArr[0];
        float f11 = fM21522d2 / fArr[1];
        float f12 = fM21522d3 / fArr[2];
        float fMax = Math.max(f10, Math.max(f11, f12));
        int i10 = (f10 > 2.0f || f11 > 2.0f || f12 > 2.0f) ? 8 : 32;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "getGyroscopeResult maxValue:" + fM21522d + SystemInfoUtil.COMMA + fM21522d2 + SystemInfoUtil.COMMA + fM21522d3);
            LogUtil.m37974e("Vmsr", "mian getGyroscopeResult factor, x:" + f10 + ", y:" + f11 + ", z:" + f12 + ", max:" + fMax);
        }
        if (LogUtil.LOGGABLE) {
            InterfaceC4793m interfaceC4793m = this.f22569f0;
            if (interfaceC4793m != null && i10 == 32 && !C4800t.m21667d(m21568f()) && !C4800t.m21663a(m21568f())) {
                interfaceC4793m.mo21587a(0, "m stop err F=" + String.format("%.2f", Float.valueOf(f10)) + " , " + String.format("%.2f", Float.valueOf(f11)) + " , " + String.format("%.2f", Float.valueOf(f12)));
                StringBuilder sb2 = new StringBuilder("m cm : ");
                sb2.append(this.f22592z);
                sb2.append(WatchConstant.FAT_FS_ROOT);
                sb2.append(this.f22591y);
                interfaceC4793m.mo21587a(0, sb2.toString());
                return i10;
            }
            if (interfaceC4793m != null && i10 == 8 && (C4800t.m21667d(m21568f()) || C4800t.m21663a(m21568f()))) {
                interfaceC4793m.mo21587a(0, "m move err F=" + String.format("%.2f", Float.valueOf(f10)) + " , " + String.format("%.2f", Float.valueOf(f11)) + " , " + String.format("%.2f", Float.valueOf(f12)));
                StringBuilder sb3 = new StringBuilder("m cm :: ");
                sb3.append(this.f22592z);
                sb3.append(WatchConstant.FAT_FS_ROOT);
                sb3.append(this.f22591y);
                interfaceC4793m.mo21587a(0, sb3.toString());
            }
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0452  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: F */
    private void m21597F() {
        int i10 = this.f22624B0;
        if (i10 == 1) {
            AbstractC4784d.m21553a(this.f22552U, "main_guessData", 100);
            AbstractC4784d.m21553a(this.f22553V, "main_guessData_Gyroscope_" + m21568f() + JNISearchConst.LAYER_ID_DIVIDER, 100);
        } else if (i10 == 4) {
            AbstractC4784d.m21553a(this.f22552U, "main_autoGuessData", 100);
            AbstractC4784d.m21553a(this.f22553V, "main_autoGuessData_Gyroscope_" + m21568f() + JNISearchConst.LAYER_ID_DIVIDER, 100);
        } else if (i10 == 5) {
            AbstractC4784d.m21553a(this.f22552U, "main_firstVerify", 300);
            AbstractC4784d.m21553a(this.f22553V, "main_firstVerify_Gyroscope_" + m21568f() + JNISearchConst.LAYER_ID_DIVIDER, 300);
        }
        if (m21570h()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "main isOnInterruptTime");
                return;
            }
            return;
        }
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (this.f22624B0 == 5) {
            if (!m21564d()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "handleFirtVerify fail angle change too large : " + this.f22545N[0] + ", " + this.f22545N[1] + ", " + this.f22545N[2]);
                }
                m21576n();
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(3, null, null, "1");
                    interfaceC4793m.mo21591b(8);
                    return;
                }
                return;
            }
        } else if (!m21560b()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "predict angle change over max value");
                LogUtil.m37974e("Vmsr", "mStartPoseDiff angleX:" + this.f22545N[0] + ", angleY:" + this.f22545N[1] + ", angleZ:" + this.f22545N[2]);
            }
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21585a(4);
            }
            m21615X();
            return;
        }
        if (this.f22624B0 == 5) {
            if (!this.f22650t0 && m21563c(3)) {
                C4782b.m21521c(this.f22553V, 300, 3);
                this.f22554W[0] = C4782b.m21522d(this.f22553V, 300, 0);
                this.f22554W[1] = C4782b.m21522d(this.f22553V, 300, 1);
                this.f22554W[2] = C4782b.m21522d(this.f22553V, 300, 2);
                this.f22556Y[0] = C4782b.m21520b(this.f22553V, 300, 0);
                this.f22556Y[1] = C4782b.m21520b(this.f22553V, 300, 1);
                this.f22556Y[2] = C4782b.m21520b(this.f22553V, 300, 2);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "handleFirstVerify mStopGyroscope:" + this.f22554W[0] + SystemInfoUtil.COMMA + this.f22554W[1] + SystemInfoUtil.COMMA + this.f22554W[2]);
                    LogUtil.m37974e("Vmsr", "handleFirstVerify mStopStandardDiviation:" + this.f22556Y[0] + SystemInfoUtil.COMMA + this.f22556Y[1] + SystemInfoUtil.COMMA + this.f22556Y[0]);
                }
                float[] fArr = this.f22554W;
                fArr[0] = Math.max(this.f22558a, fArr[0]);
                float[] fArr2 = this.f22554W;
                fArr2[1] = Math.max(this.f22558a, fArr2[1]);
                float[] fArr3 = this.f22554W;
                fArr3[2] = Math.max(this.f22558a, fArr3[2]);
                float[] fArr4 = this.f22556Y;
                fArr4[0] = Math.max(0.0015f, fArr4[0]);
                float[] fArr5 = this.f22556Y;
                fArr5[1] = Math.max(0.0015f, fArr5[1]);
                float[] fArr6 = this.f22556Y;
                fArr6[2] = Math.max(0.0015f, fArr6[2]);
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21587a(0, "mStopGyroscope = " + this.f22554W[0] + SystemInfoUtil.COMMA + this.f22554W[1] + SystemInfoUtil.COMMA + this.f22554W[2]);
                    interfaceC4793m.mo21587a(0, "div = " + this.f22556Y[0] + SystemInfoUtil.COMMA + this.f22556Y[1] + SystemInfoUtil.COMMA + this.f22556Y[2]);
                }
            }
            for (int i11 = 0; i11 < 100; i11++) {
                float[][] fArr7 = this.f22552U;
                System.arraycopy(fArr7[i11 + 100], 1, fArr7[i11], 1, 3);
            }
        }
        float[][] fArrM21632a = m21632a(this.f22552U, 1, 0, 0, 100, 100);
        this.f22645o0 = fArrM21632a;
        try {
            float[] fArrM21647b = this.f22623A0.m21647b(fArrM21632a[0]);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", fArrM21647b.toString());
            }
            int length = fArrM21647b.length;
            String[] strArr = new String[length];
            for (int i12 = 0; i12 < length; i12++) {
                strArr[i12] = String.format("%.3f", Float.valueOf(fArrM21647b[i12]));
            }
            float fM21510a = C4782b.m21510a(fArrM21647b);
            String str = this.f22653w0[C4782b.m21511a(fArrM21647b, fM21510a)];
            int iM21618a = m21618a(str, fM21510a);
            int iM21555a = m21555a(iM21618a);
            m21566e(iM21555a);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "main stop:" + this.f22536E + WatchConstant.FAT_FS_ROOT + this.f22535D + WatchConstant.FAT_FS_ROOT + this.f22537F);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("main curModel:");
                sb2.append(this.f22592z);
                sb2.append(WatchConstant.FAT_FS_ROOT);
                sb2.append(this.f22591y);
                LogUtil.m37974e("Vmsr", sb2.toString());
                LogUtil.m37974e("Vmsr", "main total:" + this.f22585s + WatchConstant.FAT_FS_ROOT + this.f22584r + WatchConstant.FAT_FS_ROOT + this.f22538G);
            }
            float fM21568f = m21568f();
            if (LogUtil.LOGGABLE) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("(预测状态:");
                sb3.append(iM21555a);
                sb3.append(")");
                sb3.append("(失败率:");
                sb3.append(this.f22585s);
                sb3.append(WatchConstant.FAT_FS_ROOT);
                sb3.append(this.f22584r);
                sb3.append(SystemInfoUtil.COMMA);
                sb3.append(str);
                sb3.append(SystemInfoUtil.COMMA);
                sb3.append(iM21618a);
                sb3.append(")");
                sb3.append("( 速度：");
                sb3.append(fM21568f);
                sb3.append(") (概率：");
                sb3.append(strArr[0]);
                sb3.append(" , ");
                sb3.append(strArr[1] + ")");
                String str2 = this.f22540I[0] + SystemInfoUtil.COMMA + this.f22540I[1] + SystemInfoUtil.COMMA + str;
                LogUtil.m37974e("Vmsr", "mActionsLog length:" + this.f22653w0.length);
                LogUtil.m37974e("Vmsr", str2);
                LogUtil.m37974e("Vmsr", sb3.toString());
            }
            if (this.f22624B0 == 5) {
                if (!m21623b(iM21618a, fM21510a)) {
                    try {
                        C7294v.m38312a(m21595D());
                    } catch (Exception e10) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.printException("", e10);
                        }
                    }
                    m21613V();
                    m21629a(true);
                }
                if (this.f22650t0 && this.f22651u0) {
                    m21594C();
                    return;
                }
                return;
            }
            m21601J();
            if (this.f22547P && interfaceC4793m != null && mo21544a()) {
                interfaceC4793m.mo21585a(iM21555a);
                if (!m21593B()) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Vmsr", "main checkSuccessRate fail");
                    }
                    interfaceC4793m.mo21591b(20);
                    try {
                        C7294v.m38312a(m21595D());
                    } catch (Exception e11) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.printException("", e11);
                        }
                    }
                    m21613V();
                    m21629a(true);
                }
            }
            m21556a(iM21618a, fM21510a);
            return;
        } catch (Exception e12) {
            if (LogUtil.LOGGABLE) {
                e12.printStackTrace();
                LogUtil.printException("guessDataReady", e12);
            }
        }
        if (LogUtil.LOGGABLE) {
            e12.printStackTrace();
            LogUtil.printException("guessDataReady", e12);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m21598G() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "mStartPoseDiff  " + this.f22545N[0] + " , " + this.f22545N[1] + " , " + this.f22545N[2]);
        }
        if (this.f22647q0) {
            if (this.f22648r0 || this.f22632J0) {
                m21637y();
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private boolean m21599H() {
        if (this.f22632J0) {
            return false;
        }
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if ("M".equals(this.f22652v0)) {
            if (!m21561b(3)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "movement Data fail");
                }
                this.f22582p++;
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(1, "6", null, null);
                    interfaceC4793m.mo21586a(this.f22624B0, 1);
                }
            } else if (C4790j.m21584a(this.f22552U, 0.5f)) {
                this.f22648r0 = true;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "mAutoTrainMovementDataOk");
                }
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(1, "5", null, null);
                    interfaceC4793m.mo21591b(6);
                }
            } else {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "record move Data invalidate");
                }
                this.f22582p++;
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(1, "6", null, null);
                    interfaceC4793m.mo21586a(this.f22624B0, 1);
                }
            }
        }
        return this.f22648r0;
    }

    /* JADX INFO: renamed from: I */
    private boolean m21600I() {
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if ("S".equals(this.f22652v0)) {
            if (!m21563c(3)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "stop Data fail");
                }
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(1, "3", null, "4");
                    interfaceC4793m.mo21586a(this.f22624B0, 0);
                    interfaceC4793m.mo21587a(0, "main gps not all stop : " + this.f22581o);
                }
            } else if (m21562c()) {
                this.f22647q0 = true;
                int[] iArr = this.f22546O;
                int[] iArr2 = this.f22544M;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
                iArr[2] = iArr2[2];
                C4782b.m21521c(this.f22553V, 300, 3);
                this.f22554W[0] = C4782b.m21522d(this.f22553V, 300, 0);
                this.f22554W[1] = C4782b.m21522d(this.f22553V, 300, 1);
                this.f22554W[2] = C4782b.m21522d(this.f22553V, 300, 2);
                this.f22556Y[0] = C4782b.m21520b(this.f22553V, 300, 0);
                this.f22556Y[1] = C4782b.m21520b(this.f22553V, 300, 1);
                this.f22556Y[2] = C4782b.m21520b(this.f22553V, 300, 2);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "gmStopDataOk");
                    LogUtil.m37974e("Vmsr", "handleAutoTrainStopData mStopGyroscope:" + this.f22554W[0] + SystemInfoUtil.COMMA + this.f22554W[1] + SystemInfoUtil.COMMA + this.f22554W[2]);
                    LogUtil.m37974e("Vmsr", "handleAutoTrainStopData mStopStandardDiviation:" + this.f22556Y[0] + SystemInfoUtil.COMMA + this.f22556Y[1] + SystemInfoUtil.COMMA + this.f22556Y[2]);
                }
                float[] fArr = this.f22554W;
                fArr[0] = Math.max(this.f22558a, fArr[0]);
                float[] fArr2 = this.f22554W;
                fArr2[1] = Math.max(this.f22558a, fArr2[1]);
                float[] fArr3 = this.f22554W;
                fArr3[2] = Math.max(this.f22558a, fArr3[2]);
                float[] fArr4 = this.f22556Y;
                fArr4[0] = Math.max(0.0015f, fArr4[0]);
                float[] fArr5 = this.f22556Y;
                fArr5[1] = Math.max(0.0015f, fArr5[1]);
                float[] fArr6 = this.f22556Y;
                fArr6[2] = Math.max(0.0015f, fArr6[2]);
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(1, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
                    interfaceC4793m.mo21591b(5);
                }
            } else {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "record stop Data invalidate");
                }
                this.f22581o++;
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(1, "3", null, "3");
                    interfaceC4793m.mo21586a(this.f22624B0, 0);
                    interfaceC4793m.mo21587a(0, "main Stop Data too large : " + this.f22581o);
                }
            }
        }
        return this.f22647q0;
    }

    /* JADX INFO: renamed from: J */
    private boolean m21601J() {
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (!this.f22631I0 && m21603L()) {
            m21609R();
        }
        if (this.f22631I0 && !TextUtils.isEmpty(this.f22540I[0]) && !TextUtils.isEmpty(this.f22540I[1])) {
            float[] fArr = this.f22541J;
            if (fArr[0] < 0.6f && fArr[1] < 0.6f) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "handlePeriodVerify");
                }
                return true;
            }
            if (this.f22629G0 || !m21565d(5)) {
                if (!this.f22628F0 && m21563c(5)) {
                    if (this.f22540I[1].equals("S") || this.f22540I[0].equals("S")) {
                        this.f22628F0 = true;
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("Vmsr", "mPeriodVerify StopDataOK:");
                        }
                        if (interfaceC4793m != null) {
                            interfaceC4793m.mo21591b(18);
                        }
                    } else if (this.f22584r <= 100 || this.f22532A >= 0.1f) {
                        this.f22628F0 = false;
                        this.f22627E0 = false;
                        if (interfaceC4793m != null) {
                            interfaceC4793m.mo21588a(5, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "1", null);
                        }
                    } else if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Vmsr", "mFailRate is low");
                    }
                }
            } else if (this.f22540I[1].equals("M") || this.f22540I[0].equals("M")) {
                this.f22629G0 = true;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "mPeriodVerify MoveDataOK:");
                }
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21591b(19);
                }
            } else {
                this.f22629G0 = false;
                this.f22627E0 = false;
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(5, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
                }
            }
            boolean z10 = this.f22627E0;
            if (z10 && this.f22629G0 && this.f22628F0) {
                m21614W();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "mPeriodVerifySuccess :" + this.f22627E0);
                }
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21588a(5, "1", null, null);
                    interfaceC4793m.mo21591b(17);
                }
            } else {
                if (!z10) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Vmsr", "mPeriodVerifySuccess :" + this.f22627E0 + ", mPeriodVerifyMoveOk" + this.f22629G0 + ", mPeriodVerifyStopOk" + this.f22628F0);
                    }
                    this.f22590x++;
                    if (interfaceC4793m != null) {
                        interfaceC4793m.mo21591b(16);
                    }
                    try {
                        C7294v.m38312a(m21595D());
                    } catch (Exception e10) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.printException("del config", e10);
                        }
                    }
                    m21615X();
                    m21614W();
                    m21629a(true);
                    return false;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "PeriodVerifyResult :" + this.f22627E0 + ", mPeriodVerifyMoveOk" + this.f22629G0 + ", mPeriodVerifyStopOk" + this.f22628F0);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: K */
    private boolean m21602K() throws Throwable {
        try {
            String strM38317d = C7294v.m38317d(m21595D());
            if (TextUtils.isEmpty(strM38317d)) {
                this.f22654x0 = null;
                this.f22653w0 = new String[]{"S", "M"};
            } else {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "cacheStr:" + strM38317d);
                }
                JSONObject jSONObject = new JSONObject(strM38317d);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("weight");
                int length = jSONArrayOptJSONArray.length();
                this.f22654x0 = new float[length];
                for (int i10 = 0; i10 < length; i10++) {
                    this.f22654x0[i10] = Float.valueOf(jSONArrayOptJSONArray.optString(i10)).floatValue();
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(C11902a.f67838w);
                int length2 = jSONArrayOptJSONArray2.length();
                this.f22653w0 = new String[length2];
                for (int i11 = 0; i11 < length2; i11++) {
                    this.f22653w0[i11] = jSONArrayOptJSONArray2.optString(i11);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("angle");
                int length3 = jSONArrayOptJSONArray3.length();
                this.f22546O = new int[length3];
                for (int i12 = 0; i12 < length3; i12++) {
                    this.f22546O[i12] = jSONArrayOptJSONArray3.optInt(i12);
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("gyroscope");
                int length4 = jSONArrayOptJSONArray4.length();
                for (int i13 = 0; i13 < length4; i13++) {
                    this.f22554W[i13] = Float.valueOf(jSONArrayOptJSONArray4.optString(i13)).floatValue();
                }
                JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("sdiviation");
                int length5 = jSONArrayOptJSONArray5.length();
                for (int i14 = 0; i14 < length5; i14++) {
                    this.f22556Y[i14] = Float.valueOf(jSONArrayOptJSONArray5.optString(i14)).floatValue();
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "init mStopGyroscope:" + this.f22554W[0] + SystemInfoUtil.COMMA + this.f22554W[1] + SystemInfoUtil.COMMA + this.f22554W[2]);
                    LogUtil.m37974e("Vmsr", "init mStopStandardDiviation:" + this.f22556Y[0] + SystemInfoUtil.COMMA + this.f22556Y[1] + SystemInfoUtil.COMMA + this.f22556Y[0]);
                }
            }
            this.f22655y0 = new C4797q(300, C4798r.f22675a, this.f22653w0.length);
            C4786f c4786f = new C4786f(C4781a.m21507a(1), C4781a.m21507a(2), C4787g.m21578a(0), 0.4f, 0.2f);
            this.f22656z0 = c4786f;
            this.f22623A0 = new C4795o(this.f22655y0, c4786f, this.f22654x0);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f22552U = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, 300, 4);
        this.f22553V = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, 300, 3);
        this.f22645o0 = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, 10, 300);
        return (this.f22654x0 == null || this.f22653w0.length <= 1 || this.f22546O[0] == -1) ? false : true;
    }

    /* JADX INFO: renamed from: L */
    private boolean m21603L() {
        if (this.f22565d0) {
            return false;
        }
        if (this.f22532A > 0.1f) {
            return SystemClock.elapsedRealtime() - this.f22630H0 > ((long) (this.f22572h * 1000));
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "mFailRate is low no needPeriodVerify ");
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    private void m21604M() {
        float f10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "recordDataReady start");
        }
        this.f22633K0 = true;
        if (LogUtil.LOGGABLE) {
            AbstractC4784d.m21553a(this.f22552U, this.f22652v0 + InterfaceC11895a.f67793h + m21568f() + JNISearchConst.LAYER_ID_DIVIDER, 300);
            AbstractC4784d.m21553a(this.f22553V, this.f22652v0 + "_main_Gyroscope_" + m21568f() + JNISearchConst.LAYER_ID_DIVIDER, 300);
        }
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21591b(1);
        }
        boolean z10 = this.f22624B0 == 3 && m21592A() && (("S".equals(this.f22652v0) && m21600I()) || ("M".equals(this.f22652v0) && m21599H()));
        if (z10) {
            this.f22653w0 = m21631a(this.f22653w0, this.f22652v0);
            float[][][] fArr = this.f22646p0;
            Class cls = Float.TYPE;
            if (fArr == null) {
                this.f22646p0 = (float[][][]) Array.newInstance((Class<?>) cls, 2, 300, 4);
            }
            String[] strArr = this.f22653w0;
            int length = strArr.length;
            int iM21512a = C4782b.m21512a(strArr, this.f22652v0);
            int length2 = this.f22653w0.length;
            float[][][] fArr2 = this.f22646p0;
            if (length2 > fArr2.length) {
                float[][][] fArr3 = (float[][][]) Array.newInstance((Class<?>) cls, length, 300, 4);
                int i10 = 0;
                while (true) {
                    float[][][] fArr4 = this.f22646p0;
                    if (i10 >= fArr4.length) {
                        break;
                    }
                    fArr3[i10] = fArr4[i10];
                    i10++;
                }
                fArr3[iM21512a] = this.f22552U;
                this.f22646p0 = fArr3;
            } else {
                fArr2[iM21512a] = this.f22552U;
            }
            if (this.f22632J0) {
                float fM21583a = C4790j.m21583a(this.f22552U);
                if (fM21583a < 0.01f) {
                    f10 = 5.0f;
                } else if (fM21583a < 0.05f) {
                    f10 = 2.5f;
                } else if (fM21583a < 0.1f) {
                    f10 = 2.1f;
                } else if (fM21583a < 0.15f) {
                    f10 = 2.0f;
                } else {
                    f10 = fM21583a < 0.2f ? 1.7f : 1.4f;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "scale:" + f10);
                }
                for (int i11 = 0; i11 < this.f22552U.length; i11++) {
                    int i12 = 0;
                    while (true) {
                        float[][] fArr5 = this.f22552U;
                        if (i12 < fArr5[0].length) {
                            this.f22646p0[1][i11][i12] = fArr5[i11][i12] * f10;
                            i12++;
                        }
                    }
                }
            }
        }
        if (this.f22624B0 == 3) {
            m21598G();
        }
        if (z10) {
            this.f22552U = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, 300, 4);
        }
        this.f22633K0 = false;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "recordDataReady end");
        }
    }

    /* JADX INFO: renamed from: N */
    private boolean m21605N() {
        return false;
    }

    /* JADX INFO: renamed from: O */
    private void m21606O() {
        if (this.f22647q0 || !m21563c(2)) {
            if (this.f22648r0 || this.f22632J0 || !m21561b(1)) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "startAutoTrainCheck can record move");
            }
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "startAutoTrainCheck can record stop");
        }
        if (this.f22633K0 || this.f22635M0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "startAutoTrainCheck isTrainning: " + this.f22633K0 + ", isSensorInitialized" + this.f22635M0);
                return;
            }
            return;
        }
        if (this.f22580n >= this.f22570g || this.f22581o >= 20) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "model train times over times:" + this.f22580n);
                LogUtil.m37974e("Vmsr", "model train mStopSampleFailTimes:" + this.f22581o);
            }
            m21615X();
            m21614W();
            this.f22647q0 = false;
            this.f22648r0 = false;
            m21629a(false);
            return;
        }
        boolean zM21570h = m21570h();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "startAutoTrainCheck onTouchMode: " + zM21570h);
        }
        if (zM21570h) {
            return;
        }
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (!this.f22647q0 && m21563c(2)) {
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21588a(1, "1", null, null);
            }
            this.f22652v0 = "S";
            m21611T();
            return;
        }
        if (this.f22648r0 || this.f22632J0 || !m21561b(1)) {
            return;
        }
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21588a(1, "4", null, null);
        }
        this.f22652v0 = "M";
        m21611T();
    }

    /* JADX INFO: renamed from: P */
    private void m21607P() {
        this.f22624B0 = 5;
        this.f22650t0 = false;
        this.f22651u0 = false;
        this.f22587u++;
        m21576n();
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21591b(9);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m21608Q() {
        if (this.f22565d0) {
            this.f22650t0 = true;
            this.f22651u0 = true;
            m21594C();
            return;
        }
        if (this.f22633K0 || this.f22635M0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "startFirstVerifyCheck isTrainning: " + this.f22633K0 + ", isSensorInitialized" + this.f22635M0);
                return;
            }
            return;
        }
        boolean zM21570h = m21570h();
        if (zM21570h) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "startFirstVerifyCheck !! notTouch: " + zM21570h);
                return;
            }
            return;
        }
        if ((!this.f22649s0 || this.f22651u0) && !this.f22650t0 && m21563c(2)) {
            m21611T();
            return;
        }
        if (!this.f22651u0 && m21561b(1)) {
            m21611T();
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "startFirstVerifyCheck !! continue");
        }
    }

    /* JADX INFO: renamed from: R */
    private void m21609R() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "startPeriodVerify :" + this.f22631I0);
        }
        if (this.f22631I0) {
            return;
        }
        this.f22627E0 = true;
        this.f22631I0 = true;
        this.f22628F0 = false;
        this.f22629G0 = false;
        this.f22589w++;
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (interfaceC4793m != null) {
            interfaceC4793m.mo21591b(15);
        }
    }

    /* JADX INFO: renamed from: S */
    private void m21610S() {
        if (this.f22624B0 == 4) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "startPredictInner return 1");
                return;
            }
            return;
        }
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (mo21544a()) {
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21591b(21);
            }
            this.f22624B0 = 4;
            m21576n();
            this.f22571g0.postDelayed(new a(), 0L);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "startPredictInner return 2");
        }
        if (interfaceC4793m == null || this.f22562c) {
            return;
        }
        interfaceC4793m.mo21585a(1);
    }

    /* JADX INFO: renamed from: T */
    private void m21611T() {
        InterfaceC4793m interfaceC4793m;
        int i10 = this.f22624B0;
        if ((i10 == 2 || i10 == 1 || i10 == 3) && (interfaceC4793m = this.f22569f0) != null) {
            interfaceC4793m.mo21591b(0);
        }
        m21635w();
    }

    /* JADX INFO: renamed from: U */
    private void m21612U() {
        Timer timer = this.f22636N0;
        if (timer != null) {
            timer.cancel();
        }
        this.f22636N0 = new Timer("BNav_MainRecognizeSys");
        b bVar = new b();
        this.f22637O0 = bVar;
        this.f22636N0.schedule(bVar, 1000L, 10L);
    }

    /* JADX INFO: renamed from: V */
    private void m21613V() {
        this.f22624B0 = -1;
    }

    /* JADX INFO: renamed from: W */
    private void m21614W() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "stopPeriodVerify :" + this.f22631I0 + ", mPeriodVerifyStopOk:" + this.f22628F0 + ", mPeriodVerifyMoveOk:" + this.f22629G0);
        }
        if (this.f22631I0 && this.f22628F0 && this.f22629G0) {
            this.f22630H0 = SystemClock.elapsedRealtime();
        }
        this.f22631I0 = false;
    }

    /* JADX INFO: renamed from: X */
    private void m21615X() {
        m21614W();
        if (mo21544a() && this.f22624B0 == 4) {
            this.f22624B0 = -1;
            m21638z();
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m21616Y() {
        Timer timer = this.f22636N0;
        if (timer != null) {
            timer.cancel();
            this.f22636N0 = null;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m21623b(int i10, float f10) {
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (i10 != 2 && f10 >= 0.6f) {
            if (!this.f22650t0 && m21563c(3)) {
                if (i10 == 32 || i10 == 16) {
                    this.f22650t0 = true;
                    if (interfaceC4793m != null) {
                        interfaceC4793m.mo21591b(13);
                    }
                } else {
                    this.f22650t0 = false;
                    this.f22588v++;
                    if (interfaceC4793m != null) {
                        interfaceC4793m.mo21588a(3, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "1", null);
                        interfaceC4793m.mo21591b(11);
                    }
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "mFirstVerifyStopDataOk:" + this.f22650t0);
                }
                return this.f22650t0;
            }
            if (!this.f22651u0 && m21561b(3)) {
                if (i10 == 8) {
                    this.f22651u0 = true;
                    if (interfaceC4793m != null) {
                        interfaceC4793m.mo21591b(14);
                    }
                } else {
                    this.f22651u0 = false;
                    this.f22588v++;
                    if (interfaceC4793m != null) {
                        interfaceC4793m.mo21588a(3, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
                        interfaceC4793m.mo21591b(11);
                    }
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "mFirstVerifyMoveDataOk ：" + this.f22651u0);
                }
                return this.f22651u0;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private void m21625f(int i10) {
        float[] fArr = this.f22553V[i10];
        float[] fArr2 = this.f22555X;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
    }

    /* JADX INFO: renamed from: a */
    public void m21628a(C4795o c4795o, C4797q c4797q, float[][][] fArr, String[] strArr, float f10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17;
        float[][] fArrM21518a;
        String[] strArr2 = strArr;
        int i18 = i11;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "trainNNMisc start");
        }
        int length = strArr2.length;
        float[][] fArrM21516a = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, i18 * length, length);
        float[][] fArrM21516a2 = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, i12 * length, length);
        for (int i19 = 0; i19 < length; i19++) {
            for (int i20 = 0; i20 < i18; i20++) {
                fArrM21516a[(i18 * i19) + i20][i19] = 1.0f;
            }
        }
        for (int i21 = 0; i21 < length; i21++) {
            for (int i22 = 0; i22 < i12; i22++) {
                fArrM21516a2[(i12 * i21) + i22][i21] = 1.0f;
            }
        }
        int length2 = strArr2.length;
        String str = null;
        float[][] fArr2 = null;
        float[][] fArrM21518a2 = null;
        int i23 = 0;
        while (i23 < length2) {
            int iM21512a = C4782b.m21512a(strArr2, strArr2[i23]);
            if (fArr2 == null) {
                i17 = i23;
                fArrM21518a = C4782b.m21518a(fArr2, m21632a(fArr[iM21512a], i18, 0, i14, i15, i16));
            } else {
                i17 = i23;
                fArrM21518a = C4782b.m21518a(fArr2, m21632a(fArr[iM21512a], i11, 0, i14, i15, i16));
            }
            float[][] fArr3 = fArrM21518a;
            fArrM21518a2 = fArrM21518a2 == 0 ? C4782b.m21518a(fArrM21518a2, m21632a(fArr[iM21512a], i12, i13, i14, i15, i16)) : C4782b.m21518a(fArrM21518a2, m21632a(fArr[iM21512a], i12, i13, i14, i15, i16));
            i23 = i17 + 1;
            strArr2 = strArr;
            i18 = i11;
            str = str;
            fArr2 = fArr3;
        }
        String str2 = str;
        float[][] fArr4 = fArr2;
        float[][] fArr5 = fArrM21518a2;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            float[] fArrM21646a = c4795o.m21646a(new C4788h(fArr4, fArrM21516a, fArr5, fArrM21516a2, c4797q), f10, this.f22632J0 ? 30 : 10);
            float f11 = c4795o.f22665f;
            boolean z10 = f11 < f10 && ((double) f11) > 0.001d;
            this.f22625C0 = z10;
            this.f22580n++;
            this.f22579m = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (!z10) {
                this.f22583q++;
            }
            InterfaceC4793m interfaceC4793m = this.f22569f0;
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21588a(2, z10 ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "" + c4795o.f22665f, str2);
                interfaceC4793m.mo21590a(z10, c4795o.f22665f);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "success: " + c4795o.f22665f);
            }
            if (this.f22625C0) {
                this.f22654x0 = fArrM21646a;
                mo21548r();
                m21607P();
            } else {
                this.f22647q0 = false;
                this.f22648r0 = false;
                mo21546p();
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("trainNNMisc", e10);
            }
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: m */
    public void mo21575m() {
        if (!this.f22562c || mo21544a()) {
            super.mo21575m();
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: o */
    public boolean mo21545o() {
        super.mo21545o();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "start");
        }
        this.f22626D0 = false;
        this.f22627E0 = true;
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (mo21544a()) {
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21591b(7);
            }
        } else if (m21602K()) {
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21591b(7);
            }
            this.f22625C0 = true;
            this.f22649s0 = true;
            m21607P();
        } else {
            m21629a(true);
        }
        return true;
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: p */
    public void mo21546p() {
        super.mo21546p();
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (this.f22624B0 != 3) {
            this.f22649s0 = false;
            this.f22647q0 = false;
            this.f22648r0 = false;
            this.f22626D0 = false;
            this.f22627E0 = true;
            this.f22644n0 = 0;
            this.f22643m0 = LlmConfig.TEMPERATURE_MIN;
            this.f22624B0 = 3;
            m21576n();
            try {
                C7294v.m38312a(m21595D());
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("del config", e10);
                }
            }
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21591b(2);
                interfaceC4793m.mo21589a(1, false);
            }
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: q */
    public void mo21547q() {
        super.mo21547q();
        m21610S();
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: r */
    public void mo21548r() {
        super.mo21548r();
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (this.f22624B0 == 3) {
            this.f22624B0 = -1;
            m21638z();
            if (interfaceC4793m != null) {
                interfaceC4793m.mo21591b(3);
            }
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: s */
    public void mo21549s() {
        super.mo21549s();
        m21615X();
    }

    /* JADX INFO: renamed from: v */
    public boolean m21634v() {
        m21572j();
        int i10 = this.f22624B0;
        if ((i10 == 1 || i10 == 4) && this.f22644n0 == 100) {
            LogUtil.m37974e("VmsrControl", "Finished logging data");
            this.f22644n0 = 0;
            this.f22643m0 = LlmConfig.TEMPERATURE_MIN;
            m21597F();
            return true;
        }
        int i11 = this.f22644n0;
        if (i11 == 300) {
            LogUtil.m37974e("VmsrControl", "Finished logging data");
            this.f22644n0 = 0;
            this.f22643m0 = LlmConfig.TEMPERATURE_MIN;
            int i12 = this.f22624B0;
            if (i12 == 2 || i12 == 3) {
                this.f22633K0 = true;
                m21638z();
                m21604M();
                this.f22633K0 = false;
            } else if (i12 == 5) {
                this.f22633K0 = true;
                m21638z();
                m21597F();
                this.f22633K0 = false;
            }
        } else {
            m21625f(i11);
            float[][] fArr = this.f22552U;
            int i13 = this.f22644n0;
            float[] fArr2 = fArr[i13];
            float f10 = this.f22643m0;
            fArr2[0] = f10;
            fArr2[1] = this.f22640j0;
            fArr2[2] = this.f22641k0;
            fArr2[3] = this.f22642l0;
            this.f22644n0 = i13 + 1;
            this.f22643m0 = f10 + 0.01f;
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public void m21635w() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "startLoggingData");
        }
        m21627a(this.f22567e0);
    }

    /* JADX INFO: renamed from: x */
    public boolean m21636x() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "STOP");
        }
        mo21549s();
        m21614W();
        m21613V();
        m21629a(false);
        m21638z();
        this.f22647q0 = false;
        this.f22648r0 = false;
        return true;
    }

    /* JADX INFO: renamed from: y */
    public void m21637y() {
        this.f22624B0 = 0;
        boolean zM21605N = m21605N();
        InterfaceC4793m interfaceC4793m = this.f22569f0;
        if (zM21605N && interfaceC4793m != null) {
            interfaceC4793m.mo21591b(4);
        }
        m21626a(300, C4798r.f22675a, this.f22653w0);
        m21628a(this.f22623A0, this.f22655y0, this.f22646p0, this.f22653w0, 0.05f, 300, 30, 10, BNExpandConstraintLayout.MIN_DISTANCE, 5, 100, 300);
    }

    /* JADX INFO: renamed from: z */
    public void m21638z() {
        try {
            if (this.f22634L0 == null || !this.f22635M0) {
                return;
            }
            Log.e("VmsrControl", "[system] unInitSensor");
            this.f22634L0.unregisterListener(this.f22639Q0);
            m21616Y();
            this.f22635M0 = false;
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "e:" + e10.getMessage());
            }
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4792l
    /* JADX INFO: renamed from: a */
    public boolean mo21544a() {
        return this.f22625C0 && this.f22626D0 && this.f22627E0;
    }

    /* JADX INFO: renamed from: a */
    public void m21626a(int i10, int i11, String[] strArr) {
        try {
            this.f22655y0 = new C4797q(i10, i11, strArr.length);
            C4786f c4786f = new C4786f(C4781a.m21507a(1), C4781a.m21507a(2), C4787g.m21578a(0), 0.4f, 0.2f);
            this.f22656z0 = c4786f;
            this.f22623A0 = new C4795o(this.f22655y0, c4786f);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("nnInit", e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21629a(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "setAutoTrainEnable :" + z10);
        }
        if (!z10) {
            mo21548r();
        } else if (z10) {
            mo21546p();
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.AbstractC4784d
    /* JADX INFO: renamed from: a */
    public void mo21543a(float f10, float f11, int i10) {
        super.mo21543a(f10, f11, i10);
        if (this.f22548Q) {
            m21606O();
        } else if (this.f22624B0 == 5) {
            m21608Q();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m21618a(String str, float f10) {
        InterfaceC4793m interfaceC4793m;
        if ("S".equals(str)) {
            int iM21596E = m21596E();
            if (iM21596E != 32 && LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "main Gyroscope result :" + iM21596E + ", inference" + f10);
                StringBuilder sb2 = new StringBuilder("main Gyroscope correct S TO M right:");
                sb2.append(m21569g() ^ true);
                LogUtil.m37974e("Vmsr", sb2.toString());
            }
            return iM21596E;
        }
        if ("M".equals(str) && LogUtil.LOGGABLE && (interfaceC4793m = this.f22569f0) != null && C4800t.m21667d(m21568f()) && !C4800t.m21663a(m21568f())) {
            interfaceC4793m.mo21587a(0, "m move err : inference" + f10);
            interfaceC4793m.mo21587a(0, "m cm : " + this.f22592z + WatchConstant.FAT_FS_ROOT + this.f22591y);
        }
        return 8;
    }

    /* JADX INFO: renamed from: a */
    public void m21627a(Context context) {
        try {
            if (this.f22634L0 == null) {
                this.f22634L0 = (SensorManager) context.getSystemService(C11807bt.f67045ac);
            }
            if (this.f22635M0) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("VmsrControl", "[system] initSensor");
            }
            this.f22634L0.registerListener(this.f22639Q0, this.f22634L0.getDefaultSensor(10), 0, C4796p.m21649d().m38199a());
            this.f22634L0.registerListener(this.f22639Q0, this.f22634L0.getDefaultSensor(9), 3, C4796p.m21649d().m38199a());
            this.f22634L0.registerListener(this.f22639Q0, this.f22634L0.getDefaultSensor(15), 0, C4796p.m21649d().m38199a());
            m21612U();
            this.f22635M0 = true;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public float[][] m21633a(float[][] fArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        float[] fArrM21630a = m21630a(fArr, i14, i15);
        float fM21519b = C4782b.m21519b(fArrM21630a);
        if (C4782b.m21510a(fArrM21630a) >= LlmConfig.TEMPERATURE_MIN) {
            int i16 = (fM21519b > LlmConfig.TEMPERATURE_MIN ? 1 : (fM21519b == LlmConfig.TEMPERATURE_MIN ? 0 : -1));
        }
        float f10 = fM21519b * (-1.0f);
        int length = fArrM21630a.length;
        for (int i17 = 0; i17 < length; i17++) {
            fArrM21630a[i17] = fArrM21630a[i17] + f10;
        }
        float[][] fArrM21517a = C4782b.m21517a(C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, i13), i10);
        for (int i18 = 0; i18 < i10; i18++) {
            System.arraycopy(fArrM21630a, i11, fArrM21517a[i18], 0, i13);
            i11 += i12;
        }
        return fArrM21517a;
    }

    /* JADX INFO: renamed from: a */
    public float[] m21630a(float[][] fArr, int i10, int i11) {
        float[] fArrM21514a = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, i10);
        for (int i12 = 0; i12 < i10; i12++) {
            fArrM21514a[i12] = fArr[i12][i11];
        }
        return fArrM21514a;
    }

    /* JADX INFO: renamed from: a */
    public float[][] m21632a(float[][] fArr, int i10, int i11, int i12, int i13, int i14) {
        float[][] fArrM21516a = C4782b.m21516a(LlmConfig.TEMPERATURE_MIN, i10, i13 * 3);
        float[][] fArrM21633a = m21633a(fArr, i10, i11, i12, i13, i14, 1);
        float[][] fArrM21633a2 = m21633a(fArr, i10, i11, i12, i13, i14, 2);
        float[][] fArrM21633a3 = m21633a(fArr, i10, i11, i12, i13, i14, 3);
        for (int i15 = 0; i15 < i10; i15++) {
            C4782b.m21515a(fArrM21633a[i15], fArrM21633a2[i15], fArrM21633a3[i15], fArrM21516a[i15]);
        }
        return fArrM21516a;
    }

    /* JADX INFO: renamed from: a */
    public String[] m21631a(String[] strArr, String str) {
        if (C4782b.m21512a(strArr, str) >= 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[strArr.length] = str;
        return strArr2;
    }

    /* JADX INFO: renamed from: a */
    private void m21621a(float[] fArr, String[] strArr, int[] iArr, float[] fArr2, float[] fArr3) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int length = strArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                jSONArray.put(i10, strArr[i10]);
            }
            jSONObject.put(C11902a.f67838w, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            int length2 = iArr.length;
            for (int i11 = 0; i11 < length2; i11++) {
                jSONArray2.put(i11, iArr[i11]);
            }
            jSONObject.put("angle", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            int length3 = fArr2.length;
            for (int i12 = 0; i12 < length3; i12++) {
                jSONArray3.put(i12, String.valueOf(fArr2[i12]));
            }
            jSONObject.put("gyroscope", jSONArray3);
            JSONArray jSONArray4 = new JSONArray();
            int length4 = fArr3.length;
            for (int i13 = 0; i13 < length4; i13++) {
                jSONArray4.put(i13, String.valueOf(fArr3[i13]));
            }
            jSONObject.put("sdiviation", jSONArray4);
            JSONArray jSONArray5 = new JSONArray();
            int length5 = fArr.length;
            for (int i14 = 0; i14 < length5; i14++) {
                jSONArray5.put(i14, String.valueOf(fArr[i14]));
            }
            jSONObject.put("weight", jSONArray5);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("storeData", e10);
            }
        }
        C7294v.m38314b(m21595D(), jSONObject.toString());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "storeData");
        }
    }
}
