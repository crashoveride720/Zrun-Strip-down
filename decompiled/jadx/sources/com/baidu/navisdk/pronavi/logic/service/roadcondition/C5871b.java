package com.baidu.navisdk.pronavi.logic.service.roadcondition;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.roadcondition.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5871b {

    /* JADX INFO: renamed from: a */
    public static final C5871b f27995a = new C5871b();

    private C5871b() {
    }

    /* JADX INFO: renamed from: c */
    private final String m28573c(C5248d c5248d) {
        int i10 = c5248d.f25597e - c5248d.f25596d;
        if (i10 <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(i10, C7283p0.a.EN, sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public final int m28574a(C5248d c5248d) {
        c5248d.getClass();
        int i10 = c5248d.f25595c;
        if (i10 != 3) {
            return i10 == 1 ? C4662R.drawable.nsdk_ugc_man : C4662R.drawable.nsdk_ugc_interaction_small_yongdu;
        }
        int i11 = c5248d.f25594b;
        if (i11 == 107) {
            return C4662R.drawable.nsdk_ugc_interaction_small_weixian;
        }
        if (i11 == 110) {
            return C4662R.drawable.nsdk_ugc_interaction_small_shigong;
        }
        if (i11 == 401) {
            return C4662R.drawable.nsdk_ugc_interaction_small_dawu;
        }
        if (i11 == 504 || i11 == 501 || i11 == 502) {
            return C4662R.drawable.nsdk_ugc_nishiliu;
        }
        switch (i11) {
            case 101:
                return C4662R.drawable.nsdk_ugc_interaction_small_yongdu;
            case 102:
                return C4662R.drawable.nsdk_ugc_interaction_small_shigu;
            case 103:
                return C4662R.drawable.nsdk_ugc_interaction_small_guanzhi;
            case 104:
                return C4662R.drawable.nsdk_ugc_interaction_small_fenglu;
            default:
                switch (i11) {
                    case 403:
                        return C4662R.drawable.nsdk_ugc_jiebing;
                    case 404:
                        return C4662R.drawable.nsdk_ugc_jiebing;
                    case 405:
                        return C4662R.drawable.nsdk_ugc_interaction_small_jishui;
                    default:
                        return C4662R.drawable.nsdk_ugc_interaction_small_yongdu;
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m28575b(C5248d c5248d) {
        c5248d.getClass();
        if (c5248d.f25606n) {
            return "避开";
        }
        if (c5248d.f25595c != 3) {
            return m28573c(c5248d);
        }
        int i10 = c5248d.f25594b;
        if (i10 == 107) {
            return "危险";
        }
        if (i10 == 110) {
            return "施工";
        }
        if (i10 == 401) {
            return "团雾";
        }
        if (i10 == 504) {
            return "泥石流";
        }
        if (i10 == 501) {
            return "山体崩塌";
        }
        if (i10 == 502) {
            return "山体滑坡";
        }
        switch (i10) {
            case 101:
                return m28573c(c5248d);
            case 102:
                return "事故";
            case 103:
                return "管制";
            case 104:
                return "封路";
            default:
                switch (i10) {
                    case 403:
                        return "结冰";
                    case 404:
                        return "积雪";
                    case 405:
                        return "积水";
                    default:
                        return EnumC7268i.COMMON_UI.m38114b() ? "未知" : "";
                }
        }
    }
}
