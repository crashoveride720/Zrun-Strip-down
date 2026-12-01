package com.kongzue.dialogx.impl;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n;
import androidx.fragment.app.FragmentManager;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.NoTouchInterface;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class DialogFragmentImpl extends DialogInterfaceOnCancelListenerC0987n {
    WeakReference<Activity> activityWeakReference;
    private BaseDialog baseDialog;
    private View dialogView;

    public DialogFragmentImpl(BaseDialog baseDialog, View view) {
        this.activityWeakReference = null;
        this.dialogView = view;
        this.baseDialog = baseDialog;
        this.activityWeakReference = new WeakReference<>(baseDialog.getOwnActivity());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n
    public void dismiss() {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.dialogView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        final Activity activity = this.activityWeakReference.get();
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        window.clearFlags(8);
        window.setSoftInputMode(16);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.dimAmount = LlmConfig.TEMPERATURE_MIN;
        attributes.format = -2;
        this.dialogView.setOnTouchListener(new View.OnTouchListener() { // from class: com.kongzue.dialogx.impl.DialogFragmentImpl.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                for (BaseDialog baseDialog : BaseDialog.getRunningDialogList()) {
                    if (baseDialog.getOwnActivity() == activity && baseDialog != DialogFragmentImpl.this.baseDialog && !(baseDialog instanceof NoTouchInterface) && baseDialog.getDialogView() != null) {
                        baseDialog.getDialogView().dispatchTouchEvent(motionEvent);
                        return true;
                    }
                }
                if (DialogFragmentImpl.this.baseDialog instanceof NoTouchInterface) {
                    return activity.dispatchTouchEvent(motionEvent);
                }
                return false;
            }
        });
        window.setAttributes(attributes);
        window.addFlags(67108864);
        window.getDecorView().setPadding(0, 0, 0, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.getDecorView().setSystemUiVisibility((activity == null || (activity.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 8192) ? 1280 : 9472);
        window.addFlags(-2013265920);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n
    public void show(FragmentManager fragmentManager, String str) {
        if (fragmentManager == null) {
            DialogX.error("DialogX.DialogFragment 模式无法支持非 AppCompatActivity 启动。");
            return;
        }
        AbstractC0994q0 abstractC0994q0M4873p = fragmentManager.m4873p();
        abstractC0994q0M4873p.m5116e(this, str);
        abstractC0994q0M4873p.mo4964i();
    }

    public DialogFragmentImpl() {
        this.activityWeakReference = null;
    }
}
