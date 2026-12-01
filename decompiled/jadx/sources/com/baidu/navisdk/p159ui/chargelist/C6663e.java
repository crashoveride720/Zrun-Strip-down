package com.baidu.navisdk.p159ui.chargelist;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.baidu.navisdk.p159ui.util.C7080b;
import p426k1.C15182h;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C6663e {

    /* JADX INFO: renamed from: a */
    public static final C6663e f31518a = new C6663e();

    private C6663e() {
    }

    /* JADX INFO: renamed from: a */
    public final Resources m33569a(boolean z10) {
        if (z10) {
            Resources resourcesM37779a = C7080b.m37779a(C7080b.m37800b());
            resourcesM37779a.getClass();
            return resourcesM37779a;
        }
        Resources resourcesM37779a2 = C7080b.m37779a(true);
        resourcesM37779a2.getClass();
        return resourcesM37779a2;
    }

    /* JADX INFO: renamed from: b */
    public final Drawable m33573b(boolean z10, int i10) {
        return C15182h.m78401f(m33569a(z10), i10, null);
    }

    /* JADX INFO: renamed from: a */
    public final Integer m33570a(boolean z10, int i10) {
        return Integer.valueOf(C15182h.m78399d(m33569a(z10), i10, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m33571a(View view, boolean z10, int i10) {
        view.getClass();
        view.setBackground(m33573b(z10, i10));
    }

    /* JADX INFO: renamed from: a */
    public final void m33572a(TextView textView, boolean z10, int i10) {
        textView.getClass();
        Integer numM33570a = m33570a(z10, i10);
        if (numM33570a != null) {
            textView.setTextColor(numM33570a.intValue());
        }
    }
}
