package com.baidu.navisdk.pronavi.p154ui.other;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.other.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6320a {

    /* JADX INFO: renamed from: a */
    private boolean f29220a = false;

    /* JADX INFO: renamed from: b */
    private View f29221b;

    /* JADX INFO: renamed from: a */
    public void m30797a() {
        this.f29220a = false;
        View view = this.f29221b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m30799b(ViewGroup viewGroup) {
        ViewStub viewStub;
        if (viewGroup == null) {
            return;
        }
        this.f29220a = true;
        View viewFindViewById = viewGroup.findViewById(C4662R.id.navi_rg_safety_guide);
        this.f29221b = viewFindViewById;
        if (viewFindViewById == null && (viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.navi_rg_safety_guide_stub)) != null) {
            this.f29221b = viewStub.inflate();
        }
        View view = this.f29221b;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m30798a(ViewGroup viewGroup) {
        if (this.f29220a) {
            m30799b(viewGroup);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m30800b() {
        View view = this.f29221b;
        return view != null && view.getVisibility() == 0;
    }
}
