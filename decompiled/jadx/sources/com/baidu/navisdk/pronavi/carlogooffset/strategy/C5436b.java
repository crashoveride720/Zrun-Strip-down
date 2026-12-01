package com.baidu.navisdk.pronavi.carlogooffset.strategy;

import android.os.Bundle;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;
import p739xn.C20232n;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.carlogooffset.strategy.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5436b extends AbstractC5435a {

    /* JADX INFO: renamed from: a */
    private final int f26494a = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_70dp);

    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5433a
    /* JADX INFO: renamed from: a */
    public C20232n<Integer, Integer> mo26229a(int i10, int i11, C5978b c5978b, Bundle bundle) {
        int iM31095b;
        boolean z10 = i10 != 2;
        if (i11 == 2) {
            return m26230a(z10);
        }
        if (bundle == null || !bundle.containsKey("height")) {
            iM31095b = i10 == 2 ? C6378a.f29433a.m31095b() : C7050b.m37576a(true);
        } else {
            iM31095b = bundle.getInt("height");
        }
        return m26231a(z10, iM31095b);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.carlogooffset.strategy.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.carlogooffset.strategy.AbstractC5435a, com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5433a
    /* JADX INFO: renamed from: a */
    public String mo26228a() {
        return "RGARNaviOffsetStrategy";
    }

    /* JADX INFO: renamed from: a */
    private final C20232n<Integer, Integer> m26231a(boolean z10, int i10) {
        return new C20232n<>(0, Integer.valueOf(-((i10 / 2) - this.f26494a)));
    }

    /* JADX INFO: renamed from: a */
    private final C20232n<Integer, Integer> m26230a(boolean z10) {
        return new C20232n<>(0, 0);
    }
}
