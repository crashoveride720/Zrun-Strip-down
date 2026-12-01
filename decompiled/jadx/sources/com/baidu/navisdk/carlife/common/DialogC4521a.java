package com.baidu.navisdk.carlife.common;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.baidu.carlifelink.presentation.dialog.SimpleDialogContainer;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.carlife.common.a */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC4521a extends Dialog implements C4627a.b {
    private static final String TAG = "CarLifeBaseDialog";
    private View contentView;
    private SimpleDialogContainer dialogContainer;
    private int gravity;

    public DialogC4521a(Context context) {
        super(context);
        this.gravity = -1;
        Window window = getWindow();
        if (window == null || window.getDecorView() == null) {
            return;
        }
        this.contentView = ((ViewGroup) window.getDecorView()).getChildAt(0);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (C4627a.m20760i().m20767b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "dialogContainer.dismiss");
            }
        } else {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(TAG, "baiduMap dismiss dialog");
            }
        }
        if (C4627a.m20760i().m20768c()) {
            SimpleDialogContainer simpleDialogContainer = this.dialogContainer;
            if (simpleDialogContainer != null) {
                simpleDialogContainer.dismiss(this);
            }
            C4627a.m20760i().m20766b(this);
        }
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i10) {
        View view;
        return (!C4627a.m20760i().m20768c() || (view = this.contentView) == null) ? (T) super.findViewById(i10) : (T) view.findViewById(i10);
    }

    public int getCarLifeDialogGravity() {
        return this.gravity;
    }

    public void onConnectChange(boolean z10) {
        if (C4627a.m20760i().m20768c()) {
            dismiss();
        }
    }

    public void setCarLifeDialogGravity(int i10) {
        this.gravity = i10;
    }

    @Override // android.app.Dialog
    public void show() {
        ViewGroup viewGroupM20761a;
        if (C4627a.m20760i().m20768c()) {
            C4627a.m20760i().m20763a(this);
        }
        if (C4627a.m20760i().m20767b()) {
            if (this.dialogContainer == null && (viewGroupM20761a = C4627a.m20760i().m20761a()) != null) {
                this.dialogContainer = new SimpleDialogContainer(viewGroupM20761a, getContext());
            }
            if (this.dialogContainer != null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "dialogContainer.showAtLocation");
                }
                SimpleDialogContainer simpleDialogContainer = this.dialogContainer;
                int i10 = this.gravity;
                if (i10 == -1) {
                    i10 = 17;
                }
                simpleDialogContainer.showAtLocation(this, i10, false);
            }
        } else {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(TAG, "baiduMap show dialog");
            }
        }
        super.show();
    }

    public DialogC4521a(Context context, int i10) {
        super(context, i10);
        this.gravity = -1;
        Window window = getWindow();
        if (window == null || window.getDecorView() == null) {
            return;
        }
        this.contentView = ((ViewGroup) window.getDecorView()).getChildAt(0);
    }

    public DialogC4521a(Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z10, onCancelListener);
        this.gravity = -1;
        Window window = getWindow();
        if (window == null || window.getDecorView() == null) {
            return;
        }
        this.contentView = ((ViewGroup) window.getDecorView()).getChildAt(0);
    }
}
