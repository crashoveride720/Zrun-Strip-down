package com.watchchat.whatsapp.sdk;

import android.content.Context;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.WhatsAppEngine;
import com.watchchat.whatsapp.sdk.WhatsAppSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class WhatsAppSdk implements AutoCloseable {
    public static final String API_VERSION = "1.0.5";

    /* JADX INFO: renamed from: a */
    public final WhatsAppEngine.Factory f68908a;

    /* JADX INFO: renamed from: b */
    public final HashMap f68909b;

    /* JADX INFO: renamed from: c */
    public final IdentityHashMap f68910c;

    /* JADX INFO: renamed from: d */
    public boolean f68911d;

    public WhatsAppSdk(WhatsAppEngine.Factory factory) {
        this.f68909b = new HashMap();
        this.f68910c = new IdentityHashMap();
        Objects.requireNonNull(factory, "factory");
        this.f68908a = factory;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WhatsAppEngine m66259a(WaTypes.AccountSlot accountSlot) {
        return new C12143p();
    }

    public static WaBuildInfo buildInfo() {
        return WaBuildInfo.current();
    }

    public static WaInstallationIdentity installationIdentity(Context context) {
        return WaInstallationIdentity.getOrCreate(context);
    }

    public static String version() {
        return WaBuildInfo.current().sdkVersion;
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f68911d) {
                return;
            }
            this.f68911d = true;
            try {
                Iterator it = this.f68909b.values().iterator();
                RuntimeException runtimeException = null;
                while (it.hasNext()) {
                    try {
                        ((WhatsAppAccount) it.next()).close();
                    } catch (RuntimeException e10) {
                        if (runtimeException == null) {
                            runtimeException = e10;
                        } else {
                            runtimeException.addSuppressed(e10);
                        }
                    }
                }
                this.f68909b.clear();
                this.f68910c.clear();
                if (runtimeException != null) {
                    throw runtimeException;
                }
            } catch (Throwable th2) {
                this.f68909b.clear();
                this.f68910c.clear();
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public synchronized void closeAccount(WaTypes.AccountSlot accountSlot) {
        WhatsAppEngine whatsAppEngine;
        try {
            WhatsAppAccount whatsAppAccount = (WhatsAppAccount) this.f68909b.remove(accountSlot);
            if (whatsAppAccount == null) {
                return;
            }
            Iterator it = this.f68910c.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    whatsAppEngine = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (accountSlot.equals(entry.getValue())) {
                    whatsAppEngine = (WhatsAppEngine) entry.getKey();
                    break;
                }
            }
            if (whatsAppEngine != null) {
                this.f68910c.remove(whatsAppEngine);
            }
            whatsAppAccount.close();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized WhatsAppAccount openAccount(WaTypes.AccountSlot accountSlot) {
        WhatsAppEngine whatsAppEngine;
        if (this.f68911d) {
            throw new WaException(WaErrorCode.CLOSED, "SDK is closed");
        }
        Objects.requireNonNull(accountSlot, "slot");
        WhatsAppAccount whatsAppAccount = (WhatsAppAccount) this.f68909b.get(accountSlot);
        if (whatsAppAccount != null && !whatsAppAccount.f68888d) {
            return whatsAppAccount;
        }
        for (WaTypes.AccountSlot accountSlot2 : this.f68909b.keySet()) {
            if (!accountSlot2.equals(accountSlot) && accountSlot2.slotId.equals(accountSlot.slotId)) {
                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "one native account slot cannot belong to two partner/device identities");
            }
        }
        if (whatsAppAccount != null) {
            this.f68909b.remove(accountSlot);
            Iterator it = this.f68910c.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    whatsAppEngine = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (accountSlot.equals(entry.getValue())) {
                    whatsAppEngine = (WhatsAppEngine) entry.getKey();
                    break;
                }
            }
            if (whatsAppEngine != null) {
                this.f68910c.remove(whatsAppEngine);
            }
        }
        WhatsAppEngine whatsAppEngineCreate = this.f68908a.create(accountSlot);
        if (whatsAppEngineCreate == null) {
            throw new WaException(WaErrorCode.NOT_READY, "engine factory returned null");
        }
        if (this.f68910c.containsKey(whatsAppEngineCreate)) {
            throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "an engine instance cannot be shared by account slots");
        }
        WhatsAppAccount whatsAppAccount2 = new WhatsAppAccount(accountSlot, whatsAppEngineCreate);
        this.f68909b.put(accountSlot, whatsAppAccount2);
        this.f68910c.put(whatsAppEngineCreate, accountSlot);
        return whatsAppAccount2;
    }

    public synchronized List<WaTypes.AccountSlot> openSlots() {
        return Collections.unmodifiableList(new ArrayList(this.f68909b.keySet()));
    }

    public WhatsAppSdk() {
        this(new WhatsAppEngine.Factory() { // from class: ak.r1
            @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Factory
            public final WhatsAppEngine create(WaTypes.AccountSlot accountSlot) {
                return WhatsAppSdk.m66259a(accountSlot);
            }
        });
    }
}
