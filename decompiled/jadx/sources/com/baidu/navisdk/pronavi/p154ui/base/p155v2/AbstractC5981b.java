package com.baidu.navisdk.pronavi.p154ui.base.p155v2;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1062w0;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7298x;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.base.v2.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5981b<T extends AbstractC1062w0> implements InterfaceC4673a0 {

    /* JADX INFO: renamed from: a */
    private ViewGroup f28211a;

    /* JADX INFO: renamed from: b */
    private C5978b f28212b;

    public AbstractC5981b(C5978b c5978b, int i10, InterfaceC7030a interfaceC7030a) {
        c5978b.getClass();
        this.f28212b = c5978b;
        C7298x.m38321a(this);
    }

    /* JADX INFO: renamed from: a */
    public View mo27954a(ViewGroup viewGroup, int i10) {
        this.f28211a = viewGroup;
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C5978b m29122b() {
        return this.f28212b;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void mo27955a() {
        this.f28212b = null;
    }
}
