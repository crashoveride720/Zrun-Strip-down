package com.baidu.navisdk.p159ui.routeguide.widget.volume;

import android.app.Activity;
import android.view.Window;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractDialogC7061f;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDialogC7065c extends AbstractDialogC7061f {
    public AbstractDialogC7065c(Activity activity, int i10) {
        super(activity, i10);
    }

    /* JADX INFO: renamed from: b */
    private void m37742b() {
        if (C6784b.m34169g0().m34244u().mo21352h()) {
            Window window = getWindow();
            window.setStatusBarColor(0);
            window.getDecorView().setSystemUiVisibility(1280);
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 8192);
            window.addFlags(Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo37735a(int i10, int i11, int i12);

    /* JADX INFO: renamed from: a */
    public abstract void mo37736a(int i10, int i11, int i12, int i13, boolean z10, int i14, int i15);

    /* JADX INFO: renamed from: a */
    public abstract void mo37737a(boolean z10);

    /* JADX INFO: renamed from: a */
    public boolean m37743a() {
        return C6784b.m34169g0().m34245v().m29109b0();
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
        m37742b();
    }
}
