package com.baidu.navisdk.ugc.report.p158ui;

import android.content.Intent;
import android.content.res.Configuration;
import com.baidu.navisdk.ugc.report.InterfaceC6557b;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6573b extends InterfaceC6557b<InterfaceC6572a> {
    /* JADX INFO: renamed from: a */
    void mo32870a(String str, String str2);

    /* JADX INFO: renamed from: a */
    void mo32871a(boolean z10);

    /* JADX INFO: renamed from: c */
    boolean mo32872c(int i10);

    void onActivityResult(int i10, int i11, Intent intent);

    void onConfigurationChanged(Configuration configuration);

    void onDestroy();
}
