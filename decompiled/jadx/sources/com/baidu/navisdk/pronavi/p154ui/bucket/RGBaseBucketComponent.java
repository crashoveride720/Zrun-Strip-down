package com.baidu.navisdk.pronavi.p154ui.bucket;

import android.content.res.Configuration;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem;
import com.baidu.navisdk.p159ui.widget.bucket.BNViewPriorityBucket;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6001b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.InterfaceC6000a;
import com.baidu.navisdk.pronavi.p154ui.bucket.factory.C6004b;
import com.baidu.navisdk.pronavi.p154ui.bucket.factory.InterfaceC6003a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.util.C6380c;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGBaseBucketComponent extends RGUiComponent implements InterfaceC4673a0 {

    /* JADX INFO: renamed from: D */
    protected static final C4723c f28214D = new C4723c(0, "bucketdefault");

    /* JADX INFO: renamed from: A */
    protected boolean f28215A;

    /* JADX INFO: renamed from: B */
    protected View f28216B;

    /* JADX INFO: renamed from: C */
    private C6851a.n f28217C;

    /* JADX INFO: renamed from: s */
    protected InterfaceC6003a f28218s;

    /* JADX INFO: renamed from: t */
    protected InterfaceC6000a f28219t;

    /* JADX INFO: renamed from: u */
    protected BNViewPriorityBucket f28220u;

    /* JADX INFO: renamed from: v */
    protected BNViewPriorityBucket f28221v;

    /* JADX INFO: renamed from: w */
    private int f28222w;

    /* JADX INFO: renamed from: x */
    protected SparseArray<AbstractC6005a> f28223x;

    /* JADX INFO: renamed from: y */
    protected Runnable f28224y;

    /* JADX INFO: renamed from: z */
    protected Runnable f28225z;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGBaseBucketComponent$a */
    public class C5983a implements C6851a.n {
        public C5983a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a.n
        /* JADX INFO: renamed from: a */
        public void mo24411a() {
            C6828x.m34987a().m35265c(((UiModule) RGBaseBucketComponent.this).f34646k);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.RGBaseBucketComponent$b */
    public class C5984b extends BNViewPriorityBucket.OnStatueChangeListener {
        public C5984b() {
        }

        @Override // com.baidu.navisdk.ui.widget.bucket.BNViewPriorityBucket.OnStatueChangeListener
        public void onRemoveView(BNBucketItem bNBucketItem, boolean z10) {
            SparseArray<AbstractC6005a> sparseArray = RGBaseBucketComponent.this.f28223x;
            if (sparseArray == null || bNBucketItem == null) {
                return;
            }
            sparseArray.remove(bNBucketItem.getId());
        }

        @Override // com.baidu.navisdk.ui.widget.bucket.BNViewPriorityBucket.OnStatueChangeListener
        public void onVisibleChange(BNBucketItem bNBucketItem) {
            super.onVisibleChange(bNBucketItem);
            RGBaseBucketComponent.this.mo29135P();
        }
    }

    public RGBaseBucketComponent(C5978b c5978b, int i10, boolean z10) {
        super(c5978b);
        this.f28216B = null;
        this.f28222w = i10;
        this.f28215A = z10;
        mo28715M();
    }

    /* JADX INFO: renamed from: S */
    private void m29127S() {
        C5984b c5984b = new C5984b();
        BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.setStatusChangeListener(c5984b);
        }
        BNViewPriorityBucket bNViewPriorityBucket2 = this.f28221v;
        if (bNViewPriorityBucket2 != null) {
            bNViewPriorityBucket2.setStatusChangeListener(c5984b);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m29128T() {
        BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.removeBucketLayoutChangeListener();
        }
        BNViewPriorityBucket bNViewPriorityBucket2 = this.f28221v;
        if (bNViewPriorityBucket2 != null) {
            bNViewPriorityBucket2.removeBucketLayoutChangeListener();
        }
    }

    /* JADX INFO: renamed from: U */
    private void m29129U() {
        BNViewPriorityBucket bNViewPriorityBucket;
        BNViewPriorityBucket bNViewPriorityBucket2;
        Runnable runnable = this.f28224y;
        if (runnable != null && (bNViewPriorityBucket2 = this.f28220u) != null) {
            bNViewPriorityBucket2.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f28225z;
        if (runnable2 == null || (bNViewPriorityBucket = this.f28221v) == null) {
            return;
        }
        bNViewPriorityBucket.removeCallbacks(runnable2);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: H */
    public void mo28738H() {
        BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.refreshAllViewVisibility();
        }
        BNViewPriorityBucket bNViewPriorityBucket2 = this.f28221v;
        if (bNViewPriorityBucket2 != null) {
            bNViewPriorityBucket2.refreshAllViewVisibility();
        }
    }

    /* JADX INFO: renamed from: K */
    public int m29131K() {
        return this.f28215A ? this.f28221v.getBottomVisibleSize() : this.f28220u.getBottomVisibleSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public void m29132L() {
        this.f28216B = this.f34646k;
        m29128T();
        m29129U();
        mo29134O();
        m29127S();
        if (this.f28203q != 2) {
            C4723c c4723cM26204t = ((C5978b) m21129l()).m26204t();
            m29142g(C6828x.m34987a().m35333p() + mo29138a(c4723cM26204t.f22389c, C7050b.m37577a(true, c4723cM26204t), c4723cM26204t));
            this.f28217C = new C5983a();
            C6828x.m34987a().m35237a(this.f28217C);
        }
    }

    /* JADX INFO: renamed from: M */
    public void mo28715M() {
        if (this.f28219t == null) {
            this.f28219t = new C6001b((C5978b) this.f22320i);
        }
        if (this.f28218s == null) {
            this.f28218s = new C6004b();
        }
    }

    /* JADX INFO: renamed from: N */
    public void m29133N() {
        ArrayList<C6002c> arrayListMo29118a;
        int i10 = this.f28222w;
        if (i10 == 0) {
            arrayListMo29118a = this.f28219t.mo29118a();
        } else if (i10 != 1) {
            arrayListMo29118a = i10 != 2 ? null : this.f28219t.mo29119b();
        } else {
            arrayListMo29118a = this.f28219t.mo29120c();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo21128j(), "loadItems: " + arrayListMo29118a + ", " + this.f28222w);
        }
        if (arrayListMo29118a == null) {
            return;
        }
        if (mo29141f(this.f28203q)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "loadItems: " + this.f28203q + SystemInfoUtil.COMMA + this.f28222w);
                return;
            }
            return;
        }
        this.f28223x = new SparseArray<>(arrayListMo29118a.size());
        int iMo26199o = ((C5978b) this.f22320i).mo26199o();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "loadItems start: " + iMo26199o + ", " + this.f28220u + SystemInfoUtil.COMMA + this.f28221v);
        }
        for (int i11 = 0; i11 < arrayListMo29118a.size(); i11++) {
            C6002c c6002c = arrayListMo29118a.get(i11);
            c6002c.f28265h = this.f28222w;
            AbstractC6005a abstractC6005aMo29244a = this.f28218s.mo29244a((C5978b) this.f22320i, c6002c, this);
            if (abstractC6005aMo29244a == null) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(this.f22318g, "loadItems:  item is null");
                }
            } else {
                abstractC6005aMo29244a.mo28711r();
                if (m29140a(abstractC6005aMo29244a, iMo26199o)) {
                    this.f28223x.put(abstractC6005aMo29244a.getId(), abstractC6005aMo29244a);
                }
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(this.f22318g, "loadItems end: " + this.f28220u + SystemInfoUtil.COMMA + this.f28221v);
        }
    }

    /* JADX INFO: renamed from: O */
    public void mo29134O() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onInitBucket: ");
        }
    }

    /* JADX INFO: renamed from: P */
    public void mo29135P() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onItemVisibleChange: ");
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m29136Q() {
        BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.refreshAllViewStyle();
        }
        BNViewPriorityBucket bNViewPriorityBucket2 = this.f28221v;
        if (bNViewPriorityBucket2 != null) {
            bNViewPriorityBucket2.refreshAllViewStyle();
        }
    }

    /* JADX INFO: renamed from: R */
    public void mo29137R() {
        BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.refreshAllViewVisibility();
        }
        BNViewPriorityBucket bNViewPriorityBucket2 = this.f28221v;
        if (bNViewPriorityBucket2 != null) {
            bNViewPriorityBucket2.refreshAllViewVisibility();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged: " + configuration.orientation);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged: " + this.f28216B + ", " + this.f34646k);
        }
        View view = this.f28216B;
        if (view != null && this.f34646k != null && view.hashCode() == this.f34646k.hashCode()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "onConfigurationChanged if:" + this.f34646k);
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged else:" + this.f34646k);
        }
        m29132L();
        SparseArray<AbstractC6005a> sparseArray = this.f28223x;
        if (sparseArray != null && sparseArray.size() > 0) {
            for (int i10 = 0; i10 < this.f28223x.size(); i10++) {
                AbstractC6005a abstractC6005aValueAt = this.f28223x.valueAt(i10);
                if (abstractC6005aValueAt != null) {
                    abstractC6005aValueAt.setGoneByPriority(false);
                    abstractC6005aValueAt.onOrientationChangePre(configuration.orientation);
                    abstractC6005aValueAt.removeFromParent();
                    if (abstractC6005aValueAt.mo29268k()) {
                        abstractC6005aValueAt.onDestroy();
                        abstractC6005aValueAt.mo28711r();
                    }
                    m29140a(abstractC6005aValueAt, configuration.orientation);
                }
            }
        }
        m29136Q();
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        if (this.f28223x != null) {
            for (int i10 = 0; i10 < this.f28223x.size(); i10++) {
                AbstractC6005a abstractC6005aValueAt = this.f28223x.valueAt(i10);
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
        BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
        if (bNViewPriorityBucket != null) {
            bNViewPriorityBucket.destroy();
            Runnable runnable = this.f28224y;
            if (runnable != null) {
                this.f28220u.removeCallbacks(runnable);
            }
        }
        BNViewPriorityBucket bNViewPriorityBucket2 = this.f28221v;
        if (bNViewPriorityBucket2 != null) {
            bNViewPriorityBucket2.destroy();
            Runnable runnable2 = this.f28225z;
            if (runnable2 != null) {
                this.f28221v.removeCallbacks(runnable2);
            }
        }
        SparseArray<AbstractC6005a> sparseArray = this.f28223x;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        C6828x.m34987a().m35254b(this.f28217C);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo29141f(int i10) {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m29142g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setBucketMarginBottom: " + i10);
        }
        C6380c.f29443a.m31121a(this.f34646k, i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        View view;
        View viewMo29251a;
        SparseArray<AbstractC6005a> sparseArray = this.f28223x;
        if (sparseArray == null || sparseArray.size() == 0 || (view = this.f34646k) == null || view.getVisibility() != 0) {
            return null;
        }
        View[] viewArr = new View[this.f28223x.size()];
        for (int i10 = 0; i10 < this.f28223x.size(); i10++) {
            AbstractC6005a abstractC6005aValueAt = this.f28223x.valueAt(i10);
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
        m29132L();
        m29133N();
    }

    /* JADX INFO: renamed from: a */
    public boolean m29140a(AbstractC6005a abstractC6005a, int i10) {
        if (this.f28215A) {
            if (abstractC6005a.getItemLocation() == BNViewPriorityBucket.ItemLocation.START) {
                BNViewPriorityBucket bNViewPriorityBucket = this.f28220u;
                if (bNViewPriorityBucket != null) {
                    return bNViewPriorityBucket.addItem(abstractC6005a, i10);
                }
                return false;
            }
            return this.f28221v.addItem(abstractC6005a, i10);
        }
        BNViewPriorityBucket bNViewPriorityBucket2 = this.f28220u;
        if (bNViewPriorityBucket2 != null) {
            return bNViewPriorityBucket2.addItem(abstractC6005a, i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public <T> T m29139a(int i10, Class<T> cls) {
        SparseArray<AbstractC6005a> sparseArray = this.f28223x;
        if (sparseArray == null || sparseArray.size() <= 0) {
            return null;
        }
        AbstractC6005a abstractC6005a = this.f28223x.get(i10);
        if (cls.isInstance(abstractC6005a)) {
            return cls.cast(abstractC6005a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int mo29138a(int i10, int i11, C4723c c4723c) {
        return 0;
    }
}
