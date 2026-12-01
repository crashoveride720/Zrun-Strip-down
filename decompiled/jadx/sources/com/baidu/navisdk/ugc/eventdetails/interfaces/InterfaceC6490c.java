package com.baidu.navisdk.ugc.eventdetails.interfaces;

import android.content.Context;
import android.content.Intent;
import android.view.View;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.interfaces.c */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6490c {
    /* JADX INFO: renamed from: a */
    void mo31845a(int i10, String str, boolean z10);

    /* JADX INFO: renamed from: a */
    boolean mo31846a(int i10);

    /* JADX INFO: renamed from: b */
    void mo31847b();

    /* JADX INFO: renamed from: b */
    void mo31848b(Context context, int i10);

    /* JADX INFO: renamed from: d */
    View mo31849d();

    /* JADX INFO: renamed from: g */
    int mo31850g();

    void onActivityResult(int i10, int i11, Intent intent);

    boolean onBackPressed();

    void onDestroy();

    void onPause();

    void onResume();
}
