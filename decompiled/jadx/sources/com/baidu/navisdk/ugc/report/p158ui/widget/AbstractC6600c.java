package com.baidu.navisdk.ugc.report.p158ui.widget;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6600c extends AbstractC6598a {

    /* JADX INFO: renamed from: b */
    private FrameLayout f31199b;

    /* JADX INFO: renamed from: c */
    private Context f31200c;

    /* JADX INFO: renamed from: g */
    private int m33134g() {
        return C4662R.layout.nsdk_layout_ugc_report_item_view;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: a */
    public View mo33102a(Context context) {
        this.f31199b = (FrameLayout) JarUtils.inflate(context, m33134g(), null);
        this.f31200c = context;
        View viewM33133b = m33133b(context);
        FrameLayout frameLayout = this.f31199b;
        if (frameLayout != null && viewM33133b != null) {
            frameLayout.addView(viewM33133b);
        }
        return this.f31199b;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo33130a(View view);

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: b */
    public void mo33106b() {
        FrameLayout frameLayout;
        if (this.f31200c == null || (frameLayout = this.f31199b) == null) {
            return;
        }
        frameLayout.removeAllViews();
        View viewM33133b = m33133b(this.f31200c);
        if (viewM33133b != null) {
            this.f31199b.addView(viewM33133b);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo33131d();

    /* JADX INFO: renamed from: b */
    private View m33133b(Context context) {
        View viewInflate = JarUtils.inflate(context, mo33131d(), null);
        viewInflate.setPadding(0, 0, 0, 0);
        mo33130a(viewInflate);
        return viewInflate;
    }
}
