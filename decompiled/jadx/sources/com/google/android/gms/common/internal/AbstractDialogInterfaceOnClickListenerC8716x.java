package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import p516oe.InterfaceC16795h;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.x */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDialogInterfaceOnClickListenerC8716x implements DialogInterface.OnClickListener {
    /* JADX INFO: renamed from: b */
    public static AbstractDialogInterfaceOnClickListenerC8716x m45832b(Activity activity, Intent intent, int i10) {
        return new C8712v(intent, activity, i10);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractDialogInterfaceOnClickListenerC8716x m45833c(InterfaceC16795h interfaceC16795h, Intent intent, int i10) {
        return new C8714w(intent, interfaceC16795h, 2);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo45826a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        try {
            mo45826a();
        } catch (ActivityNotFoundException e10) {
            Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e10);
        } finally {
            dialogInterface.dismiss();
        }
    }
}
