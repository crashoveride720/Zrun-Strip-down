package com.baidu.navisdk.framework.interfaces;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.j */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4702j {
    /* JADX INFO: renamed from: a */
    View mo21220a(Activity activity, Bundle bundle, View view);

    /* JADX INFO: renamed from: a */
    void mo21221a(Context context, Bundle bundle);

    void onActivityResult(int i10, int i11, Intent intent);

    void onBackground();

    void onConfigurationChanged(Configuration configuration);

    void onDestroy();

    void onForeground();

    void onPause();

    void onResume();

    void onStart();

    void onStop();
}
