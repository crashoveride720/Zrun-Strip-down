package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.navisafeguard.C5118a;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6006b;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.g */
/* JADX INFO: loaded from: classes2.dex */
public class C6024g extends C6006b {

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.g$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6024g.this.m29378A();
        }
    }

    public C6024g(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_navi_safeguard_icon, C4662R.drawable.nsdk_drawable_navi_safeguard_bg, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m29378A() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviSafeguardBtn", "showNaviSafeguardTip: ");
        }
        this.f28270a.m20786j().m19141e("RGBubbleComponent").m19123a(3002).m19124a((Object) 1).m19126a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6006b, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviSafeguardBtn", "visibility: " + i10);
        }
        if (!m29259b(i10)) {
            return 8;
        }
        if (!C5118a.m23639c().m23641a()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviSafeguardBtn", "visibility: not isSafeguarding ");
            }
            return 8;
        }
        if (!C6929b0.m36405D().m36456y()) {
            return 0;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviSafeguardBtn", "visibility: isYawing");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public View.OnClickListener getOnClickListener() {
        return new a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }
}
