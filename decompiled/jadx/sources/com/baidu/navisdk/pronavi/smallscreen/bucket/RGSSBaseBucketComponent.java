package com.baidu.navisdk.pronavi.smallscreen.bucket;

import android.content.res.Configuration;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem;
import com.baidu.navisdk.p159ui.widget.bucket.BNViewPriorityBucket;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.InterfaceC6000a;
import com.baidu.navisdk.pronavi.p154ui.bucket.factory.C6004b;
import com.baidu.navisdk.pronavi.p154ui.bucket.factory.InterfaceC6003a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.smallscreen.utils.C5943a;
import com.baidu.navisdk.pronavi.util.C6380c;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGSSBaseBucketComponent<C extends C5978b> extends RGUiComponent<C> implements InterfaceC4673a0 {

    /* JADX INFO: renamed from: s */
    private final int f28099s;

    /* JADX INFO: renamed from: t */
    private InterfaceC6003a f28100t;

    /* JADX INFO: renamed from: u */
    private InterfaceC6000a f28101u;

    /* JADX INFO: renamed from: v */
    private BNViewPriorityBucket f28102v;

    /* JADX INFO: renamed from: w */
    private SparseArray<AbstractC6005a> f28103w;

    /* JADX INFO: renamed from: x */
    private View f28104x;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.RGSSBaseBucketComponent$a */
    public static final class C5922a extends BNViewPriorityBucket.OnStatueChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGSSBaseBucketComponent<C> f28105a;

        public C5922a(RGSSBaseBucketComponent<C> rGSSBaseBucketComponent) {
            this.f28105a = rGSSBaseBucketComponent;
        }

        @Override // com.baidu.navisdk.ui.widget.bucket.BNViewPriorityBucket.OnStatueChangeListener
        public void onRemoveView(BNBucketItem bNBucketItem, boolean z10) {
            if (this.f28105a.m28801M() == null || bNBucketItem == null) {
                return;
            }
            SparseArray<AbstractC6005a> sparseArrayM28801M = this.f28105a.m28801M();
            sparseArrayM28801M.getClass();
            sparseArrayM28801M.remove(bNBucketItem.getId());
        }

        @Override // com.baidu.navisdk.ui.widget.bucket.BNViewPriorityBucket.OnStatueChangeListener
        public void onVisibleChange(BNBucketItem bNBucketItem) {
            super.onVisibleChange(bNBucketItem);
            this.f28105a.m28807S();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSSBaseBucketComponent(C c10, int i10) {
        super(c10);
        c10.getClass();
        this.f28099s = i10;
        m28804P();
    }

    /* JADX INFO: renamed from: U */
    private final void m28797U() {
        C5922a c5922a = new C5922a(this);
        BNViewPriorityBucket bNViewPriorityBucket = this.f28102v;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.setStatusChangeListener(c5922a);
        }
    }

    /* JADX INFO: renamed from: V */
    private final void m28798V() {
        BNViewPriorityBucket bNViewPriorityBucket = this.f28102v;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.removeBucketLayoutChangeListener();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: H */
    public void mo28738H() {
        BNViewPriorityBucket bNViewPriorityBucket = this.f28102v;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.refreshAllViewVisibility();
        }
    }

    /* JADX INFO: renamed from: K */
    public int m28799K() {
        C5943a c5943a = C5943a.f28130a;
        C c10 = this.f22320i;
        c10.getClass();
        return c5943a.m28892a((C5978b) c10, C4662R.dimen.nsdk_rg_ss_navi_dimens_10dp);
    }

    /* JADX INFO: renamed from: L */
    public int m28800L() {
        C5943a c5943a = C5943a.f28130a;
        C c10 = this.f22320i;
        c10.getClass();
        return c5943a.m28892a((C5978b) c10, C4662R.dimen.nsdk_rg_ss_navi_dimens_5dp);
    }

    /* JADX INFO: renamed from: M */
    public final SparseArray<AbstractC6005a> m28801M() {
        return this.f28103w;
    }

    /* JADX INFO: renamed from: N */
    public final BNViewPriorityBucket m28802N() {
        return this.f28102v;
    }

    /* JADX INFO: renamed from: O */
    public final void m28803O() {
        this.f28104x = this.f34646k;
        m28798V();
        m28806R();
        m28797U();
        m28813g(m28799K());
        m28814h(m28800L());
    }

    /* JADX INFO: renamed from: P */
    public final void m28804P() {
        if (this.f28101u == null) {
            C c10 = this.f22320i;
            c10.getClass();
            this.f28101u = new C5923a((C5978b) c10);
        }
        if (this.f28100t == null) {
            this.f28100t = new C6004b();
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m28805Q() {
        ArrayList<C6002c> arrayListMo29118a;
        int i10 = this.f28099s;
        if (i10 == 0) {
            InterfaceC6000a interfaceC6000a = this.f28101u;
            interfaceC6000a.getClass();
            arrayListMo29118a = interfaceC6000a.mo29118a();
        } else if (i10 != 1) {
            arrayListMo29118a = null;
        } else {
            InterfaceC6000a interfaceC6000a2 = this.f28101u;
            interfaceC6000a2.getClass();
            arrayListMo29118a = interfaceC6000a2.mo29120c();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo21128j(), "loadItems: " + arrayListMo29118a + ", " + this.f28099s);
        }
        if (arrayListMo29118a == null) {
            return;
        }
        if (m28812f(this.f28203q)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "loadItems: " + this.f28203q + ',' + this.f28099s);
                return;
            }
            return;
        }
        this.f28103w = new SparseArray<>(arrayListMo29118a.size());
        int iMo26199o = ((C5978b) this.f22320i).mo26199o();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "loadItems start: " + iMo26199o + ", " + this.f28102v);
        }
        int size = arrayListMo29118a.size();
        for (int i11 = 0; i11 < size; i11++) {
            C6002c c6002c = arrayListMo29118a.get(i11);
            c6002c.getClass();
            c6002c.f28265h = this.f28099s;
            InterfaceC6003a interfaceC6003a = this.f28100t;
            interfaceC6003a.getClass();
            AbstractC6005a abstractC6005aMo29244a = interfaceC6003a.mo29244a((C5978b) this.f22320i, c6002c, this);
            if (abstractC6005aMo29244a == null) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(this.f22318g, "loadItems:  item is null");
                }
            } else {
                abstractC6005aMo29244a.mo28711r();
                if (m28811a(abstractC6005aMo29244a, iMo26199o)) {
                    SparseArray<AbstractC6005a> sparseArray = this.f28103w;
                    sparseArray.getClass();
                    sparseArray.put(abstractC6005aMo29244a.getId(), abstractC6005aMo29244a);
                }
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(this.f22318g, "loadItems end: " + this.f28102v);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m28806R() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onInitBucket: ");
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m28807S() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onItemVisibleChange: ");
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m28808T() {
        BNViewPriorityBucket bNViewPriorityBucket = this.f28102v;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.refreshAllViewStyle();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        configuration.getClass();
        super.mo27504a(configuration);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged: " + configuration.orientation);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged: " + this.f28104x + ", " + this.f34646k);
        }
        View view = this.f28104x;
        if (view != null && this.f34646k != null && view.hashCode() == this.f34646k.hashCode()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "onConfigurationChanged if:" + this.f34646k);
            }
            m28808T();
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged else:" + this.f34646k);
        }
        m28803O();
        SparseArray<AbstractC6005a> sparseArray = this.f28103w;
        if (sparseArray != null && sparseArray.size() > 0) {
            SparseArray<AbstractC6005a> sparseArray2 = this.f28103w;
            sparseArray2.getClass();
            int size = sparseArray2.size();
            for (int i10 = 0; i10 < size; i10++) {
                SparseArray<AbstractC6005a> sparseArray3 = this.f28103w;
                sparseArray3.getClass();
                AbstractC6005a abstractC6005aValueAt = sparseArray3.valueAt(i10);
                if (abstractC6005aValueAt != null) {
                    abstractC6005aValueAt.setGoneByPriority(false);
                    abstractC6005aValueAt.onOrientationChangePre(configuration.orientation);
                    abstractC6005aValueAt.removeFromParent();
                    if (abstractC6005aValueAt.mo29268k()) {
                        abstractC6005aValueAt.onDestroy();
                        abstractC6005aValueAt.mo28711r();
                    }
                    m28811a(abstractC6005aValueAt, configuration.orientation);
                }
            }
        }
        m28808T();
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        str.getClass();
        str2.getClass();
        bundle.getClass();
        super.mo26216c(str, str2, bundle);
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        SparseArray<AbstractC6005a> sparseArray = this.f28103w;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                SparseArray<AbstractC6005a> sparseArray2 = this.f28103w;
                sparseArray2.getClass();
                AbstractC6005a abstractC6005aValueAt = sparseArray2.valueAt(i10);
                if (abstractC6005aValueAt != null) {
                    abstractC6005aValueAt.mo29255a(z10);
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        BNViewPriorityBucket bNViewPriorityBucket = this.f28102v;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.destroy();
        }
        SparseArray<AbstractC6005a> sparseArray = this.f28103w;
        if (sparseArray != null) {
            sparseArray.clear();
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m28812f(int i10) {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m28813g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setBucketMarginBottom: " + i10);
        }
        C6380c.f29443a.m31121a(this.f34646k, i10);
    }

    /* JADX INFO: renamed from: h */
    public void m28814h(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setBucketMarginTop: " + i10);
        }
        C6380c.f29443a.m31122b(this.f34646k, i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        View view;
        View viewMo29251a;
        SparseArray<AbstractC6005a> sparseArray = this.f28103w;
        if (sparseArray == null || sparseArray.size() == 0 || (view = this.f34646k) == null || view.getVisibility() != 0) {
            return null;
        }
        SparseArray<AbstractC6005a> sparseArray2 = this.f28103w;
        sparseArray2.getClass();
        View[] viewArr = new View[sparseArray2.size()];
        SparseArray<AbstractC6005a> sparseArray3 = this.f28103w;
        sparseArray3.getClass();
        int size = sparseArray3.size();
        for (int i10 = 0; i10 < size; i10++) {
            SparseArray<AbstractC6005a> sparseArray4 = this.f28103w;
            sparseArray4.getClass();
            AbstractC6005a abstractC6005aValueAt = sparseArray4.valueAt(i10);
            if (abstractC6005aValueAt != null && abstractC6005aValueAt.mo29262e() && abstractC6005aValueAt.m29272o() && (viewMo29251a = abstractC6005aValueAt.mo29251a()) != null) {
                viewArr[i10] = viewMo29251a;
            }
        }
        return viewArr;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"onCreate"};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m28803O();
        m28805Q();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28811a(AbstractC6005a abstractC6005a, int i10) {
        BNViewPriorityBucket bNViewPriorityBucket = this.f28102v;
        bNViewPriorityBucket.getClass();
        return bNViewPriorityBucket.addItem(abstractC6005a, i10);
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m28809a(int i10, Class<T> cls) {
        cls.getClass();
        SparseArray<AbstractC6005a> sparseArray = this.f28103w;
        if (sparseArray == null || sparseArray.size() <= 0) {
            return null;
        }
        SparseArray<AbstractC6005a> sparseArray2 = this.f28103w;
        sparseArray2.getClass();
        AbstractC6005a abstractC6005a = sparseArray2.get(i10);
        abstractC6005a.getClass();
        if (cls.isInstance(abstractC6005a)) {
            return cls.cast(abstractC6005a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m28810a(BNViewPriorityBucket bNViewPriorityBucket) {
        this.f28102v = bNViewPriorityBucket;
    }
}
