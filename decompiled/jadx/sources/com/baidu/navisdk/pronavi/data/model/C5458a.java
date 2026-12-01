package com.baidu.navisdk.pronavi.data.model;

import android.os.Bundle;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.p159ui.routeguide.ace.C6723a;
import com.baidu.navisdk.p159ui.routeguide.ace.C6724b;
import com.baidu.navisdk.p159ui.routeguide.ace.C6725c;
import com.baidu.navisdk.p159ui.routeguide.ace.C6726d;
import com.baidu.navisdk.p159ui.routeguide.ace.C6728f;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5458a extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C1014a0<C6726d> f26606a;

    /* JADX INFO: renamed from: b */
    private final C1014a0<C6728f> f26607b;

    /* JADX INFO: renamed from: c */
    private final C1014a0<ArrayList<CharSequence>> f26608c;

    /* JADX INFO: renamed from: d */
    private final C1014a0<C6725c> f26609d;

    /* JADX INFO: renamed from: e */
    private final C1014a0<C6723a> f26610e;

    public C5458a() {
        C1014a0<C6726d> c1014a0 = new C1014a0<>();
        this.f26606a = c1014a0;
        this.f26607b = new C1014a0<>();
        this.f26608c = new C1014a0<>();
        this.f26609d = new C1014a0<>();
        this.f26610e = new C1014a0<>();
        c1014a0.postValue(new C6726d(false, false, false, 7, null));
    }

    /* JADX INFO: renamed from: b */
    public final C1014a0<C6723a> m26395b() {
        return this.f26610e;
    }

    /* JADX INFO: renamed from: c */
    public final C6724b m26396c() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(47, bundle);
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getPanelModel(), bundle = " + bundle);
        }
        return new C6724b(bundle.containsKey(MapBundleKey.MapObjKey.OBJ_BID) ? String.valueOf(bundle.getLong(MapBundleKey.MapObjKey.OBJ_BID)) : "", bundle.getString("content"), bundle.getString("url"), bundle.getString("voice"));
    }

    /* JADX INFO: renamed from: d */
    public final C1014a0<C6728f> m26397d() {
        return this.f26607b;
    }

    /* JADX INFO: renamed from: e */
    public final C1014a0<C6725c> m26398e() {
        return this.f26609d;
    }

    /* JADX INFO: renamed from: f */
    public final C1014a0<C6726d> m26399f() {
        return this.f26606a;
    }

    /* JADX INFO: renamed from: g */
    public final C1014a0<ArrayList<CharSequence>> m26400g() {
        return this.f26608c;
    }
}
