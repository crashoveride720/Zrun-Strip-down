package com.watchchat.whatsapp.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.p055ar.C2923a0;
import com.baidu.p055ar.C3007c0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.umeng.ccg.C11902a;
import com.watchchat.whatsapp.sdk.WaDiagnostics;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12104i0;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public final class WaDiagnostics implements AutoCloseable {
    public static final long MAX_BYTES = 52428800;
    public static final int MAX_RECENT = 500;

    /* JADX INFO: renamed from: a */
    public final File f68832a;

    /* JADX INFO: renamed from: b */
    public final WaEnvironment f68833b;

    /* JADX INFO: renamed from: j */
    public SharedPreferences f68841j;

    /* JADX INFO: renamed from: l */
    public volatile boolean f68843l;

    /* JADX INFO: renamed from: m */
    public boolean f68844m;

    /* JADX INFO: renamed from: n */
    public long f68845n;

    /* JADX INFO: renamed from: o */
    public File f68846o;

    /* JADX INFO: renamed from: p */
    public FileOutputStream f68847p;

    /* JADX INFO: renamed from: q */
    public long f68848q;

    /* JADX INFO: renamed from: c */
    public final Object f68834c = new Object();

    /* JADX INFO: renamed from: d */
    public final Object f68835d = new Object();

    /* JADX INFO: renamed from: e */
    public final ArrayDeque f68836e = new ArrayDeque();

    /* JADX INFO: renamed from: f */
    public final C12104i0 f68837f = new C12104i0(this, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(256), new ThreadFactory() { // from class: ak.p
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return WaDiagnostics.m66175b(runnable);
        }
    }, new ThreadPoolExecutor.AbortPolicy());

    /* JADX INFO: renamed from: g */
    public final AtomicLong f68838g = new AtomicLong();

    /* JADX INFO: renamed from: h */
    public final AtomicLong f68839h = new AtomicLong();

    /* JADX INFO: renamed from: i */
    public volatile Level f68840i = Level.OFF;

    /* JADX INFO: renamed from: k */
    public volatile long f68842k = MAX_BYTES;

    public enum Event {
        INITIALIZED,
        CONFIGURED,
        ENROLLMENT,
        AUTHORIZATION,
        CONNECTION,
        NATIVE_CALL,
        NATIVE_EVENT,
        NATIVE_ERROR,
        BACKGROUND,
        PAUSE,
        LOCAL_LOGOUT,
        SERVER_RESET,
        REMOTE_LOGOUT,
        CLEANUP,
        EXPORT
    }

    public enum Level {
        OFF,
        ERROR,
        DIAGNOSTIC
    }

    public WaDiagnostics(File file, WaEnvironment waEnvironment) {
        this.f68832a = file;
        Objects.requireNonNull(waEnvironment);
        this.f68833b = waEnvironment;
        m66186a(new Runnable() { // from class: ak.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f1094a.m66193f();
            }
        });
    }

    public static WaDiagnostics create(Context context, WaEnvironment waEnvironment) {
        Objects.requireNonNull(context);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Objects.requireNonNull(waEnvironment);
        WaDiagnostics waDiagnostics = new WaDiagnostics(new File(context.getNoBackupFilesDir(), "watchchat-wa-diagnostics/" + waEnvironment.name()), waEnvironment);
        SharedPreferences sharedPreferences = context.getSharedPreferences("watchchat-wa-diagnostics-" + waEnvironment.name(), 0);
        waDiagnostics.f68841j = sharedPreferences;
        Level levelValueOf = Level.ERROR;
        try {
            levelValueOf = Level.valueOf(sharedPreferences.getString(MapBundleKey.MapObjKey.OBJ_LEVEL, levelValueOf.name()));
        } catch (ClassCastException | IllegalArgumentException unused) {
            waDiagnostics.f68839h.incrementAndGet();
        }
        SharedPreferences sharedPreferences2 = waDiagnostics.f68841j;
        long j10 = MAX_BYTES;
        long j11 = sharedPreferences2.getLong("capacity", MAX_BYTES);
        if (j11 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH && j11 <= MAX_BYTES) {
            j10 = j11;
        }
        waDiagnostics.configure(levelValueOf, j10);
        return waDiagnostics;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Void m66176e() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m66187a(String str) throws IOException {
        if (!this.f68832a.isDirectory() && !this.f68832a.mkdirs()) {
            C2923a0.m12816a("log directory unavailable");
            return;
        }
        byte[] bytes = (str + "\n").getBytes(StandardCharsets.UTF_8);
        long jMin = Math.min(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, this.f68842k / 4);
        if (this.f68846o == null) {
            ArrayList arrayListM66188b = m66188b();
            this.f68848q = 0L;
            Iterator it = arrayListM66188b.iterator();
            while (it.hasNext()) {
                this.f68845n = Math.max(this.f68845n, Long.parseLong(((File) it.next()).getName().substring(4, 24)));
            }
            Iterator it2 = arrayListM66188b.iterator();
            while (it2.hasNext()) {
                this.f68848q = ((File) it2.next()).length() + this.f68848q;
            }
            if (!arrayListM66188b.isEmpty()) {
                this.f68846o = (File) arrayListM66188b.get(arrayListM66188b.size() - 1);
            }
        }
        File file = this.f68846o;
        if (file == null || file.length() + ((long) bytes.length) > jMin) {
            m66178a();
            File file2 = this.f68832a;
            Locale locale = Locale.ROOT;
            long j10 = this.f68845n + 1;
            this.f68845n = j10;
            this.f68846o = new File(file2, String.format(locale, "log-%020d.jsonl", Long.valueOf(j10)));
        }
        if (this.f68848q + ((long) bytes.length) > this.f68842k) {
            m66179a(bytes.length);
        }
        if (this.f68846o == null) {
            File file3 = this.f68832a;
            Locale locale2 = Locale.ROOT;
            long j11 = this.f68845n + 1;
            this.f68845n = j11;
            this.f68846o = new File(file3, String.format(locale2, "log-%020d.jsonl", Long.valueOf(j11)));
        }
        if (this.f68847p == null) {
            this.f68847p = new FileOutputStream(this.f68846o, true);
        }
        this.f68847p.write(bytes);
        this.f68848q += (long) bytes.length;
        synchronized (this.f68835d) {
            try {
                this.f68836e.addLast(str);
                while (this.f68836e.size() > 500) {
                    this.f68836e.removeFirst();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m66188b() throws IOException {
        File[] fileArrListFiles = this.f68832a.listFiles();
        if (fileArrListFiles == null) {
            if (!this.f68832a.exists()) {
                return new ArrayList();
            }
            C2923a0.m12816a("logs unreadable");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        File canonicalFile = this.f68832a.getCanonicalFile();
        for (File file : fileArrListFiles) {
            if (file.getName().matches("log-[0-9]{20}\\.jsonl") && file.isFile() && canonicalFile.equals(file.getCanonicalFile().getParentFile())) {
                arrayList.add(file);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: ak.v
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((File) obj).getName().compareTo(((File) obj2).getName());
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Void m66190c() {
        synchronized (this.f68834c) {
            try {
                m66178a();
                for (File file : m66188b()) {
                    if (!file.delete() && file.exists()) {
                        throw new IOException("log cleanup failed");
                    }
                }
                this.f68846o = null;
                this.f68848q = 0L;
                synchronized (this.f68835d) {
                    this.f68836e.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return null;
    }

    public long capacityBytes() {
        return this.f68842k;
    }

    public WaFuture<Void> clear() {
        this.f68838g.incrementAndGet();
        return m66177a(new Callable() { // from class: ak.w
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f1129a.m66190c();
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f68843l) {
            return;
        }
        this.f68843l = true;
        this.f68837f.shutdown();
    }

    public synchronized void configure(Level level, long j10) {
        try {
            if (this.f68843l) {
                throw new IllegalStateException("diagnostics closed");
            }
            Objects.requireNonNull(level);
            if (j10 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH || j10 > MAX_BYTES) {
                throw new IllegalArgumentException("capacity must be 64 KiB to 50 MiB");
            }
            SharedPreferences sharedPreferences = this.f68841j;
            if (sharedPreferences != null && !sharedPreferences.edit().putString(MapBundleKey.MapObjKey.OBJ_LEVEL, level.name()).putLong("capacity", j10).commit()) {
                throw new IllegalStateException("diagnostics configuration could not be saved");
            }
            this.f68840i = level;
            this.f68842k = j10;
            this.f68838g.incrementAndGet();
            if (level != Level.OFF) {
                if (!this.f68844m) {
                    this.f68844m = true;
                    record(Event.INITIALIZED, null, null, 0L, 0L, true);
                }
                record(Event.CONFIGURED, null, null, 0L, 0L, true);
            }
            m66186a(new Runnable() { // from class: ak.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1136a.m66192d();
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m66192d() {
        synchronized (this.f68834c) {
            try {
                m66179a(0L);
            } catch (IOException unused) {
                this.f68839h.incrementAndGet();
            }
        }
    }

    public long droppedEntryCount() {
        return this.f68839h.get();
    }

    public WaFuture<Long> exportTo(final OutputStream outputStream) {
        Objects.requireNonNull(outputStream);
        final WaFuture<Long> waFuture = new WaFuture<>();
        try {
            this.f68837f.execute(new Runnable() { // from class: ak.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1139a.m66183a(waFuture, outputStream);
                }
            });
            return waFuture;
        } catch (RejectedExecutionException e10) {
            waFuture.completeExceptionally(e10);
            return waFuture;
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m66193f() {
        synchronized (this.f68834c) {
            try {
                ArrayList arrayListM66188b = m66188b();
                for (int size = arrayListM66188b.size() - 1; size >= 0 && this.f68836e.size() < 500; size--) {
                    ArrayDeque arrayDeque = new ArrayDeque();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((File) arrayListM66188b.get(size)), StandardCharsets.UTF_8));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.length() <= 8192) {
                                arrayDeque.addLast(line);
                                while (arrayDeque.size() > 500) {
                                    arrayDeque.removeFirst();
                                }
                            }
                        } catch (Throwable th2) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    bufferedReader.close();
                    synchronized (this.f68835d) {
                        while (!arrayDeque.isEmpty() && this.f68836e.size() < 500) {
                            try {
                                this.f68836e.addFirst((String) arrayDeque.removeLast());
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                }
            } catch (IOException | RuntimeException unused) {
                this.f68839h.incrementAndGet();
            }
        }
    }

    public WaFuture<Void> flush() {
        return m66177a(new Callable() { // from class: ak.x
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WaDiagnostics.m66176e();
            }
        });
    }

    public Level level() {
        return this.f68840i;
    }

    public List<String> recentEntries() {
        List<String> listUnmodifiableList;
        synchronized (this.f68835d) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(this.f68836e));
        }
        return listUnmodifiableList;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0171 A[Catch: RuntimeException -> 0x01f3, TryCatch #0 {RuntimeException -> 0x01f3, blocks: (B:12:0x001e, B:14:0x005d, B:15:0x008f, B:17:0x00bc, B:19:0x00c0, B:21:0x00c6, B:23:0x00cc, B:25:0x00d2, B:27:0x00e0, B:77:0x016b, B:79:0x0171, B:80:0x0176, B:82:0x0182, B:85:0x018d, B:87:0x01b1, B:88:0x01c5, B:89:0x01c8, B:30:0x00ea, B:73:0x0160, B:90:0x01d1, B:92:0x01e0, B:94:0x01e6), top: B:98:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0182 A[Catch: RuntimeException -> 0x01f3, TryCatch #0 {RuntimeException -> 0x01f3, blocks: (B:12:0x001e, B:14:0x005d, B:15:0x008f, B:17:0x00bc, B:19:0x00c0, B:21:0x00c6, B:23:0x00cc, B:25:0x00d2, B:27:0x00e0, B:77:0x016b, B:79:0x0171, B:80:0x0176, B:82:0x0182, B:85:0x018d, B:87:0x01b1, B:88:0x01c5, B:89:0x01c8, B:30:0x00ea, B:73:0x0160, B:90:0x01d1, B:92:0x01e0, B:94:0x01e6), top: B:98:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:85:0x018d A[Catch: RuntimeException -> 0x01f3, TryCatch #0 {RuntimeException -> 0x01f3, blocks: (B:12:0x001e, B:14:0x005d, B:15:0x008f, B:17:0x00bc, B:19:0x00c0, B:21:0x00c6, B:23:0x00cc, B:25:0x00d2, B:27:0x00e0, B:77:0x016b, B:79:0x0171, B:80:0x0176, B:82:0x0182, B:85:0x018d, B:87:0x01b1, B:88:0x01c5, B:89:0x01c8, B:30:0x00ea, B:73:0x0160, B:90:0x01d1, B:92:0x01e0, B:94:0x01e6), top: B:98:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b1 A[Catch: RuntimeException -> 0x01f3, TryCatch #0 {RuntimeException -> 0x01f3, blocks: (B:12:0x001e, B:14:0x005d, B:15:0x008f, B:17:0x00bc, B:19:0x00c0, B:21:0x00c6, B:23:0x00cc, B:25:0x00d2, B:27:0x00e0, B:77:0x016b, B:79:0x0171, B:80:0x0176, B:82:0x0182, B:85:0x018d, B:87:0x01b1, B:88:0x01c5, B:89:0x01c8, B:30:0x00ea, B:73:0x0160, B:90:0x01d1, B:92:0x01e0, B:94:0x01e6), top: B:98:0x001e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x018d, please report this as an issue */
    public void record(Event event, WaTypes.AccountSlot accountSlot, final Throwable th2, long j10, long j11, final boolean z10) {
        String message;
        StringBuilder sb2;
        String str;
        Level level = this.f68840i;
        if (this.f68843l || level == Level.OFF) {
            return;
        }
        if (level == Level.ERROR && th2 == null && !z10) {
            return;
        }
        final long j12 = this.f68838g.get();
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("at", Long.valueOf(System.currentTimeMillis()));
            Objects.requireNonNull(event);
            jsonObject.addProperty("event", event.name());
            jsonObject.addProperty("environment", this.f68833b.name());
            jsonObject.addProperty(C11902a.f67836u, WhatsAppSdk.version());
            jsonObject.addProperty("source", WaBuildInfo.current().sourceCommit);
            if (accountSlot != null) {
                jsonObject.addProperty("device", m66174b(accountSlot.partnerId + SystemInfoUtil.COLON + accountSlot.appId + SystemInfoUtil.COLON + accountSlot.deviceMac));
                jsonObject.addProperty("account", m66174b(accountSlot.slotId));
            }
            jsonObject.addProperty("elapsedMs", Long.valueOf(Math.max(0L, j10)));
            jsonObject.addProperty("trace", "wa-" + Long.toString(j11 & Long.MAX_VALUE));
            if (th2 != null) {
                Throwable cause = (!(th2 instanceof WaFuture.WaFutureException) || th2.getCause() == null) ? th2 : th2.getCause();
                jsonObject.addProperty("code", cause instanceof WaException ? ((WaException) cause).code().name() : "INTERNAL");
                if (cause instanceof WaException) {
                    message = cause.getMessage();
                    if (message != null) {
                        switch (message) {
                            case "installation_binding_mismatch":
                                message = "E_DIRECT_LIFECYCLE_INSTALLATION_BINDING_MISMATCH";
                                break;
                            case "client_installation_mismatch":
                                message = "E_DIRECT_LIFECYCLE_CLIENT_INSTALLATION_MISMATCH";
                                break;
                            case "installation_proof_invalid":
                                message = "E_DIRECT_LIFECYCLE_INSTALLATION_PROOF_INVALID";
                                break;
                            case "installation_signature_invalid":
                                message = "E_DIRECT_LIFECYCLE_INSTALLATION_SIGNATURE_INVALID";
                                break;
                            case "receipt_identity_mismatch":
                                message = "E_DIRECT_LIFECYCLE_RECEIPT_IDENTITY_MISMATCH";
                                break;
                            case "installation_key_invalid":
                                message = "E_DIRECT_LIFECYCLE_INSTALLATION_KEY_INVALID";
                                break;
                            case "cleanup_generation_mismatch":
                                message = "E_DIRECT_LIFECYCLE_CLEANUP_GENERATION_MISMATCH";
                                break;
                            default:
                                if (message == null && message.matches("E_DIRECT_(AUTH|SESSION|CAPABILITY|LIFECYCLE)_(HTTP_[1-5][0-9]{2}|HTTP_INVALID|DNS|TLS|TIMEOUT|CONNECT|IO|RESPONSE_INVALID)|E_DIRECT_AUTH_(ACCESS_EXPIRED|LEASE_REVALIDATION|LEASE_RESPONSE_LATE|POLICY_CHANGED)|E_AUTH_NATIVE_LEASE_HANDOVER_PENDING|E_NATIVE_AUTH_(EXPIRED|REQUIRED|SIGNATURE|IDENTITY|REPLAY|ENVIRONMENT|TICKET|STOPPED|BUSY|STORAGE|FENCE|OWNER_BUSY|VERSION|SHUTDOWN|STOP_PENDING|MODE_(INVALID|SIGNATURE|STORAGE|IDENTITY|REQUIRED|EXPIRED|STALE))|E_WA_(DISCONNECTED|SERVER_REJECTED|STREAM_ERROR|PAIR_ERROR|QR_EXHAUSTED)")) {
                                    break;
                                }
                                break;
                        }
                    } else if (message == null) {
                    }
                    if (!message.isEmpty()) {
                        jsonObject.addProperty("diagnosticCode", message);
                    }
                    sb2 = new StringBuilder();
                    for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                        if (sb2.length() > 2000) {
                            jsonObject.addProperty("stackFrames", sb2.toString());
                        } else {
                            str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
                            if (str.matches("[A-Za-z0-9_.$<>]{1,256}")) {
                                sb2.append(str);
                                sb2.append(':');
                                sb2.append(stackTraceElement.getLineNumber());
                                sb2.append(';');
                            }
                        }
                    }
                    jsonObject.addProperty("stackFrames", sb2.toString());
                }
                message = "";
                if (!message.isEmpty()) {
                    jsonObject.addProperty("diagnosticCode", message);
                }
                sb2 = new StringBuilder();
                while (i < r1) {
                    if (sb2.length() > 2000) {
                        jsonObject.addProperty("stackFrames", sb2.toString());
                    } else {
                        str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
                        if (str.matches("[A-Za-z0-9_.$<>]{1,256}")) {
                            sb2.append(str);
                            sb2.append(':');
                            sb2.append(stackTraceElement.getLineNumber());
                            sb2.append(';');
                        }
                    }
                }
                jsonObject.addProperty("stackFrames", sb2.toString());
            }
            final String string = jsonObject.toString();
            if (string.getBytes(StandardCharsets.UTF_8).length > 8192) {
                this.f68839h.incrementAndGet();
            } else {
                m66186a(new Runnable() { // from class: ak.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1107a.m66182a(j12, th2, z10, string);
                    }
                });
            }
        } catch (RuntimeException unused) {
            this.f68839h.incrementAndGet();
        }
    }

    public void recordExit(WaTypes.AccountSlot accountSlot, WaExitResult waExitResult) {
        m66185a(accountSlot, waExitResult, (WaExitIntent) null);
    }

    public void recordHttp(String str, int i10, long j10, final Throwable th2) {
        if (this.f68843l || this.f68840i == Level.OFF || (this.f68840i == Level.ERROR && th2 == null)) {
            return;
        }
        final long j11 = this.f68838g.get();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("at", Long.valueOf(System.currentTimeMillis()));
        jsonObject.addProperty("event", "HTTP_RESULT");
        jsonObject.addProperty(C11902a.f67836u, WhatsAppSdk.version());
        jsonObject.addProperty("environment", this.f68833b.name());
        jsonObject.addProperty("status", Integer.valueOf(i10));
        jsonObject.addProperty("elapsedMs", Long.valueOf(Math.max(0L, j10)));
        String strName = "";
        if (str == null || !str.matches("[0-9a-f-]{36}")) {
            str = "";
        }
        jsonObject.addProperty("requestId", str);
        if (th2 instanceof WaException) {
            strName = ((WaException) th2).code().name();
        } else if (th2 != null) {
            strName = "INTERNAL";
        }
        jsonObject.addProperty("code", strName);
        final String string = jsonObject.toString();
        m66186a(new Runnable() { // from class: ak.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f1114a.m66181a(j11, th2, string);
            }
        });
    }

    public void recordPendingExit(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent) {
        if (waExitIntent == null) {
            return;
        }
        m66185a(accountSlot, waExitIntent.result, waExitIntent);
    }

    public void recordPump(WaTypes.EventPumpSnapshot eventPumpSnapshot) {
        if (this.f68843l || this.f68840i != Level.DIAGNOSTIC || eventPumpSnapshot == null) {
            return;
        }
        final long j10 = this.f68838g.get();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("at", Long.valueOf(System.currentTimeMillis()));
        jsonObject.addProperty("event", "BACKGROUND_PUMP");
        jsonObject.addProperty(C11902a.f67836u, WhatsAppSdk.version());
        jsonObject.addProperty("environment", this.f68833b.name());
        jsonObject.addProperty("account", m66174b(eventPumpSnapshot.slot.slotId));
        jsonObject.addProperty("lastPollAt", Long.valueOf(eventPumpSnapshot.lastPollAtMillis));
        jsonObject.addProperty("maxPollGapMs", Long.valueOf(eventPumpSnapshot.maxPollGapMillis));
        jsonObject.addProperty("lastNativeEventAt", Long.valueOf(eventPumpSnapshot.lastNativeEventAtMillis));
        jsonObject.addProperty("queueDepth", Integer.valueOf(eventPumpSnapshot.nativeQueueDepth));
        jsonObject.addProperty("authorizationDurationMs", Long.valueOf(eventPumpSnapshot.lastAuthorizationDurationMillis));
        jsonObject.addProperty("pollingEnabled", Boolean.valueOf(eventPumpSnapshot.pollingEnabled));
        jsonObject.addProperty("sessionActive", Boolean.valueOf(eventPumpSnapshot.sessionActive));
        jsonObject.addProperty("authorizationRefreshing", Boolean.valueOf(eventPumpSnapshot.authorizationRefreshing));
        String str = eventPumpSnapshot.authorizationState;
        if (str == null || !str.matches("unobserved|valid|awaiting-revalidation|rejected|ungated-test")) {
            str = "unobserved";
        }
        jsonObject.addProperty("authorizationState", str);
        final String string = jsonObject.toString();
        m66186a(new Runnable() { // from class: ak.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f1003a.m66191c(j10, string);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m66191c(long j10, String str) {
        synchronized (this.f68834c) {
            if (this.f68840i == Level.DIAGNOSTIC && this.f68838g.get() == j10) {
                try {
                    m66187a(str);
                } catch (IOException | RuntimeException unused) {
                    this.f68839h.incrementAndGet();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Thread m66175b(Runnable runnable) {
        Thread thread = new Thread(runnable, "watchchat-wa-diagnostics");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m66189b(long j10, String str) {
        synchronized (this.f68834c) {
            if (this.f68840i == Level.OFF || this.f68838g.get() != j10) {
                return;
            }
            try {
                m66187a(str);
            } catch (IOException | RuntimeException unused) {
                this.f68839h.incrementAndGet();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m66174b(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < 8; i10++) {
                sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(bArrDigest[i10] & 255)));
            }
            return sb2.toString();
        } catch (Exception e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66178a() {
        FileOutputStream fileOutputStream = this.f68847p;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } finally {
                this.f68847p = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66186a(Runnable runnable) {
        try {
            this.f68837f.execute(runnable);
        } catch (RejectedExecutionException unused) {
            this.f68839h.incrementAndGet();
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66183a(WaFuture waFuture, OutputStream outputStream) {
        try {
            byte[] bytes = ("# WatchChat WhatsApp SDK diagnostics\n\nSDK: " + WhatsAppSdk.version() + "\nEnvironment: " + this.f68833b.name() + "\nDropped entries: " + this.f68839h.get() + "\n\n```jsonl\n").getBytes(StandardCharsets.UTF_8);
            if (waFuture.isCancelled()) {
                return;
            }
            outputStream.write(bytes);
            long length = bytes.length;
            synchronized (this.f68834c) {
                Iterator it = m66188b().iterator();
                while (it.hasNext()) {
                    FileInputStream fileInputStream = new FileInputStream((File) it.next());
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i10 = fileInputStream.read(bArr);
                            if (i10 != -1) {
                                if (waFuture.isCancelled()) {
                                    fileInputStream.close();
                                    return;
                                } else {
                                    outputStream.write(bArr, 0, i10);
                                    length += (long) i10;
                                }
                            }
                            throw th;
                        }
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                if (waFuture.isCancelled()) {
                    return;
                }
                byte[] bytes2 = "```\n".getBytes(StandardCharsets.UTF_8);
                outputStream.write(bytes2);
                outputStream.flush();
                waFuture.complete(Long.valueOf(length + ((long) bytes2.length)));
            }
        } catch (IOException | RuntimeException e10) {
            waFuture.completeExceptionally(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66182a(long j10, Throwable th2, boolean z10, String str) {
        synchronized (this.f68834c) {
            if (this.f68840i != Level.OFF && this.f68838g.get() == j10 && (this.f68840i != Level.ERROR || th2 != null || z10)) {
                try {
                    m66187a(str);
                } catch (IOException | RuntimeException unused) {
                    this.f68839h.incrementAndGet();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66180a(long j10, String str) {
        synchronized (this.f68834c) {
            if (this.f68840i == Level.OFF || this.f68838g.get() != j10) {
                return;
            }
            try {
                m66187a(str);
            } catch (IOException | RuntimeException unused) {
                this.f68839h.incrementAndGet();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66181a(long j10, Throwable th2, String str) {
        synchronized (this.f68834c) {
            if (this.f68840i == Level.OFF || this.f68838g.get() != j10 || (this.f68840i == Level.ERROR && th2 == null)) {
                return;
            }
            try {
                m66187a(str);
            } catch (IOException | RuntimeException unused) {
                this.f68839h.incrementAndGet();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m66173a(WaFuture waFuture, Callable callable) {
        if (waFuture.isCancelled()) {
            return;
        }
        try {
            waFuture.complete(callable.call());
        } catch (Exception e10) {
            waFuture.completeExceptionally(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66185a(WaTypes.AccountSlot accountSlot, WaExitResult waExitResult, WaExitIntent waExitIntent) {
        if (this.f68843l || this.f68840i == Level.OFF) {
            return;
        }
        final long j10 = this.f68838g.get();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("at", Long.valueOf(System.currentTimeMillis()));
        jsonObject.addProperty("event", "ACCOUNT_EXIT_RESULT");
        jsonObject.addProperty(C11902a.f67836u, WhatsAppSdk.version());
        jsonObject.addProperty("environment", this.f68833b.name());
        jsonObject.addProperty("account", m66174b(accountSlot.slotId));
        jsonObject.addProperty("localCleanup", waExitResult.localCleanup.name());
        jsonObject.addProperty("serverUnbind", waExitResult.serverUnbind.name());
        jsonObject.addProperty("thirdPartyLogout", waExitResult.thirdPartyLogout.name());
        jsonObject.addProperty("cleanupAcknowledgement", waExitResult.cleanupAcknowledgement.name());
        jsonObject.addProperty("hasResetId", Boolean.valueOf(!waExitResult.resetId.isEmpty()));
        if (waExitIntent != null) {
            String str = waExitIntent.requestId;
            if (str != null && str.matches("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}")) {
                jsonObject.addProperty("requestId", waExitIntent.requestId);
            }
            jsonObject.addProperty("exitMode", waExitIntent.mode.name());
            String str2 = waExitResult.resetId;
            if (str2 != null && str2.matches("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}")) {
                jsonObject.addProperty("resetId", waExitResult.resetId);
            }
        }
        jsonObject.addProperty("remoteAttempted", Boolean.valueOf(waExitResult.remoteAttempted));
        WaErrorCode waErrorCode = waExitResult.localError;
        jsonObject.addProperty("localError", waErrorCode == null ? "" : waErrorCode.name());
        WaErrorCode waErrorCode2 = waExitResult.serverError;
        jsonObject.addProperty("serverError", waErrorCode2 != null ? waErrorCode2.name() : "");
        jsonObject.addProperty("nativeStopConfirmed", waExitResult.nativeStopConfirmed);
        jsonObject.addProperty("rebindReady", waExitResult.rebindReady);
        jsonObject.addProperty("rebindRetryAfterMs", Long.valueOf(waExitResult.rebindRetryAfterMillis));
        final String string = jsonObject.toString();
        m66186a(new Runnable() { // from class: ak.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f1102a.m66180a(j10, string);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m66184a(WaTypes.AccountSlot accountSlot, int i10, long j10, long j11, boolean z10) {
        if (this.f68843l || this.f68840i == Level.OFF) {
            return;
        }
        final long j12 = this.f68838g.get();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("at", Long.valueOf(System.currentTimeMillis()));
        jsonObject.addProperty("event", "AUTHORIZATION_LEASE");
        jsonObject.addProperty(C11902a.f67836u, WhatsAppSdk.version());
        jsonObject.addProperty("environment", this.f68833b.name());
        jsonObject.addProperty("account", m66174b(accountSlot.slotId));
        jsonObject.addProperty("nativeLicenseVersion", Integer.valueOf(i10));
        jsonObject.addProperty("renewalSucceeded", Boolean.valueOf(z10));
        jsonObject.addProperty("renewalRequired", Boolean.valueOf(i10 != 5));
        if (i10 == 5 && j10 == Long.MAX_VALUE) {
            jsonObject.add("remainingMs", JsonNull.INSTANCE);
        } else {
            jsonObject.addProperty("remainingMs", Long.valueOf(Math.max(0L, Math.min(i10 != 5 ? 3600000L : Long.MAX_VALUE, j10))));
        }
        if (i10 == 5) {
            jsonObject.add("nextRenewalMs", JsonNull.INSTANCE);
        } else {
            jsonObject.addProperty("nextRenewalMs", Long.valueOf(Math.max(0L, Math.min(900000L, j11))));
        }
        final String string = jsonObject.toString();
        m66186a(new Runnable() { // from class: ak.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f1119a.m66189b(j12, string);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final WaFuture m66177a(final Callable callable) {
        final WaFuture waFuture = new WaFuture();
        try {
            this.f68837f.execute(new Runnable() { // from class: ak.o
                @Override // java.lang.Runnable
                public final void run() {
                    WaDiagnostics.m66173a(waFuture, callable);
                }
            });
            return waFuture;
        } catch (RejectedExecutionException e10) {
            waFuture.completeExceptionally(e10);
            return waFuture;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66179a(long j10) throws IOException {
        ArrayList<File> arrayListM66188b = m66188b();
        Iterator it = arrayListM66188b.iterator();
        long length = j10;
        while (it.hasNext()) {
            length += ((File) it.next()).length();
        }
        for (File file : arrayListM66188b) {
            if (length <= this.f68842k) {
                break;
            }
            long length2 = file.length();
            if (file.equals(this.f68846o)) {
                m66178a();
            }
            if (!file.delete() && file.exists()) {
                C2923a0.m12816a("log rotation failed");
                return;
            } else {
                length -= length2;
                if (file.equals(this.f68846o)) {
                    this.f68846o = null;
                }
            }
        }
        this.f68848q = length - j10;
    }
}
