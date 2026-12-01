package com.baidu.navisdk.pronavi.p154ui.base;

import android.view.ViewGroup;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.base.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5977a extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    protected C5978b f28207i;

    public C5977a(C5978b c5978b, ViewGroup viewGroup) {
        super(c5978b.mo20774a(), viewGroup);
        this.f28207i = c5978b;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        this.f28207i = null;
    }

    public C5977a(C5978b c5978b, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(c5978b.mo20774a(), viewGroup, interfaceC7030a);
        this.f28207i = c5978b;
    }
}
