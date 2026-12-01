package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab;

import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.mab.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6045c extends AbstractC6044b {
    public C6045c(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_switch_main_road, C4662R.string.nsdk_string_rg_in_main_road, "MainAuxiliaryRoadBtn", lifecycleOwner);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab.AbstractC6044b
    /* JADX INFO: renamed from: A */
    public void mo29442A() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MainAuxiliaryRoadBtn", "updateContent mType: " + this.f28396o);
        }
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x != null) {
            int i10 = this.f28396o;
            if (i10 == 1) {
                rGImageTextBtnM29291x.setIcon(C4662R.drawable.nsdk_drawable_switch_main_road);
                rGImageTextBtnM29291x.setTextContent(C4662R.string.nsdk_string_rg_in_main_road);
            } else if (i10 == 2) {
                rGImageTextBtnM29291x.setIcon(C4662R.drawable.nsdk_drawable_switch_auxiliary_road);
                rGImageTextBtnM29291x.setTextContent(C4662R.string.nsdk_string_rg_in_auxiliary_road);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab.AbstractC6044b
    /* JADX INFO: renamed from: a */
    public void mo29443a(InterfaceC7030a interfaceC7030a) {
        int i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MainAuxiliaryRoadBtn", "handleClick: " + this.f28396o);
        }
        int i11 = this.f28396o;
        if (i11 == 1) {
            C7411b.m39083r().m39090c("3.v.1.2");
        } else if (i11 == 2) {
            C7411b.m39083r().m39090c("3.v.2.2");
        }
        if (interfaceC7030a != null && (i10 = this.f28396o) != -1) {
            interfaceC7030a.mo37330b(i10);
        }
        this.f28396o = -1;
        this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(1001).m19126a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab.AbstractC6044b
    /* JADX INFO: renamed from: e */
    public boolean mo29444e(int i10) {
        return i10 == 1 || i10 == 2;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: y */
    public String[] mo29292y() {
        return new String[]{"RGCommonWidget", "road"};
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
            enumC7268i.m38122e("MainAuxiliaryRoadBtn", "getHelperStyleViewKey mType: " + this.f28396o + ",key: " + str);
        }
        if (!"RGAllStyleResId".equals(str)) {
            return str;
        }
        int i10 = this.f28396o;
        if (i10 == 1) {
            return "main_road";
        }
        return i10 == 2 ? "road_auxiliary" : str;
    }
}
