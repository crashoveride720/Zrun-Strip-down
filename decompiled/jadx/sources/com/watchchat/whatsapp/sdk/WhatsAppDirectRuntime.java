package com.watchchat.whatsapp.sdk;

import android.content.Context;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.internal.NativeDirectEngine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class WhatsAppDirectRuntime implements AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final WaEnvironment f68899a;

    /* JADX INFO: renamed from: b */
    public final DirectSessionClient f68900b;

    /* JADX INFO: renamed from: c */
    public final DirectAuthorization f68901c;

    /* JADX INFO: renamed from: d */
    public final WhatsAppSdk f68902d;

    /* JADX INFO: renamed from: e */
    public final WhatsAppBackgroundController f68903e;

    /* JADX INFO: renamed from: f */
    public final WaDiagnostics f68904f;

    /* JADX INFO: renamed from: g */
    public final WaAccountLifecycle f68905g;

    /* JADX INFO: renamed from: h */
    public final WaInstallationIdentity f68906h;

    public WhatsAppDirectRuntime(Context context, WaEnvironment waEnvironment) {
        Context context2 = context;
        Objects.requireNonNull(context2, C11869f.f67397X);
        Context applicationContext = context2.getApplicationContext();
        context2 = applicationContext != null ? applicationContext : context2;
        Objects.requireNonNull(waEnvironment, "environment");
        this.f68899a = waEnvironment;
        this.f68906h = WaInstallationIdentity.getOrCreate(context2);
        WaDiagnostics waDiagnosticsCreate = WaDiagnostics.create(context2, waEnvironment);
        this.f68904f = waDiagnosticsCreate;
        DirectSessionClient directSessionClient = new DirectSessionClient(waEnvironment, context2);
        this.f68900b = directSessionClient;
        directSessionClient.setDiagnostics(waDiagnosticsCreate);
        DirectAuthorization directAuthorization = new DirectAuthorization(waEnvironment, directSessionClient);
        this.f68901c = directAuthorization;
        directAuthorization.setDiagnostics(waDiagnosticsCreate);
        WhatsAppSdk whatsAppSdk = new WhatsAppSdk(NativeDirectEngine.managedTrialFactory(context2, directAuthorization, waEnvironment, waDiagnosticsCreate));
        this.f68902d = whatsAppSdk;
        int i10 = context2.getApplicationInfo().icon;
        WhatsAppBackgroundController whatsAppBackgroundControllerCreate = WhatsAppBackgroundController.create(context2, new WhatsAppBackgroundController.NotificationOptions(1406, i10 == 0 ? android.R.drawable.stat_notify_chat : i10, "watchchat_whatsapp_background", "WhatsApp 消息连接", "WhatsApp 消息连接", "正在后台保持 WhatsApp 消息连接"));
        this.f68903e = whatsAppBackgroundControllerCreate;
        this.f68905g = new WaAccountLifecycle(context2, waEnvironment, directSessionClient, whatsAppSdk, directAuthorization, whatsAppBackgroundControllerCreate, waDiagnosticsCreate);
    }

    public WaAuthorizationStatus authorizationStatus(WaTypes.AccountSlot accountSlot) {
        return this.f68901c.leaseStatus(accountSlot);
    }

    public WhatsAppBackgroundController backgroundController() {
        return this.f68903e;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f68903e.close();
        this.f68905g.close();
        this.f68902d.close();
        this.f68904f.close();
    }

    public void closeAccount(WaTypes.AccountSlot accountSlot) {
        this.f68903e.releaseOwned(this.f68902d, accountSlot);
        this.f68902d.closeAccount(accountSlot);
    }

    public WaDiagnostics diagnostics() {
        return this.f68904f;
    }

    public WhatsAppAccount enrollAndOpen(String str, String str2) {
        return open(this.f68900b.enroll(str, str2).slot);
    }

    public WaEnvironment environment() {
        return this.f68899a;
    }

    public WaDirectCapabilities fetchCapabilities() {
        return this.f68900b.fetchCapabilities();
    }

    public WaInstallationIdentity installationIdentity() {
        return this.f68906h;
    }

    public WaAccountLifecycle lifecycle() {
        return this.f68905g;
    }

    public WhatsAppAccount open(WaTypes.AccountSlot accountSlot) {
        Objects.requireNonNull(accountSlot, "slot");
        DirectSessionClient directSessionClient = this.f68900b;
        synchronized (directSessionClient) {
            directSessionClient.m66113a(accountSlot, false);
        }
        WhatsAppAccount whatsAppAccountOpenAccount = this.f68902d.openAccount(accountSlot);
        this.f68901c.verify(accountSlot);
        this.f68903e.manage(whatsAppAccountOpenAccount);
        return whatsAppAccountOpenAccount;
    }

    public WaFuture<WaTypes.LoginSnapshot> restartConnection(WaTypes.AccountSlot accountSlot) {
        return open(accountSlot).restartConnection();
    }

    public int restorationWarningCount() {
        return this.f68900b.restorationWarningCount();
    }

    public List<WaTypes.AccountSlot> restoredSlots() {
        ArrayList arrayList = new ArrayList();
        Iterator<DirectSessionClient.Session> it = this.f68900b.restoredSessions().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().slot);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public WaFuture<WaTypes.LoginSnapshot> resumeRestoredAccount(WaTypes.AccountSlot accountSlot) {
        return open(accountSlot).resumeConnection();
    }

    public void revalidateAuthorization(WaTypes.AccountSlot accountSlot) {
        DirectSessionClient directSessionClient = this.f68900b;
        synchronized (directSessionClient) {
            directSessionClient.m66113a(accountSlot, false);
        }
        this.f68902d.openAccount(accountSlot);
        this.f68901c.revalidate(accountSlot);
    }

    @Deprecated
    public WhatsAppAccount enrollAndOpen(String str, String str2, String str3) {
        return open(this.f68900b.enroll(str, str2, str3).slot);
    }
}
