package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.gms.common.internal.C8690k;

/* JADX INFO: renamed from: com.google.android.gms.common.b */
/* JADX INFO: loaded from: classes3.dex */
public class DialogFragmentC8644b extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public Dialog f42243a;

    /* JADX INFO: renamed from: b */
    public DialogInterface.OnCancelListener f42244b;

    /* JADX INFO: renamed from: c */
    public Dialog f42245c;

    /* JADX INFO: renamed from: a */
    public static DialogFragmentC8644b m45643a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC8644b dialogFragmentC8644b = new DialogFragmentC8644b();
        Dialog dialog2 = (Dialog) C8690k.m45798j(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC8644b.f42243a = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC8644b.f42244b = onCancelListener;
        }
        return dialogFragmentC8644b;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f42244b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f42243a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f42245c == null) {
            this.f42245c = new AlertDialog.Builder((Context) C8690k.m45797i(getActivity())).create();
        }
        return this.f42245c;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
