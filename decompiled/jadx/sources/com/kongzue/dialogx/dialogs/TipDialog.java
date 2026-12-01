package com.kongzue.dialogx.dialogs;

import android.app.Activity;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.OnBackPressedListener;
import com.kongzue.dialogx.interfaces.OnBackgroundMaskClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class TipDialog extends WaitDialog {
    public static final int NO_AUTO_DISMISS = -1;

    public static WaitDialog show(CharSequence charSequence, WaitDialog.TYPE type) {
        boolean zNoInstance = WaitDialog.noInstance();
        BaseDialog.log("noInstance:" + zNoInstance);
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog.m63272me().setTip(charSequence, type);
        showWithInstance(zNoInstance);
        return WaitDialog.m63272me();
    }

    public static void showWithInstance(boolean z10) {
        if (z10) {
            WaitDialog.m63272me().show();
        } else {
            WaitDialog.m63272me().refreshUI();
            WaitDialog.m63272me().showTip(WaitDialog.m63272me().readyTipType);
        }
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public OnBackgroundMaskClickListener<WaitDialog> getOnBackgroundMaskClickListener() {
        return this.onBackgroundMaskClickListener;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public float getRadius() {
        return this.backgroundRadius;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public boolean isBkgInterceptTouch() {
        return this.bkgInterceptTouch;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public /* bridge */ /* synthetic */ WaitDialog setDialogXAnimImpl(DialogXAnimInterface dialogXAnimInterface) {
        return setDialogXAnimImpl((DialogXAnimInterface<WaitDialog>) dialogXAnimInterface);
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setMaxHeight(int i10) {
        this.maxHeight = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setMaxWidth(int i10) {
        this.maxWidth = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setMinHeight(int i10) {
        this.minHeight = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setMinWidth(int i10) {
        this.minWidth = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setOnBackPressedListener(OnBackPressedListener<WaitDialog> onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public /* bridge */ /* synthetic */ WaitDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener onBackgroundMaskClickListener) {
        return setOnBackgroundMaskClickListener((OnBackgroundMaskClickListener<WaitDialog>) onBackgroundMaskClickListener);
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setBkgInterceptTouch(boolean z10) {
        this.bkgInterceptTouch = z10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setDialogXAnimImpl(DialogXAnimInterface<WaitDialog> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener<WaitDialog> onBackgroundMaskClickListener) {
        this.onBackgroundMaskClickListener = onBackgroundMaskClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public /* bridge */ /* synthetic */ WaitDialog setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        return setOnBackPressedListener((OnBackPressedListener<WaitDialog>) onBackPressedListener);
    }

    @Override // com.kongzue.dialogx.dialogs.WaitDialog
    public TipDialog setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    public static void showWithInstance(boolean z10, Activity activity) {
        if (z10) {
            WaitDialog.m63272me().show(activity);
        } else {
            WaitDialog.m63272me().refreshUI();
            WaitDialog.m63272me().showTip(WaitDialog.m63272me().readyTipType);
        }
    }

    public static WaitDialog show(Activity activity, int i10) {
        boolean zNoInstance = WaitDialog.noInstance(activity);
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog instanceNotNull = WaitDialog.getInstanceNotNull(activity);
        instanceNotNull.setTip(i10, WaitDialog.TYPE.WARNING);
        showWithInstance(zNoInstance, activity);
        return instanceNotNull;
    }

    public static WaitDialog show(CharSequence charSequence) {
        boolean zNoInstance = WaitDialog.noInstance();
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog.m63272me().setTip(charSequence, WaitDialog.TYPE.WARNING);
        showWithInstance(zNoInstance);
        return WaitDialog.m63272me();
    }

    public static WaitDialog show(Activity activity, CharSequence charSequence) {
        boolean zNoInstance = WaitDialog.noInstance(activity);
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog instanceNotNull = WaitDialog.getInstanceNotNull(activity);
        instanceNotNull.setTip(charSequence, WaitDialog.TYPE.WARNING);
        if (zNoInstance) {
            showWithInstance(zNoInstance, activity);
        }
        return instanceNotNull;
    }

    public static WaitDialog show(int i10, WaitDialog.TYPE type) {
        boolean zNoInstance = WaitDialog.noInstance();
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog.m63272me().setTip(i10, type);
        showWithInstance(zNoInstance);
        return WaitDialog.m63272me();
    }

    public static WaitDialog show(Activity activity, int i10, WaitDialog.TYPE type) {
        boolean zNoInstance = WaitDialog.noInstance(activity);
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog instanceNotNull = WaitDialog.getInstanceNotNull(activity);
        instanceNotNull.setTip(i10, type);
        if (zNoInstance) {
            showWithInstance(zNoInstance, activity);
        }
        return instanceNotNull;
    }

    public static WaitDialog show(int i10) {
        boolean zNoInstance = WaitDialog.noInstance();
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog.m63272me().setTip(i10, WaitDialog.TYPE.WARNING);
        showWithInstance(zNoInstance);
        return WaitDialog.m63272me();
    }

    public static WaitDialog show(Activity activity, CharSequence charSequence, WaitDialog.TYPE type) {
        boolean zNoInstance = WaitDialog.noInstance(activity);
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog instanceNotNull = WaitDialog.getInstanceNotNull(activity);
        instanceNotNull.setTip(charSequence, type);
        if (zNoInstance) {
            showWithInstance(zNoInstance, activity);
        }
        return instanceNotNull;
    }

    public static WaitDialog show(int i10, WaitDialog.TYPE type, long j10) {
        boolean zNoInstance = WaitDialog.noInstance();
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog.m63272me().setTip(i10, type);
        WaitDialog.m63272me().setTipShowDuration(j10);
        showWithInstance(zNoInstance);
        return WaitDialog.m63272me();
    }

    public static WaitDialog show(Activity activity, int i10, WaitDialog.TYPE type, long j10) {
        boolean zNoInstance = WaitDialog.noInstance(activity);
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog instanceNotNull = WaitDialog.getInstanceNotNull(activity);
        instanceNotNull.setTip(i10, type);
        instanceNotNull.setTipShowDuration(j10);
        if (zNoInstance) {
            showWithInstance(zNoInstance, activity);
        }
        return instanceNotNull;
    }

    public static WaitDialog show(CharSequence charSequence, WaitDialog.TYPE type, long j10) {
        boolean zNoInstance = WaitDialog.noInstance();
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog.m63272me().setTip(charSequence, type);
        WaitDialog.m63272me().setTipShowDuration(j10);
        showWithInstance(zNoInstance);
        return WaitDialog.m63272me();
    }

    public static WaitDialog show(Activity activity, CharSequence charSequence, WaitDialog.TYPE type, long j10) {
        boolean zNoInstance = WaitDialog.noInstance(activity);
        if (zNoInstance) {
            WaitDialog.instanceBuild();
        }
        WaitDialog instanceNotNull = WaitDialog.getInstanceNotNull(activity);
        instanceNotNull.setTip(charSequence, type);
        instanceNotNull.setTipShowDuration(j10);
        if (zNoInstance) {
            showWithInstance(zNoInstance, activity);
        }
        return instanceNotNull;
    }
}
