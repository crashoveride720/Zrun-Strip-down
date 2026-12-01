package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import java.util.Objects;
import p372hg.AbstractBinderC14330h;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.b */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC10548b extends AbstractBinderC14330h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC10547a.b f63987b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC10548b(C10550d c10550d, InterfaceC10547a.b bVar) {
        super(c10550d, null);
        this.f63987b = bVar;
        Objects.requireNonNull(c10550d);
    }

    @Override // p372hg.AbstractBinderC14330h
    /* JADX INFO: renamed from: X */
    public final void mo61595X(int i10, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("errorCode", i10);
        bundle.putString("errorMessage", str);
        this.f63987b.mo61593E(bundle);
    }

    @Override // p372hg.AbstractBinderC14330h
    /* JADX INFO: renamed from: j */
    public final void mo61596j() {
        this.f63987b.mo61594a(new Bundle());
    }
}
