package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.view.View;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20237s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6067c extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    public static final a f28465b = new a(null);

    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        C5474o c5474o;
        return (C6929b0.m36405D().m36456y() || C6929b0.m36405D().m36445n() || (c5978b != null && c5978b.m26184I()) || c5978b == null || (c5474o = (C5474o) c5978b.m25968b(C5474o.class)) == null || !c5474o.m26564h() || C15526s.m79938b(c5978b.m26198n(), RGFSMTable.FsmState.Fullview) || C4627a.m20760i().m20768c() || C6784b.m34169g0().m34175E()) ? false : true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.c$a */
    public static final class a {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.c$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C21526a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f28466a;

            static {
                int[] iArr = new int[EnumC5850a.values().length];
                iArr[EnumC5850a.D2.ordinal()] = 1;
                iArr[EnumC5850a.D3.ordinal()] = 2;
                iArr[EnumC5850a.SPLIT.ordinal()] = 3;
                f28466a = iArr;
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C20237s<Integer, CharSequence[], Integer> m29553a(EnumC5850a enumC5850a, EnumC5850a enumC5850a2) {
            enumC5850a.getClass();
            enumC5850a2.getClass();
            int i10 = C21526a.f28466a[enumC5850a.ordinal()];
            if (i10 == 1) {
                if (enumC5850a2 == enumC5850a) {
                    Integer numValueOf = Integer.valueOf(C4662R.drawable.nsdk_rg_multi_map_d2_selected);
                    String strM37807g = C7080b.m37807g(C4662R.string.bnav_switch_multi_map_state_d2);
                    strM37807g.getClass();
                    return new C20237s<>(numValueOf, new CharSequence[]{strM37807g}, Integer.valueOf(C4662R.color.bnav_switch_btn_selected_color));
                }
                Integer numValueOf2 = Integer.valueOf(C4662R.drawable.nsdk_rg_multi_map_d2_unselected);
                String strM37807g2 = C7080b.m37807g(C4662R.string.bnav_switch_multi_map_state_d2);
                strM37807g2.getClass();
                return new C20237s<>(numValueOf2, new CharSequence[]{strM37807g2}, Integer.valueOf(C4662R.color.bnav_switch_btn_unselected_color));
            }
            if (i10 == 2) {
                if (enumC5850a2 == enumC5850a) {
                    Integer numValueOf3 = Integer.valueOf(C4662R.drawable.nsdk_rg_multi_map_d3_selected);
                    String strM37807g3 = C7080b.m37807g(C4662R.string.bnav_switch_multi_map_state_d3);
                    strM37807g3.getClass();
                    return new C20237s<>(numValueOf3, new CharSequence[]{strM37807g3, "模式切换"}, Integer.valueOf(C4662R.color.bnav_switch_btn_selected_color));
                }
                Integer numValueOf4 = Integer.valueOf(C4662R.drawable.nsdk_rg_multi_map_d3_unselected);
                String strM37807g4 = C7080b.m37807g(C4662R.string.bnav_switch_multi_map_state_d3);
                strM37807g4.getClass();
                return new C20237s<>(numValueOf4, new CharSequence[]{strM37807g4, "模式切换"}, Integer.valueOf(C4662R.color.bnav_switch_btn_unselected_color));
            }
            if (i10 != 3) {
                Integer numValueOf5 = Integer.valueOf(C4662R.drawable.nsdk_rg_multi_map_d2_selected);
                String strM37807g5 = C7080b.m37807g(C4662R.string.bnav_switch_multi_map_state_d2);
                strM37807g5.getClass();
                return new C20237s<>(numValueOf5, new CharSequence[]{strM37807g5}, Integer.valueOf(C4662R.color.bnav_switch_btn_selected_color));
            }
            if (enumC5850a2 == enumC5850a) {
                Integer numValueOf6 = Integer.valueOf(C4662R.drawable.nsdk_rg_multi_map_split_selected);
                String strM37807g6 = C7080b.m37807g(C4662R.string.bnav_switch_multi_map_state_split);
                strM37807g6.getClass();
                return new C20237s<>(numValueOf6, new CharSequence[]{strM37807g6}, Integer.valueOf(C4662R.color.bnav_switch_btn_selected_color));
            }
            Integer numValueOf7 = Integer.valueOf(C4662R.drawable.nsdk_rg_multi_map_split_unselected);
            String strM37807g7 = C7080b.m37807g(C4662R.string.bnav_switch_multi_map_state_split);
            strM37807g7.getClass();
            return new C20237s<>(numValueOf7, new CharSequence[]{strM37807g7}, Integer.valueOf(C4662R.color.bnav_switch_btn_unselected_color));
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        int i10;
        c5978b.getClass();
        view.getClass();
        if (C7084f.m37826a("rgOnClickMultiMapSwitchBtn")) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMultiMapSwitchBtnLogic", "RGMultiMapSwitchBtnLogic.onClick() -> fast click, return!!!");
            }
            return false;
        }
        C6092b c6092b = (C6092b) c5978b.mo25969c(C6092b.class);
        C4749c<Integer> c4749cM29739h = c6092b != null ? c6092b.m29739h() : null;
        if (c4749cM29739h == null) {
            return true;
        }
        Integer value = c4749cM29739h.getValue();
        if (value != null && value.intValue() == 0) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        c4749cM29739h.setValue(i10);
        return true;
    }
}
