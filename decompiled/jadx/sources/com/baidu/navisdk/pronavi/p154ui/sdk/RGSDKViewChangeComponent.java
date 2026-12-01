package com.baidu.navisdk.pronavi.p154ui.sdk;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.module.asr.C4965a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSDKViewChangeComponent extends RGUiComponent<C5978b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSDKViewChangeComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30905K() {
        C4965a.m22720b().m22721a();
        C4965a.m22720b().m22722a(false);
    }

    /* JADX INFO: renamed from: a */
    private final void m30906a(View view) {
        if (view == null || C4820j.m21710e()) {
            return;
        }
        m30905K();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSDKComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        m30906a(view);
        return super.mo27503a(i10, view);
    }
}
