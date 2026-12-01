package com.baidu.navisdk.p159ui.routeguide.ugc;

import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C7046e {

    /* JADX INFO: renamed from: a */
    private static int f34319a;

    /* JADX INFO: renamed from: a */
    public static void m37562a() {
        if (EnumC7268i.UGC.m38114b()) {
            int i10 = f34319a;
            int i11 = i10 % 10;
            f34319a = i10 + 1;
            C6954y c6954yM36851z = C6954y.m36851z();
            c6954yM36851z.m36858b(m37563b(i11));
            c6954yM36851z.m36861c(0);
            c6954yM36851z.m36855a(m37561a(i11));
            c6954yM36851z.m36862c("用户上报，" + m37561a(i11));
            c6954yM36851z.m36865d("用户上报，" + m37561a(i11));
            c6954yM36851z.m36859b("853f2deee30ad8582ab97c18");
            c6954yM36851z.m36864d(5);
            c6954yM36851z.m36853a(20);
            c6954yM36851z.f33863r = 3;
            c6954yM36851z.m36869f(0);
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m37563b(int i10) {
        switch (i10) {
            case 0:
                return ARPMessageType.MSG_SWITCH_APP_TYPE;
            case 1:
                return 403;
            case 2:
                return 404;
            case 3:
                return 405;
            case 4:
                return 104;
            case 5:
                return 103;
            case 6:
                return 107;
            case 7:
                return 110;
            case 8:
                return 102;
            default:
                return 101;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m37561a(int i10) {
        switch (i10) {
            case 0:
                return "北环团雾";
            case 1:
                return "北环结冰";
            case 2:
                return "北环大雪";
            case 3:
                return "北环积水";
            case 4:
                return "北环封路";
            case 5:
                return "北环管制";
            case 6:
                return "北环危险";
            case 7:
                return "北环施工";
            case 8:
                return "北环事故";
            default:
                return "北环拥堵";
        }
    }
}
