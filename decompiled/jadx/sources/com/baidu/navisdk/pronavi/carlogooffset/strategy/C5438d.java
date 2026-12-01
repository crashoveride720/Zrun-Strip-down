package com.baidu.navisdk.pronavi.carlogooffset.strategy;

import android.os.Bundle;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6799c;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.jar.JarUtils;
import p739xn.C20232n;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.carlogooffset.strategy.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5438d extends AbstractC5435a {
    /* JADX INFO: renamed from: a */
    private final C20232n<Integer, Integer> m26234a(boolean z10, int i10, int i11) {
        int iM35362x;
        int iM34305d;
        int iM34302b = 0;
        if (z10) {
            if (!C4820j.m21710e() && (C6799c.m34298f().m34302b() != 0 || C6799c.m34298f().m34305d() != 0)) {
                iM34302b = C6799c.m34298f().m34302b();
                iM34305d = C6799c.m34298f().m34305d();
            } else {
                if (i11 == 2) {
                    return null;
                }
                iM34305d = -((C6378a.f29433a.m31099d() / 2) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_152dp));
            }
            int i12 = iM34302b;
            iM34302b = iM34305d;
            iM35362x = i12;
        } else {
            iM35362x = (C6828x.m34987a().m35362x() / 2) + i10;
            if (i11 != 2) {
                iM34302b = -((C6378a.f29433a.m31101e() / 2) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_map_status_y_offset));
            }
        }
        return new C20232n<>(Integer.valueOf(iM35362x), Integer.valueOf(iM34302b));
    }

    @Override // com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5433a
    /* JADX INFO: renamed from: a */
    public C20232n<Integer, Integer> mo26229a(int i10, int i11, C5978b c5978b, Bundle bundle) {
        int iM35416a;
        boolean z10 = i10 != 2;
        if (bundle != null && bundle.containsKey("height")) {
            iM35416a = bundle.getInt("height");
        } else {
            iM35416a = C6854a.m35415c().m35416a();
        }
        return m26234a(z10, iM35416a, i11);
    }
}
