package com.baidu.navisdk.comapi.commontool;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4760h;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7288s;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: loaded from: classes2.dex */
public class BNPowerSaver extends C4543c {

    /* JADX INFO: renamed from: l */
    private static final String f21759l = SDKDebugFileUtil.POWER_SAVE_LOG + C7288s.m38272b();

    /* JADX INFO: renamed from: a */
    private Activity f21760a;

    /* JADX INFO: renamed from: b */
    private boolean f21761b;

    /* JADX INFO: renamed from: c */
    private BatteryReceiver f21762c;

    /* JADX INFO: renamed from: d */
    private int f21763d;

    /* JADX INFO: renamed from: e */
    private int f21764e;

    /* JADX INFO: renamed from: f */
    private long f21765f;

    /* JADX INFO: renamed from: g */
    private boolean f21766g;

    /* JADX INFO: renamed from: h */
    private boolean f21767h;

    /* JADX INFO: renamed from: i */
    private int f21768i;

    /* JADX INFO: renamed from: j */
    private HandlerC7426a f21769j;

    /* JADX INFO: renamed from: k */
    private AbstractC7421f f21770k;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.BNPowerSaver$a */
    public class C4545a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.BNPowerSaver$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BNPowerSaver.this.m20112e();
            }
        }

        public C4545a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            BNPowerSaver.this.m20118h();
            BNPowerSaver.this.f21769j.postDelayed(new a(), 60000L);
            if (BNPowerSaver.this.f21768i != 0) {
                return null;
            }
            boolean z10 = BNPowerSaver.this.f21767h;
            BNPowerSaver bNPowerSaver = BNPowerSaver.this;
            if (z10) {
                if (bNPowerSaver.f21763d <= 20 && !BNPowerSaver.this.f21766g) {
                    return null;
                }
                try {
                    BNPowerSaver.this.m20117g();
                    return null;
                } catch (Throwable th2) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "stopSaveMode - Exception : " + th2.toString());
                    return null;
                }
            }
            if (bNPowerSaver.f21763d > 20 || BNPowerSaver.this.f21766g) {
                return null;
            }
            try {
                BNPowerSaver.this.m20115f();
                return null;
            } catch (Throwable th3) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "startSaveMode - Exception : " + th3.toString());
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.BNPowerSaver$b */
    public static class C4546b {

        /* JADX INFO: renamed from: a */
        private static BNPowerSaver f21774a = new BNPowerSaver(null);
    }

    private BNPowerSaver() {
        this.f21761b = false;
        this.f21763d = 0;
        this.f21764e = -1;
        this.f21765f = -1L;
        this.f21766g = false;
        this.f21767h = false;
        this.f21768i = 0;
        this.f21769j = new HandlerC7426a("PS");
        this.f21770k = new C4545a("mOnBatteryChangedTask", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public synchronized void m20112e() {
        if (this.f21760a != null && this.f21762c == null) {
            LogUtil.m37974e("PowerSaver", "registerBatteryReceiver");
            IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            BatteryReceiver batteryReceiver = new BatteryReceiver(this, null);
            this.f21762c = batteryReceiver;
            try {
                int i10 = Build.VERSION.SDK_INT;
                Activity activity = this.f21760a;
                if (i10 >= 33) {
                    activity.registerReceiver(batteryReceiver, intentFilter, 4);
                } else {
                    activity.registerReceiver(batteryReceiver, intentFilter);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m20115f() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaver", "startSaveMode: isPowerSaveMode " + this.f21767h);
        }
        if (C4820j.m21710e() && !this.f21767h) {
            this.f21767h = true;
            notifyObservers(1, this.f21763d, null);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaver", "startSaveMode toast - BNSettingManager.getVoiceMode() = " + BNCommSettingManager.getInstance().getVoiceMode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m20117g() {
        LogUtil.m37974e("PowerSaver", "stopSaveMode: isPowerSaveMode " + this.f21767h);
        if (C4820j.m21710e() && this.f21767h) {
            this.f21767h = false;
            notifyObservers(2, this.f21763d, null);
        }
    }

    public static BNPowerSaver getInstance() {
        return C4546b.f21774a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public synchronized void m20118h() {
        if (this.f21760a != null && this.f21762c != null) {
            LogUtil.m37974e("PowerSaver", "unregisterBatteryReceiver");
            try {
                this.f21760a.unregisterReceiver(this.f21762c);
            } catch (Exception unused) {
            }
            this.f21762c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20124a(int i10) {
        this.f21768i = i10;
        if (this.f21761b) {
            m20112e();
            if (i10 == 0) {
                return;
            }
            HandlerC7426a handlerC7426a = this.f21769j;
            if (i10 == 1) {
                handlerC7426a.removeCallbacksAndMessages(null);
                try {
                    m20115f();
                    return;
                } catch (Throwable th2) {
                    LogUtil.m37974e("PowerSaver", "startSaveMode - Exception : " + th2.toString());
                    return;
                }
            }
            handlerC7426a.removeCallbacksAndMessages(null);
            try {
                m20117g();
            } catch (Throwable th3) {
                LogUtil.m37974e("PowerSaver", "stopSaveMode - Exception : " + th3.toString());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m20127c() {
        if (this.f21761b) {
            m20118h();
            this.f21769j.removeCallbacksAndMessages(null);
            this.f21761b = false;
            try {
                m20117g();
            } catch (Throwable unused) {
            }
            this.f21760a = null;
            C7411b.m39083r().m39087a("8.8", (SystemClock.elapsedRealtime() - this.f21765f) + "", (this.f21763d - this.f21764e) + "", null);
            if (LogUtil.LOGGABLE) {
                SDKDebugFileUtil.get(f21759l, false, false).add("==end==");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m20126b() {
        return this.f21766g;
    }

    public class BatteryReceiver extends BroadcastReceiver {
        private BatteryReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                int i10 = intent.getExtras().getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                int i11 = intent.getExtras().getInt("scale", 100);
                if (100 == i11 || i11 == 0) {
                    BNPowerSaver.this.f21763d = i10;
                } else {
                    BNPowerSaver.this.f21763d = (i10 * 100) / i11;
                }
                if (BNPowerSaver.this.f21764e < 0) {
                    BNPowerSaver bNPowerSaver = BNPowerSaver.this;
                    bNPowerSaver.f21764e = bNPowerSaver.f21763d;
                }
                int intExtra = intent.getIntExtra("status", 1);
                BNPowerSaver bNPowerSaver2 = BNPowerSaver.this;
                if (2 == intExtra) {
                    bNPowerSaver2.f21766g = true;
                } else {
                    bNPowerSaver2.f21766g = false;
                }
                LogUtil.m37974e("PowerSaver", "recv BATTERY_CHANGED: level " + i10 + ", charging " + BNPowerSaver.this.f21766g);
                C7418c.m39119a().mo18732a(BNPowerSaver.this.f21770k, new C7420e(2, 0));
            }
            C4751a.m21395a().m21403a(new C4760h(BNPowerSaver.this.f21766g, BNPowerSaver.this.f21763d));
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C7288s.m38269a());
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(BNPowerSaver.this.f21763d);
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(BNPowerSaver.this.f21766g);
                sb2.append(',');
                sb2.append(BNSettingManager.getPowerSaveMode() != 2);
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(BNSettingManager.isLightSavePowerEnabled());
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(C7255b0.m38006t());
                SDKDebugFileUtil.get(BNPowerSaver.f21759l, false, false).add(sb2.toString());
            }
        }

        public /* synthetic */ BatteryReceiver(BNPowerSaver bNPowerSaver, C4545a c4545a) {
            this();
        }
    }

    public /* synthetic */ BNPowerSaver(C4545a c4545a) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public int m20123a() {
        return this.f21763d;
    }

    /* JADX INFO: renamed from: a */
    public void m20125a(Activity activity) {
        if (this.f21761b || activity == null) {
            return;
        }
        this.f21760a = activity;
        this.f21768i = BNCommSettingManager.getInstance().getPowerSaveMode();
        this.f21761b = true;
        this.f21764e = -1;
        this.f21765f = SystemClock.elapsedRealtime();
        m20124a(this.f21768i);
        if (LogUtil.LOGGABLE) {
            SDKDebugFileUtil.get(f21759l, false, false).add("==start==");
        }
    }
}
