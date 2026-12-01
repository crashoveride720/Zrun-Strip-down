package com.baidu.navisdk.p159ui.routeguide.asr.instruction;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6744c {
    /* JADX INFO: renamed from: a */
    public static StringBuilder m33941a(StringBuilder sb2) {
        String strConcat;
        String strM36442k = C6929b0.m36405D().m36442k();
        if (C7283p0.m38228d(strM36442k)) {
            strConcat = "";
        } else {
            if (strM36442k.contains("分") && !strM36442k.endsWith("分")) {
                strM36442k = strM36442k.substring(0, strM36442k.indexOf("分") + 1);
            }
            strConcat = strM36442k.concat("钟");
        }
        sb2.append(strConcat);
        String strM36411a = C6929b0.m36405D().m36411a();
        if (!C7283p0.m38228d(strM36411a)) {
            sb2.append(",预计");
            sb2.append(strM36411a);
        }
        return sb2;
    }

    /* JADX INFO: renamed from: b */
    public static String m33942b() {
        String strM38223b = C7283p0.m38223b(C6929b0.m36405D().m36439i());
        if (!C7283p0.m38228d(strM38223b) && strM38223b.contains("点2")) {
            strM38223b = strM38223b.replaceAll("点2", "点二");
        }
        return C7283p0.m38228d(strM38223b) ? "" : strM38223b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m33943c() {
        if (!C6828x.m34987a().m35154D0()) {
            if (!C6929b0.m36405D().m36450s()) {
                return false;
            }
            String strM37807g = C7080b.m37807g(C4662R.string.nsdk_intercept_pre_yawing_route_tip);
            C6823s.m34780f0().m34854a(strM37807g, false);
            C4338e.m19198E().m19236b(C4980b.m22799b(strM37807g));
            return true;
        }
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("XDVoice", "isInterceptRecalRouteForVdrGuide: ");
        }
        String strM37807g2 = C7080b.m37807g(C4662R.string.nsdk_vdr_intercept_recal_route_tip);
        C6823s.m34780f0().m34854a(strM37807g2, false);
        C4338e.m19198E().m19236b(C4980b.m22799b(strM37807g2));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static C5249e m33939a() {
        C5466i c5466iM37233a;
        ArrayList<C5249e> arrayListM26468a;
        C5249e c5249eM33940a = m33940a(1);
        if (c5249eM33940a == null || (c5466iM37233a = C6784b.m34169g0().m34235l().m37233a()) == null || (arrayListM26468a = c5466iM37233a.m26468a(false)) == null) {
            return null;
        }
        for (int iIndexOf = arrayListM26468a.indexOf(c5249eM33940a) - 1; iIndexOf >= 0; iIndexOf--) {
            C5249e c5249e = arrayListM26468a.get(iIndexOf);
            if (c5249e.m24889s() == 2) {
                return c5249e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C5249e m33940a(int i10) {
        ArrayList<C5249e> arrayListM26468a;
        C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
        if (c5466iM37233a == null || (arrayListM26468a = c5466iM37233a.m26468a(true)) == null) {
            return null;
        }
        for (int i11 = 0; i11 < arrayListM26468a.size(); i11++) {
            C5249e c5249e = arrayListM26468a.get(i11);
            if (c5249e != null && i10 == c5249e.m24889s()) {
                return c5249e;
            }
        }
        return null;
    }
}
