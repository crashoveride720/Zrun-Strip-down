package com.baidu.navisdk.pronavi.smallscreen.bucket;

import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.bucket.BNViewPriorityBucket;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSSRightBucketComponent extends RGSSBaseBucketComponent<C5978b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSSRightBucketComponent(C5978b c5978b) {
        super(c5978b, 1);
        c5978b.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (view != null) {
            m28810a((BNViewPriorityBucket) view.findViewById(C4662R.id.nsdk_ss_rg_right_bucket));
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
        return "RGSSRightBucketComponent";
    }
}
