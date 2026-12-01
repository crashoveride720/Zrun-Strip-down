package com.baidu.navisdk.skyeye.log;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.navisdk.debug.C4653b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.skyeye.C6434b;
import com.baidu.navisdk.skyeye.event.C6436a;
import com.baidu.navisdk.skyeye.event.C6438c;
import com.baidu.navisdk.skyeye.event.C6439d;
import com.baidu.navisdk.skyeye.event.C6441f;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.umeng.analytics.pro.C11869f;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.skyeye.log.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6445c {

    /* JADX INFO: renamed from: b */
    private Context f29760b;

    /* JADX INFO: renamed from: c */
    private SharedPreferences f29761c;

    /* JADX INFO: renamed from: d */
    private SharedPreferences.Editor f29762d;

    /* JADX INFO: renamed from: a */
    private C6443a f29759a = null;

    /* JADX INFO: renamed from: e */
    private String f29763e = null;

    /* JADX INFO: renamed from: f */
    private int f29764f = 0;

    /* JADX INFO: renamed from: g */
    private long f29765g = 0;

    /* JADX INFO: renamed from: h */
    private C4751a.a f29766h = new a();

    /* JADX INFO: renamed from: i */
    private Handler f29767i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j */
    private Runnable f29768j = new b();

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.log.c$a */
    public class a implements C4751a.a {
        public a() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            boolean zM31420a = C6445c.this.m31420a(obj);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - C6445c.this.f29765g < 60000) {
                EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
                if (enumC7268i.m38114b()) {
                    enumC7268i.m38112b("time < 60");
                }
                zM31420a = false;
            } else {
                C6445c.this.f29765g = jElapsedRealtime;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38121e(obj.getClass().getSimpleName() + " canUpload " + zM31420a);
            }
            if (zM31420a) {
                C6445c.m31421b(C6445c.this);
                enumC7268i2.m38104a("start auto upload".concat(obj.getClass().getSimpleName()));
                if (!TextUtils.isEmpty(C6445c.this.f29763e)) {
                    C6433a.m31364m().m31369a(512, 2, "致命错误" + C6445c.this.f29763e);
                    C7411b.m39083r().mo21702a("7.2.3.2", C6445c.this.f29763e);
                } else if (obj instanceof C6436a) {
                    C6433a.m31364m().m31369a(128, 2, "拉取历史日志");
                    C7411b.m39083r().m39089b("7.2.3.3");
                } else {
                    C6433a.m31364m().m31369a(1024, 2, "自动回传");
                    C7411b.m39083r().m39089b("7.2.3.1");
                }
                C6445c.this.f29763e = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.log.c$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6445c.this.m31431k();
        }
    }

    public C6445c(Context context) {
        this.f29760b = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("nav_eye_spy", 0);
        this.f29761c = sharedPreferences;
        this.f29762d = sharedPreferences.edit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m31420a(Object obj) {
        C6444b c6444b = this.f29759a.f29744i;
        if (c6444b == null) {
            return false;
        }
        int i10 = c6444b.f29752h;
        if (i10 >= 0 && this.f29764f >= i10) {
            EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38112b("mUploadTimes fail " + this.f29764f);
            }
            return false;
        }
        if (c6444b.f29754j && this.f29763e == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
            if (enumC7268i2.m38114b()) {
                enumC7268i2.m38112b("mAutoUploadNeedFatal fatal is null");
            }
            return false;
        }
        if (c6444b.f29745a == 1 && !C7257c0.m38018e(this.f29760b)) {
            EnumC7268i enumC7268i3 = EnumC7268i.EYE_SPY;
            if (enumC7268i3.m38114b()) {
                enumC7268i3.m38112b("wifi not connected");
            }
            return false;
        }
        if (!TextUtils.isEmpty(c6444b.f29757m) && (obj instanceof C6436a) && c6444b.f29757m.contains("[AppStart]")) {
            return true;
        }
        int i11 = c6444b.f29755k;
        if (i11 != 0 && (obj instanceof C6439d) && (i11 & ((C6439d) obj).f29735a) != 0) {
            return true;
        }
        int i12 = c6444b.f29756l;
        if (i12 != 0 && (obj instanceof C6441f) && (i12 & ((C6441f) obj).f29735a) != 0) {
            return true;
        }
        if (!TextUtils.isEmpty(c6444b.f29758n) && (obj instanceof C6438c)) {
            String str = ((C6438c) obj).f29734a;
            if (c6444b.f29758n.contains("[" + str + "]") || c6444b.f29758n.equals("[all]")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private void m31425e() {
        if (this.f29761c.contains("record_config") || this.f29761c.contains(C11869f.f67455p)) {
            this.f29762d.remove("record_config");
            this.f29762d.remove(C11869f.f67455p);
            this.f29762d.apply();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m31426f() {
        EnumC7268i.m38102b(0);
        EnumC7268i.m38099a(0L);
    }

    /* JADX INFO: renamed from: g */
    private void m31427g() {
        C4653b.m20865k().m20869a();
    }

    /* JADX INFO: renamed from: h */
    private int m31428h() {
        return this.f29761c.getInt("id", -1);
    }

    /* JADX INFO: renamed from: i */
    private void m31429i() {
        EnumC7268i.m38102b(this.f29759a.f29738c);
        EnumC7268i.m38099a(this.f29759a.f29739d);
    }

    /* JADX INFO: renamed from: j */
    private void m31430j() {
        this.f29767i.removeCallbacks(this.f29768j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m31431k() {
        EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setRecordTimeOut");
        }
        m31437d();
        m31426f();
        m31425e();
        m31430j();
        C6443a c6443a = this.f29759a;
        if (c6443a != null) {
            m31416a(c6443a.f29736a);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m31435b(String str) {
        C6444b c6444b;
        this.f29763e = str;
        C6443a c6443a = this.f29759a;
        if (c6443a == null || (c6444b = c6443a.f29744i) == null || TextUtils.isEmpty(c6444b.f29758n)) {
            return;
        }
        C6434b.m31382a().m21407b(new C6438c(str), 2000);
    }

    /* JADX INFO: renamed from: c */
    public void m31436c() {
        if ((this.f29759a.f29743h & 2) == 0) {
            EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("startMonitor fail " + this.f29759a.f29743h);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38121e("startMonitor mReportConfig = " + this.f29759a.f29744i);
        }
        C6444b c6444b = this.f29759a.f29744i;
        if (c6444b == null) {
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38121e("reportConfig is null ");
                return;
            }
            return;
        }
        if (c6444b.f29755k != 0) {
            C6434b.m31382a().m21400a(this.f29766h, C6439d.class, new Class[0]);
        }
        if (c6444b.f29756l != 0) {
            C6434b.m31382a().m21400a(this.f29766h, C6441f.class, new Class[0]);
        }
        if (!TextUtils.isEmpty(c6444b.f29758n)) {
            C6434b.m31382a().m21400a(this.f29766h, C6438c.class, new Class[0]);
        }
        if (TextUtils.isEmpty(c6444b.f29757m) || !c6444b.f29757m.contains("[AppStart]")) {
            return;
        }
        C6434b.m31382a().m21400a(this.f29766h, C6436a.class, new Class[0]);
    }

    /* JADX INFO: renamed from: d */
    public void m31437d() {
        C6434b.m31382a().m21399a(this.f29766h);
    }

    /* JADX INFO: renamed from: b */
    public C6443a m31434b() {
        return this.f29759a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m31421b(C6445c c6445c) {
        int i10 = c6445c.f29764f;
        c6445c.f29764f = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: c */
    private void m31423c(String str) {
        this.f29762d.putString("record_config", str);
        this.f29762d.putLong(C11869f.f67455p, System.currentTimeMillis());
        this.f29762d.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m31432a() {
        String string = this.f29761c.getString("record_config", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            m31418a(new JSONObject(string), true);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LOG", e10.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31433a(String str) {
        if (TextUtils.isEmpty(str)) {
            if (this.f29759a != null) {
                m31431k();
            }
            if (m31428h() != -1) {
                m31427g();
                m31416a(-1);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.f29761c.getString("record_config", null), str)) {
            return;
        }
        try {
            m31418a(new JSONObject(str), false);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LOG", e10.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31418a(JSONObject jSONObject, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("handleRecord isLocal " + z10 + " obj :" + jSONObject);
        }
        C6443a c6443a = new C6443a();
        this.f29759a = c6443a;
        c6443a.m31408a(jSONObject);
        C4653b.m20865k().m20870a(this.f29759a.f29742g);
        if (this.f29759a.f29736a == m31428h()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("handleRecord return id hasTimeOut ");
                return;
            }
            return;
        }
        C6443a c6443a2 = this.f29759a;
        if (!c6443a2.f29737b) {
            m31431k();
            return;
        }
        long jM31412a = m31412a(c6443a2, z10);
        if (enumC7268i.m38114b()) {
            enumC7268i.m38112b("getDelayTime " + jM31412a);
        }
        if (jM31412a <= 0) {
            m31431k();
            return;
        }
        m31429i();
        m31417a(jM31412a);
        m31436c();
        if (z10) {
            return;
        }
        m31423c(jSONObject.toString());
        this.f29762d.putLong(C11869f.f67455p, System.currentTimeMillis()).apply();
    }

    /* JADX INFO: renamed from: a */
    private long m31412a(C6443a c6443a, boolean z10) {
        long j10 = c6443a.f29741f * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = j10 - jCurrentTimeMillis;
        if (j11 < 0) {
            return -1L;
        }
        if (z10) {
            return Math.min((((long) c6443a.f29740e) * 1000) - (jCurrentTimeMillis - this.f29761c.getLong(C11869f.f67455p, 0L)), j11);
        }
        return Math.min(j11, ((long) this.f29759a.f29740e) * 1000);
    }

    /* JADX INFO: renamed from: a */
    private void m31417a(long j10) {
        EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("startTimeOut duration :" + j10);
        }
        m31430j();
        this.f29767i.postDelayed(this.f29768j, j10);
    }

    /* JADX INFO: renamed from: a */
    private void m31416a(int i10) {
        this.f29762d.putInt("id", i10);
        this.f29762d.apply();
    }
}
