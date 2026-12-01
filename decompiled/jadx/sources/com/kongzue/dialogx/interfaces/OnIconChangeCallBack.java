package com.kongzue.dialogx.interfaces;

import com.kongzue.dialogx.interfaces.BaseDialog;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OnIconChangeCallBack<D extends BaseDialog> {
    private boolean autoTintIconInLightOrDarkMode;

    public OnIconChangeCallBack(boolean z10) {
        this.autoTintIconInLightOrDarkMode = z10;
    }

    public abstract int getIcon(D d10, int i10, String str);

    public boolean isAutoTintIconInLightOrDarkMode() {
        return this.autoTintIconInLightOrDarkMode;
    }

    public OnIconChangeCallBack() {
    }
}
