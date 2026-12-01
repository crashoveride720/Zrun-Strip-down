package com.baidu.navisdk.p159ui.routeguide;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4713a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6722a extends AbstractC4713a {
    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b
    /* JADX INFO: renamed from: A0 */
    public boolean mo21246A0() {
        return C6784b.m34169g0().m34182L();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b
    /* JADX INFO: renamed from: B */
    public InterfaceC4724i mo21247B() {
        return C6784b.m34169g0().m34238o();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b
    /* JADX INFO: renamed from: B0 */
    public void mo21248B0() {
        if (C4627a.m20760i().m20768c()) {
            return;
        }
        C6784b.m34169g0().m34187Q();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public View mo21220a(Activity activity, Bundle bundle, View view) {
        return C6784b.m34169g0().m34197a(activity, bundle, view);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b
    /* JADX INFO: renamed from: c0 */
    public InterfaceC4733n mo21250c0() {
        return C6784b.m34169g0().m34244u();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onActivityResult(int i10, int i11, Intent intent) {
        C6784b.m34169g0().m34200a(i10, i11, intent);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b
    public boolean onBackPressed() {
        C6784b.m34169g0().m34189S();
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onBackground() {
        C6784b.m34169g0().m34190T();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onConfigurationChanged(Configuration configuration) {
        C6784b.m34169g0().m34204a(configuration);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onDestroy() {
        C6784b.m34169g0().m34191U();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onForeground() {
        C6784b.m34169g0().m34192V();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onPause() {
        C6784b.m34169g0().m34194X();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onResume() {
        C6784b.m34169g0().m34195Y();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStart() {
        C6784b.m34169g0().m34196Z();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStop() {
        C6784b.m34169g0().m34212a0();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b
    /* JADX INFO: renamed from: y0 */
    public boolean mo21251y0() {
        return C6784b.m34170h0();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b
    /* JADX INFO: renamed from: z0 */
    public boolean mo21252z0() {
        return C6828x.m34987a().m35163G0();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b
    /* JADX INFO: renamed from: a */
    public void mo21249a(C1015a1 c1015a1, LifecycleOwner lifecycleOwner) {
        C6784b.m34169g0().m34206a(c1015a1, lifecycleOwner);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public void mo21221a(Context context, Bundle bundle) {
        C6784b.m34169g0().m34203a(context, bundle);
    }
}
