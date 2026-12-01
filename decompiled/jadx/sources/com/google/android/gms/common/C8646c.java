package com.google.android.gms.common;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.base.R$drawable;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.AbstractDialogInterfaceOnClickListenerC8716x;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.internal.C8710u;
import p382i1.C14448n;
import p516oe.AbstractC16793g0;
import p516oe.C16796h0;
import p516oe.InterfaceC16795h;
import p641te.C18879a;
import se.C18470i;
import se.C18476o;
import ye.C20662e;

/* JADX INFO: renamed from: com.google.android.gms.common.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8646c extends C8648d {

    /* JADX INFO: renamed from: c */
    public String f42249c;

    /* JADX INFO: renamed from: e */
    public static final Object f42247e = new Object();

    /* JADX INFO: renamed from: f */
    public static final C8646c f42248f = new C8646c();

    /* JADX INFO: renamed from: d */
    public static final int f42246d = C8648d.f42250a;

    /* JADX INFO: renamed from: m */
    public static C8646c m45644m() {
        return f42248f;
    }

    @Override // com.google.android.gms.common.C8648d
    /* JADX INFO: renamed from: b */
    public Intent mo45645b(Context context, int i10, String str) {
        return super.mo45645b(context, i10, str);
    }

    @Override // com.google.android.gms.common.C8648d
    /* JADX INFO: renamed from: c */
    public PendingIntent mo45646c(Context context, int i10, int i11) {
        return super.mo45646c(context, i10, i11);
    }

    @Override // com.google.android.gms.common.C8648d
    /* JADX INFO: renamed from: e */
    public final String mo45647e(int i10) {
        return super.mo45647e(i10);
    }

    @Override // com.google.android.gms.common.C8648d
    /* JADX INFO: renamed from: g */
    public int mo45648g(Context context) {
        return super.mo45648g(context);
    }

    @Override // com.google.android.gms.common.C8648d
    /* JADX INFO: renamed from: h */
    public int mo45649h(Context context, int i10) {
        return super.mo45649h(context, i10);
    }

    @Override // com.google.android.gms.common.C8648d
    /* JADX INFO: renamed from: j */
    public final boolean mo45650j(int i10) {
        return super.mo45650j(i10);
    }

    /* JADX INFO: renamed from: k */
    public Dialog m45651k(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        return m45655p(activity, i10, AbstractDialogInterfaceOnClickListenerC8716x.m45832b(activity, mo45645b(activity, i10, "d"), i11), onCancelListener);
    }

    /* JADX INFO: renamed from: l */
    public PendingIntent m45652l(Context context, ConnectionResult connectionResult) {
        return connectionResult.hasResolution() ? connectionResult.getResolution() : mo45646c(context, connectionResult.getErrorCode(), 0);
    }

    /* JADX INFO: renamed from: n */
    public boolean m45653n(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM45651k = m45651k(activity, i10, i11, onCancelListener);
        if (dialogM45651k == null) {
            return false;
        }
        m45658s(activity, dialogM45651k, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public void m45654o(Context context, int i10) {
        m45659t(context, i10, null, m45665d(context, i10, 0, "n"));
    }

    /* JADX INFO: renamed from: p */
    public final Dialog m45655p(Context context, int i10, AbstractDialogInterfaceOnClickListenerC8716x abstractDialogInterfaceOnClickListenerC8716x, DialogInterface.OnCancelListener onCancelListener) {
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(C8710u.m45820d(context, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strM45819c = C8710u.m45819c(context, i10);
        if (strM45819c != null) {
            builder.setPositiveButton(strM45819c, abstractDialogInterfaceOnClickListenerC8716x);
        }
        String strM45823g = C8710u.m45823g(context, i10);
        if (strM45823g != null) {
            builder.setTitle(strM45823g);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i10)), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX INFO: renamed from: q */
    public final Dialog m45656q(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(C8710u.m45820d(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        m45658s(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    /* JADX INFO: renamed from: r */
    public final C16796h0 m45657r(Context context, AbstractC16793g0 abstractC16793g0) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        C16796h0 c16796h0 = new C16796h0(abstractC16793g0);
        context.registerReceiver(c16796h0, intentFilter);
        c16796h0.m84081a(context);
        if (m45666i(context, "com.google.android.gms")) {
            return c16796h0;
        }
        abstractC16793g0.mo84003a();
        c16796h0.m84082b();
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final void m45658s(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                C8722j.m45849k(dialog, onCancelListener).show(((FragmentActivity) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        DialogFragmentC8644b.m45643a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    /* JADX INFO: renamed from: t */
    public final void m45659t(Context context, int i10, String str, PendingIntent pendingIntent) {
        int i11;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i10), null), new IllegalArgumentException());
        if (i10 == 18) {
            m45660u(context);
            return;
        }
        if (pendingIntent == null) {
            if (i10 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM45822f = C8710u.m45822f(context, i10);
        String strM45821e = C8710u.m45821e(context, i10);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) C8690k.m45797i(context.getSystemService("notification"));
        C14448n.e eVarM75472v = new C14448n.e(context).m75467q(true).m75455e(true).m75460j(strM45822f).m75472v(new C14448n.c().m75449h(strM45821e));
        if (C18470i.m89641e(context)) {
            C8690k.m45799k(C18476o.m89656a());
            eVarM75472v.m75471u(context.getApplicationInfo().icon).m75469s(2);
            if (C18470i.m89642f(context)) {
                eVarM75472v.m75452a(R$drawable.common_full_open_on_phone, resources.getString(com.google.android.gms.base.R$string.common_open_on_phone), pendingIntent);
            } else {
                eVarM75472v.m75458h(pendingIntent);
            }
        } else {
            eVarM75472v.m75471u(R.drawable.stat_sys_warning).m75473w(resources.getString(com.google.android.gms.base.R$string.common_google_play_services_notification_ticker)).m75475y(System.currentTimeMillis()).m75458h(pendingIntent).m75459i(strM45821e);
        }
        if (C18476o.m89658c()) {
            C8690k.m45799k(C18476o.m89658c());
            synchronized (f42247e) {
                str2 = this.f42249c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String strM45818b = C8710u.m45818b(context);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", strM45818b, 4));
                } else if (!strM45818b.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strM45818b);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVarM75472v.m75457g(str2);
        }
        Notification notificationM75453b = eVarM75472v.m75453b();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            C8660h.f42258b.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationM75453b);
    }

    /* JADX INFO: renamed from: u */
    public final void m45660u(Context context) {
        new HandlerC8724l(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m45661v(Activity activity, InterfaceC16795h interfaceC16795h, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM45655p = m45655p(activity, i10, AbstractDialogInterfaceOnClickListenerC8716x.m45833c(interfaceC16795h, mo45645b(activity, i10, "d"), 2), onCancelListener);
        if (dialogM45655p == null) {
            return false;
        }
        m45658s(activity, dialogM45655p, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m45662w(Context context, ConnectionResult connectionResult, int i10) {
        PendingIntent pendingIntentM45652l;
        if (C18879a.m91781a(context) || (pendingIntentM45652l = m45652l(context, connectionResult)) == null) {
            return false;
        }
        m45659t(context, connectionResult.getErrorCode(), null, C20662e.m97263a(context, 0, GoogleApiActivity.m45599a(context, pendingIntentM45652l, i10, true), C20662e.f101532a | 134217728));
        return true;
    }
}
