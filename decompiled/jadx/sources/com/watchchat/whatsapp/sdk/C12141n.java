package com.watchchat.whatsapp.sdk;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.C12141n;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12101h;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12125t;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12071J;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12073L;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C12141n {

    /* JADX INFO: renamed from: n */
    public static final HashSet f69170n = new HashSet(Arrays.asList("operation_started", "capability_discovery", "context_requested", "installation_proof", "native_stop", "retirement_submitted", "retirement_recovered", "claim_prepared", "claim_submitted", "claim_recovered", "business_authorized", "native_authorized", "platform_start", "qr_observed", "local_cleanup", "platform_logout", "cleanup_ack", "operation_finished"));

    /* JADX INFO: renamed from: o */
    public static final HashSet f69171o = new HashSet(Arrays.asList("started", "succeeded", "failed", "pending", "result_unknown", "not_requested", "not_confirmed"));

    /* JADX INFO: renamed from: p */
    public static final ThreadPoolExecutor f69172p = new ThreadPoolExecutor(1, 1, 30, TimeUnit.SECONDS, new ArrayBlockingQueue(16), new ThreadFactory() { // from class: ak.b2
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return C12141n.m66585a(runnable);
        }
    }, new ThreadPoolExecutor.AbortPolicy());

    /* JADX INFO: renamed from: a */
    public final InterfaceC12071J f69173a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12073L f69174b;

    /* JADX INFO: renamed from: c */
    public final String f69175c;

    /* JADX INFO: renamed from: d */
    public final String f69176d;

    /* JADX INFO: renamed from: e */
    public final String f69177e;

    /* JADX INFO: renamed from: f */
    public volatile WaDiagnostics f69178f;

    /* JADX INFO: renamed from: g */
    public final boolean f69179g = true;

    /* JADX INFO: renamed from: h */
    public JsonArray f69180h;

    /* JADX INFO: renamed from: i */
    public JsonObject f69181i;

    /* JADX INFO: renamed from: j */
    public boolean f69182j;

    /* JADX INFO: renamed from: k */
    public boolean f69183k;

    /* JADX INFO: renamed from: l */
    public int f69184l;

    /* JADX INFO: renamed from: m */
    public long f69185m;

    public C12141n(C12101h c12101h, InterfaceC12073L interfaceC12073L, String str, String str2, String str3, WaDiagnostics waDiagnostics) {
        this.f69180h = new JsonArray();
        this.f69181i = new JsonObject();
        this.f69173a = c12101h;
        this.f69174b = interfaceC12073L;
        this.f69175c = str;
        this.f69176d = str2;
        this.f69177e = str3;
        this.f69178f = waDiagnostics;
        try {
            JsonObject jsonObjectM66523a = c12101h.m66523a();
            if (jsonObjectM66523a != null && jsonObjectM66523a.has(C11869f.f67438ax) && jsonObjectM66523a.get(C11869f.f67438ax).isJsonArray() && jsonObjectM66523a.getAsJsonArray(C11869f.f67438ax).size() <= 64 && jsonObjectM66523a.has("observed") && jsonObjectM66523a.get("observed").isJsonObject() && jsonObjectM66523a.getAsJsonObject("observed").size() <= 128) {
                this.f69180h = jsonObjectM66523a.getAsJsonArray(C11869f.f67438ax).deepCopy();
                this.f69181i = jsonObjectM66523a.getAsJsonObject("observed").deepCopy();
            }
        } catch (RuntimeException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66586a() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                this.f69183k = false;
                if (this.f69180h.size() != 0 && this.f69178f != null && this.f69178f.level() != WaDiagnostics.Level.OFF) {
                    JsonArray jsonArray = new JsonArray();
                    for (JsonElement jsonElement : this.f69180h) {
                        String asString = jsonElement.getAsJsonObject().getAsJsonObject("event").get("outcome").getAsString();
                        WaDiagnostics waDiagnostics = this.f69178f;
                        if (waDiagnostics != null && (waDiagnostics.level() == WaDiagnostics.Level.DIAGNOSTIC || (waDiagnostics.level() == WaDiagnostics.Level.ERROR && ("failed".equals(asString) || "result_unknown".equals(asString))))) {
                            jsonArray.add(jsonElement.deepCopy());
                        }
                    }
                    if (jsonArray.size() != this.f69180h.size()) {
                        JsonObject jsonObject = this.f69181i;
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("schemaVersion", (Number) 1);
                        jsonObject2.add(C11869f.f67438ax, jsonArray);
                        jsonObject2.add("observed", jsonObject);
                        ((C12101h) this.f69173a).m66529b(jsonObject2);
                        this.f69180h = jsonArray;
                    }
                    if (this.f69180h.size() == 0) {
                        return;
                    }
                    String asString2 = this.f69180h.get(0).getAsJsonObject().get("operationId").getAsString();
                    JsonArray jsonArray2 = new JsonArray();
                    Iterator<JsonElement> it = this.f69180h.iterator();
                    while (it.hasNext()) {
                        JsonObject asJsonObject = it.next().getAsJsonObject();
                        if (jsonArray2.size() == 20) {
                            break;
                        }
                        if (asString2.equals(asJsonObject.get("operationId").getAsString())) {
                            JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("event");
                            jsonArray2.add(asJsonObject2.deepCopy());
                            arrayList.add(asJsonObject2.get("eventId").getAsString());
                        }
                    }
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("environment", this.f69175c);
                    jsonObject3.addProperty("appId", this.f69176d);
                    jsonObject3.addProperty("operationId", asString2);
                    jsonObject3.addProperty("client_device_id", this.f69177e);
                    jsonObject3.addProperty("sdkVersion", WhatsAppSdk.version());
                    jsonObject3.add(C11869f.f67438ax, jsonArray2);
                    try {
                        JsonObject jsonObjectMo1256a = this.f69174b.mo1256a(jsonObject3);
                        HashSet hashSet = new HashSet();
                        String[] strArr = {"acceptedEventIds", "duplicateEventIds"};
                        for (int i10 = 0; i10 < 2; i10++) {
                            String str = strArr[i10];
                            if (jsonObjectMo1256a.has(str) && jsonObjectMo1256a.get(str).isJsonArray()) {
                                Iterator<JsonElement> it2 = jsonObjectMo1256a.getAsJsonArray(str).iterator();
                                while (it2.hasNext()) {
                                    hashSet.add(it2.next().getAsString());
                                }
                            }
                        }
                        hashSet.retainAll(arrayList);
                        synchronized (this) {
                            try {
                                JsonArray jsonArray3 = new JsonArray();
                                for (JsonElement jsonElement2 : this.f69180h) {
                                    if (!hashSet.contains(jsonElement2.getAsJsonObject().getAsJsonObject("event").get("eventId").getAsString())) {
                                        jsonArray3.add(jsonElement2.deepCopy());
                                    }
                                }
                                JsonObject jsonObject4 = this.f69181i;
                                JsonObject jsonObject5 = new JsonObject();
                                jsonObject5.addProperty("schemaVersion", (Number) 1);
                                jsonObject5.add(C11869f.f67438ax, jsonArray3);
                                jsonObject5.add("observed", jsonObject4);
                                ((C12101h) this.f69173a).m66529b(jsonObject5);
                                this.f69180h = jsonArray3;
                                this.f69183k = true ^ hashSet.isEmpty();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (RuntimeException unused) {
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m66588b() {
        long jMin;
        long jMin2;
        long jMin3;
        try {
            m66586a();
            synchronized (this) {
                try {
                    this.f69182j = false;
                    int iMin = this.f69183k ? 0 : Math.min(30, this.f69184l + 1);
                    this.f69184l = iMin;
                    if (this.f69183k) {
                        jMin3 = this.f69180h.size() == 0 ? 60000 : 1000;
                    } else {
                        jMin3 = Math.min(300000L, 60000 << Math.min(3, Math.max(0, iMin - 1)));
                    }
                    this.f69185m = C12125t.m66562a() + jMin3 + ((long) ThreadLocalRandom.current().nextInt((int) Math.max(1L, jMin3 / 4)));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (RuntimeException unused) {
            synchronized (this) {
                try {
                    this.f69182j = false;
                    int iMin2 = this.f69183k ? 0 : Math.min(30, this.f69184l + 1);
                    this.f69184l = iMin2;
                    if (this.f69183k) {
                        jMin2 = this.f69180h.size() == 0 ? 60000 : 1000;
                    } else {
                        jMin2 = Math.min(300000L, 60000 << Math.min(3, Math.max(0, iMin2 - 1)));
                    }
                    this.f69185m = C12125t.m66562a() + jMin2 + ((long) ThreadLocalRandom.current().nextInt((int) Math.max(1L, jMin2 / 4)));
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            synchronized (this) {
                try {
                    this.f69182j = false;
                    int iMin3 = this.f69183k ? 0 : Math.min(30, this.f69184l + 1);
                    this.f69184l = iMin3;
                    if (this.f69183k) {
                        jMin = this.f69180h.size() == 0 ? 60000 : 1000;
                    } else {
                        jMin = Math.min(300000L, 60000 << Math.min(3, Math.max(0, iMin3 - 1)));
                    }
                    this.f69185m = C12125t.m66562a() + jMin + ((long) ThreadLocalRandom.current().nextInt((int) Math.max(1L, jMin / 4)));
                    throw th4;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m66589c() {
        if (this.f69179g && !this.f69182j && this.f69180h.size() != 0 && this.f69178f != null && this.f69178f.level() != WaDiagnostics.Level.OFF && C12125t.m66562a() >= this.f69185m) {
            this.f69182j = true;
            try {
                f69172p.execute(new Runnable() { // from class: ak.c2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1015a.m66588b();
                    }
                });
            } catch (RejectedExecutionException unused) {
                this.f69182j = false;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m66585a(Runnable runnable) {
        Thread thread = new Thread(runnable, "watchchat-wa-operation-reports");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66587a(String str, String str2, String str3) {
        try {
            WaDiagnostics waDiagnostics = this.f69178f;
            if (waDiagnostics != null && (waDiagnostics.level() == WaDiagnostics.Level.DIAGNOSTIC || (waDiagnostics.level() == WaDiagnostics.Level.ERROR && ("failed".equals(str3) || "result_unknown".equals(str3))))) {
                if (f69170n.contains(str2) && f69171o.contains(str3) && str.matches("[0-9a-f-]{36}")) {
                    String str4 = str + WatchConstant.FAT_FS_ROOT + str2 + WatchConstant.FAT_FS_ROOT + str3;
                    if (this.f69181i.has(str4)) {
                        m66589c();
                        return;
                    }
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("eventId", UUID.randomUUID().toString());
                    jsonObject.addProperty("stage", str2);
                    jsonObject.addProperty("outcome", str3);
                    jsonObject.addProperty("occurredAtMs", Long.valueOf(System.currentTimeMillis()));
                    jsonObject.addProperty("durationMs", (Number) 0);
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("operationId", str);
                    jsonObject2.add("event", jsonObject);
                    JsonArray jsonArrayDeepCopy = this.f69180h.deepCopy();
                    while (jsonArrayDeepCopy.size() >= 64) {
                        jsonArrayDeepCopy.remove(0);
                    }
                    jsonArrayDeepCopy.add(jsonObject2);
                    JsonObject jsonObjectDeepCopy = this.f69181i.deepCopy();
                    jsonObjectDeepCopy.addProperty(str4, Boolean.TRUE);
                    while (jsonObjectDeepCopy.size() > 128) {
                        jsonObjectDeepCopy.remove(jsonObjectDeepCopy.keySet().iterator().next());
                    }
                    try {
                        JsonObject jsonObject3 = new JsonObject();
                        jsonObject3.addProperty("schemaVersion", (Number) 1);
                        jsonObject3.add(C11869f.f67438ax, jsonArrayDeepCopy);
                        jsonObject3.add("observed", jsonObjectDeepCopy);
                        ((C12101h) this.f69173a).m66529b(jsonObject3);
                        this.f69180h = jsonArrayDeepCopy;
                        this.f69181i = jsonObjectDeepCopy;
                        m66589c();
                    } catch (RuntimeException unused) {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
