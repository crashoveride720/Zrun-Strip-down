package com.kongzue.dialogx.interfaces;

import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.util.TextInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MenuItemTextInfoInterceptor<D extends BaseDialog> {
    private boolean autoTintIconInLightOrDarkMode;

    public MenuItemTextInfoInterceptor(boolean z10) {
        this.autoTintIconInLightOrDarkMode = z10;
    }

    public boolean isAutoTintIconInLightOrDarkMode() {
        return this.autoTintIconInLightOrDarkMode;
    }

    public abstract TextInfo menuItemTextInfo(D d10, int i10, String str);

    public MenuItemTextInfoInterceptor() {
    }
}
