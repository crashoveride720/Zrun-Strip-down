package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.mab.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6079a extends AbstractC6080b {

    /* JADX INFO: renamed from: d */
    private int f28482d = C4662R.drawable.nsdk_drawable_switch_on_bridge;

    /* JADX INFO: renamed from: e */
    private int f28483e = C4662R.drawable.nsdk_drawable_switch_under_bridge;

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.AbstractC6080b
    /* JADX INFO: renamed from: a */
    public boolean mo29576a(InterfaceC7030a interfaceC7030a, C5978b c5978b) {
        c5978b.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(m29583h(), "handleClick: " + m29582g());
        }
        if (m29582g() == 4) {
            C7411b.m39083r().m39090c("3.v.3.2");
        } else if (m29582g() == 8) {
            C7411b.m39083r().m39090c("3.v.4.2");
        }
        interfaceC7030a.getClass();
        interfaceC7030a.mo37330b(m29582g());
        m29580c(-1);
        c5978b.m20786j().m19141e("RGBucketGroupComponent").m19123a(1002).m19126a();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.AbstractC6080b
    /* JADX INFO: renamed from: b */
    public boolean mo29577b(int i10) {
        return i10 == 4 || i10 == 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.AbstractC6080b
    /* JADX INFO: renamed from: i */
    public String mo29578i() {
        if (m29582g() == 4) {
            return "3.v.3.1";
        }
        if (m29582g() == 8) {
            return "3.v.4.1";
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.AbstractC6080b
    /* JADX INFO: renamed from: j */
    public void mo29579j() {
        C6083a c6083aM29532a = m29532a();
        if (c6083aM29532a != null) {
            if (m29582g() == 4) {
                c6083aM29532a.m29592b(this.f28482d);
                String string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_on_bridge);
                string.getClass();
                c6083aM29532a.m29597c(string);
                return;
            }
            if (m29582g() == 8) {
                c6083aM29532a.m29592b(this.f28483e);
                String string2 = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_under_bridge);
                string2.getClass();
                c6083aM29532a.m29597c(string2);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.AbstractC6080b
    /* JADX INFO: renamed from: a */
    public int mo29574a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(m29583h(), "convertToCorrespondingType: " + i10);
        }
        int i11 = 4;
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            i11 = 8;
            if (i10 != 8 && i10 != 10) {
                return 0;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m29575a(int i10, int i11) {
        if (i10 != 0) {
            this.f28482d = i10;
        }
        if (i11 != 0) {
            this.f28483e = i11;
        }
        mo29579j();
    }
}
