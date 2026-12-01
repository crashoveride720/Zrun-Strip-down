package com.baidu.navisdk.pronavi.data.model;

import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.p159ui.routeguide.model.C6951v;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5476q extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C1014a0<C5863a> f26747a = new C1014a0<>();

    /* JADX INFO: renamed from: b */
    private final C1014a0<C5203a> f26748b = new C1014a0<>();

    /* JADX INFO: renamed from: c */
    private final C1014a0<Boolean> f26749c;

    /* JADX INFO: renamed from: d */
    private final C1014a0<C6951v> f26750d;

    /* JADX INFO: renamed from: e */
    private final C1014a0<Boolean> f26751e;

    public C5476q() {
        Boolean bool = Boolean.FALSE;
        this.f26749c = new C1014a0<>(bool);
        this.f26750d = new C1014a0<>();
        this.f26751e = new C1014a0<>(bool);
    }

    /* JADX INFO: renamed from: b */
    public final C1014a0<Boolean> m26576b() {
        return this.f26749c;
    }

    /* JADX INFO: renamed from: c */
    public final C6951v m26577c() {
        return this.f26750d.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final C1014a0<C6951v> m26578d() {
        return this.f26750d;
    }

    /* JADX INFO: renamed from: e */
    public final C1014a0<C5203a> m26579e() {
        return this.f26748b;
    }

    /* JADX INFO: renamed from: f */
    public final C1014a0<Boolean> m26580f() {
        return this.f26751e;
    }

    /* JADX INFO: renamed from: g */
    public final C1014a0<C5863a> m26581g() {
        return this.f26747a;
    }
}
