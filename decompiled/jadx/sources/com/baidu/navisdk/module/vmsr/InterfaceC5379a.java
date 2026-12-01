package com.baidu.navisdk.module.vmsr;

import android.content.Context;
import android.view.KeyEvent;
import com.baidu.navisdk.model.datastruct.C4906l;

/* JADX INFO: renamed from: com.baidu.navisdk.module.vmsr.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5379a {
    /* JADX INFO: renamed from: a */
    void mo25813a();

    /* JADX INFO: renamed from: a */
    void mo25814a(Context context);

    /* JADX INFO: renamed from: a */
    void mo25815a(boolean z10);

    /* JADX INFO: renamed from: b */
    void mo25816b();

    /* JADX INFO: renamed from: c */
    void mo25817c();

    void onBackground();

    void onKeyDown(int i10, KeyEvent keyEvent);

    void onLocationChange(C4906l c4906l);
}
