package com.baidu.navisdk.pronavi.p154ui.bucket;

import android.content.res.Configuration;
import android.util.SparseArray;
import android.view.View;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6907q;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.widget.bucket.BNViewPriorityBucket;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.C6018d;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public class RGLandGuideBelowBucketComponent extends RGBaseBucketComponent implements InterfaceC4721a {

    /* JADX INFO: renamed from: E */
    private View.OnLayoutChangeListener f28228E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGLandGuideBelowBucketComponent(C5978b c5978b) {
        super(c5978b, 2, false);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: S */
    private final void m29143S() {
        m29145U();
        if (this.f34646k == null || this.f28228E == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addBucketLayoutListener: ");
        }
        this.f34646k.addOnLayoutChangeListener(this.f28228E);
    }

    /* JADX INFO: renamed from: T */
    private final C6907q m29144T() {
        C6018d c6018d = (C6018d) m29139a(111, C6018d.class);
        if (c6018d != null) {
            return c6018d.m29348x();
        }
        return null;
    }

    /* JADX INFO: renamed from: U */
    private final void m29145U() {
        View.OnLayoutChangeListener onLayoutChangeListener;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "removeBucketLayoutListener: ");
        }
        View view = this.f34646k;
        if (view == null || (onLayoutChangeListener = this.f28228E) == null) {
            return;
        }
        view.removeOnLayoutChangeListener(onLayoutChangeListener);
    }

    /* JADX INFO: renamed from: b */
    private final void m29146b(C4323a c4323a) {
        C6018d c6018d;
        int iM19135c = c4323a.m19135c("paramA");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshBtnVisible: " + C7050b.m37580a(iM19135c));
        }
        if (iM19135c != 111 || (c6018d = (C6018d) m29139a(111, C6018d.class)) == null) {
            return;
        }
        c6018d.refreshVisible();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: O */
    public void mo29134O() {
        super.mo29134O();
        m29143S();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: P */
    public void mo29135P() {
        super.mo29135P();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: R */
    public void mo29137R() {
        SparseArray<AbstractC6005a> sparseArray = this.f28223x;
        if (sparseArray != null && sparseArray.size() != 0) {
            super.mo29137R();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshAllVisible: item is null");
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        configuration.getClass();
        this.f28203q = configuration.orientation;
        m29145U();
        View view = this.f28216B;
        if (view != null && this.f34646k != null && view.hashCode() == this.f34646k.hashCode() && this.f28203q == 2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "onConfigurationChanged if:" + this.f34646k);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g, "onConfigurationChanged else:" + this.f34646k);
        }
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g, "onConfigurationChanged: " + this.f28203q);
        }
        if (this.f28203q == 2) {
            m29132L();
            m29133N();
        } else {
            mo19427e();
            this.f28220u = null;
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        m29145U();
        super.mo19427e();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.RGBaseBucketComponent
    /* JADX INFO: renamed from: f */
    public boolean mo29141f(int i10) {
        return i10 != 2;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGLandGuideBelowBucketComponent";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (view != null && i10 == 2) {
            BNViewPriorityBucket bNViewPriorityBucket = (BNViewPriorityBucket) view.findViewById(C4662R.id.nsdk_rg_land_guide_below_bucket);
            this.f28220u = bNViewPriorityBucket;
            return bNViewPriorityBucket;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38117c()) {
            return null;
        }
        enumC7268i.m38116c(this.f22318g, "onContentViewCreate: parentModuleContentView is null ");
        return null;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        if (this.f28220u == null) {
            return null;
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1005) {
            mo29137R();
        } else if (iM19143f == 1017) {
            m29146b(c4323a);
        } else if (iM19143f == 122661) {
            return C4330h.m19157a().m19159a(m29144T());
        }
        return null;
    }
}
