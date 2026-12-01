package com.baidu.navisdk.pronavi.newenergy.logic.data.model;

import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.newenergy.logic.data.C5893a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.model.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5894a extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C4750d<C5893a> f28039a = new C4750d<>();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m28646a(C5893a c5893a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGChargeStationVM", "updateChargeStationData: " + c5893a);
        }
        C5893a value = this.f28039a.getValue();
        if (value == null && c5893a == null) {
            return;
        }
        if (c5893a == null) {
            this.f28039a.setValue(null);
            return;
        }
        if (value == null) {
            value = new C5893a();
        }
        value.m28632a(c5893a);
        this.f28039a.setValue(value);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1063x<C5893a> m28647b() {
        return this.f28039a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.model.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
