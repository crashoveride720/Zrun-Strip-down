package com.baidu.navisdk.module.newguide.abs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.abs.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5123b extends AbstractC7059d implements InterfaceC6152a {

    /* JADX INFO: renamed from: i */
    private AbstractC6168a f24677i;

    public AbstractC5123b(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, int i10) {
        super(context, viewGroup, interfaceC7030a, i10);
    }

    /* JADX INFO: renamed from: R */
    public final AbstractC6168a m23711R() {
        return this.f24677i;
    }

    /* JADX INFO: renamed from: S */
    public abstract void mo23712S();

    /* JADX INFO: renamed from: T */
    public abstract boolean mo23713T();

    /* JADX INFO: renamed from: U */
    public abstract void mo23714U();

    /* JADX INFO: renamed from: V */
    public abstract void mo23715V();

    /* JADX INFO: renamed from: W */
    public abstract void mo23716W();

    /* JADX INFO: renamed from: X */
    public abstract void mo23717X();

    /* JADX INFO: renamed from: a */
    public final void m23718a(AbstractC6168a abstractC6168a) {
        this.f24677i = abstractC6168a;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo23719b(Drawable drawable);

    /* JADX INFO: renamed from: e */
    public abstract void mo23720e(int i10);

    /* JADX INFO: renamed from: f */
    public abstract void mo23721f(int i10);

    /* JADX INFO: renamed from: g */
    public abstract void mo23722g(int i10);
}
