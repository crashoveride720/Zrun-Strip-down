package com.baidu.navisdk.pronavi.logic.p146i;

import com.baidu.navisdk.pronavi.state.InterfaceC5944a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.i.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5786a {
    String getCurrentGlassState();

    String getCurrentState();

    void removeInterceptor(InterfaceC5787b interfaceC5787b);

    void removeUiStateListener(InterfaceC5944a interfaceC5944a);

    boolean run(String str);

    void setFullViewByUser(boolean z10);

    void setInterceptor(InterfaceC5787b interfaceC5787b);
}
