package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab;

import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.mab.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6043a extends AbstractC6044b {
    public C6043a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_switch_on_bridge, C4662R.string.nsdk_string_rg_on_bridge, "BridgeOnUnderBtn", lifecycleOwner);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab.AbstractC6044b
    /* JADX INFO: renamed from: A */
    public void mo29442A() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BridgeOnUnderBtn", "updateContent mType: " + this.f28396o);
        }
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x != null) {
            int i10 = this.f28396o;
            if (i10 == 4) {
                rGImageTextBtnM29291x.setIcon(C4662R.drawable.nsdk_drawable_switch_on_bridge);
                rGImageTextBtnM29291x.setTextContent(C4662R.string.nsdk_string_rg_on_bridge);
            } else if (i10 == 8) {
                rGImageTextBtnM29291x.setIcon(C4662R.drawable.nsdk_drawable_switch_under_bridge);
                rGImageTextBtnM29291x.setTextContent(C4662R.string.nsdk_string_rg_under_bridge);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab.AbstractC6044b
    /* JADX INFO: renamed from: a */
    public void mo29443a(InterfaceC7030a interfaceC7030a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BridgeOnUnderBtn", "handleClick: " + this.f28396o);
        }
        int i10 = this.f28396o;
        if (i10 == 4) {
            C7411b.m39083r().m39090c("3.v.3.2");
        } else if (i10 == 8) {
            C7411b.m39083r().m39090c("3.v.4.2");
        }
        interfaceC7030a.mo37330b(this.f28396o);
        this.f28396o = -1;
        this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(1002).m19126a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab.AbstractC6044b
    /* JADX INFO: renamed from: e */
    public boolean mo29444e(int i10) {
        return i10 == 4 || i10 == 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: y */
    public String[] mo29292y() {
        return new String[]{"RGCommonWidget", "bridge"};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: z */
    public void mo29293z() {
        super.mo29293z();
        mo29442A();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public String mo29285a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BridgeOnUnderBtn", "getHelperStyleViewKey mType: " + this.f28396o + ",key: " + str);
        }
        if (!"RGAllStyleResId".equals(str)) {
            return str;
        }
        int i10 = this.f28396o;
        if (i10 == 4) {
            return "bridge_on";
        }
        return i10 == 8 ? "bridge_under" : str;
    }
}
