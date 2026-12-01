package com.baidu.navisdk.module.newguide.settings.shortcut.views;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: loaded from: classes2.dex */
public class RGSettingPageShortcutFunItem extends RGShortcutFunCellView {
    public RGSettingPageShortcutFunItem(Context context) {
        super(context);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.shortcut.views.RGShortcutFunCellView
    public int getLayoutId() {
        return C4662R.layout.nsdk_layout_rg_setting_shortcut_cell;
    }

    public RGSettingPageShortcutFunItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RGSettingPageShortcutFunItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
