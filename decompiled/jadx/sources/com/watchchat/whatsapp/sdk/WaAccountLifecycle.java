package com.watchchat.whatsapp.sdk;

import android.content.Context;
import com.baidu.location.LocationConst;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.watchchat.whatsapp.sdk.WaAccountLifecycle;
import com.watchchat.whatsapp.sdk.WaExitIntent;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12102h0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12133x;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12135y;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p015ak.C0284j;
import p015ak.C0315s1;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class WaAccountLifecycle implements AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final DirectSessionClient f68819a;

    /* JADX INFO: renamed from: b */
    public final WhatsAppSdk f68820b;

    /* JADX INFO: renamed from: c */
    public final DirectAuthorization f68821c;

    /* JADX INFO: renamed from: d */
    public final WhatsAppBackgroundController f68822d;

    /* JADX INFO: renamed from: e */
    public final WaDiagnostics f68823e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12144q f68824f;

    /* JADX INFO: renamed from: g */
    public final C12055c f68825g;

    /* JADX INFO: renamed from: h */
    public final ExecutorService f68826h;

    /* JADX INFO: renamed from: i */
    public final ScheduledExecutorService f68827i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC12133x f68828j;

    /* JADX INFO: renamed from: k */
    public final HashMap f68829k;

    /* JADX INFO: renamed from: l */
    public final HashMap f68830l;

    /* JADX INFO: renamed from: m */
    public volatile boolean f68831m;

    public WaAccountLifecycle(DirectSessionClient directSessionClient, WhatsAppSdk whatsAppSdk, DirectAuthorization directAuthorization, WhatsAppBackgroundController whatsAppBackgroundController, WaDiagnostics waDiagnostics, InterfaceC12144q interfaceC12144q, C12055c c12055c, InterfaceC12133x interfaceC12133x, ExecutorService executorService) {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f68827i = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.f68829k = new HashMap();
        this.f68830l = new HashMap();
        Objects.requireNonNull(directSessionClient);
        this.f68819a = directSessionClient;
        Objects.requireNonNull(whatsAppSdk);
        this.f68820b = whatsAppSdk;
        this.f68821c = directAuthorization;
        this.f68822d = whatsAppBackgroundController;
        this.f68823e = waDiagnostics;
        Objects.requireNonNull(interfaceC12144q);
        this.f68824f = interfaceC12144q;
        this.f68825g = c12055c;
        Objects.requireNonNull(interfaceC12133x, "clock");
        this.f68828j = interfaceC12133x;
        Objects.requireNonNull(executorService, "worker");
        this.f68826h = executorService;
        if (c12055c != null) {
            InterfaceC12059g interfaceC12059g = new InterfaceC12059g() { // from class: ak.k
                @Override // com.watchchat.whatsapp.sdk.InterfaceC12059g
                /* JADX INFO: renamed from: a */
                public final void mo1249a(WaTypes.AccountSlot accountSlot) {
                    this.f1064a.m66167a(accountSlot);
                }
            };
            synchronized (directSessionClient) {
                directSessionClient.f68792l = interfaceC12059g;
            }
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: ak.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1069a.m66165a();
                }
            }, 5L, 1L, TimeUnit.SECONDS);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 14831. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: a */
    public final com.watchchat.whatsapp.sdk.WaExitResult m66162a(com.watchchat.whatsapp.sdk.WaTypes.AccountSlot r34, com.watchchat.whatsapp.sdk.WaExitIntent r35, com.watchchat.whatsapp.sdk.WhatsAppAccount r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.watchchat.whatsapp.sdk.WaAccountLifecycle.m66162a(com.watchchat.whatsapp.sdk.WaTypes$AccountSlot, com.watchchat.whatsapp.sdk.WaExitIntent, com.watchchat.whatsapp.sdk.WhatsAppAccount):com.watchchat.whatsapp.sdk.WaExitResult");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m66170b(WaTypes.AccountSlot accountSlot) throws Throwable {
        WaTypes.AccountSlot accountSlot2;
        if (this.f68825g == null || this.f68819a.exitIntent(accountSlot) != null) {
            return false;
        }
        String strM66150k = this.f68819a.m66150k(accountSlot);
        if (strM66150k.isEmpty()) {
            return false;
        }
        try {
            JsonObject jsonObjectM66274a = this.f68825g.m66274a(accountSlot, strM66150k);
            if (this.f68831m || !C12055c.m66266b(jsonObjectM66274a, "cleanupRequired") || !this.f68819a.m66128a(accountSlot, strM66150k) || !"reset_required".equals(C12055c.m66269f(jsonObjectM66274a, LocationConst.HDYawConst.KEY_HD_YAW_STATE))) {
                return false;
            }
            JsonObject jsonObjectM66271a = this.f68825g.m66271a(accountSlot, jsonObjectM66274a, this.f68825g.m66290c(accountSlot, strM66150k));
            if (this.f68831m) {
                return false;
            }
            WaExitIntent.Mode mode = "handover".equals(C12055c.m66269f(jsonObjectM66271a, "mode")) ? WaExitIntent.Mode.UNBIND : WaExitIntent.Mode.LOGOUT;
            String string = UUID.randomUUID().toString();
            WaExitResult.Phase phase = WaExitResult.Phase.PENDING;
            WaExitResult.Phase phase2 = WaExitResult.Phase.UNCONFIRMED;
            WaExitIntent waExitIntent = new WaExitIntent(mode, string, new WaExitResult(phase, phase, phase2, null, null, false));
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("resetId", C12055c.m66269f(jsonObjectM66271a, "resetId"));
            jsonObject.addProperty("mode", mode == WaExitIntent.Mode.UNBIND ? "handover" : "logout");
            jsonObject.addProperty("serverStatus", "completed");
            JsonArray jsonArray = new JsonArray();
            jsonArray.add(jsonObjectM66271a);
            jsonObject.add("targets", jsonArray);
            m66168a(accountSlot, waExitIntent, jsonObject);
            JsonObject jsonObjectDeepCopy = waExitIntent.f68860a.deepCopy();
            jsonObjectDeepCopy.addProperty("cleanupToken", strM66150k);
            jsonObjectDeepCopy.add("receipt", jsonObject);
            jsonObjectDeepCopy.addProperty("recognizedExternalReset", Boolean.TRUE);
            DirectSessionClient directSessionClient = this.f68819a;
            WaExitIntent waExitIntentM66199a = new WaExitIntent(waExitIntent.mode, waExitIntent.requestId, waExitIntent.result, jsonObjectDeepCopy).m66199a(m66157a(phase, WaExitResult.Phase.COMPLETE, phase2, (WaErrorCode) null, (WaErrorCode) null, false, phase, jsonObjectDeepCopy));
            synchronized (directSessionClient) {
                try {
                    DirectSessionClient.Session session = (DirectSessionClient.Session) directSessionClient.f68793m.get(accountSlot.slotId);
                    if (session == null || !session.slot.equals(accountSlot) || session.f68803e != null) {
                        throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "observed reset identity changed");
                    }
                    InterfaceC12135y interfaceC12135y = directSessionClient.f68782b;
                    if (interfaceC12135y != null) {
                        accountSlot2 = accountSlot;
                        ((C12056d) interfaceC12135y).m66343a(new C12058f(accountSlot2, "", waExitIntentM66199a, "", true, false));
                    } else {
                        accountSlot2 = accountSlot;
                    }
                    session.f68803e = waExitIntentM66199a;
                    session.f68805g = true;
                    session.f68804f = "";
                    session.f68800b = "";
                    session.f68799a = "";
                    session.f68801c = 0L;
                    directSessionClient.m66121a(session);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            m66163a(accountSlot2, mode);
            return true;
        } catch (WaException e10) {
            if (this.f68831m) {
                throw e10;
            }
            if (e10.code() != WaErrorCode.UNAUTHORIZED && e10.code() != WaErrorCode.ACCOUNT_MISMATCH) {
                throw e10;
            }
            this.f68819a.m66128a(accountSlot, strM66150k);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m66171c(WaTypes.AccountSlot accountSlot) {
        DirectSessionClient directSessionClient = this.f68819a;
        synchronized (directSessionClient) {
            DirectSessionClient.Session session = (DirectSessionClient.Session) directSessionClient.f68793m.get(accountSlot.slotId);
            long j10 = 5000;
            if (session != null && session.slot.equals(accountSlot) && session.f68803e == null && !session.f68805g) {
                int i10 = session.f68808j;
                if (i10 == 6) {
                    j10 = 900000;
                } else if (i10 == 5) {
                    j10 = Long.MAX_VALUE;
                } else if (i10 == 4) {
                    j10 = session.f68810l == 900000 ? 900000 : 120000;
                }
                return j10;
            }
            return 5000L;
        }
    }

    public WaFuture<Boolean> checkServerState(WaTypes.AccountSlot accountSlot) {
        return m66164a(accountSlot, true);
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f68831m) {
            this.f68831m = true;
            this.f68819a.m66142d();
            this.f68827i.shutdown();
            this.f68826h.shutdown();
        }
    }

    public WaFuture<WaExitResult> logout(WaTypes.AccountSlot accountSlot) {
        return m66163a(accountSlot, WaExitIntent.Mode.LOGOUT);
    }

    public WaFuture<Void> pause(WaTypes.AccountSlot accountSlot) {
        WhatsAppBackgroundController whatsAppBackgroundController = this.f68822d;
        if (whatsAppBackgroundController != null) {
            whatsAppBackgroundController.releaseOwned(this.f68820b, accountSlot);
        }
        return this.f68820b.openAccount(accountSlot).disconnect();
    }

    public WaExitIntent pending(WaTypes.AccountSlot accountSlot) {
        return this.f68819a.exitIntent(accountSlot);
    }

    public List<WaTypes.AccountSlot> pendingSlots() {
        return this.f68819a.pendingExitSlots();
    }

    public WaFuture<WaExitResult> retry(WaTypes.AccountSlot accountSlot) {
        WaExitIntent waExitIntentExitIntent = this.f68819a.exitIntent(accountSlot);
        return waExitIntentExitIntent == null ? WaFuture.failedFuture(new WaException(WaErrorCode.INVALID_ARGUMENT, "no pending exit")) : m66163a(accountSlot, waExitIntentExitIntent.mode);
    }

    public WaFuture<WaExitResult> unbind(WaTypes.AccountSlot accountSlot) {
        return m66163a(accountSlot, WaExitIntent.Mode.UNBIND);
    }

    public WaAccountLifecycle(DirectSessionClient directSessionClient, WhatsAppSdk whatsAppSdk, DirectAuthorization directAuthorization, WhatsAppBackgroundController whatsAppBackgroundController, WaDiagnostics waDiagnostics, InterfaceC12144q interfaceC12144q, C12055c c12055c) {
        this(directSessionClient, whatsAppSdk, directAuthorization, whatsAppBackgroundController, waDiagnostics, interfaceC12144q, c12055c, new C0284j(), Executors.newFixedThreadPool(4));
    }

    public WaAccountLifecycle(Context context, WaEnvironment waEnvironment, DirectSessionClient directSessionClient, WhatsAppSdk whatsAppSdk, DirectAuthorization directAuthorization, WhatsAppBackgroundController whatsAppBackgroundController, WaDiagnostics waDiagnostics) {
        InterfaceC12144q interfaceC12144q = new InterfaceC12144q() { // from class: ak.m
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12144q
            /* JADX INFO: renamed from: a */
            public final void mo1250a(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent) {
                WaAccountLifecycle.m66159a(accountSlot, waExitIntent);
            }
        };
        Objects.requireNonNull(context);
        Objects.requireNonNull(waEnvironment);
        if (directSessionClient.m66129a(URI.create(waEnvironment.origin()))) {
            this(directSessionClient, whatsAppSdk, directAuthorization, whatsAppBackgroundController, waDiagnostics, interfaceC12144q, directSessionClient.m66133b());
        } else {
            C16412h0.m82600a("lifecycle and session environments must match");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m66160b(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            try {
                if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber() && jsonElement.getAsString().matches("0|[1-9][0-9]{0,18}")) {
                    return jsonElement.getAsLong();
                }
            } catch (RuntimeException unused) {
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public static long m66155a(int i10, WaErrorCode waErrorCode, long j10) {
        long jMin = (waErrorCode == WaErrorCode.UNAUTHORIZED || waErrorCode == WaErrorCode.ACCOUNT_MISMATCH) ? 60000L : 5000L;
        for (int i11 = 1; i11 < i10 && jMin < 300000; i11++) {
            jMin = Math.min(300000L, jMin * 2);
        }
        return Math.max(jMin, j10);
    }

    /* JADX INFO: renamed from: a */
    public final WaFuture m66164a(final WaTypes.AccountSlot accountSlot, boolean z10) {
        Objects.requireNonNull(accountSlot, "slot");
        final WaFuture waFuture = new WaFuture();
        synchronized (this) {
            try {
                if (this.f68831m) {
                    waFuture.completeExceptionally(new WaException(WaErrorCode.CLOSED, "lifecycle closed"));
                    return waFuture;
                }
                final C12102h0 c12102h0 = (C12102h0) this.f68830l.get(accountSlot);
                if (c12102h0 == null) {
                    c12102h0 = new C12102h0();
                    this.f68830l.put(accountSlot, c12102h0);
                }
                WaFuture waFuture2 = c12102h0.f69104a;
                if (waFuture2 != null) {
                    return waFuture2;
                }
                long jM66171c = m66171c(accountSlot);
                boolean z11 = c12102h0.f69110g;
                long jMax = c12102h0.f69105b;
                if (z11) {
                    long j10 = c12102h0.f69106c;
                    long j11 = Long.MAX_VALUE;
                    if (j10 <= Long.MAX_VALUE - jM66171c) {
                        j11 = j10 + jM66171c;
                    }
                    jMax = Math.max(jMax, j11);
                }
                if (!z10 && this.f68828j.mo1248a() < jMax) {
                    return WaFuture.completedFuture(Boolean.FALSE);
                }
                c12102h0.f69104a = waFuture;
                try {
                    this.f68826h.execute(new Runnable() { // from class: ak.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f1046a.m66169a(accountSlot, c12102h0, waFuture);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    c12102h0.f69104a = null;
                    waFuture.completeExceptionally(e10);
                }
                return waFuture;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66161a(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent, JsonObject jsonObject, String str, WaExitResult.Phase phase, WaExitResult.Phase phase2, WaErrorCode waErrorCode, boolean z10) throws Throwable {
        WaExitIntent.Mode mode;
        WaExitIntent waExitIntent2;
        if (str != null && !str.isEmpty() && !C12055c.m66266b(jsonObject, "keyCleared")) {
            JsonObject jsonObjectM66274a = this.f68825g.m66274a(accountSlot, str);
            if ("reset_required".equals(C12055c.m66269f(jsonObjectM66274a, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) && C12055c.m66266b(jsonObjectM66274a, "cleanupRequired")) {
                JsonObject jsonObjectM66271a = this.f68825g.m66271a(accountSlot, jsonObjectM66274a, this.f68825g.m66290c(accountSlot, str));
                if (jsonObject.has("reset")) {
                    JsonObject asJsonObject = jsonObject.getAsJsonObject("reset");
                    if (!C12055c.m66269f(jsonObjectM66271a, "oldAccountEpoch").equals(C12055c.m66269f(asJsonObject, "accountEpoch")) || !C12055c.m66269f(jsonObjectM66271a, "oldInstallationGeneration").equals(C12055c.m66269f(asJsonObject, "installationGeneration"))) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "pending exit original generation mismatch");
                        return null;
                    }
                }
                WaExitIntent.Mode mode2 = "handover".equals(C12055c.m66269f(jsonObjectM66271a, "mode")) ? WaExitIntent.Mode.UNBIND : WaExitIntent.Mode.LOGOUT;
                WaExitIntent.Mode mode3 = waExitIntent.mode;
                WaExitIntent.Mode mode4 = WaExitIntent.Mode.UNBIND;
                if (mode3 == mode4 && mode2 != mode4) {
                    return null;
                }
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("resetId", C12055c.m66269f(jsonObjectM66271a, "resetId"));
                jsonObject2.addProperty("mode", mode2 == mode4 ? "handover" : "logout");
                jsonObject2.addProperty("serverStatus", "completed");
                JsonArray jsonArray = new JsonArray();
                jsonArray.add(jsonObjectM66271a);
                jsonObject2.add("targets", jsonArray);
                m66168a(accountSlot, new WaExitIntent(mode2, waExitIntent.requestId, waExitIntent.result), jsonObject2);
                JsonObject jsonObjectDeepCopy = jsonObject.deepCopy();
                jsonObjectDeepCopy.add("receipt", jsonObject2);
                jsonObjectDeepCopy.addProperty("cleanupToken", str);
                jsonObjectDeepCopy.addProperty("recognizedExternalReset", Boolean.TRUE);
                WaExitResult.Phase phase3 = WaExitResult.Phase.COMPLETE;
                WaExitResult waExitResultM66157a = m66157a(phase, phase3, phase2, waErrorCode, (WaErrorCode) null, z10, WaExitResult.Phase.PENDING, jsonObjectDeepCopy);
                WaExitIntent waExitIntentExitIntent = this.f68819a.exitIntent(accountSlot);
                if (waExitIntentExitIntent != null && waExitIntent.requestId.equals(waExitIntentExitIntent.requestId) && (mode = waExitIntent.mode) == waExitIntentExitIntent.mode) {
                    DirectSessionClient directSessionClient = this.f68819a;
                    WaExitIntent waExitIntentM66199a = new WaExitIntent(mode, waExitIntent.requestId, waExitIntent.result, jsonObjectDeepCopy).m66199a(waExitResultM66157a);
                    synchronized (directSessionClient) {
                        try {
                            DirectSessionClient.Session session = (DirectSessionClient.Session) directSessionClient.f68793m.get(accountSlot.slotId);
                            if (session == null || !session.slot.equals(accountSlot) || session.f68803e != waExitIntentExitIntent || !waExitIntentExitIntent.requestId.equals(waExitIntentM66199a.requestId) || waExitIntentExitIntent.mode != waExitIntentM66199a.mode || waExitIntentExitIntent.result.serverUnbind == phase3) {
                                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "pending exit identity changed");
                            }
                            InterfaceC12135y interfaceC12135y = directSessionClient.f68782b;
                            if (interfaceC12135y != null) {
                                waExitIntent2 = waExitIntentM66199a;
                                ((C12056d) interfaceC12135y).m66343a(new C12058f(accountSlot, "", waExitIntentM66199a, "", true, false));
                            } else {
                                waExitIntent2 = waExitIntentM66199a;
                            }
                            session.f68803e = waExitIntent2;
                            session.f68805g = true;
                            session.f68804f = "";
                            session.f68800b = "";
                            session.f68799a = "";
                            session.f68801c = 0L;
                            directSessionClient.m66121a(session);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return jsonObjectDeepCopy;
                }
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "pending exit task changed");
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static WaErrorCode m66156a(Throwable th2) {
        while ((th2 instanceof WaFuture.WaFutureException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        return th2 instanceof WaException ? ((WaException) th2).code() : WaErrorCode.INTERNAL;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized WaFuture m66163a(WaTypes.AccountSlot accountSlot, WaExitIntent.Mode mode) throws Throwable {
        Throwable th2;
        final WaAccountLifecycle waAccountLifecycle;
        final WaTypes.AccountSlot accountSlot2;
        try {
            try {
                Objects.requireNonNull(accountSlot);
                try {
                    if (this.f68831m) {
                        return WaFuture.failedFuture(new WaException(WaErrorCode.CLOSED, "lifecycle closed"));
                    }
                    WaFuture waFuture = (WaFuture) this.f68829k.get(accountSlot);
                    if (waFuture != null) {
                        return waFuture;
                    }
                    final WaFuture waFuture2 = new WaFuture();
                    this.f68829k.put(accountSlot, waFuture2);
                    WhatsAppBackgroundController whatsAppBackgroundController = this.f68822d;
                    if (whatsAppBackgroundController != null) {
                        whatsAppBackgroundController.releaseOwned(this.f68820b, accountSlot);
                    }
                    try {
                        final WhatsAppAccount whatsAppAccountOpenAccount = this.f68820b.openAccount(accountSlot);
                        whatsAppAccountOpenAccount.prepareExit();
                        try {
                            final WaExitIntent waExitIntentM66117a = this.f68819a.m66117a(accountSlot, mode);
                            try {
                                waAccountLifecycle = this;
                                accountSlot2 = accountSlot;
                                try {
                                    this.f68826h.execute(new Runnable() { // from class: ak.n
                                        @Override // java.lang.Runnable
                                        public final void run() throws Throwable {
                                            this.f1079a.m66166a(waExitIntentM66117a, accountSlot2, whatsAppAccountOpenAccount, waFuture2);
                                        }
                                    });
                                } catch (RejectedExecutionException e10) {
                                    e = e10;
                                    RejectedExecutionException rejectedExecutionException = e;
                                    waAccountLifecycle.f68829k.remove(accountSlot2);
                                    waFuture2.completeExceptionally(rejectedExecutionException);
                                }
                            } catch (RejectedExecutionException e11) {
                                e = e11;
                                waAccountLifecycle = this;
                                accountSlot2 = accountSlot;
                            }
                            return waFuture2;
                        } catch (RuntimeException e12) {
                            try {
                                this.f68820b.closeAccount(accountSlot);
                            } catch (LinkageError | RuntimeException e13) {
                                if (e13 != e12) {
                                    e12.addSuppressed(e13);
                                }
                            }
                            DirectAuthorization directAuthorization = this.f68821c;
                            if (directAuthorization != null) {
                                try {
                                    directAuthorization.invalidate(accountSlot);
                                } catch (LinkageError | RuntimeException e14) {
                                    if (e14 != e12) {
                                        e12.addSuppressed(e14);
                                    }
                                }
                            }
                            this.f68829k.remove(accountSlot);
                            waFuture2.completeExceptionally(e12);
                            return waFuture2;
                        }
                    } catch (RuntimeException e15) {
                        this.f68829k.remove(accountSlot);
                        waFuture2.completeExceptionally(e15);
                        return waFuture2;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: a */
    public final void m66169a(WaTypes.AccountSlot accountSlot, C12102h0 c12102h0, WaFuture waFuture) {
        Throwable th2;
        boolean zM66170b;
        long jM66155a;
        int iMin = 0;
        try {
            if (this.f68831m) {
                throw new WaException(WaErrorCode.CLOSED, "lifecycle closed");
            }
            C12055c c12055c = this.f68825g;
            zM66170b = (c12055c == null || !(c12055c.f68923j || this.f68825g.m66283a())) ? false : m66170b(accountSlot);
            th2 = null;
            synchronized (this) {
                try {
                    if (this.f68830l.get(accountSlot) == c12102h0 && c12102h0.f69104a == waFuture) {
                        c12102h0.f69104a = null;
                        c12102h0.f69110g = true;
                        c12102h0.f69106c = this.f68828j.mo1248a();
                        if (th2 != null) {
                            iMin = Math.min(30, c12102h0.f69108e + 1);
                        }
                        c12102h0.f69108e = iMin;
                        long j10 = c12102h0.f69106c;
                        if (th2 == null) {
                            jM66155a = m66171c(accountSlot);
                        } else {
                            WaErrorCode waErrorCodeM66156a = m66156a(th2);
                            Throwable cause = th2;
                            while ((cause instanceof WaFuture.WaFutureException) && cause.getCause() != null) {
                                cause = cause.getCause();
                            }
                            jM66155a = m66155a(iMin, waErrorCodeM66156a, cause instanceof WaException ? ((WaException) cause).retryAfterMillis() : 0L);
                        }
                        long j11 = Long.MAX_VALUE;
                        if (j10 <= Long.MAX_VALUE - jM66155a) {
                            j11 = j10 + jM66155a;
                        }
                        c12102h0.f69105b = j11;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (th2 == null) {
                waFuture.complete(Boolean.valueOf(zM66170b));
                return;
            }
            WaDiagnostics waDiagnostics = this.f68823e;
            if (waDiagnostics != null) {
                waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, accountSlot, th2, 0L, System.nanoTime(), true);
            }
            waFuture.completeExceptionally(th2);
        } catch (LinkageError e10) {
            e = e10;
            th2 = e;
            zM66170b = false;
        } catch (RuntimeException e11) {
            e = e11;
            th2 = e;
            zM66170b = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0 A[Catch: all -> 0x0070, TryCatch #2 {all -> 0x0070, blocks: (B:30:0x003e, B:32:0x0046, B:34:0x0053, B:36:0x005b, B:38:0x0065, B:41:0x0073, B:43:0x0079, B:45:0x007f, B:47:0x0083, B:53:0x008f, B:54:0x0098, B:61:0x00a8, B:63:0x00b0, B:64:0x00b3, B:66:0x00b7, B:68:0x00bd, B:69:0x00c2, B:71:0x00c6, B:73:0x00cf, B:75:0x00d6, B:79:0x00e4, B:78:0x00e2, B:58:0x009f, B:60:0x00a3, B:80:0x00e6), top: B:87:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6 A[Catch: all -> 0x0070, TryCatch #2 {all -> 0x0070, blocks: (B:30:0x003e, B:32:0x0046, B:34:0x0053, B:36:0x005b, B:38:0x0065, B:41:0x0073, B:43:0x0079, B:45:0x007f, B:47:0x0083, B:53:0x008f, B:54:0x0098, B:61:0x00a8, B:63:0x00b0, B:64:0x00b3, B:66:0x00b7, B:68:0x00bd, B:69:0x00c2, B:71:0x00c6, B:73:0x00cf, B:75:0x00d6, B:79:0x00e4, B:78:0x00e2, B:58:0x009f, B:60:0x00a3, B:80:0x00e6), top: B:87:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2 A[Catch: all -> 0x0070, TryCatch #2 {all -> 0x0070, blocks: (B:30:0x003e, B:32:0x0046, B:34:0x0053, B:36:0x005b, B:38:0x0065, B:41:0x0073, B:43:0x0079, B:45:0x007f, B:47:0x0083, B:53:0x008f, B:54:0x0098, B:61:0x00a8, B:63:0x00b0, B:64:0x00b3, B:66:0x00b7, B:68:0x00bd, B:69:0x00c2, B:71:0x00c6, B:73:0x00cf, B:75:0x00d6, B:79:0x00e4, B:78:0x00e2, B:58:0x009f, B:60:0x00a3, B:80:0x00e6), top: B:87:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:89:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m66166a(WaExitIntent waExitIntent, WaTypes.AccountSlot accountSlot, WhatsAppAccount whatsAppAccount, WaFuture waFuture) throws Throwable {
        DirectAuthorization directAuthorization;
        Throwable th2;
        WaExitResult waExitResultM66162a;
        boolean z10;
        WaErrorCode waErrorCodeM66156a;
        long jMo1248a;
        long jM66155a;
        long j10;
        Throwable cause;
        long jRetryAfterMillis;
        String str = "";
        WaErrorCode waErrorCode = null;
        try {
            if (this.f68831m) {
                throw new WaException(WaErrorCode.CLOSED, "lifecycle closed");
            }
            str = waExitIntent.requestId;
            waExitResultM66162a = m66162a(accountSlot, waExitIntent, whatsAppAccount);
            th2 = null;
            synchronized (this) {
                try {
                    if (this.f68829k.get(accountSlot) == waFuture) {
                        this.f68829k.remove(accountSlot);
                        WaExitIntent waExitIntentExitIntent = this.f68819a.exitIntent(accountSlot);
                        if (waExitIntentExitIntent != null && waExitIntentExitIntent.requestId.equals(str)) {
                            C12102h0 c12102h0 = (C12102h0) this.f68830l.get(accountSlot);
                            if (c12102h0 == null) {
                                c12102h0 = new C12102h0();
                                this.f68830l.put(accountSlot, c12102h0);
                            }
                            c12102h0.f69111h = str;
                            if (waExitResultM66162a != null) {
                                WaExitResult.Phase phase = waExitResultM66162a.localCleanup;
                                WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
                                if (phase == phase2 && waExitResultM66162a.serverUnbind == phase2 && waExitResultM66162a.cleanupAcknowledgement != WaExitResult.Phase.PENDING) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                            } else {
                                z10 = true;
                            }
                            c12102h0.f69109f = z10 ? Math.min(30, c12102h0.f69109f + 1) : 0;
                            if (th2 == null) {
                                if (waExitResultM66162a != null) {
                                    waErrorCodeM66156a = waExitResultM66162a.serverError;
                                }
                                jMo1248a = this.f68828j.mo1248a();
                                if (z10) {
                                    int i10 = c12102h0.f69109f;
                                    cause = th2;
                                    while ((cause instanceof WaFuture.WaFutureException) && cause.getCause() != null) {
                                        cause = cause.getCause();
                                    }
                                    if (cause instanceof WaException) {
                                        jRetryAfterMillis = ((WaException) cause).retryAfterMillis();
                                    } else {
                                        jRetryAfterMillis = 0;
                                    }
                                    jM66155a = m66155a(i10, waErrorCode, jRetryAfterMillis);
                                } else {
                                    jM66155a = 5000;
                                }
                                j10 = Long.MAX_VALUE;
                                if (jMo1248a > Long.MAX_VALUE - jM66155a) {
                                    j10 = jMo1248a + jM66155a;
                                }
                                c12102h0.f69107d = j10;
                            } else {
                                waErrorCodeM66156a = m66156a(th2);
                            }
                            waErrorCode = waErrorCodeM66156a;
                            jMo1248a = this.f68828j.mo1248a();
                            if (z10) {
                                int i11 = c12102h0.f69109f;
                                cause = th2;
                                while (cause instanceof WaFuture.WaFutureException) {
                                    cause = cause.getCause();
                                }
                                if (cause instanceof WaException) {
                                    jRetryAfterMillis = ((WaException) cause).retryAfterMillis();
                                } else {
                                    jRetryAfterMillis = 0;
                                }
                                jM66155a = m66155a(i11, waErrorCode, jRetryAfterMillis);
                            } else {
                                jM66155a = 5000;
                            }
                            j10 = Long.MAX_VALUE;
                            if (jMo1248a > Long.MAX_VALUE - jM66155a) {
                                j10 = jMo1248a + jM66155a;
                            }
                            c12102h0.f69107d = j10;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (th2 == null) {
                waFuture.complete(waExitResultM66162a);
            } else {
                waFuture.completeExceptionally(th2);
            }
        } catch (LinkageError e10) {
            e = e10;
            try {
                this.f68820b.closeAccount(accountSlot);
            } catch (LinkageError | RuntimeException e11) {
                if (e11 != e) {
                    e.addSuppressed(e11);
                }
            }
            directAuthorization = this.f68821c;
            if (directAuthorization != null) {
                try {
                    directAuthorization.invalidate(accountSlot);
                } catch (LinkageError | RuntimeException e12) {
                    if (e12 != e) {
                        e.addSuppressed(e12);
                    }
                }
            }
            th2 = e;
            waExitResultM66162a = null;
        } catch (RuntimeException e13) {
            e = e13;
            this.f68820b.closeAccount(accountSlot);
            directAuthorization = this.f68821c;
            if (directAuthorization != null) {
                directAuthorization.invalidate(accountSlot);
            }
            th2 = e;
            waExitResultM66162a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m66159a(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent) {
        throw new IllegalStateException("fixture reset is not used by the Android transport");
    }

    /* JADX INFO: renamed from: a */
    public final void m66165a() {
        if (this.f68825g == null || this.f68831m) {
            return;
        }
        this.f68819a.m66137c();
        try {
            for (WaTypes.AccountSlot accountSlot : this.f68819a.m66144e()) {
                if (!this.f68819a.m66149j(accountSlot)) {
                    m66164a(accountSlot, false);
                }
            }
            for (WaTypes.AccountSlot accountSlot2 : this.f68819a.pendingExitSlots()) {
                WaExitIntent waExitIntentExitIntent = this.f68819a.exitIntent(accountSlot2);
                if (waExitIntentExitIntent != null) {
                    WaExitResult waExitResult = waExitIntentExitIntent.result;
                    WaExitResult.Phase phase = waExitResult.localCleanup;
                    WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
                    if (phase != phase2 || waExitResult.serverUnbind != phase2 || waExitResult.cleanupAcknowledgement == WaExitResult.Phase.PENDING) {
                        synchronized (this) {
                            try {
                                C12102h0 c12102h0 = (C12102h0) this.f68830l.get(accountSlot2);
                                if (c12102h0 == null) {
                                    c12102h0 = new C12102h0();
                                    this.f68830l.put(accountSlot2, c12102h0);
                                }
                                if (!waExitIntentExitIntent.requestId.equals(c12102h0.f69111h)) {
                                    c12102h0.f69111h = waExitIntentExitIntent.requestId;
                                    c12102h0.f69109f = 0;
                                    c12102h0.f69107d = 0L;
                                }
                                if (!this.f68831m && !this.f68829k.containsKey(accountSlot2) && this.f68828j.mo1248a() >= c12102h0.f69107d) {
                                    m66163a(accountSlot2, waExitIntentExitIntent.mode);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            }
        } catch (RuntimeException e10) {
            WaDiagnostics waDiagnostics = this.f68823e;
            if (waDiagnostics != null) {
                waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, null, e10, 0L, System.nanoTime(), true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Boolean m66158a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean()) {
            return Boolean.valueOf(jsonElement.getAsBoolean());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static WaExitResult m66157a(WaExitResult.Phase phase, WaExitResult.Phase phase2, WaExitResult.Phase phase3, WaErrorCode waErrorCode, WaErrorCode waErrorCode2, boolean z10, WaExitResult.Phase phase4, JsonObject jsonObject) {
        String str;
        String str2;
        String str3;
        long j10;
        long j11;
        long j12;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Long l10;
        Long lValueOf;
        if (jsonObject.has("receipt")) {
            JsonObject asJsonObject = jsonObject.getAsJsonObject("receipt");
            String strM66269f = C12055c.m66269f(asJsonObject, "resetId");
            if (asJsonObject.has("targets") && asJsonObject.getAsJsonArray("targets").size() == 1) {
                JsonObject asJsonObject2 = asJsonObject.getAsJsonArray("targets").get(0).getAsJsonObject();
                String strM66269f2 = C12055c.m66269f(asJsonObject2, "claimCode");
                long jM66268d = C12055c.m66268d(asJsonObject2, "claimExpiresAt");
                Boolean boolM66158a = m66158a(asJsonObject2, "nativeStopConfirmed");
                Boolean boolM66158a2 = m66158a(asJsonObject2, "rebindReady");
                long jM66160b = m66160b(asJsonObject2, "availableAt");
                long jM66160b2 = m66160b(asJsonObject2, "retryAfterMs");
                String strM66269f3 = C12055c.m66269f(asJsonObject2, "forceRebindMode");
                Boolean boolM66158a3 = m66158a(asJsonObject2, "previousNativeLeaseMayRemain");
                Boolean boolM66158a4 = m66158a(asJsonObject2, "previousNativeLeaseUnbounded");
                Long lValueOf2 = (!asJsonObject2.has("previousNativeLeaseValidUntil") || asJsonObject2.get("previousNativeLeaseValidUntil").isJsonNull()) ? null : Long.valueOf(m66160b(asJsonObject2, "previousNativeLeaseValidUntil"));
                if (!asJsonObject2.has("nativeResidualMs") || asJsonObject2.get("nativeResidualMs").isJsonNull()) {
                    str = strM66269f;
                    bool = boolM66158a;
                    str2 = strM66269f2;
                    j10 = jM66268d;
                    bool2 = boolM66158a2;
                    j11 = jM66160b;
                    j12 = jM66160b2;
                    str3 = strM66269f3;
                    bool3 = boolM66158a3;
                    bool4 = boolM66158a4;
                    l10 = lValueOf2;
                    lValueOf = null;
                } else {
                    str = strM66269f;
                    bool = boolM66158a;
                    str2 = strM66269f2;
                    j10 = jM66268d;
                    lValueOf = Long.valueOf(m66160b(asJsonObject2, "nativeResidualMs"));
                    bool2 = boolM66158a2;
                    j11 = jM66160b;
                    j12 = jM66160b2;
                    str3 = strM66269f3;
                    bool3 = boolM66158a3;
                    bool4 = boolM66158a4;
                    l10 = lValueOf2;
                }
            } else {
                str = strM66269f;
                str2 = "";
            }
            return new WaExitResult(phase, phase2, phase3, waErrorCode, waErrorCode2, z10, phase4, str, str2, j10, bool, bool2, j11, j12, str3, bool3, bool4, l10, lValueOf);
        }
        str = "";
        str2 = str;
        str3 = str2;
        j10 = 0;
        j11 = 0;
        j12 = 0;
        bool = null;
        bool2 = null;
        bool3 = null;
        bool4 = null;
        l10 = null;
        lValueOf = null;
        return new WaExitResult(phase, phase2, phase3, waErrorCode, waErrorCode2, z10, phase4, str, str2, j10, bool, bool2, j11, j12, str3, bool3, bool4, l10, lValueOf);
    }

    /* JADX INFO: renamed from: a */
    public final void m66167a(WaTypes.AccountSlot accountSlot) {
        try {
            DirectAuthorization directAuthorization = this.f68821c;
            if (directAuthorization != null) {
                directAuthorization.invalidate(accountSlot);
            }
            WhatsAppBackgroundController whatsAppBackgroundController = this.f68822d;
            if (whatsAppBackgroundController != null) {
                whatsAppBackgroundController.releaseOwned(this.f68820b, accountSlot);
            }
            try {
                this.f68820b.openAccount(accountSlot).prepareExit();
            } catch (RuntimeException unused) {
            }
            checkServerState(accountSlot);
        } catch (Throwable th2) {
            WhatsAppBackgroundController whatsAppBackgroundController2 = this.f68822d;
            if (whatsAppBackgroundController2 != null) {
                whatsAppBackgroundController2.releaseOwned(this.f68820b, accountSlot);
            }
            try {
                this.f68820b.openAccount(accountSlot).prepareExit();
            } catch (RuntimeException unused2) {
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66168a(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent, JsonObject jsonObject) {
        if (jsonObject.has("targets") && jsonObject.get("targets").isJsonArray() && jsonObject.getAsJsonArray("targets").size() == 1 && jsonObject.getAsJsonArray("targets").get(0).isJsonObject()) {
            if ((waExitIntent.mode == WaExitIntent.Mode.UNBIND ? "handover" : "logout").equals(C12055c.m66269f(jsonObject, "mode"))) {
                this.f68825g.m66287b(accountSlot, jsonObject.getAsJsonArray("targets").get(0).getAsJsonObject());
                return;
            }
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "unexpected reset targets");
    }
}
