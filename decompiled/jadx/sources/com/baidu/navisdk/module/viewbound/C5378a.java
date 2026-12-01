package com.baidu.navisdk.module.viewbound;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.viewbound.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5378a {

    /* JADX INFO: renamed from: h */
    private static C5378a f26300h = null;

    /* JADX INFO: renamed from: i */
    private static volatile boolean f26301i = false;

    /* JADX INFO: renamed from: a */
    private int f26302a;

    /* JADX INFO: renamed from: b */
    private int f26303b;

    /* JADX INFO: renamed from: c */
    private ArrayList<Bundle> f26304c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    private ArrayList<Bundle> f26305d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private ArrayList<InterfaceC4673a0> f26306e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    private AbstractC7421f f26307f = new a("RGUIViewBoundManager-".concat(C5378a.class.getSimpleName()), null);

    /* JADX INFO: renamed from: g */
    private AbstractC7421f f26308g = new b("RGUIViewBoundManager-".concat(C5378a.class.getSimpleName()), null);

    /* JADX INFO: renamed from: com.baidu.navisdk.module.viewbound.a$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5378a.this.m25797a(500);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.viewbound.a$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5378a.this.m25797a(0);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25797a(int i10) {
        if (f26301i) {
            f26301i = false;
            m25804h();
            boolean zM25802f = m25802f();
            if (zM25802f) {
                BNMapController.getInstance().setUIViewBound(this.f26305d, i10);
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("setUIViewBound", "isAllowPost = " + zM25802f + ", mTempRectList.size= " + this.f26305d.size());
                LogUtil.printList("RGUIViewBoundManager", "setUIViewBound", "mTempRectList", this.f26305d);
            }
            this.f26304c.clear();
            this.f26304c.addAll(this.f26305d);
            this.f26305d.clear();
            this.f26306e.clear();
        }
    }

    /* JADX INFO: renamed from: e */
    public static C5378a m25801e() {
        if (f26300h == null) {
            synchronized (C5378a.class) {
                try {
                    if (f26300h == null) {
                        f26300h = new C5378a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f26300h;
    }

    /* JADX INFO: renamed from: f */
    private boolean m25802f() {
        int iM25803g = m25803g();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGUIViewBoundManager", "isAllowPost,ret:" + iM25803g);
        }
        return iM25803g >= 0;
    }

    /* JADX INFO: renamed from: g */
    private int m25803g() {
        int i10;
        String str;
        String str2 = "top";
        if (this.f26305d.size() != this.f26304c.size()) {
            for (int i11 = 0; this.f26305d.size() > 0 && i11 < this.f26305d.size(); i11++) {
                Bundle bundle = this.f26305d.get(i11);
                if (!m25800a(bundle.getInt("left", 0), bundle.getInt("top", 0), bundle.getInt("right", 0), bundle.getInt("bottom", 0))) {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (!enumC7268i.m38120d()) {
                        return -2;
                    }
                    enumC7268i.m38122e("setUIViewBound", "isAllowPost-> 检查ui范围超出屏幕，抛弃本次post!");
                    return -2;
                }
            }
            return 0;
        }
        if (this.f26305d.size() <= 0) {
            return -1;
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int size = this.f26305d.size();
            ArrayList<Bundle> arrayList = this.f26304c;
            if (i12 >= size) {
                return i13 != arrayList.size() ? 1 : -4;
            }
            Bundle bundle2 = arrayList.get(i12);
            Bundle bundle3 = this.f26305d.get(i12);
            if (bundle2 == null || bundle3 == null) {
                i10 = i12;
                str = str2;
            } else {
                int i14 = bundle2.getInt("left", 0);
                int i15 = bundle2.getInt(str2, 0);
                int i16 = bundle2.getInt("right", 0);
                int i17 = bundle2.getInt("bottom", 0);
                int i18 = bundle3.getInt("left", 0);
                i10 = i12;
                int i19 = bundle3.getInt(str2, 0);
                str = str2;
                int i20 = bundle3.getInt("right", 0);
                int i21 = bundle3.getInt("bottom", 0);
                if (!m25800a(i18, i19, i20, i21)) {
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (!enumC7268i2.m38120d()) {
                        return -3;
                    }
                    enumC7268i2.m38122e("setUIViewBound", "isAllowPost-> 检查ui范围超出屏幕，抛弃本次post!");
                    return -3;
                }
                if (i14 == i18 && i15 == i19 && i16 == i20 && i17 == i21) {
                    i13++;
                }
            }
            i12 = i10 + 1;
            str2 = str;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m25804h() {
        View[] viewArrMo21135k;
        if (this.f26306e.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < this.f26306e.size(); i10++) {
            InterfaceC4673a0 interfaceC4673a0 = this.f26306e.get(i10);
            if (interfaceC4673a0 != null && (viewArrMo21135k = interfaceC4673a0.mo21135k()) != null && viewArrMo21135k.length > 0) {
                Rect rect = new Rect();
                for (int i11 = 0; i11 < viewArrMo21135k.length; i11++) {
                    View view = viewArrMo21135k[i11];
                    if (view != null) {
                        view.getGlobalVisibleRect(rect);
                        m25799a(rect);
                        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RGUIViewBoundManager", viewArrMo21135k[i11].getClass().getName() + " :" + rect.left + SystemInfoUtil.COMMA + rect.right + ", " + rect.top + SystemInfoUtil.COMMA + rect.bottom + SystemInfoUtil.COMMA + viewArrMo21135k[i11].getTag());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25810b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGUIViewBoundManager", "clearUIViewBound");
        }
        this.f26304c.clear();
        this.f26305d.clear();
        this.f26306e.clear();
        BNMapController.getInstance().setUIViewBound(this.f26304c, -1);
    }

    /* JADX INFO: renamed from: c */
    public void m25811c() {
        m25812d();
        m25810b();
    }

    /* JADX INFO: renamed from: d */
    public void m25812d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGUIViewBoundManager", "resetData");
        }
        this.f26304c.clear();
        this.f26305d.clear();
        this.f26306e.clear();
        this.f26302a = 0;
        this.f26303b = 0;
        f26301i = false;
        m25808a();
    }

    /* JADX INFO: renamed from: a */
    public Bundle m25805a(int i10, Rect rect) {
        Bundle bundle = null;
        if (rect != null) {
            try {
                Bundle bundle2 = new Bundle();
                try {
                    bundle2.putInt("type", i10);
                    bundle2.putInt("left", Math.max(rect.left + this.f26302a, 0));
                    bundle2.putInt("top", Math.max(rect.top + this.f26303b, 0));
                    bundle2.putInt("right", Math.max(rect.right + this.f26302a, 0));
                    bundle2.putInt("bottom", Math.max(rect.bottom + this.f26303b, 0));
                    return bundle2;
                } catch (Exception e10) {
                    e = e10;
                    bundle = bundle2;
                    if (EnumC7268i.PRO_NAV.m38120d()) {
                        LogUtil.printException("generateViewLocationBundle", e);
                    }
                    return bundle;
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    private void m25799a(Rect... rectArr) {
        Bundle bundleM25805a;
        if (rectArr == null || rectArr.length <= 0) {
            return;
        }
        for (Rect rect : rectArr) {
            if (rect != null && ((rect.left > 0 || rect.top > 0 || rect.bottom > 0 || rect.right > 0) && (bundleM25805a = m25805a(0, rect)) != null)) {
                this.f26305d.add(bundleM25805a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C5378a m25807a(InterfaceC4673a0... interfaceC4673a0Arr) {
        if (interfaceC4673a0Arr != null && interfaceC4673a0Arr.length > 0) {
            for (InterfaceC4673a0 interfaceC4673a0 : interfaceC4673a0Arr) {
                if (interfaceC4673a0 != null && !this.f26306e.contains(interfaceC4673a0)) {
                    this.f26306e.add(interfaceC4673a0);
                }
            }
        }
        return m25801e();
    }

    /* JADX INFO: renamed from: a */
    public C5378a m25806a(int i10, int i11) {
        this.f26302a = i10;
        this.f26303b = i11;
        return m25801e();
    }

    /* JADX INFO: renamed from: a */
    public void m25809a(long j10) {
        if (f26301i) {
            return;
        }
        f26301i = true;
        if (j10 == 0) {
            C7418c.m39119a().mo39124a(this.f26308g, new C7420e(2, 0), 0L);
        } else {
            C7418c.m39119a().mo39124a(this.f26307f, new C7420e(2, 0), j10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25808a() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f26307f, true);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f26308g, true);
        f26301i = false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m25800a(int i10, int i11, int i12, int i13) {
        int absoluteWidth = ScreenUtil.getInstance().getAbsoluteWidth();
        int absoluteHeight = ScreenUtil.getInstance().getAbsoluteHeight();
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g == null || !abstractC4714bM21157g.mo21251y0()) {
            return i10 >= 0 && i11 >= 0 && i12 <= absoluteWidth && i13 <= absoluteHeight;
        }
        if (abstractC4714bM21157g.mo21252z0()) {
            return i10 >= 0 && i11 >= 0 && i12 <= absoluteWidth && i13 <= absoluteHeight;
        }
        return i10 >= 0 && i11 >= 0 && i12 <= absoluteHeight && i13 <= absoluteWidth;
    }
}
