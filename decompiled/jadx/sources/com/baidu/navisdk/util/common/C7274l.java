package com.baidu.navisdk.util.common;

import android.content.res.Configuration;
import com.baidu.navisdk.module.cloudconfig.C5032a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C7274l {

    /* JADX INFO: renamed from: a */
    public static final C7274l f34791a = new C7274l();

    /* JADX INFO: renamed from: b */
    private static Configuration f34792b = new Configuration();

    private C7274l() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m38166a() {
        int i10;
        Configuration configuration = f34792b;
        int i11 = configuration.screenHeightDp;
        if (i11 != 0 && (i10 = configuration.screenWidthDp) != 0) {
            float f10 = i10;
            float f11 = i11;
            float f12 = ((f10 * 1.0f) / f11) * 1.0f;
            float f13 = ((f11 * 1.0f) / f10) * 1.0f;
            float fM23100a = C5032a.m23099b().m23100a("wide_screen_scale", 0.8f);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("isWideScreen = ");
                sb2.append(f12 >= fM23100a && f13 >= fM23100a);
                sb2.append(" screenWidthDp = ");
                sb2.append(f34792b.screenWidthDp);
                sb2.append(" screenHeightDp = ");
                sb2.append(f34792b.screenHeightDp);
                sb2.append(" portScale = ");
                sb2.append(f12);
                sb2.append(" landScale = ");
                sb2.append(f13);
                enumC7268i.m38122e("BNWideScreenUtils", sb2.toString());
            }
            if (f12 >= fM23100a && f13 >= fM23100a) {
                return true;
            }
        }
        return false;
    }
}
