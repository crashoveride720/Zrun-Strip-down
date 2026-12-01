package com.baidu.navisdk.pronavi.smallscreen.bucket;

import android.view.View;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.widget.bucket.BNViewPriorityBucket;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.smallscreen.bucket.item.C5924a;
import com.baidu.navisdk.pronavi.smallscreen.bucket.item.C5926c;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSSLeftBucketComponent extends RGSSBaseBucketComponent<C5978b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSSLeftBucketComponent(C5978b c5978b) {
        super(c5978b, 0);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: a */
    private final void m28815a(int i10, C4323a c4323a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshBtnVisible: " + C7050b.m37580a(i10) + ',' + c4323a);
        }
        if (i10 == 2) {
            C5926c c5926c = (C5926c) m28809a(52, C5926c.class);
            if (c5926c != null) {
                c5926c.refreshVisible();
            }
            C5924a c5924a = (C5924a) m28809a(53, C5924a.class);
            if (c5924a != null) {
                c5924a.refreshVisible();
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (view != null) {
            m28810a((BNViewPriorityBucket) view.findViewById(C4662R.id.nsdk_ss_rg_left_bucket));
            return m28802N();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38117c()) {
            return null;
        }
        enumC7268i.m38116c(this.f22318g, "onContentViewCreate: parentModuleContentView is null ");
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSSLeftBucketComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        if (c4323a.m19143f() == 1017) {
            m28815a(c4323a.m19135c("paramA"), c4323a);
            return null;
        }
        return super.mo19154a(c4323a);
    }
}
