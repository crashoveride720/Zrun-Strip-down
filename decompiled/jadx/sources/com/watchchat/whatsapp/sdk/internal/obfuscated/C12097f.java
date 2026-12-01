package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.R;
import android.content.Context;
import com.watchchat.whatsapp.sdk.DirectAuthorization;
import com.watchchat.whatsapp.sdk.DirectSessionClient;
import com.watchchat.whatsapp.sdk.DirectShortLinks;
import com.watchchat.whatsapp.sdk.WaAccountLifecycle;
import com.watchchat.whatsapp.sdk.WaDiagnostics;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.WhatsAppAccount;
import com.watchchat.whatsapp.sdk.WhatsAppBackgroundController;
import com.watchchat.whatsapp.sdk.WhatsAppSdk;
import com.watchchat.whatsapp.sdk.internal.NativeDirectEngine;
import java.util.ArrayList;
import java.util.Locale;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C12097f implements InterfaceC12105j {

    /* JADX INFO: renamed from: a */
    public final ArrayList f69087a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final WaEnvironment f69088b;

    /* JADX INFO: renamed from: c */
    public final String f69089c;

    /* JADX INFO: renamed from: d */
    public final DirectSessionClient f69090d;

    /* JADX INFO: renamed from: e */
    public final DirectAuthorization f69091e;

    /* JADX INFO: renamed from: f */
    public final WhatsAppSdk f69092f;

    /* JADX INFO: renamed from: g */
    public final WaDiagnostics f69093g;

    /* JADX INFO: renamed from: h */
    public final WhatsAppBackgroundController f69094h;

    /* JADX INFO: renamed from: i */
    public final WaAccountLifecycle f69095i;

    /* JADX INFO: renamed from: j */
    public final DirectShortLinks f69096j;

    public C12097f(Context context, WaEnvironment waEnvironment, String str) {
        WaDiagnostics.Level level;
        this.f69088b = waEnvironment;
        this.f69089c = context.getPackageName();
        WaDiagnostics waDiagnosticsCreate = WaDiagnostics.create(context, waEnvironment);
        this.f69093g = waDiagnosticsCreate;
        String upperCase = str == null ? null : str.toUpperCase(Locale.ROOT);
        if (upperCase != null) {
            if ("DEBUG".equals(upperCase) || "DIAGNOSTIC".equals(upperCase)) {
                level = WaDiagnostics.Level.DIAGNOSTIC;
            } else {
                level = "ERROR".equals(upperCase) ? WaDiagnostics.Level.ERROR : WaDiagnostics.Level.OFF;
            }
            waDiagnosticsCreate.configure(level, WaDiagnostics.MAX_BYTES);
        }
        DirectSessionClient directSessionClient = new DirectSessionClient(waEnvironment, context);
        this.f69090d = directSessionClient;
        directSessionClient.setDiagnostics(waDiagnosticsCreate);
        DirectAuthorization directAuthorization = new DirectAuthorization(waEnvironment, directSessionClient);
        this.f69091e = directAuthorization;
        directAuthorization.setDiagnostics(waDiagnosticsCreate);
        WhatsAppSdk whatsAppSdk = new WhatsAppSdk(NativeDirectEngine.managedTrialFactory(context, directAuthorization, waEnvironment, waDiagnosticsCreate));
        this.f69092f = whatsAppSdk;
        int i10 = context.getApplicationInfo().icon;
        WhatsAppBackgroundController whatsAppBackgroundControllerCreate = WhatsAppBackgroundController.create(context, new WhatsAppBackgroundController.NotificationOptions(1406, i10 == 0 ? R.drawable.stat_notify_chat : i10, "watchchat_whatsapp_background", "WhatsApp 消息连接", "WhatsApp 消息连接", "正在后台保持 WhatsApp 消息连接"));
        this.f69094h = whatsAppBackgroundControllerCreate;
        this.f69095i = new WaAccountLifecycle(context, waEnvironment, directSessionClient, whatsAppSdk, directAuthorization, whatsAppBackgroundControllerCreate, waDiagnosticsCreate);
        this.f69096j = new DirectShortLinks(waEnvironment, directSessionClient);
    }

    /* JADX INFO: renamed from: a */
    public final WhatsAppAccount m66513a(String str, String str2) {
        if (!m66515a()) {
            throw new WaException(WaErrorCode.NOT_READY, "previous native connection is still closing", true, 1000L, null);
        }
        DirectSessionClient.Session sessionEnroll = null;
        for (DirectSessionClient.Session session : this.f69090d.restoredSessions()) {
            if (str.equals(session.slot.deviceMac)) {
                if (sessionEnroll != null) {
                    C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "multiple saved slots use this MAC");
                    return null;
                }
                sessionEnroll = session;
            }
        }
        if (sessionEnroll == null) {
            sessionEnroll = this.f69090d.enroll(str, str2);
        }
        WhatsAppAccount whatsAppAccountOpenAccount = this.f69092f.openAccount(sessionEnroll.slot);
        this.f69091e.verify(sessionEnroll.slot);
        this.f69094h.manage(whatsAppAccountOpenAccount);
        return whatsAppAccountOpenAccount;
    }

    /* JADX INFO: renamed from: a */
    public final void m66514a(WaTypes.AccountSlot accountSlot) {
        this.f69094h.releaseOwned(this.f69092f, accountSlot);
        synchronized (this.f69087a) {
            this.f69087a.add(accountSlot);
        }
        this.f69092f.closeAccount(accountSlot);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m66515a() {
        ArrayList arrayList;
        synchronized (this.f69087a) {
            arrayList = new ArrayList(this.f69087a);
        }
        if (!NativeDirectEngine.awaitSlotsReleased(arrayList, 5000L)) {
            return false;
        }
        synchronized (this.f69087a) {
            this.f69087a.removeAll(arrayList);
        }
        return true;
    }
}
