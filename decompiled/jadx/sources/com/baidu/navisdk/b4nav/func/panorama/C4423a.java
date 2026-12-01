package com.baidu.navisdk.b4nav.func.panorama;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.navisdk.b4nav.data.panorama.C4368a;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.panorama.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4423a extends C4370a {

    /* JADX INFO: renamed from: c */
    private final String f21491c;

    /* JADX INFO: renamed from: d */
    private ArrayList<C4368a> f21492d;

    /* JADX INFO: renamed from: e */
    private final C1014a0<Object> f21493e;

    /* JADX INFO: renamed from: f */
    private final C1014a0<Boolean> f21494f;

    /* JADX INFO: renamed from: g */
    private final AbstractC1063x<C3587d> f21495g;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.panorama.a$a */
    public static final class a {
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1063x<C3587d> m19653b() {
        return this.f21495g;
    }

    /* JADX INFO: renamed from: c */
    public final C1014a0<Boolean> m19654c() {
        return this.f21494f;
    }

    /* JADX INFO: renamed from: d */
    public final void m19655d() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f21491c, "resetData");
        }
        this.f21492d = new ArrayList<>();
        this.f21493e.postValue(new a());
    }
}
