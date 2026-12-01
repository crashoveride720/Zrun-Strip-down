package com.baidu.navisdk.pronavi.mapshow.strategy;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.ScreenUtil;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.strategy.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5890e extends AbstractC5886a {
    static {
        new a(null);
    }

    public C5890e(int i10, int i11) {
        super(i10, i11);
    }

    @Override // com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a
    /* JADX INFO: renamed from: a */
    public Rect mo28624a(int i10, Activity activity, Bundle bundle, C5978b c5978b) {
        int iM28627b;
        int iM23694d;
        int iDip2px;
        int iM28627b2;
        activity.getClass();
        bundle.getClass();
        int i11 = 0;
        if (i10 == 2) {
            int iM35362x = C6828x.m34987a().m35362x();
            iM28627b2 = m28627b();
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            if (C6854a.m35415c().m35423b()) {
                iM35362x += statusBarHeight;
            }
            i11 = C6784b.m34169g0().m34244u().mo21352h() ? statusBarHeight : 0;
            iM28627b = m28628c();
            iDip2px = i11 + 30;
            i11 = iM35362x;
        } else {
            iM28627b = m28627b() - (C6378a.f29433a.m31089a() / 2);
            int iM28628c = m28628c();
            int i12 = 60;
            if (C6828x.m34987a().m35366y0() || C6828x.m34987a().m35184N0() || C7050b.m37611s()) {
                iM23694d = C5121a.m23683e().m23694d();
            } else {
                i12 = 40;
                iM23694d = 0;
            }
            iDip2px = iM23694d + ScreenUtil.getInstance().dip2px(i12);
            if (C6784b.m34169g0().m34244u().mo21352h()) {
                iDip2px = ScreenUtil.getInstance().getStatusBarHeight(activity) + iDip2px;
            }
            iM28627b2 = iM28628c;
        }
        return new Rect(i11, iDip2px, iM28627b2, iM28627b);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.strategy.e$a */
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
