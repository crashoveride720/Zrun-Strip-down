package com.baidu.navisdk.pronavi.mapshow.strategy;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5744f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.ScreenUtil;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.strategy.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5888c extends AbstractC5886a {
    static {
        new a(null);
    }

    public C5888c(int i10, int i11) {
        super(i10, i11);
    }

    @Override // com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a
    /* JADX INFO: renamed from: a */
    public Rect mo28624a(int i10, Activity activity, Bundle bundle, C5978b c5978b) {
        int iM28627b;
        int i11;
        int i12;
        int iM28627b2;
        int iM35362x;
        int i13;
        C5744f c5744f;
        activity.getClass();
        bundle.getClass();
        if (i10 == 2) {
            iM35362x = C6828x.m34987a().m35362x();
            iM28627b2 = m28627b();
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            if (C6854a.m35415c().m35423b()) {
                iM35362x += statusBarHeight;
            }
            i13 = (C6784b.m34169g0().m34244u().mo21352h() ? statusBarHeight : 0) + 30;
            iM28627b = m28628c();
        } else {
            int iM37805e = C7080b.m37805e(C4662R.dimen.navi_dimens_180dp);
            if (c5978b != null && (c5744f = (C5744f) c5978b.mo25969c(C5744f.class)) != null) {
                iM37805e = c5744f.m28059a(iM37805e);
            }
            iM28627b = m28627b() - iM37805e;
            int iM28628c = m28628c();
            if (C6828x.m34987a().m35366y0() || C6828x.m34987a().m35184N0() || C7050b.m37611s()) {
                int iM23694d = C5121a.m23683e().m23694d();
                i12 = iM23694d;
                i11 = 60;
            } else {
                i11 = 40;
                i12 = 0;
            }
            int iDip2px = ScreenUtil.getInstance().dip2px(i11) + i12;
            if (C6784b.m34169g0().m34244u().mo21352h()) {
                int statusBarHeight2 = ScreenUtil.getInstance().getStatusBarHeight(activity) + iDip2px;
                iM28627b2 = iM28628c;
                iM35362x = 0;
                i13 = statusBarHeight2;
            } else {
                iM28627b2 = iM28628c;
                iM35362x = 0;
                i13 = iDip2px;
            }
        }
        int iDip2px2 = ScreenUtil.getInstance().dip2px(30);
        int iDip2px3 = ScreenUtil.getInstance().dip2px(60);
        return new Rect(iM35362x + iDip2px3, i13 + iDip2px2, iM28627b2 - iDip2px3, iM28627b - iDip2px2);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.strategy.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a
    /* JADX INFO: renamed from: a */
    public String mo28625a() {
        return "RGParkRecMapShowStrategy";
    }
}
