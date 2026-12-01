package com.watchchat.whatsapp.sdk;

import android.content.Context;
import com.baidu.p055ar.constants.HttpConstants;
import com.google.gson.JsonObject;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12068G;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12119q;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12065D;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12066E;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12072K;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12101h;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12067F;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12069H;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12073L;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C12060h {

    /* JADX INFO: renamed from: a */
    public final C12072K f68969a;

    /* JADX INFO: renamed from: b */
    public final C12140m f68970b;

    /* JADX INFO: renamed from: c */
    public final WaEnvironment f68971c;

    /* JADX INFO: renamed from: d */
    public final String f68972d;

    /* JADX INFO: renamed from: e */
    public final String f68973e;

    /* JADX INFO: renamed from: f */
    public final String f68974f;

    /* JADX INFO: renamed from: g */
    public final C12141n f68975g;

    /* JADX INFO: renamed from: h */
    public final HashMap f68976h = new HashMap();

    public C12060h(Context context, WaEnvironment waEnvironment, String str, String str2, final C12055c c12055c, WaDiagnostics waDiagnostics) {
        this.f68971c = waEnvironment;
        this.f68972d = str;
        this.f68973e = str2;
        String str3 = c12055c.f68921h;
        this.f68974f = str3;
        C12101h c12101h = new C12101h(context, waEnvironment, str, str2, str3, "journal");
        WaEnvironment waEnvironment2 = WaEnvironment.PRODUCTION;
        C12072K c12072k = new C12072K(c12101h, waEnvironment == waEnvironment2 ? "production" : "test", str, str2, str3);
        this.f68969a = c12072k;
        final C12141n c12141n = new C12141n(new C12101h(context, waEnvironment, str, str2, str3, "reports"), new InterfaceC12073L() { // from class: ak.x1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12073L
            /* JADX INFO: renamed from: a */
            public final JsonObject mo1256a(JsonObject jsonObject) {
                return c12055c.m66276a("client-reports", jsonObject, (String) null);
            }
        }, waEnvironment == waEnvironment2 ? "production" : "test", str, str3, waDiagnostics);
        this.f68975g = c12141n;
        C12140m c12140m = new C12140m(new C12061i(c12055c), c12072k, waEnvironment, str, str2, str3, new C12065D(context.getSharedPreferences("watchchat_wa_independent_v1", 0), C12101h.m66521a(waEnvironment.origin() + "\n" + str + "\n" + str2)));
        this.f68970b = c12140m;
        c12140m.f69168h = new InterfaceC12069H() { // from class: ak.y1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12069H
            /* JADX INFO: renamed from: a */
            public final void mo1243a(String str4, String str5, String str6) {
                c12141n.m66587a(str4, str5, str6);
            }
        };
        if (c12072k.m66450a() != null && C12072K.m66445b(c12072k.m66450a()) == 9) {
            JsonObject jsonObjectM66450a = c12072k.m66450a();
            JsonObject asJsonObject = jsonObjectM66450a.getAsJsonObject("data");
            if (asJsonObject.has("claimContextResponse")) {
                m66351a(C12055c.m66263a(asJsonObject.getAsJsonObject("claimContextResponse").getAsJsonObject(C11869f.f67397X)), C12055c.m66269f(jsonObjectM66450a, "operationId"));
            }
        }
        c12141n.m66589c();
    }

    /* JADX INFO: renamed from: a */
    public final DirectSessionClient.Session m66350a(final DirectSessionClient directSessionClient, String str) {
        ArrayList<WaTypes.AccountSlot> arrayList;
        WaTypes.AccountSlot accountSlot;
        JsonObject jsonObjectDeepCopy;
        String str2;
        String str3 = this.f68972d;
        String str4 = this.f68973e;
        synchronized (directSessionClient) {
            arrayList = new ArrayList();
            for (DirectSessionClient.Session session : directSessionClient.f68793m.values()) {
                if (session.slot.appId.equals(str3) && session.slot.deviceMac.equals(str4) && session.f68803e != null) {
                    arrayList.add(session.slot);
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((WaTypes.AccountSlot) it.next()).slotId);
        }
        this.f68969a.m66457a(hashSet);
        JsonObject jsonObjectM66450a = this.f68969a.m66450a();
        if (jsonObjectM66450a == null || C12072K.m66445b(jsonObjectM66450a) == 9) {
            accountSlot = null;
            for (WaTypes.AccountSlot accountSlot2 : arrayList) {
                WaExitIntent waExitIntentExitIntent = directSessionClient.exitIntent(accountSlot2);
                if (waExitIntentExitIntent != null && !m66353a(accountSlot2, waExitIntentExitIntent)) {
                    WaExitResult waExitResult = waExitIntentExitIntent.result;
                    WaExitResult.Phase phase = waExitResult.serverUnbind;
                    WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
                    if (phase != phase2 || waExitResult.localCleanup != phase2) {
                        if (accountSlot != null) {
                            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_MULTIPLE_RETIREMENTS");
                            return null;
                        }
                        accountSlot = accountSlot2;
                    }
                }
            }
        } else {
            accountSlot = null;
            for (WaTypes.AccountSlot accountSlot3 : arrayList) {
                if (accountSlot3.slotId.equals(C12055c.m66269f(jsonObjectM66450a, "oldSlot"))) {
                    accountSlot = accountSlot3;
                }
            }
            if (accountSlot == null) {
                throw C12140m.m66574a();
            }
        }
        if (accountSlot == null) {
            return null;
        }
        directSessionClient.m66127a(this.f68972d, this.f68973e, (jsonObjectM66450a == null || C12072K.m66445b(jsonObjectM66450a) != 8) ? null : C12055c.m66269f(C12140m.m66578b(C12140m.m66578b(C12140m.m66578b(jsonObjectM66450a, "data"), "claimContextResponse"), C11869f.f67397X), "accountSlot"));
        C12140m c12140m = this.f68970b;
        JsonObject jsonObjectM66578b = C12140m.m66578b(((C12061i) c12140m.f69161a).f68977a.m66276a("capabilities?appId=" + c12140m.f69164d + "&deviceMac=" + c12140m.f69165e, (JsonObject) null, (String) null), "whatsappIndependentReauthorization");
        if ("android-whatsapp-independent-reauthorization-v1".equals(C12055c.m66269f(jsonObjectM66578b, "contractRevision"))) {
            if ((c12140m.f69163c == WaEnvironment.PRODUCTION ? "production" : "test").equals(C12055c.m66269f(jsonObjectM66578b, "environment")) && c12140m.f69163c.origin().equals(C12055c.m66269f(jsonObjectM66578b, "origin")) && "whatsapp".equals(C12055c.m66269f(jsonObjectM66578b, "platform")) && HttpConstants.OS_TYPE_VALUE.equals(C12055c.m66269f(jsonObjectM66578b, "sdkPlatform")) && c12140m.f69164d.equals(C12055c.m66269f(jsonObjectM66578b, "appId")) && C12055c.m66268d(jsonObjectM66578b, "protocolVersion") == 1 && C12055c.m66266b(jsonObjectM66578b, "legacyEndpointsPreserved")) {
                if (!C12055c.m66266b(jsonObjectM66578b, "available")) {
                    C12065D c12065d = c12140m.f69167g;
                    if (c12065d.f69032a.getBoolean(c12065d.f69033b, false)) {
                        throw C12140m.m66574a();
                    }
                    jsonObjectDeepCopy = null;
                } else {
                    if (!C12055c.m66266b(jsonObjectM66578b, "nodesReady") || !C12055c.m66266b(jsonObjectM66578b, "resultsRecovery") || C12055c.m66268d(jsonObjectM66578b, "contextRecoveryVersion") != 1 || C12055c.m66268d(jsonObjectM66578b, "credentialRecoveryVersion") != 1 || ((!C12055c.m66266b(jsonObjectM66578b, "businessOnlyIndependent") && !C12055c.m66266b(jsonObjectM66578b, "nativeRequiredIndependent")) || !C12055c.m66269f(jsonObjectM66578b, "admissionManifestSHA256").matches("[0-9a-f]{64}"))) {
                        throw C12140m.m66574a();
                    }
                    C12065D c12065d2 = c12140m.f69167g;
                    if (!c12065d2.f69032a.edit().putBoolean(c12065d2.f69033b, true).commit()) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_STORAGE");
                        return null;
                    }
                    jsonObjectDeepCopy = jsonObjectM66578b.deepCopy();
                }
                if (jsonObjectDeepCopy == null) {
                    return null;
                }
                C12140m c12140m2 = this.f68970b;
                InterfaceC12137j interfaceC12137j = new InterfaceC12137j() { // from class: ak.w1
                    @Override // com.watchchat.whatsapp.sdk.InterfaceC12137j
                    /* JADX INFO: renamed from: a */
                    public final String mo1255a(WaTypes.AccountSlot accountSlot4) {
                        return directSessionClient.m66119a(accountSlot4);
                    }
                };
                c12140m2.getClass();
                c12140m2.f69169i = interfaceC12137j;
                WaExitIntent waExitIntentM66143e = directSessionClient.m66143e(accountSlot);
                String strM66354b = m66354b(accountSlot, waExitIntentM66143e);
                String strM66269f = C12055c.m66269f(this.f68969a.m66453a(waExitIntentM66143e.requestId, accountSlot.slotId, strM66354b), "operationId");
                m66351a(accountSlot, strM66269f);
                this.f68975g.m66587a(strM66269f, "operation_started", "started");
                this.f68975g.m66587a(strM66269f, "capability_discovery", "succeeded");
                C12140m c12140m3 = this.f68970b;
                c12140m3.getClass();
                int i10 = 0;
                while (true) {
                    try {
                        C12139l c12139lM66582a = c12140m3.m66582a(accountSlot, waExitIntentM66143e, strM66354b, str, jsonObjectDeepCopy);
                        if (c12139lM66582a == null) {
                            return null;
                        }
                        DirectSessionClient.Session sessionM66115a = directSessionClient.m66115a(c12139lM66582a, this);
                        this.f68969a.m66456a(c12139lM66582a.f69157e, c12139lM66582a.f69160h, sessionM66115a.slot.slotId, c12139lM66582a.f69158f, c12139lM66582a.f69159g);
                        m66351a(sessionM66115a.slot, c12139lM66582a.f69157e);
                        directSessionClient.m66147h(sessionM66115a.slot);
                        return sessionM66115a;
                    } catch (RuntimeException e10) {
                        JsonObject jsonObjectM66450a2 = c12140m3.f69162b.m66450a();
                        if (jsonObjectM66450a2 != null) {
                            String strM66269f2 = C12055c.m66269f(jsonObjectM66450a2, "operationId");
                            if (!C12140m.m66578b(jsonObjectM66450a2, "data").has("credentialRecoveries")) {
                                switch (AbstractC12119q.m66555a(C12072K.m66445b(jsonObjectM66450a2))) {
                                    case 0:
                                        str2 = "operation_started";
                                        break;
                                    case 1:
                                        str2 = "context_requested";
                                        break;
                                    case 2:
                                        str2 = "native_stop";
                                        break;
                                    case 3:
                                        str2 = "retirement_submitted";
                                        break;
                                    case 4:
                                        str2 = "retirement_recovered";
                                        break;
                                    case 5:
                                        str2 = "claim_prepared";
                                        break;
                                    case 6:
                                        str2 = "claim_submitted";
                                        break;
                                    case 7:
                                        str2 = "business_authorized";
                                        break;
                                    default:
                                        str2 = "operation_finished";
                                        break;
                                }
                            } else {
                                str2 = "claim_recovered";
                            }
                            boolean z10 = e10 instanceof WaException;
                            try {
                                c12140m3.f69168h.mo1243a(strM66269f2, str2, (z10 && ((WaException) e10).code() == WaErrorCode.NETWORK) ? "result_unknown" : (z10 && ((WaException) e10).retryable()) ? "pending" : "failed");
                            } catch (RuntimeException unused) {
                            }
                        }
                        if (i10 != 0) {
                            throw e10;
                        }
                        if (!(e10 instanceof WaException)) {
                            throw e10;
                        }
                        WaException waException = (WaException) e10;
                        if (waException.code() != WaErrorCode.NETWORK) {
                            throw e10;
                        }
                        if (!waException.retryable()) {
                            throw e10;
                        }
                        i10++;
                    }
                }
            }
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m66354b(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent) {
        return C12101h.m66521a(this.f68971c.origin() + "\n" + this.f68974f + "\n" + accountSlot.partnerId + "\n" + accountSlot.appId + "\n" + accountSlot.deviceMac + "\n" + accountSlot.serverSn + "\n" + accountSlot.slotId + "\n" + waExitIntent.mode + "\n" + waExitIntent.requestId);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m66353a(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent) {
        boolean zHas;
        if (waExitIntent != null) {
            C12072K c12072k = this.f68969a;
            String str = accountSlot.slotId;
            String str2 = waExitIntent.requestId;
            String strM66354b = m66354b(accountSlot, waExitIntent);
            synchronized (c12072k) {
                c12072k.m66458b();
                if (C12072K.m66448c(str) && C12072K.m66449d(str2) && C12072K.m66447b(strM66354b)) {
                    zHas = c12072k.f69043f.getAsJsonObject("coverage").has(str + WatchConstant.FAT_FS_ROOT + str2 + WatchConstant.FAT_FS_ROOT + strM66354b);
                } else {
                    zHas = false;
                }
            }
            if (zHas) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66352a(String str, String str2, String str3) {
        this.f68975g.m66587a(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public final void m66351a(WaTypes.AccountSlot accountSlot, final String str) {
        InterfaceC12067F interfaceC12067F = new InterfaceC12067F() { // from class: ak.z1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12067F
            /* JADX INFO: renamed from: a */
            public final void mo1257a(String str2, String str3) {
                this.f1143a.m66352a(str, str2, str3);
            }
        };
        this.f68976h.put(accountSlot, interfaceC12067F);
        while (this.f68976h.size() > 128) {
            HashMap map = this.f68976h;
            map.remove(map.keySet().iterator().next());
        }
        synchronized (AbstractC12068G.class) {
            AbstractC12068G.f69036a.put(accountSlot, new C12066E(interfaceC12067F));
            while (true) {
                LinkedHashMap linkedHashMap = AbstractC12068G.f69036a;
                if (linkedHashMap.size() > 128) {
                    linkedHashMap.remove(linkedHashMap.keySet().iterator().next());
                }
            }
        }
    }
}
