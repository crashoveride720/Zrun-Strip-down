package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.C8690k;

/* JADX INFO: renamed from: com.google.android.gms.common.j */
/* JADX INFO: loaded from: classes3.dex */
public class C8722j extends DialogInterfaceOnCancelListenerC0987n {

    /* JADX INFO: renamed from: d */
    public Dialog f42383d;

    /* JADX INFO: renamed from: e */
    public DialogInterface.OnCancelListener f42384e;

    /* JADX INFO: renamed from: f */
    public Dialog f42385f;

    /* JADX INFO: renamed from: k */
    public static C8722j m45849k(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        C8722j c8722j = new C8722j();
        Dialog dialog2 = (Dialog) C8690k.m45798j(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        c8722j.f42383d = dialog2;
        if (onCancelListener != null) {
            c8722j.f42384e = onCancelListener;
        }
        return c8722j;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f42384e;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f42383d;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f42385f == null) {
            this.f42385f = new AlertDialog.Builder((Context) C8690k.m45797i(getContext())).create();
        }
        return this.f42385f;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
