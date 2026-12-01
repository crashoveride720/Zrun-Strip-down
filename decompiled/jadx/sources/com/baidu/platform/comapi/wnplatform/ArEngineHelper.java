package com.baidu.platform.comapi.wnplatform;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.p055ar.NavigationController;
import com.baidu.p055ar.NavigationType;
import com.baidu.p055ar.bean.DuMixARConfig;
import com.baidu.p055ar.marker.IMarkerStateListener;
import com.baidu.p055ar.marker.model.Segments;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p199k.C7759b;
import com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ArEngineHelper {

    /* JADX INFO: renamed from: a */
    private ViewGroup f37964a;

    /* JADX INFO: renamed from: c */
    private Context f37966c;

    /* JADX INFO: renamed from: f */
    private ViewGroup f37969f;

    /* JADX INFO: renamed from: g */
    private NavigationController f37970g;

    /* JADX INFO: renamed from: j */
    private List<Segments> f37973j;

    /* JADX INFO: renamed from: k */
    private double[] f37974k;

    /* JADX INFO: renamed from: l */
    private List<double[]> f37975l;

    /* JADX INFO: renamed from: m */
    private int f37976m;

    /* JADX INFO: renamed from: n */
    private double[] f37977n;

    /* JADX INFO: renamed from: o */
    private double[] f37978o;

    /* JADX INFO: renamed from: b */
    private boolean f37965b = false;

    /* JADX INFO: renamed from: d */
    private boolean f37967d = false;

    /* JADX INFO: renamed from: e */
    private boolean f37968e = false;

    /* JADX INFO: renamed from: h */
    private boolean f37971h = false;

    /* JADX INFO: renamed from: i */
    private int f37972i = 0;

    /* JADX INFO: renamed from: p */
    private NavigationType f37979p = NavigationType.ARIMU;

    public static class Holder {

        /* JADX INFO: renamed from: a */
        static final ArEngineHelper f37981a = new ArEngineHelper();

        private Holder() {
        }
    }

    public class SupportType {
    }

    public class VIOReverseType {
    }

    /* JADX INFO: renamed from: a */
    public void m41876a(List<Segments> list, String str) {
        try {
            if (!this.f37965b || !m41881d()) {
                this.f37973j = list;
                return;
            }
            if (this.f37970g != null) {
                AbstractC7847b abstractC7847bM41020G = C7699b.m41013m().m41020G();
                if (abstractC7847bM41020G instanceof C7759b) {
                    C7759b c7759b = (C7759b) abstractC7847bM41020G;
                    if (c7759b.m41601w() != null) {
                        c7759b.m41601w().mo41835a(false);
                    }
                }
                if (list == null || list.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < list.size(); i10++) {
                    list.get(i10);
                }
                this.f37970g.postNavigationRoute(list);
                C7699b.m41013m().m41081b("postNavigationRoute!!!" + list.size() + str);
                this.f37973j = null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m41879b(boolean z10) {
        if (z10) {
            MapTaskManager.postToMainThread(new Runnable() { // from class: com.baidu.platform.comapi.wnplatform.ArEngineHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    ArEngineHelper.m41871a().m41876a(ArEngineHelper.this.f37973j, "runVIOIMU");
                }
            }, 0L);
        }
        this.f37967d = z10;
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m41880c() {
        return this.f37971h;
    }

    /* JADX INFO: renamed from: d */
    public boolean m41881d() {
        return this.f37967d;
    }

    /* JADX INFO: renamed from: e */
    public NavigationType m41882e() {
        return this.f37979p;
    }

    /* JADX INFO: renamed from: f */
    public void m41883f() {
        if (this.f37970g != null) {
            C7699b.m41013m().m41081b("onDestroy");
            this.f37970g.onDestroy();
            this.f37970g = null;
            this.f37973j = null;
            this.f37975l = null;
            this.f37974k = null;
            this.f37978o = null;
            this.f37977n = null;
            this.f37968e = false;
            this.f37967d = false;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m41884g() {
        ViewGroup viewGroup = this.f37969f;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (this.f37970g != null) {
            C7699b.m41013m().m41081b("onPause");
            AbstractC7847b abstractC7847bM41020G = C7699b.m41013m().m41020G();
            if ((abstractC7847bM41020G instanceof C7759b) && ((C7759b) abstractC7847bM41020G).m41601w().mo41838b()) {
                this.f37970g.onPause();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m41885h() {
        ViewGroup viewGroup = this.f37969f;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        try {
            if (this.f37970g == null) {
                return true;
            }
            C7699b.m41013m().m41081b("resume");
            this.f37970g.onResume();
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m41886i() {
        ViewGroup viewGroup = this.f37969f;
        if (viewGroup != null) {
            viewGroup.removeView(this.f37964a);
            this.f37964a = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public NavigationController m41878b() {
        return this.f37970g;
    }

    /* JADX INFO: renamed from: a */
    public static ArEngineHelper m41871a() {
        return Holder.f37981a;
    }

    /* JADX INFO: renamed from: a */
    public void m41877a(boolean z10) {
        List<Segments> list;
        this.f37965b = z10;
        if (!z10 || (list = this.f37973j) == null) {
            return;
        }
        m41876a(list, "caseOK");
    }

    /* JADX INFO: renamed from: a */
    public void m41875a(IMarkerStateListener iMarkerStateListener) {
        NavigationController navigationController = this.f37970g;
        if (navigationController != null) {
            navigationController.setMarkerStateListener(iMarkerStateListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41873a(int i10) {
        NavigationController navigationController = this.f37970g;
        if (navigationController != null) {
            this.f37976m = i10;
            navigationController.updateMeters(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41874a(Activity activity, RelativeLayout relativeLayout, boolean z10) {
        try {
            if (this.f37970g != null) {
                return;
            }
            this.f37968e = false;
            this.f37967d = false;
            if (activity == null) {
                return;
            }
            this.f37966c = activity;
            this.f37970g = new NavigationController();
            C7699b.m41013m().m41081b("create surface" + this.f37979p);
            this.f37964a = this.f37970g.createGLSurfaceViewWithSize(activity, this.f37979p, z10);
            relativeLayout.addView(this.f37964a, 0, new RelativeLayout.LayoutParams(-1, -1));
            this.f37969f = relativeLayout;
            if (z10) {
                DuMixARConfig.setCuid(SyncSysInfo.getCid());
            }
            this.f37965b = false;
            this.f37971h = false;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
