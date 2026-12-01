package com.baidu.navisdk.pronavi.p154ui.park.top;

import android.view.View;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.List;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.top.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6347b {

    /* JADX INFO: renamed from: a */
    private final String f29268a;

    /* JADX INFO: renamed from: b */
    private C6346a.b f29269b;

    /* JADX INFO: renamed from: c */
    private RelativeLayout f29270c;

    /* JADX INFO: renamed from: d */
    private C5978b f29271d;

    static {
        new a(null);
    }

    public C6347b(String str) {
        str.getClass();
        this.f29268a = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m30889a(List<C4887c> list) {
        list.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingTipView", "show boardList: " + list);
        }
        RelativeLayout relativeLayout = this.f29270c;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.removeAllViews();
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        View view = null;
        RelativeLayout.LayoutParams layoutParams = null;
        while (true) {
            int i10 = size - 1;
            C4887c c4887c = list.get(size);
            C6346a c6346a = new C6346a(this.f29268a);
            c6346a.m30886a(this.f29269b);
            View viewM30884a = c6346a.m30884a(this.f29271d);
            if (viewM30884a != null) {
                viewM30884a.setId(View.generateViewId());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                if (view != null) {
                    if (layoutParams != null) {
                        layoutParams.addRule(3, viewM30884a.getId());
                    }
                    if (layoutParams != null) {
                        layoutParams.topMargin = -C7080b.m37804d(C4662R.dimen.navi_dimens_28dp);
                    }
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + C7080b.m37804d(C4662R.dimen.navi_dimens_18dp), view.getPaddingRight(), view.getPaddingBottom());
                    view.setLayoutParams(layoutParams);
                }
                relativeLayout.addView(viewM30884a, layoutParams2);
                c6346a.m30885a(c4887c, size);
                view = viewM30884a;
                layoutParams = layoutParams2;
            }
            if (i10 < 0) {
                return;
            } else {
                size = i10;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.top.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final View m30887a(C5978b c5978b) {
        c5978b.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingTipView", "onCreateView: " + c5978b);
        }
        this.f29271d = c5978b;
        RelativeLayout relativeLayout = new RelativeLayout(c5978b.mo20774a());
        this.f29270c = relativeLayout;
        return relativeLayout;
    }

    /* JADX INFO: renamed from: a */
    public final void m30888a(C6346a.b bVar) {
        this.f29269b = bVar;
    }
}
