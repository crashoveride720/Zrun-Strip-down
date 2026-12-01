package com.baidu.navisdk.framework.interfaces.pronavi;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.framework.interfaces.InterfaceC4693i;
import com.baidu.navisdk.framework.interfaces.InterfaceC4702j;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.pronavi.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4714b implements InterfaceC4702j, InterfaceC4693i {
    /* JADX INFO: renamed from: A0 */
    public abstract boolean mo21246A0();

    /* JADX INFO: renamed from: B */
    public abstract InterfaceC4724i mo21247B();

    /* JADX INFO: renamed from: B0 */
    public abstract void mo21248B0();

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public abstract View mo21220a(Activity activity, Bundle bundle, View view);

    /* JADX INFO: renamed from: a */
    public abstract void mo21249a(C1015a1 c1015a1, LifecycleOwner lifecycleOwner);

    /* JADX INFO: renamed from: c0 */
    public abstract InterfaceC4733n mo21250c0();

    public abstract boolean onBackPressed();

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public abstract void onConfigurationChanged(Configuration configuration);

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public abstract void onDestroy();

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public abstract void onPause();

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public abstract void onResume();

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public abstract void onStart();

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public abstract void onStop();

    /* JADX INFO: renamed from: y0 */
    public abstract boolean mo21251y0();

    /* JADX INFO: renamed from: z0 */
    public abstract boolean mo21252z0();
}
