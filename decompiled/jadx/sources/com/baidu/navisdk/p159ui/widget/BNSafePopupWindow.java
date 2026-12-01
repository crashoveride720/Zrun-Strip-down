package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class BNSafePopupWindow extends PopupWindow {
    public BNSafePopupWindow(Context context) {
        super(context);
    }

    @Override // android.widget.PopupWindow
    public void update(int i10, int i11, int i12, int i13, boolean z10) {
        try {
            super.update(i10, i11, i12, i13, z10);
        } catch (Exception unused) {
            EnumC7268i.F_BASE.m38118d("BNSafePopupWindow update crash");
        }
    }

    public BNSafePopupWindow(View view, int i10, int i11, boolean z10) {
        super(view, i10, i11, z10);
    }
}
