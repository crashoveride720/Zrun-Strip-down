package com.baidu.navisdk.module.powersavemode;

import android.os.SystemClock;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7278n;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.powersavemode.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5226a {

    /* JADX INFO: renamed from: a */
    private int f25493a = 0;

    /* JADX INFO: renamed from: b */
    private int f25494b = 0;

    /* JADX INFO: renamed from: c */
    private int f25495c = 100;

    /* JADX INFO: renamed from: d */
    private int f25496d = -1;

    /* JADX INFO: renamed from: e */
    private int f25497e = -1;

    /* JADX INFO: renamed from: f */
    private int f25498f = -1;

    /* JADX INFO: renamed from: g */
    private boolean f25499g = true;

    /* JADX INFO: renamed from: h */
    private boolean f25500h = false;

    /* JADX INFO: renamed from: i */
    private boolean f25501i = false;

    /* JADX INFO: renamed from: j */
    private boolean f25502j = false;

    /* JADX INFO: renamed from: k */
    private long f25503k = 0;

    /* JADX INFO: renamed from: l */
    private boolean f25504l = true;

    /* JADX INFO: renamed from: b */
    private int m24767b(int i10, boolean z10) {
        if (!this.f25501i && !this.f25502j && this.f25500h) {
            boolean z11 = this.f25504l;
            if (i10 <= 20) {
                return z11 ? C5228c.f25505a : C5229d.f25508a;
            }
            if (i10 <= 50 && !z10) {
                return z11 ? C5228c.f25506b : C5229d.f25509b;
            }
            if (i10 <= 100 && !z10) {
                return z11 ? C5228c.f25507c : C5229d.f25510c;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    private boolean m24768h() {
        int iM38178a;
        int iM24767b = m24767b(this.f25495c, this.f25499g);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "brightnessLevel:" + iM24767b);
            LogUtil.m37974e("PowerSaveMode", "mCurBatteryLevel:" + this.f25495c);
        }
        if (iM24767b != -1 && iM24767b == this.f25496d && (iM38178a = C7278n.m38178a(C4665a.m20958c().m20959a())) != this.f25496d) {
            this.f25496d = iM38178a;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaveMode", "error setlevel != curlevel：" + iM38178a);
            }
        }
        int i10 = this.f25496d;
        if (iM24767b == i10) {
            return false;
        }
        if (iM24767b == -1) {
            if (this.f25494b == 1) {
                C7278n.m38180a(C4665a.m20958c().m20959a(), this.f25504l ? 178 : 128);
            } else {
                C7278n.m38180a(C4665a.m20958c().m20959a(), this.f25493a);
            }
            C7278n.m38182b(C4665a.m20958c().m20959a(), this.f25494b);
            this.f25497e = this.f25494b;
        } else {
            if (iM24767b > this.f25493a && i10 == -1) {
                return false;
            }
            C7278n.m38182b(C4665a.m20958c().m20959a(), 0);
            C7278n.m38180a(C4665a.m20958c().m20959a(), iM24767b);
            this.f25497e = 0;
        }
        this.f25498f = this.f25496d;
        this.f25496d = iM24767b;
        this.f25503k = SystemClock.elapsedRealtime();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "adjustBrightness =" + iM24767b);
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "亮度：" + this.f25496d);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m24769a() {
        this.f25493a = C7278n.m38178a(C4665a.m20958c().m20959a());
        this.f25494b = C7278n.m38181b(C4665a.m20958c().m20959a());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "mBackupSysValue:" + this.f25493a + " mBackupSysMode:" + this.f25494b);
        }
        if (this.f25494b == 1) {
            this.f25493a = 255;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m24775c(boolean z10) {
        this.f25504l = z10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "isDayMode:" + z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m24777d(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "setTouchState =" + z10);
        }
        this.f25502j = z10;
        return m24768h();
    }

    /* JADX INFO: renamed from: e */
    public boolean m24778e() {
        int iM38181b = C7278n.m38181b(C4665a.m20958c().m20959a());
        int i10 = this.f25497e;
        if (i10 >= 0 && iM38181b != i10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaveMode", "changeByUser mode");
            }
            return true;
        }
        if (SystemClock.elapsedRealtime() - this.f25503k < 1000) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaveMode", "changeNotByUser time");
            }
            return false;
        }
        if (this.f25496d == -1 && this.f25497e == this.f25494b) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaveMode", "changeNotByUser system");
            }
            return false;
        }
        if (iM38181b != 1) {
            int iM38178a = C7278n.m38178a(C4665a.m20958c().m20959a());
            int i11 = this.f25496d;
            if (i11 != -1 && iM38178a != i11) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("PowerSaveMode", "changeByUser level" + iM38178a);
                }
                return true;
            }
            if (i11 != -1 && iM38178a == i11) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m24779f() {
        return this.f25496d != -1;
    }

    /* JADX INFO: renamed from: g */
    public boolean m24780g() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "recoveryControl:");
        }
        this.f25501i = false;
        return m24768h();
    }

    /* JADX INFO: renamed from: c */
    public int m24774c() {
        return this.f25497e;
    }

    /* JADX INFO: renamed from: d */
    public int m24776d() {
        int i10 = this.f25498f;
        return i10 == -1 ? this.f25493a : i10;
    }

    /* JADX INFO: renamed from: b */
    public int m24772b() {
        int i10 = this.f25496d;
        return i10 == -1 ? this.f25493a : i10;
    }

    /* JADX INFO: renamed from: b */
    public boolean m24773b(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "setEngineStateEnable:" + z10);
        }
        this.f25500h = z10;
        return m24768h();
    }

    /* JADX INFO: renamed from: a */
    public boolean m24770a(int i10, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "onBatteryChange :" + i10 + "isCharging:" + z10);
        }
        if (i10 >= 0) {
            this.f25495c = i10;
        }
        this.f25499g = z10;
        return m24768h();
    }

    /* JADX INFO: renamed from: a */
    public boolean m24771a(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "interruptControl:" + z10);
        }
        this.f25501i = true;
        if (z10) {
            return m24768h();
        }
        return false;
    }
}
