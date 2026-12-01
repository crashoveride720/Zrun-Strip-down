package com.baidu.navisdk.framework.interfaces.impl;

import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.InterfaceC4712p;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.impl.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4696c implements InterfaceC4712p {
    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4712p
    /* JADX INFO: renamed from: K */
    public boolean mo21188K() {
        return BNSettingManager.isUsingMapMode();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4712p
    /* JADX INFO: renamed from: a0 */
    public boolean mo21189a0() {
        return BNSettingManager.getQuitForExceptionInNaviMode();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4712p
    /* JADX INFO: renamed from: b */
    public int mo21190b() {
        return BNCommSettingManager.getInstance().getVoiceMode();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4712p
    /* JADX INFO: renamed from: c */
    public void mo21191c(boolean z10) {
        BNSettingManager.setLocationShareOpen(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4712p
    /* JADX INFO: renamed from: f */
    public boolean mo21192f() {
        return BNSettingManager.isUseHttpsOfflineURL();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4712p
    /* JADX INFO: renamed from: l */
    public void mo21193l(boolean z10) {
        BNSettingManager.setDynaPreload(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4712p
    /* JADX INFO: renamed from: n */
    public void mo21194n(boolean z10) {
        BNSettingManager.setQuitForExceptionInNaviMode(z10);
    }
}
