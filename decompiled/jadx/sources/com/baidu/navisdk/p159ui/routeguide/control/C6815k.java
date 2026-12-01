package com.baidu.navisdk.p159ui.routeguide.control;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p139hd.C5628d;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.k */
/* JADX INFO: loaded from: classes3.dex */
public class C6815k {

    /* JADX INFO: renamed from: c */
    private static volatile C6815k f32334c;

    /* JADX INFO: renamed from: a */
    private final SparseArray<AbstractC6874h> f32335a = new SparseArray<>();

    /* JADX INFO: renamed from: b */
    private ViewGroup f32336b = null;

    private C6815k() {
    }

    /* JADX INFO: renamed from: a */
    private void m34660a(boolean z10, AbstractC6874h abstractC6874h) {
        int iM37577a;
        C4723c c4723cM37602j = C7050b.m37602j();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCardViewController", "initContainerLocation: " + z10 + ",curHDState: " + c4723cM37602j);
        }
        int i10 = c4723cM37602j.f22389c;
        if (i10 == 0) {
            return;
        }
        int iM37598f = 0;
        if (z10) {
            C5628d.f27281a.m27465a(this.f32336b, i10 == 2 ? m34659a(C7050b.m37577a(true, c4723cM37602j), abstractC6874h) : 0);
            return;
        }
        if (i10 == 2) {
            iM37577a = C7050b.m37577a(false, c4723cM37602j);
        } else {
            iM37598f = C7050b.m37598f();
            iM37577a = iM37598f;
        }
        C5628d.f27281a.m27466a(this.f32336b, iM37598f, iM37577a);
    }

    /* JADX INFO: renamed from: b */
    private void m34662b(AbstractC6874h abstractC6874h) {
        boolean zM35163G0 = C6828x.m34987a().m35163G0();
        if (this.f32336b == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCardViewController", "showInner mContainer重新赋值，orien = " + C6828x.m34987a().m35144A());
            }
            this.f32336b = C6828x.m34987a().m35218a(C4662R.id.navi_rg_card_container);
        }
        m34660a(zM35163G0, abstractC6874h);
        ViewGroup viewGroup = this.f32336b;
        if (viewGroup == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGCardViewController", "showInner return tmpVG is null type:" + abstractC6874h.f32821a);
                return;
            }
            return;
        }
        m34661a(zM35163G0, C7050b.m37602j().m21265a());
        if (abstractC6874h == null || abstractC6874h.mo35433e() == null) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                StringBuilder sb2 = new StringBuilder("showInner return cardView = ");
                sb2.append(abstractC6874h);
                sb2.append(", cardView.getView() =");
                sb2.append(abstractC6874h == null ? "null" : abstractC6874h.mo35433e());
                enumC7268i3.m38122e("RGCardViewController", sb2.toString());
                return;
            }
            return;
        }
        ViewParent parent = abstractC6874h.mo35433e().getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(abstractC6874h.mo35433e());
        }
        viewGroup.addView(abstractC6874h.mo35433e(), abstractC6874h.mo35432d());
        abstractC6874h.mo35436k();
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGCardViewController", "showInner type:" + abstractC6874h.f32821a + ", cardView.getView() = " + abstractC6874h.mo35433e().isShown() + ", getView.getVisibility = " + abstractC6874h.mo35433e().getVisibility() + ", mContainer = " + this.f32336b.getVisibility() + ", mContainer.getChildCount = " + this.f32336b.getChildCount() + ", cardView hashCode: " + abstractC6874h.mo35433e().hashCode() + ", mContainer=" + this.f32336b);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m34663d(int i10) {
        AbstractC6874h abstractC6874h = this.f32335a.get(i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("hideInner type:");
            sb2.append(abstractC6874h == null ? "cardView = null" : Integer.valueOf(abstractC6874h.f32821a));
            sb2.append(", mContainer =");
            sb2.append(this.f32336b);
            enumC7268i.m38122e("RGCardViewController", sb2.toString());
        }
        if (this.f32336b != null && abstractC6874h != null) {
            View viewMo35433e = abstractC6874h.mo35433e();
            if (viewMo35433e != null) {
                viewMo35433e.clearAnimation();
                this.f32336b.removeView(viewMo35433e);
            }
            abstractC6874h.mo35435j();
            if (enumC7268i.m38120d() && viewMo35433e != null) {
                enumC7268i.m38122e("RGCardViewController", "hideInner cardView hashCode: " + viewMo35433e.hashCode());
            }
        }
        this.f32335a.remove(i10);
    }

    /* JADX INFO: renamed from: g */
    public static C6815k m34664g() {
        if (f32334c == null) {
            synchronized (C6815k.class) {
                try {
                    if (f32334c == null) {
                        f32334c = new C6815k();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32334c;
    }

    /* JADX INFO: renamed from: c */
    public void m34671c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCardViewController", "onBackground!");
        }
        int size = this.f32335a.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC6874h abstractC6874hValueAt = this.f32335a.valueAt(i10);
            if (abstractC6874hValueAt != null) {
                abstractC6874hValueAt.mo35508g();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m34674e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCardViewController", "onOrientationChange! mCardViewMap.size() = " + this.f32335a.size());
        }
        ViewGroup viewGroup = this.f32336b;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.f32336b = null;
        }
        int size = this.f32335a.size();
        for (int i10 = 0; i10 < size; i10++) {
            m34667a(this.f32335a.valueAt(i10));
        }
    }

    /* JADX INFO: renamed from: f */
    public void m34675f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("removeAllCards, mCardViewMap = ");
            SparseArray<AbstractC6874h> sparseArray = this.f32335a;
            sb2.append(sparseArray == null ? "null" : Integer.valueOf(sparseArray.size()));
            sb2.append(", mContainer = ");
            sb2.append(this.f32336b);
            enumC7268i.m38122e("RGCardViewController", sb2.toString());
        }
        if (this.f32335a == null || this.f32336b == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f32335a.size(); i10++) {
            AbstractC6874h abstractC6874h = this.f32335a.get(this.f32335a.keyAt(i10));
            if (abstractC6874h != null) {
                abstractC6874h.mo35435j();
            }
        }
        this.f32336b.removeAllViews();
        this.f32335a.clear();
    }

    /* JADX INFO: renamed from: c */
    public boolean m34672c(int i10) {
        return this.f32335a.get(i10) != null;
    }

    /* JADX INFO: renamed from: a */
    public void m34668a(boolean z10) {
        if (this.f32335a.size() == 0) {
            return;
        }
        int size = this.f32335a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f32335a.valueAt(i10).mo35431a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34661a(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCardViewController", "disposeSafetyPadding: " + z10 + ",isMultiHDNavi: " + z11);
        }
        if (z10 || !C6854a.m35415c().m35423b()) {
            return;
        }
        C6854a.m35415c().m35421b(2, true, !z11, this.f32336b);
    }

    /* JADX INFO: renamed from: a */
    public void m34666a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCardViewController", "dispose");
        }
        int i10 = 0;
        while (true) {
            int size = this.f32335a.size();
            SparseArray<AbstractC6874h> sparseArray = this.f32335a;
            if (i10 < size) {
                AbstractC6874h abstractC6874h = this.f32335a.get(sparseArray.keyAt(i10));
                if (abstractC6874h != null) {
                    abstractC6874h.mo35434h();
                }
                i10++;
            } else {
                sparseArray.clear();
                this.f32336b = null;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractC6874h m34665a(int i10) {
        return this.f32335a.get(i10);
    }

    /* JADX INFO: renamed from: a */
    private int m34659a(int i10, AbstractC6874h abstractC6874h) {
        if (abstractC6874h == null && this.f32335a.size() > 0) {
            SparseArray<AbstractC6874h> sparseArray = this.f32335a;
            abstractC6874h = sparseArray.get(sparseArray.size() - 1);
        }
        if (abstractC6874h == null || abstractC6874h.mo35652f()) {
            return i10;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m34667a(AbstractC6874h abstractC6874h) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCardViewController", "show -> cardView = " + abstractC6874h);
        }
        if (abstractC6874h == null) {
            return;
        }
        if (abstractC6874h.f32821a == 1012 && C4338e.m19198E().m19259t()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCardViewController", "小度唤醒状态下不展示停车推荐面板");
            }
        } else {
            if (this.f32335a.get(abstractC6874h.f32821a) != null) {
                m34669b(abstractC6874h.f32821a);
            }
            this.f32335a.put(abstractC6874h.f32821a, abstractC6874h);
            m34662b(abstractC6874h);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m34673d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCardViewController", "onForeground!");
        }
        int size = this.f32335a.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC6874h abstractC6874hValueAt = this.f32335a.valueAt(i10);
            if (abstractC6874hValueAt != null) {
                abstractC6874hValueAt.m35653i();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m34670b() {
        ViewGroup viewGroup;
        if (this.f32335a.size() > 0 && (viewGroup = this.f32336b) != null && viewGroup.getChildCount() > 0) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return true;
            }
            enumC7268i.m38122e("RGCardViewController", "isShow -> true");
            return true;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (!enumC7268i2.m38120d()) {
            return false;
        }
        enumC7268i2.m38122e("RGCardViewController", "isShow -> false");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m34669b(int i10) {
        m34663d(i10);
    }
}
