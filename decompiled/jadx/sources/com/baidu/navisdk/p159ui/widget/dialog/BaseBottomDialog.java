package com.baidu.navisdk.p159ui.widget.dialog;

import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;

/* JADX INFO: loaded from: classes3.dex */
public class BaseBottomDialog extends DialogC4521a {
    public BaseBottomDialog(Context context) {
        super(context, C4662R.style.BNBottomDialogStyle);
        initWindow();
    }

    private void initWindow() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setGravity(80);
        setCarLifeDialogGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C4666b.m21055f(true);
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
        C4666b.m21055f(false);
        C4666b.m20994a();
    }
}
