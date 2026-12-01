package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.view.View;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15509j;
import p739xn.C20237s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6068d extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    public static final a f28467b = new a(null);

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        int i10;
        c5978b.getClass();
        view.getClass();
        if (C7084f.m37826a("rgOnClickNaviPlay")) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNaviPlayBtnLogic", "RGNaviPlayBtnLogic.onClick() -> fast click, return!!!");
            }
            return false;
        }
        C6092b c6092b = (C6092b) c5978b.mo25969c(C6092b.class);
        C4749c<Integer> c4749cM29740i = c6092b != null ? c6092b.m29740i() : null;
        if (c4749cM29740i == null) {
            return true;
        }
        Integer value = c4749cM29740i.getValue();
        if (value != null && value.intValue() == 0) {
            i10 = 8;
        } else {
            C7411b.m39083r().m39089b("3.5.7.1");
            i10 = 0;
        }
        c4749cM29740i.setValue(i10);
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: f */
    public void mo29539f() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C20237s<Integer, Integer, Integer> m29555a(int i10, int i11, boolean z10) {
            if (i10 == 2) {
                return (i11 == i10 || z10) ? new C20237s<>(Integer.valueOf(C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_red), Integer.valueOf(C4662R.string.nsdk_voice_mode_quiet_new), Integer.valueOf(C4662R.color.bnav_rg_navi_play_quite_color)) : new C20237s<>(Integer.valueOf(C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_off), Integer.valueOf(C4662R.string.nsdk_voice_mode_quiet_new), Integer.valueOf(C4662R.color.nsdk_cl_text_h));
            }
            if (i10 != 3) {
                return i10 == i11 ? new C20237s<>(Integer.valueOf(C4662R.drawable.nsdk_drawable_rg_cp_voice_open_on), Integer.valueOf(C4662R.string.nsdk_voice_mode_play_new), Integer.valueOf(C4662R.color.nsdk_cl_text_g)) : new C20237s<>(Integer.valueOf(C4662R.drawable.nsdk_drawable_rg_cp_voice_open_off), Integer.valueOf(C4662R.string.nsdk_voice_mode_play_new), Integer.valueOf(C4662R.color.nsdk_cl_text_h));
            }
            return i11 == i10 ? new C20237s<>(Integer.valueOf(C4662R.drawable.nsdk_drawable_rg_cp_voice_warning_on), Integer.valueOf(C4662R.string.nsdk_voice_mode_warning), Integer.valueOf(C4662R.color.nsdk_cl_text_g)) : new C20237s<>(Integer.valueOf(C4662R.drawable.nsdk_drawable_rg_cp_voice_warning_off), Integer.valueOf(C4662R.string.nsdk_voice_mode_warning), Integer.valueOf(C4662R.color.nsdk_cl_text_h));
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ C20237s m29554a(a aVar, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                z10 = false;
            }
            return aVar.m29555a(i10, i11, z10);
        }

        /* JADX INFO: renamed from: a */
        public final C20237s<Integer, Integer, Integer> m29556a(int i10, boolean z10) {
            return m29555a(i10, -1, z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (c5978b == null || !c5978b.m26184I()) {
            return BNSettingManager.isVoiceButtonVisible();
        }
        return false;
    }
}
