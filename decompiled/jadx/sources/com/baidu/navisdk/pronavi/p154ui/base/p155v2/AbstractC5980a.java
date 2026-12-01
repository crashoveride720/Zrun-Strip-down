package com.baidu.navisdk.pronavi.p154ui.base.p155v2;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.base.v2.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5980a<T extends AbstractC1062w0> extends AbstractC5981b<T> {

    /* JADX INFO: renamed from: c */
    private LifecycleOwner f28210c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC5980a(LifecycleOwner lifecycleOwner, C5978b c5978b, int i10, InterfaceC7030a interfaceC7030a) {
        super(c5978b, i10, interfaceC7030a);
        lifecycleOwner.getClass();
        c5978b.getClass();
        this.f28210c = lifecycleOwner;
    }

    /* JADX INFO: renamed from: c */
    public final LifecycleOwner m29121c() {
        return this.f28210c;
    }
}
