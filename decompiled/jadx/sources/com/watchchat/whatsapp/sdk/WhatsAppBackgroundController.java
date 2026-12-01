package com.watchchat.whatsapp.sdk;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.umeng.analytics.pro.C11869f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WhatsAppBackgroundController implements AutoCloseable {

    /* JADX INFO: renamed from: h */
    public static WhatsAppBackgroundController f68890h;

    /* JADX INFO: renamed from: a */
    public final Context f68891a;

    /* JADX INFO: renamed from: b */
    public final NotificationOptions f68892b;

    /* JADX INFO: renamed from: d */
    public boolean f68894d;

    /* JADX INFO: renamed from: e */
    public boolean f68895e;

    /* JADX INFO: renamed from: f */
    public boolean f68896f;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f68893c = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public String f68897g = "";

    public static final class NotificationOptions {
        public final String channelId;
        public final String channelName;
        public final int notificationId;
        public final int smallIcon;
        public final String text;
        public final String title;

        public NotificationOptions(int i10, int i11, String str, String str2, String str3, String str4) {
            if (i10 <= 0) {
                C16412h0.m82600a("notificationId must be positive");
                throw null;
            }
            if (i11 == 0) {
                C16412h0.m82600a("smallIcon is required");
                throw null;
            }
            this.notificationId = i10;
            this.smallIcon = i11;
            this.channelId = m66256a(str, "channelId");
            this.channelName = m66256a(str2, "channelName");
            this.title = m66256a(str3, MessageBundle.TITLE_ENTRY);
            this.text = m66256a(str4, TextBundle.TEXT_ENTRY);
        }

        /* JADX INFO: renamed from: a */
        public static String m66256a(String str, String str2) {
            Objects.requireNonNull(str, str2);
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                return strTrim;
            }
            C16412h0.m82600a(str2.concat(" is required"));
            return null;
        }
    }

    public WhatsAppBackgroundController(Context context, NotificationOptions notificationOptions) {
        Objects.requireNonNull(context, C11869f.f67397X);
        Context applicationContext = context.getApplicationContext();
        this.f68891a = applicationContext != null ? applicationContext : context;
        Objects.requireNonNull(notificationOptions, "notification");
        this.f68892b = notificationOptions;
    }

    public static synchronized WhatsAppBackgroundController create(Context context, NotificationOptions notificationOptions) {
        try {
            WhatsAppBackgroundController whatsAppBackgroundController = f68890h;
            if (whatsAppBackgroundController == null || whatsAppBackgroundController.f68896f) {
                f68890h = new WhatsAppBackgroundController(context, notificationOptions);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f68890h;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Notification m66252a() {
        Notification.Builder builder;
        try {
            NotificationOptions notificationOptions = this.f68892b;
            NotificationChannel notificationChannel = new NotificationChannel(notificationOptions.channelId, notificationOptions.channelName, 2);
            notificationChannel.setShowBadge(false);
            NotificationManager notificationManager = (NotificationManager) this.f68891a.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
            Intent launchIntentForPackage = this.f68891a.getPackageManager().getLaunchIntentForPackage(this.f68891a.getPackageName());
            PendingIntent activity = launchIntentForPackage == null ? null : PendingIntent.getActivity(this.f68891a, 0, launchIntentForPackage, 201326592);
            builder = new Notification.Builder(this.f68891a, this.f68892b.channelId);
            builder.setSmallIcon(this.f68892b.smallIcon).setContentTitle(this.f68892b.title).setContentText(this.f68892b.text).setOngoing(true).setOnlyAlertOnce(true).setCategory("service").setVisibility(0).setWhen(System.currentTimeMillis());
            if (activity != null) {
                builder.setContentIntent(activity);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m66253b() {
        return this.f68892b.notificationId;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m66254c() {
        this.f68894d = true;
        this.f68895e = false;
        this.f68897g = "";
        Iterator it = this.f68893c.values().iterator();
        while (it.hasNext()) {
            ((WhatsAppAccount) it.next()).setEventPolling(true);
        }
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f68896f) {
            return;
        }
        stopPreservingLogin();
        this.f68896f = true;
        synchronized (WhatsAppBackgroundController.class) {
            try {
                if (f68890h == this) {
                    f68890h = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m66255d() {
        this.f68894d = false;
        this.f68895e = false;
        Iterator it = this.f68893c.values().iterator();
        while (it.hasNext()) {
            ((WhatsAppAccount) it.next()).setEventPolling(false);
        }
    }

    public synchronized boolean isRunning() {
        return this.f68894d;
    }

    public synchronized String lastStartError() {
        return this.f68897g;
    }

    public synchronized void manage(WhatsAppAccount whatsAppAccount) {
        if (this.f68896f) {
            throw new WaException(WaErrorCode.CLOSED, "background message controller is closed");
        }
        Objects.requireNonNull(whatsAppAccount, "account");
        this.f68893c.put(whatsAppAccount.slot(), whatsAppAccount);
        whatsAppAccount.setEventPolling(true);
        if (!this.f68894d && !this.f68895e && !this.f68893c.isEmpty()) {
            this.f68895e = true;
            try {
                this.f68891a.startForegroundService(new Intent(this.f68891a, (Class<?>) WhatsAppBackgroundService.class));
            } catch (RuntimeException e10) {
                this.f68895e = false;
                this.f68897g = e10.getClass().getSimpleName();
                throw new WaException(WaErrorCode.NOT_READY, "background message service could not start", false, 0L, e10);
            }
        }
    }

    public synchronized int managedAccountCount() {
        return this.f68893c.size();
    }

    public synchronized void release(WaTypes.AccountSlot accountSlot) {
        try {
            if (!this.f68896f && accountSlot != null) {
                WhatsAppAccount whatsAppAccount = (WhatsAppAccount) this.f68893c.remove(accountSlot);
                if (whatsAppAccount != null) {
                    whatsAppAccount.setEventPolling(false);
                }
                if (this.f68893c.isEmpty()) {
                    this.f68895e = false;
                    this.f68891a.stopService(new Intent(this.f68891a, (Class<?>) WhatsAppBackgroundService.class));
                    this.f68894d = false;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void releaseOwned(WhatsAppSdk whatsAppSdk, WaTypes.AccountSlot accountSlot) {
        if (!this.f68896f && whatsAppSdk != null && accountSlot != null) {
            if (m66251a(whatsAppSdk, (WhatsAppAccount) this.f68893c.get(accountSlot), accountSlot)) {
                release(accountSlot);
            }
        }
    }

    public synchronized void stopPreservingLogin() {
        try {
            if (this.f68896f) {
                return;
            }
            Iterator it = this.f68893c.values().iterator();
            while (it.hasNext()) {
                ((WhatsAppAccount) it.next()).setEventPolling(false);
            }
            this.f68893c.clear();
            this.f68895e = false;
            this.f68891a.stopService(new Intent(this.f68891a, (Class<?>) WhatsAppBackgroundService.class));
            this.f68894d = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66251a(WhatsAppSdk whatsAppSdk, WhatsAppAccount whatsAppAccount, WaTypes.AccountSlot accountSlot) {
        WhatsAppAccount whatsAppAccount2;
        if (whatsAppSdk == null || whatsAppAccount == null || accountSlot == null) {
            return false;
        }
        synchronized (whatsAppSdk) {
            whatsAppAccount2 = (WhatsAppAccount) whatsAppSdk.f68909b.get(accountSlot);
        }
        return whatsAppAccount == whatsAppAccount2;
    }
}
