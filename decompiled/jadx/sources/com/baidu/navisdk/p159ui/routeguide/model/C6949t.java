package com.baidu.navisdk.p159ui.routeguide.model;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.InterfaceC3592i;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.model.datastruct.C4908n;
import com.baidu.navisdk.model.datastruct.C4909o;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.routeresultbase.framework.utils.C5277a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5303a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5304b;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5307e;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.InterfaceC5305c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.t */
/* JADX INFO: loaded from: classes3.dex */
public class C6949t {

    /* JADX INFO: renamed from: v */
    public static boolean f33772v = false;

    /* JADX INFO: renamed from: a */
    private Context f33773a;

    /* JADX INFO: renamed from: b */
    private int f33774b;

    /* JADX INFO: renamed from: c */
    private int f33775c;

    /* JADX INFO: renamed from: d */
    private String f33776d;

    /* JADX INFO: renamed from: e */
    private volatile int f33777e;

    /* JADX INFO: renamed from: f */
    private int f33778f;

    /* JADX INFO: renamed from: g */
    private int f33779g;

    /* JADX INFO: renamed from: h */
    private boolean f33780h;

    /* JADX INFO: renamed from: i */
    private C5304b f33781i;

    /* JADX INFO: renamed from: j */
    private final C5294d f33782j;

    /* JADX INFO: renamed from: k */
    private C4908n f33783k;

    /* JADX INFO: renamed from: l */
    private C4907m f33784l;

    /* JADX INFO: renamed from: m */
    private C4907m f33785m;

    /* JADX INFO: renamed from: n */
    private C4907m f33786n;

    /* JADX INFO: renamed from: o */
    private ArrayList<C4907m> f33787o;

    /* JADX INFO: renamed from: p */
    private ArrayList<C4907m> f33788p;

    /* JADX INFO: renamed from: q */
    private ArrayList<C4907m> f33789q;

    /* JADX INFO: renamed from: r */
    private final SparseArray<ArrayList<C4907m>> f33790r;

    /* JADX INFO: renamed from: s */
    private final SparseArray<ArrayList<C4907m>> f33791s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC5305c f33792t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC3592i f33793u;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.t$a */
    public class a implements InterfaceC5305c {
        public a() {
        }

        @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.InterfaceC5305c
        /* JADX INFO: renamed from: a */
        public void mo25276a(C4908n c4908n) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMeteorModel", "onDataChanged --> meteorsAllRoute = " + c4908n);
            }
            synchronized (C6949t.this) {
                try {
                    C6949t.this.m36784w();
                    C6949t.this.f33783k = c4908n;
                    if (C6949t.this.f33783k != null && !C6949t.this.f33783k.m22406c()) {
                        C6949t.this.f33777e = BNRouteGuider.getInstance().getAddDist();
                    }
                    C6949t c6949t = C6949t.this;
                    c6949t.m36790a(c6949t.f33777e, false);
                    if (C5303a.m25264c().m25268b() && C6949t.this.f33773a != null) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("RGMeteorModel", "onDataChanged --> mBrightTitle = " + C6949t.this.f33782j.f25835n);
                        }
                        C6949t.this.m36785x();
                        C7505c c7505cM25145b = C5289c.m25145b(C6949t.this.f33782j.f25835n);
                        C6949t c6949t2 = C6949t.this;
                        c6949t2.m36792a(c6949t2.f33773a, C6949t.this.f33774b, c7505cM25145b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.t$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f33796a;

        public c(C6949t c6949t, Bundle bundle) {
            this.f33796a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6823s.m34780f0().m34939s();
            C6823s.m34780f0().m34899d(this.f33796a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.t$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f33797a;

        public d(C6949t c6949t, String str) {
            this.f33797a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7411b.m39083r().m39087a("3.u.e.6", "1", null, null);
            TTSPlayerControl.playTTS(this.f33797a, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.t$e */
    public class e extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f33798a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f33799b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, String str2, int i10, boolean z10) {
            super(str, str2);
            this.f33798a = i10;
            this.f33799b = z10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C6949t.this.m36796b(this.f33798a, this.f33799b);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.t$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        private static final C6949t f33801a = new C6949t(null);
    }

    private C6949t() {
        this.f33774b = -1;
        this.f33777e = 0;
        this.f33778f = -1;
        this.f33780h = false;
        this.f33790r = new SparseArray<>();
        this.f33791s = new SparseArray<>();
        this.f33792t = new a();
        this.f33793u = new b();
        this.f33782j = new C5294d();
    }

    /* JADX INFO: renamed from: b */
    private void m36773b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMeteorModel", "testWeatherPanel: ");
        }
        this.f33778f = 0;
        C4907m c4907m = this.f33784l;
        if (c4907m != null) {
            C4907m.a aVar = c4907m.f23379d;
            if (aVar != null) {
                aVar.m22394a(i10);
                return;
            }
            return;
        }
        C4907m c4907m2 = new C4907m();
        this.f33784l = c4907m2;
        c4907m2.f23379d = new C4907m.a();
        C4907m c4907m3 = this.f33784l;
        C4907m.a aVar2 = c4907m3.f23379d;
        aVar2.f23382a = i10 + FeatureCodes.SKY_SEG;
        aVar2.f23385d = FeatureCodes.SKY_SEG;
        aVar2.f23383b = "1.9";
        aVar2.f23384c = "km";
        c4907m3.f23380e = new C4907m.c();
        C4907m c4907m4 = this.f33784l;
        C4907m.c cVar = c4907m4.f23380e;
        cVar.f23393a = 1234L;
        cVar.f23396d = "路面严重积雪";
        cVar.f23394b = "大广高速";
        cVar.f23395c = 4;
        c4907m4.f23381f = new C4907m.d();
        C4907m c4907m5 = this.f33784l;
        c4907m5.f23381f.f23401b = "-10℃";
        C4907m.a aVar3 = c4907m5.f23379d;
        if (aVar3 != null) {
            aVar3.m22394a(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m36775c(int i10, boolean z10) {
        if (z10 && this.f33783k != null) {
            m36810p();
        }
        if (EnumC7268i.PRO_NAV.m38120d() && f33772v) {
            m36773b(i10);
        }
        m36777d(i10, z10);
    }

    /* JADX INFO: renamed from: d */
    private void m36777d(int i10, boolean z10) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            m36796b(i10, z10);
        } else {
            C7418c.m39119a().mo18732a((AbstractC7421f) new e("RGMeteorModel-updateView", null, i10, z10), new C7420e(0, 2));
        }
    }

    /* JADX INFO: renamed from: t */
    public static C6949t m36781t() {
        return f.f33801a;
    }

    /* JADX INFO: renamed from: u */
    private C4907m m36782u() {
        C4908n c4908n = this.f33783k;
        if (c4908n == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMeteorModel", "getSeriousMeteorTips --> mMeteorsAllRoute is null, return null!!!");
            }
            return null;
        }
        ArrayList<C4907m> arrayListM22403b = c4908n.m22403b(this.f33774b);
        if (arrayListM22403b == null || arrayListM22403b.isEmpty()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMeteorModel", "getSeriousMeteorTips --> seriousMeteorList is empty, return null!!!");
            }
            return null;
        }
        for (C4907m c4907m : arrayListM22403b) {
            if (c4907m != null && c4907m.m22389e()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGMeteorModel", "getSeriousMeteorTips --> seriousMeteorList = " + c4907m);
                }
                return c4907m;
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "getSeriousMeteorTips --> no serious meteor, return null!!!");
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    private boolean m36783v() {
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("RGMeteorModel", "isHasWeatherData", "mCurRouteAllMeteors", this.f33789q);
        }
        ArrayList<C4907m> arrayList = this.f33789q;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        return (this.f33789q.size() == 1 && this.f33789q.get(0).f23376a == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m36784w() {
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        this.f33776d = bundle.getString("mrsl");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "refreshCurRouteMrsl --> bundle = " + bundle + ", mainRouteMrsl = " + this.f33776d);
        }
        C4908n c4908n = this.f33783k;
        if (c4908n != null) {
            this.f33775c = c4908n.m22397a(this.f33776d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public synchronized void m36785x() throws Throwable {
        try {
            try {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGMeteorModel", "updateDataByDataChanged!!!");
                }
                C4908n c4908n = this.f33783k;
                if (c4908n == null) {
                    return;
                }
                ArrayList<C4909o> arrayListM22402b = c4908n.m22402b();
                if (arrayListM22402b == null || arrayListM22402b.isEmpty()) {
                    return;
                }
                int iM15561c = C3588e.m15545k().m15561c();
                double dM15562d = C3588e.m15545k().m15562d();
                this.f33791s.clear();
                if (dM15562d == 0.0d) {
                    return;
                }
                for (int i10 = 0; i10 < arrayListM22402b.size(); i10++) {
                    C4909o c4909o = arrayListM22402b.get(i10);
                    if (c4909o != null) {
                        m36769a(i10, dM15562d, iM15561c, c4909o);
                    }
                }
                this.f33779g = iM15561c;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: y */
    private synchronized void m36786y() {
        try {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMeteorModel", "updateDataByLevel!!!");
            }
            if (C3588e.m15545k().m15561c() == this.f33779g) {
                return;
            }
            m36785x();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: z */
    private void m36787z() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "updateWeatherPanel mCurRoadGrade: " + this.f33778f);
        }
        if (this.f33778f != 0) {
            return;
        }
        if (m36805k()) {
            C6828x.m34987a().m35194Q1();
        } else {
            C6828x.m34987a().m35298h0();
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m36790a(int i10, boolean z10) {
        ArrayList<C4907m> arrayListM22408a;
        try {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMeteorModel", "updateDataByCarPoint --> carPointDistance = " + i10);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f33777e = i10;
            C4908n c4908n = this.f33783k;
            if (c4908n != null) {
                for (C4909o c4909o : c4908n.m22402b()) {
                    if (c4909o != null && (arrayListM22408a = c4909o.m22408a()) != null) {
                        Iterator<C4907m> it = arrayListM22408a.iterator();
                        while (it.hasNext()) {
                            C4907m next = it.next();
                            next.m22386b(next.m22383a() - i10);
                            if (next.m22385b() <= 0) {
                                it.remove();
                            }
                        }
                        c4909o.m22411a(arrayListM22408a);
                    }
                }
                this.f33789q = this.f33783k.m22404b(this.f33776d);
                this.f33787o = this.f33783k.m22407d(this.f33776d);
                this.f33788p = this.f33783k.m22405c(this.f33776d);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.printList("RGMeteorModel", "updateDataByCarPoint", "mCurRouteAllMeteors", this.f33789q);
            }
            if (C3588e.m15545k().m15567i()) {
                m36786y();
            }
            if (this.f33783k != null && this.f33789q != null) {
                ArrayList<C4907m> arrayList = this.f33787o;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.f33784l = null;
                } else {
                    this.f33784l = this.f33787o.get(0);
                }
                ArrayList<C4907m> arrayList2 = this.f33788p;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    this.f33785m = null;
                } else {
                    this.f33785m = this.f33788p.get(0);
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGMeteorModel", "updateDataByCarPoint --> costTime = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.printList("RGMeteorModel", "updateDataByCarPoint", "mCurRouteAllMeteors", this.f33789q);
                    LogUtil.printList("RGMeteorModel", "updateDataByCarPoint", "mCurRouteSeriousPavementMeteors", this.f33787o);
                    LogUtil.printList("RGMeteorModel", "updateDataByCarPoint", "mCurRouteSeriousMeteors", this.f33788p);
                    LogUtil.m37974e("RGMeteorModel", "updateDataByCarPoint --> mNearestSeriousPavementMeteor = " + this.f33784l);
                    LogUtil.m37974e("RGMeteorModel", "updateDataByCarPoint --> mNearestSeriousMeteor = " + this.f33785m);
                }
                m36775c(i10, z10);
                return;
            }
            this.f33789q = null;
            this.f33787o = null;
            this.f33788p = null;
            this.f33784l = null;
            this.f33790r.clear();
            this.f33791s.clear();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMeteorModel", "updateDataByCarPoint --> mCurRouteAllMeteors is null!!!");
                LogUtil.m37974e("RGMeteorModel", "updateDataByCarPoint --> costTime = " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            m36775c(i10, z10);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public String m36799e() {
        C4908n c4908n = this.f33783k;
        return JarUtils.getResources().getString(C4662R.string.nsdk_string_exterem_weather_update_time, c4908n != null ? c4908n.m22398a() : "");
    }

    /* JADX INFO: renamed from: f */
    public void m36800f() {
        if (m36804j()) {
            C5303a.m25264c().m25266a();
            BNMapController.getInstance().showLayer(35, true);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m36801g() {
        if (m36806l()) {
            C5304b c5304b = new C5304b();
            this.f33781i = c5304b;
            c5304b.m25274a(this.f33792t);
            m36812r();
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m36802h() {
        C4908n c4908n = this.f33783k;
        return c4908n == null || c4908n.m22406c();
    }

    /* JADX INFO: renamed from: i */
    public boolean m36803i() {
        ArrayList<C4907m> arrayList = this.f33787o;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public boolean m36804j() {
        return C3588e.m15545k().m15567i();
    }

    /* JADX INFO: renamed from: k */
    public boolean m36805k() {
        C4907m c4907m;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "isNeedShowWeatherPanel mCurRoadGrade:" + this.f33778f + ", mNearestSeriousPavementMeteor: " + this.f33784l);
        }
        return this.f33778f == 0 && (c4907m = this.f33784l) != null && c4907m.m22390f() && this.f33784l.m22385b() <= 20000 && this.f33784l.m22385b() > 0;
    }

    /* JADX INFO: renamed from: l */
    public boolean m36806l() {
        return C5044f.t.m23245b();
    }

    /* JADX INFO: renamed from: m */
    public void m36807m() {
        this.f33776d = "";
        this.f33775c = 0;
        this.f33777e = 0;
        this.f33778f = -1;
        this.f33789q = null;
        this.f33787o = null;
        this.f33788p = null;
        this.f33784l = null;
        this.f33785m = null;
        this.f33786n = null;
        this.f33782j.f25835n = "";
    }

    /* JADX INFO: renamed from: n */
    public void m36808n() throws Throwable {
        Context context = this.f33773a;
        if (context != null) {
            m36791a(context);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m36809o() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "showMeteorNotification() --> isShouldShowMeteorNotification = " + this.f33780h);
        }
        if (this.f33780h) {
            this.f33780h = false;
            Bundle bundle = new Bundle();
            ArrayList<Bundle> arrayList = new ArrayList<>();
            JNIGuidanceControl.getInstance().getNotificationYBarMsg(bundle, arrayList);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMeteorModel", "showMeteorNotification(), outBundle=" + bundle);
                if (arrayList.size() < 1) {
                    LogUtil.m37974e("RGMeteorModel", "showMeteorNotification(), childList invalid");
                } else {
                    Iterator<Bundle> it = arrayList.iterator();
                    while (it.hasNext()) {
                        LogUtil.m37974e("RGMeteorModel", "showMeteorNotification(), childList b:" + it.next());
                    }
                }
            }
            if (bundle.isEmpty()) {
                return;
            }
            int i10 = bundle.getInt("tipId", -1);
            String string = bundle.getString("mainTitle", "");
            if (bundle.getBoolean("showPanel", false) || TextUtils.isEmpty(string) || i10 != 46) {
                return;
            }
            C5277a.m25119a("RGMeteorModel-showMeteorNotification", new c(this, bundle));
            C5277a.m25121a("RGMeteorModel-playMeteorTTS", 5000L, new d(this, string));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX INFO: renamed from: p */
    public void m36810p() {
        String str;
        String str2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "showNearestSeriousMeteorNotification --> mNearestSeriousMeteor = " + this.f33785m + ", mLastBroadcastMeteor = " + this.f33786n);
        }
        C4907m c4907m = this.f33785m;
        if (c4907m == null || c4907m.equals(this.f33786n)) {
            return;
        }
        C4907m c4907m2 = this.f33785m;
        int i10 = c4907m2.f23379d.f23385d;
        if (i10 > 50000 || i10 <= 0 || c4907m2.equals(this.f33786n)) {
            return;
        }
        C4907m c4907m3 = this.f33785m;
        this.f33786n = c4907m3;
        boolean zM22390f = c4907m3.m22390f();
        C4907m c4907m4 = this.f33786n;
        if (zM22390f) {
            boolean zIsEmpty = TextUtils.isEmpty(c4907m4.f23380e.f23396d);
            C4907m c4907m5 = this.f33786n;
            if (!zIsEmpty) {
                str = c4907m5.f23380e.f23396d;
            } else if (TextUtils.isEmpty(c4907m5.f23380e.f23397e)) {
                str = null;
            } else {
                str = this.f33786n.f23380e.f23397e;
            }
        } else if (c4907m4.m22389e()) {
            str = this.f33786n.f23381f.f23400a;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str3 = String.format("预计即将进入%s区域", str);
        if (i10 < 1000) {
            str2 = i10 + "米";
        } else {
            str2 = (i10 / 1000) + "公里";
        }
        String str4 = String.format("预计即将进入%s区域行驶%s，请谨慎驾驶", str, str2);
        C6823s.m34780f0().m34882b(str3, C4662R.drawable.nsdk_notification_white_red_exclamation_mark);
        C7411b.m39083r().m39087a("3.u.e.6", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        TTSPlayerControl.playTTS(str4, 1);
    }

    /* JADX INFO: renamed from: q */
    public void m36811q() {
        m36800f();
        m36807m();
        this.f33781i = null;
        this.f33773a = null;
        this.f33780h = false;
    }

    /* JADX INFO: renamed from: r */
    public void m36812r() {
        boolean zM36806l = m36806l();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "updateDataByNewData --> isOpen = " + zM36806l);
        }
        C5304b c5304b = this.f33781i;
        if (c5304b == null || !zM36806l) {
            return;
        }
        c5304b.m25273a();
    }

    /* JADX INFO: renamed from: s */
    public void m36813s() {
        Context contextM34226e = C6784b.m34169g0().m34226e();
        if (contextM34226e == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGMeteorModel", "updateMeteorLayerByLevel  context == null");
                enumC7268i.m38108a("updateMeteorLayerByLevel", new NullPointerException());
                return;
            }
            return;
        }
        if (!C5303a.m25264c().m25268b() || C3588e.m15545k().m15561c() == this.f33779g) {
            return;
        }
        m36786y();
        m36792a(contextM34226e, this.f33774b, C5289c.m25145b(this.f33782j.f25835n));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.t$b */
    public class b implements InterfaceC3592i {
        public b() {
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15576a(int i10, int i11, C7505c c7505c) {
            C6949t.this.m36793a(C5303a.m25264c().m25265a(i10));
            C7411b.m39083r().m39087a("3.u.e.3", null, null, null);
            return false;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15577a(C7505c c7505c) {
            return false;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15575a(int i10) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public C4907m m36797c() {
        return this.f33784l;
    }

    /* JADX INFO: renamed from: d */
    public String m36798d() {
        return C5044f.t.m23242a();
    }

    public /* synthetic */ C6949t(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public void m36796b(int i10, boolean z10) {
        m36787z();
        boolean zM36783v = m36783v();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(VoiceErrorCode.ASR_RECOGNITION_FAILED).m19124a(Boolean.valueOf(zM36783v)).m19126a();
        }
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C4907m> m36795b() {
        ArrayList<C4907m> arrayList = this.f33787o;
        C4907m c4907m = null;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList<C4907m> arrayList2 = new ArrayList<>(this.f33787o.size());
        for (C4907m c4907m2 : this.f33787o) {
            if (!m36771a(c4907m, c4907m2)) {
                arrayList2.add(c4907m2);
                c4907m = c4907m2;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public void m36794a(boolean z10) {
        this.f33780h = z10;
    }

    /* JADX INFO: renamed from: a */
    public int m36788a() {
        return this.f33777e;
    }

    /* JADX INFO: renamed from: a */
    private void m36769a(int i10, double d10, int i11, C4909o c4909o) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "updateDataByLevel!!!");
        }
        if (c4909o == null || d10 == 0.0d) {
            return;
        }
        this.f33791s.put(i10, C5307e.m25288a(c4909o.m22408a(), i11, (((double) c4909o.m22412b()) - ((double) this.f33777e)) / d10));
    }

    /* JADX INFO: renamed from: a */
    public void m36791a(Context context) throws Throwable {
        if (this.f33783k == null) {
            return;
        }
        m36784w();
        m36785x();
        m36792a(context, this.f33775c, null);
    }

    /* JADX INFO: renamed from: a */
    public void m36793a(C3587d c3587d) {
        m36792a(this.f33773a, this.f33774b, C5289c.m25139a(c3587d));
    }

    /* JADX INFO: renamed from: a */
    public void m36792a(Context context, int i10, C7505c c7505c) {
        C4907m c4907mM36767a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMeteorModel", "showRouteMeteorLayer --> context = " + context + ", routeIndex = " + i10 + ", curHighLightRouteIndex = " + this.f33774b + ", size = " + this.f33791s.size() + ", point = " + c7505c);
        }
        this.f33773a = context;
        this.f33774b = i10;
        if (i10 >= 0 && i10 < this.f33791s.size()) {
            this.f33782j.f25835n = "";
            ArrayList<C4907m> arrayList = this.f33791s.get(i10);
            if (c7505c == null) {
                c4907mM36767a = m36782u();
            } else {
                c4907mM36767a = m36767a(c7505c);
            }
            C7505c c7505c2 = c4907mM36767a != null ? c4907mM36767a.f23378c.f23389d : c7505c;
            if (c4907mM36767a != null && arrayList != null && !arrayList.isEmpty() && !arrayList.contains(c4907mM36767a)) {
                int i11 = 0;
                while (true) {
                    if (i11 >= arrayList.size()) {
                        i11 = 0;
                        break;
                    }
                    C4907m c4907m = arrayList.get(i11);
                    if (c4907m != null && c4907m.f23379d.f23382a - c4907mM36767a.f23379d.f23382a > 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 <= 0) {
                    arrayList.add(c4907mM36767a);
                } else {
                    arrayList.add(i11, c4907mM36767a);
                }
                c7505c2 = c4907mM36767a.f23378c.f23389d;
                C7411b.m39083r().m39089b("3.u.e.4");
            }
            BNMapController.getInstance().showLayer(35, false);
            C5303a.m25264c().m25267a(context, arrayList, c7505c2, this.f33782j, this.f33793u, true);
            return;
        }
        C5303a.m25264c().m25267a(context, new ArrayList<>(), null, this.f33782j, this.f33793u, true);
    }

    /* JADX INFO: renamed from: a */
    private C4907m m36767a(C7505c c7505c) {
        C4908n c4908n;
        ArrayList<C4907m> arrayListM22399a;
        if (c7505c != null && (c4908n = this.f33783k) != null && (arrayListM22399a = c4908n.m22399a(this.f33774b)) != null && arrayListM22399a.size() > 0) {
            for (C4907m c4907m : arrayListM22399a) {
                if (c7505c.m39797a(c4907m.f23378c.f23389d)) {
                    return c4907m;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private boolean m36771a(C4907m c4907m, C4907m c4907m2) {
        if (c4907m == null && c4907m2 == null) {
            return true;
        }
        return c4907m != null && c4907m2 != null && TextUtils.equals(c4907m.f23381f.f23400a, c4907m2.f23381f.f23400a) && TextUtils.equals(c4907m.f23380e.f23394b, c4907m2.f23380e.f23394b) && TextUtils.equals(c4907m.f23380e.f23396d, c4907m2.f23380e.f23396d) && TextUtils.equals(c4907m.f23380e.f23397e, c4907m2.f23380e.f23397e);
    }

    /* JADX INFO: renamed from: a */
    public void m36789a(int i10) {
        if (m36806l()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMeteorModel", "roadGradeChange: " + i10 + ", lastRoadGrade: " + this.f33778f);
            }
            int i11 = this.f33778f;
            if (i11 == 0 && i10 != 0) {
                this.f33778f = i10;
                C6828x.m34987a().m35298h0();
            } else if (i11 != 0 && i10 == 0) {
                this.f33778f = i10;
                m36787z();
            } else {
                this.f33778f = i10;
            }
        }
    }
}
