package com.watchchat.whatsapp.sdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.SystemClock;
import com.baidu.location.LocationConst;
import com.baidu.p055ar.C3007c0;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jieli.component.audio.AudioConfig;
import com.jieli.watchtool.util.WatchTestConstant;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.ccg.C11902a;
import com.watchchat.whatsapp.sdk.DirectAuthorization;
import com.watchchat.whatsapp.sdk.WaDiagnostics;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.WaExistingSessionSnapshot;
import com.watchchat.whatsapp.sdk.WaExitResult;
import com.watchchat.whatsapp.sdk.WaFuture;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.WhatsAppEngine;
import com.watchchat.whatsapp.sdk.internal.NativeDirectEngine;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12068G;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12085Y;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12096e0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12100g0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12132w0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12063B;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12064C;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12090b0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12094d0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12128u0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12130v0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z;
import com.watchchat.whatsapp.sdk.poc.NativeWaPoc;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import p015ak.C0315s1;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class NativeDirectEngine implements WhatsAppEngine {

    /* JADX INFO: renamed from: R */
    public static final HashMap f68978R = new HashMap();

    /* JADX INFO: renamed from: A */
    public boolean f68979A;

    /* JADX INFO: renamed from: B */
    public long f68980B;

    /* JADX INFO: renamed from: C */
    public volatile long f68981C;

    /* JADX INFO: renamed from: D */
    public volatile long f68982D;

    /* JADX INFO: renamed from: E */
    public volatile long f68983E;

    /* JADX INFO: renamed from: F */
    public volatile int f68984F;

    /* JADX INFO: renamed from: G */
    public volatile long f68985G;

    /* JADX INFO: renamed from: H */
    public volatile boolean f68986H;

    /* JADX INFO: renamed from: I */
    public volatile boolean f68987I;

    /* JADX INFO: renamed from: J */
    public volatile WaExistingSessionSnapshot f68988J;

    /* JADX INFO: renamed from: K */
    public long f68989K;

    /* JADX INFO: renamed from: L */
    public WaFuture f68990L;

    /* JADX INFO: renamed from: P */
    public long f68994P;

    /* JADX INFO: renamed from: Q */
    public volatile boolean f68995Q;

    /* JADX INFO: renamed from: a */
    public final WaTypes.AccountSlot f68996a;

    /* JADX INFO: renamed from: b */
    public final String f68997b;

    /* JADX INFO: renamed from: c */
    public final C12094d0 f68998c;

    /* JADX INFO: renamed from: d */
    public final DirectAuthorization f68999d;

    /* JADX INFO: renamed from: e */
    public final C12064C f69000e;

    /* JADX INFO: renamed from: f */
    public final Runnable f69001f;

    /* JADX INFO: renamed from: i */
    public volatile boolean f69004i;

    /* JADX INFO: renamed from: j */
    public volatile WaDiagnostics f69005j;

    /* JADX INFO: renamed from: p */
    public volatile WhatsAppEngine.Events f69011p;

    /* JADX INFO: renamed from: q */
    public volatile boolean f69012q;

    /* JADX INFO: renamed from: r */
    public volatile boolean f69013r;

    /* JADX INFO: renamed from: t */
    public volatile boolean f69015t;

    /* JADX INFO: renamed from: u */
    public volatile String f69016u;

    /* JADX INFO: renamed from: v */
    public volatile long f69017v;

    /* JADX INFO: renamed from: w */
    public volatile long f69018w;

    /* JADX INFO: renamed from: x */
    public volatile long f69019x;

    /* JADX INFO: renamed from: y */
    public int f69020y;

    /* JADX INFO: renamed from: z */
    public JsonObject f69021z;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f69002g = new AtomicBoolean();

    /* JADX INFO: renamed from: h */
    public final AtomicLong f69003h = new AtomicLong();

    /* JADX INFO: renamed from: k */
    public final ExecutorService f69006k = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: l */
    public final ScheduledExecutorService f69007l = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService f69008m = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: n */
    public final ConcurrentHashMap f69009n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: o */
    public final ConcurrentHashMap f69010o = new ConcurrentHashMap();

    /* JADX INFO: renamed from: s */
    public volatile boolean f69014s = true;

    /* JADX INFO: renamed from: M */
    public final Object f68991M = new Object();

    /* JADX INFO: renamed from: N */
    public volatile String f68992N = "unobserved";

    /* JADX INFO: renamed from: O */
    public final Object f68993O = new Object();

    public NativeDirectEngine(WaTypes.AccountSlot accountSlot, String str, C12094d0 c12094d0, DirectAuthorization directAuthorization, Runnable runnable) {
        if (accountSlot == null || str == null || str.isEmpty()) {
            C16412h0.m82600a("slot, privateRoot and native port are required");
            throw null;
        }
        String str2 = accountSlot.slotId;
        if (!str2.matches(str2.startsWith("wa1_") ? "wa1_[0-9a-f]{64}" : "[A-Za-z0-9_-]{1,64}")) {
            C16412h0.m82600a("invalid native account slot");
            throw null;
        }
        this.f68996a = accountSlot;
        this.f68997b = str;
        this.f68998c = c12094d0;
        this.f68999d = directAuthorization;
        this.f69000e = new C12064C(str, accountSlot.slotId);
        this.f69001f = runnable;
    }

    public static boolean awaitSlotsReleased(List<WaTypes.AccountSlot> list, long j10) {
        boolean z10;
        if (j10 < 0 || j10 > 30000) {
            C16412h0.m82600a("bounded shutdown timeout required");
            return false;
        }
        long nanos = TimeUnit.MILLISECONDS.toNanos(j10) + System.nanoTime();
        while (true) {
            synchronized (f68978R) {
                try {
                    Iterator<WaTypes.AccountSlot> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z10 = false;
                            break;
                        }
                        WaTypes.AccountSlot next = it.next();
                        if (f68978R.get(next.slotId) == next) {
                            z10 = true;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z10) {
                return true;
            }
            if (System.nanoTime() >= nanos) {
                return false;
            }
            try {
                Thread.sleep(20L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public static WaException m66371d(String str) {
        WaErrorCode waErrorCode;
        if ("E_EXISTING_SESSION_BUSY".equals(str)) {
            return new WaException(WaErrorCode.NOT_READY, str, true, 1000L, null);
        }
        String str2 = str;
        str2.getClass();
        byte b10 = -1;
        switch (str2.hashCode()) {
            case -2064616700:
                if (str2.equals("E_MESSAGE_NOT_FOUND")) {
                    b10 = 0;
                }
                break;
            case -1951298825:
                if (str2.equals("E_PASSKEY_ASSERTION")) {
                    b10 = 1;
                }
                break;
            case -1847383315:
                if (str2.equals("E_EXISTING_SESSION_STORAGE_CHANGED")) {
                    b10 = 2;
                }
                break;
            case -1749891946:
                if (str2.equals("E_MEDIA_UPLOAD")) {
                    b10 = 3;
                }
                break;
            case -1720264671:
                if (str2.equals("E_MEDIA_NOT_FOUND")) {
                    b10 = 4;
                }
                break;
            case -1669778902:
                if (str2.equals("E_CONTACT_QR_REQUEST")) {
                    b10 = 5;
                }
                break;
            case -1596590800:
                if (str2.equals("E_QUOTE_ID_INVALID")) {
                    b10 = 6;
                }
                break;
            case -1584907256:
                if (str2.equals("E_ACTION_INVALID")) {
                    b10 = 7;
                }
                break;
            case -1534869524:
                if (str2.equals("E_ACTION_FAILED")) {
                    b10 = 8;
                }
                break;
            case -1498571708:
                if (str2.equals("E_EMOJI_INVALID")) {
                    b10 = 9;
                }
                break;
            case -1214249837:
                if (str2.equals("E_STICKER_FORMAT")) {
                    b10 = 10;
                }
                break;
            case -1178016632:
                if (str2.equals("E_NOT_OWN_MESSAGE")) {
                    b10 = 11;
                }
                break;
            case -1120046326:
                if (str2.equals("E_NATIVE_AUTH_ENVIRONMENT")) {
                    b10 = 12;
                }
                break;
            case -1037665168:
                if (str2.equals("E_NATIVE_AUTH_REPLAY")) {
                    b10 = 13;
                }
                break;
            case -977100907:
                if (str2.equals("E_NATIVE_AUTH_TICKET")) {
                    b10 = 14;
                }
                break;
            case -851273139:
                if (str2.equals("E_EXISTING_SESSION_RESOURCE_LIMIT")) {
                    b10 = 15;
                }
                break;
            case -832488146:
                if (str2.equals("E_EXISTING_SESSION_CANCELLED")) {
                    b10 = 16;
                }
                break;
            case -751298564:
                if (str2.equals("E_NOT_LOGGED_IN")) {
                    b10 = 17;
                }
                break;
            case -726639128:
                if (str2.equals("E_NATIVE_AUTH_REQUIRED")) {
                    b10 = 18;
                }
                break;
            case -674975889:
                if (str2.equals("E_NATIVE_AUTH_SIGNATURE")) {
                    b10 = 19;
                }
                break;
            case -573984403:
                if (str2.equals("E_LEGACY_PLAINTEXT_REPAIR_REQUIRED")) {
                    b10 = 20;
                }
                break;
            case -469261561:
                if (str2.equals("E_NATIVE_AUTH_IDENTITY")) {
                    b10 = 21;
                }
                break;
            case -435644567:
                if (str2.equals("E_MEDIA_KIND")) {
                    b10 = 22;
                }
                break;
            case -435405866:
                if (str2.equals("E_MEDIA_SIZE")) {
                    b10 = BTConstants.NOTIFY_TYPE_XMLY;
                }
                break;
            case -382399523:
                if (str2.equals("E_CONTACT_NOT_FOUND")) {
                    b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                }
                break;
            case -211614820:
                if (str2.equals("E_NATIVE_AUTH_EXPIRED")) {
                    b10 = 25;
                }
                break;
            case -171320616:
                if (str2.equals("E_WA_CONNECT_RETRY")) {
                    b10 = 26;
                }
                break;
            case -170604570:
                if (str2.equals("E_CONTACT_QR_RESPONSE")) {
                    b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                }
                break;
            case -30644786:
                if (str2.equals("E_ACCOUNT_ID_MISSING")) {
                    b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                }
                break;
            case 110577849:
                if (str2.equals("E_QUOTE_NOT_FOUND")) {
                    b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                }
                break;
            case 310185124:
                if (str2.equals("E_EXISTING_SESSION_RESPONSE")) {
                    b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                }
                break;
            case 451522258:
                if (str2.equals("E_EXISTING_SESSION_UNSUPPORTED")) {
                    b10 = BTConstants.NOTIFY_TYPE_OTHER;
                }
                break;
            case 453844451:
                if (str2.equals("E_NOT_CONNECTED")) {
                    b10 = CommandCode.COMMAND_SET_REAL_SYNCH;
                }
                break;
            case 482287054:
                if (str2.equals("E_GROUP_QUERY")) {
                    b10 = CommandCode.COMMAND_RET_SYNCH_STATE;
                }
                break;
            case 561194451:
                if (str2.equals("E_CONTACT_LOOKUP")) {
                    b10 = CommandCode.COMMAND_RET_STEP_DATA;
                }
                break;
            case 594662362:
                if (str2.equals("E_SEND_FAILED")) {
                    b10 = CommandCode.COMMAND_RET_SLEEP_DATA;
                }
                break;
            case 616679982:
                if (str2.equals("E_STORAGE_INIT")) {
                    b10 = CommandCode.COMMAND_RET_HR_DATA;
                }
                break;
            case 679710473:
                if (str2.equals("E_TARGET_JID_INVALID")) {
                    b10 = CommandCode.COMMAND_RET_PRESSURE_DATA;
                }
                break;
            case 747493485:
                if (str2.equals("E_EXISTING_SESSION_KEY_UNAVAILABLE")) {
                    b10 = CommandCode.COMMAND_RET_OXYGEN_DATA;
                }
                break;
            case 758946809:
                if (str2.equals("E_PASSKEY_FLOW")) {
                    b10 = CommandCode.COMMAND_RET_BATTERY_DATA;
                }
                break;
            case 793116365:
                if (str2.equals("E_DATABASE_KEY_INVALID")) {
                    b10 = CommandCode.COMMAND_RET_FIRMWA_DATA;
                }
                break;
            case 943245006:
                if (str2.equals("E_SLOT_NOT_STARTED")) {
                    b10 = CommandCode.COMMAND_REQ_DATA;
                }
                break;
            case 1013470033:
                if (str2.equals("E_MEDIA_INDEX_OWNER")) {
                    b10 = CommandCode.COMMAND_SEND_HEALTH_DETECT;
                }
                break;
            case 1098232249:
                if (str2.equals("E_ORPHAN_MEDIA_RELINK_REQUIRED")) {
                    b10 = CommandCode.COMMAND_SEND_WEATHER;
                }
                break;
            case 1105594057:
                if (str2.equals("E_VOICE_REQUIRES_OPUS")) {
                    b10 = 44;
                }
                break;
            case 1475749011:
                if (str2.equals("E_MEDIA_INDEX_TARGET")) {
                    b10 = CommandCode.COMMAND_REQ_SPORT_DATA;
                }
                break;
            case 1503094907:
                if (str2.equals("E_NOT_INBOUND_MESSAGE")) {
                    b10 = 46;
                }
                break;
            case 1601481613:
                if (str2.equals("E_LEGACY_INDEX_QUARANTINED")) {
                    b10 = 47;
                }
                break;
            case 1698071728:
                if (str2.equals("E_EXISTING_SESSION_PREFLIGHT")) {
                    b10 = 48;
                }
                break;
            case 1792790813:
                if (str2.equals("E_WA_UNSUPPORTED_CHAT")) {
                    b10 = 49;
                }
                break;
            case 1809084538:
                if (str2.equals("E_ACCOUNT_MISMATCH")) {
                    b10 = 50;
                }
                break;
            case 2060900551:
                if (str2.equals("E_MESSAGE_SENDER")) {
                    b10 = CommandCode.COMMAND_REQ_TEMP_TEST;
                }
                break;
            case 2114891404:
                if (str2.equals("E_MEDIA_FORMAT")) {
                    b10 = CommandCode.COMMAND_SET_ALIPAY_INFO;
                }
                break;
            case 2120083250:
                if (str2.equals("E_QUOTE_SENDER")) {
                    b10 = CommandCode.COMMAND_SET_PAYMENT_INFO;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 4:
            case 24:
            case 29:
                waErrorCode = WaErrorCode.NOT_FOUND;
                break;
            case 1:
            case 6:
            case 7:
            case 9:
                waErrorCode = WaErrorCode.INVALID_ARGUMENT;
                break;
            case 2:
            case 15:
            case 20:
            case 27:
            case 28:
            case 30:
            case 31:
            case 36:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 47:
            case 48:
                waErrorCode = WaErrorCode.NOT_READY;
                break;
            case 3:
            case 8:
            case 35:
                waErrorCode = WaErrorCode.SEND_FAILED;
                break;
            case 5:
            case 25:
            case 26:
            case 32:
            case 33:
            case 34:
                waErrorCode = WaErrorCode.NETWORK;
                break;
            case 10:
            case 22:
            case 44:
            case 52:
                waErrorCode = WaErrorCode.UNSUPPORTED_MEDIA;
                break;
            case 11:
            case 37:
            case 45:
            case 46:
            case 49:
            case 51:
            case 53:
                waErrorCode = WaErrorCode.INVALID_TARGET;
                break;
            case 12:
            case 13:
            case 14:
            case 18:
            case 19:
            case 21:
                waErrorCode = WaErrorCode.UNAUTHORIZED;
                break;
            case 16:
                waErrorCode = WaErrorCode.CLOSED;
                break;
            case 17:
                waErrorCode = WaErrorCode.NOT_LOGGED_IN;
                break;
            case 23:
                waErrorCode = WaErrorCode.MEDIA_TOO_LARGE;
                break;
            case 50:
                waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
                break;
            default:
                waErrorCode = WaErrorCode.INTERNAL;
                break;
        }
        if (str2.isEmpty()) {
            str2 = "E_NATIVE_UNKNOWN";
        }
        String str3 = str2;
        WaErrorCode waErrorCode2 = WaErrorCode.NETWORK;
        return new WaException(waErrorCode, str3, waErrorCode == waErrorCode2, waErrorCode == waErrorCode2 ? 1000L : 0L, null);
    }

    public static WhatsAppEngine.Factory managedTrialFactory(Context context, DirectAuthorization directAuthorization, WaEnvironment waEnvironment) {
        Objects.requireNonNull(directAuthorization, "authorization");
        Objects.requireNonNull(waEnvironment, "environment");
        directAuthorization.requireEnvironment(waEnvironment);
        return m66358a(context, directAuthorization, waEnvironment);
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0356  */
    /* JADX WARN: Code duplicated, block: B:188:0x035b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final WaTypes.Receipt m66385a(String str, final String str2, WaTypes.MediaSource mediaSource, final WaTypes.ChatTarget chatTarget, final String str3) throws Throwable {
        int i10;
        WaErrorCode waErrorCode;
        String str4;
        File file;
        File file2;
        byte[] byteArray;
        int i11;
        Bitmap bitmap;
        RuntimeException runtimeException;
        OutOfMemoryError outOfMemoryError;
        int i12;
        C12094d0 c12094d0 = this.f68998c;
        String str5 = this.f68996a.slotId;
        c12094d0.getClass();
        m66392a(m66370d(m66374e(NativeWaPoc.nativeStatus(str5))));
        if (str2.equals("image")) {
            i10 = BmLocated.ALIGN_RIGHT;
        } else if (str2.equals("sticker")) {
            i10 = 512000;
        } else {
            i10 = (str2.equals("voice") || str2.equals(AudioConfig.DIR_AUDIO)) ? 16777216 : 26214400;
        }
        if (mediaSource.contentLength() > i10) {
            C0315s1.m1252a(WaErrorCode.MEDIA_TOO_LARGE, "media exceeds limit");
            return null;
        }
        try {
            InputStream inputStreamOpenStream = mediaSource.openStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i13 = inputStreamOpenStream.read(bArr);
                        if (i13 == -1) {
                            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            inputStreamOpenStream.close();
                            if (str2.equals("sticker")) {
                                C12130v0 c12130v0M66569a = AbstractC12132w0.m66569a(byteArray2);
                                if (c12130v0M66569a == null) {
                                    C0315s1.m1252a(WaErrorCode.INVALID_ARGUMENT, "invalid WebP sticker container, dimensions, size or animation timing");
                                    return null;
                                }
                                Iterator it = c12130v0M66569a.f69152d.iterator();
                                int i14 = i12;
                                while (true) {
                                    if (it.hasNext()) {
                                        C12128u0 c12128u0 = (C12128u0) it.next();
                                        if (c12130v0M66569a.f69149a) {
                                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(c12128u0.f69146d + 30);
                                            for (int i15 = 0; i15 < 4; i15++) {
                                                byteArrayOutputStream2.write("RIFF".charAt(i15));
                                            }
                                            int i16 = c12128u0.f69146d + 22;
                                            byteArrayOutputStream2.write(i16);
                                            byteArrayOutputStream2.write(i16 >>> 8);
                                            byteArrayOutputStream2.write(i16 >>> 16);
                                            byteArrayOutputStream2.write(i16 >>> 24);
                                            for (int i17 = 0; i17 < 4; i17++) {
                                                byteArrayOutputStream2.write("WEBP".charAt(i17));
                                            }
                                            for (int i18 = 0; i18 < 4; i18++) {
                                                byteArrayOutputStream2.write("VP8X".charAt(i18));
                                            }
                                            byteArrayOutputStream2.write(10);
                                            byteArrayOutputStream2.write(0);
                                            byteArrayOutputStream2.write(0);
                                            byteArrayOutputStream2.write(0);
                                            byteArrayOutputStream2.write(c12128u0.f69147e ? 16 : 0);
                                            byteArrayOutputStream2.write(0);
                                            byteArrayOutputStream2.write(0);
                                            byteArrayOutputStream2.write(0);
                                            int i19 = c12128u0.f69143a - 1;
                                            byteArrayOutputStream2.write(i19);
                                            byteArrayOutputStream2.write(i19 >>> 8);
                                            byteArrayOutputStream2.write(i19 >>> 16);
                                            int i20 = c12128u0.f69144b - 1;
                                            byteArrayOutputStream2.write(i20);
                                            byteArrayOutputStream2.write(i20 >>> 8);
                                            byteArrayOutputStream2.write(i20 >>> 16);
                                            int i21 = c12128u0.f69145c;
                                            int i22 = c12128u0.f69146d;
                                            byteArrayOutputStream2.write(byteArray2, i21, i22);
                                            byteArray = byteArrayOutputStream2.toByteArray();
                                            i11 = i22;
                                        } else {
                                            byteArray = byteArray2;
                                            i11 = i14;
                                        }
                                        int i23 = c12128u0.f69143a;
                                        int i24 = c12128u0.f69144b;
                                        try {
                                            try {
                                                BitmapFactory.Options options = new BitmapFactory.Options();
                                                options.inJustDecodeBounds = true;
                                                BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                                                if (options.outWidth != i23 || options.outHeight != i24) {
                                                    throw new WaException(WaErrorCode.INVALID_ARGUMENT, "sticker frame dimensions do not match its container");
                                                }
                                                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                                                if (bitmapDecodeByteArray != null) {
                                                    try {
                                                        int width = bitmapDecodeByteArray.getWidth();
                                                        if (width == i23 && bitmapDecodeByteArray.getHeight() == i24) {
                                                            bitmapDecodeByteArray.recycle();
                                                            i14 = width;
                                                        }
                                                    } catch (OutOfMemoryError e10) {
                                                        outOfMemoryError = e10;
                                                        throw new WaException(WaErrorCode.MEDIA_TOO_LARGE, "sticker decoding exceeded memory", false, 0L, outOfMemoryError);
                                                    } catch (RuntimeException e11) {
                                                        runtimeException = e11;
                                                        if (runtimeException instanceof WaException) {
                                                            throw runtimeException;
                                                        }
                                                        throw new WaException(WaErrorCode.INVALID_ARGUMENT, "sticker image cannot be decoded", false, 0L, runtimeException);
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        bitmap = bitmapDecodeByteArray;
                                                        if (bitmap != 0) {
                                                            bitmap.recycle();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                throw new WaException(WaErrorCode.INVALID_ARGUMENT, "sticker image cannot be decoded");
                                            } catch (Throwable th3) {
                                                th = th3;
                                                bitmap = i11;
                                            }
                                        } catch (OutOfMemoryError e12) {
                                            outOfMemoryError = e12;
                                        } catch (RuntimeException e13) {
                                            runtimeException = e13;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bitmap = 0;
                                        }
                                    }
                                }
                            }
                            String str6 = chatTarget.chatId;
                            String strMimeType = mediaSource.mimeType();
                            if (strMimeType == null) {
                                strMimeType = "";
                            }
                            String strFileName = mediaSource.fileName();
                            if (strFileName == null) {
                                strFileName = "";
                            }
                            String str7 = str3 == null ? "" : str3;
                            int iDurationSeconds = mediaSource.durationSeconds();
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                String[] strArr = {str6, str2, strMimeType, strFileName, str7, Integer.toString(iDurationSeconds)};
                                for (int i25 = 0; i25 < 6; i25++) {
                                    byte[] bytes = strArr[i25].getBytes(StandardCharsets.UTF_8);
                                    int length = bytes.length;
                                    messageDigest.update((byte) (length >>> 24));
                                    messageDigest.update((byte) (length >>> 16));
                                    messageDigest.update((byte) (length >>> 8));
                                    messageDigest.update((byte) length);
                                    messageDigest.update(bytes);
                                }
                                int length2 = byteArray2.length;
                                messageDigest.update((byte) (length2 >>> 24));
                                messageDigest.update((byte) (length2 >>> 16));
                                messageDigest.update((byte) (length2 >>> 8));
                                messageDigest.update((byte) length2);
                                messageDigest.update(byteArray2);
                                String strM66424a = C12064C.m66424a(messageDigest.digest());
                                String strMimeType2 = mediaSource.mimeType();
                                String strFileName2 = mediaSource.fileName();
                                int iDurationSeconds2 = mediaSource.durationSeconds();
                                if (str2.equals("voice") && !AbstractC12100g0.m66518a(byteArray2)) {
                                    File file3 = new File(this.f68997b);
                                    if (Build.VERSION.SDK_INT < 29) {
                                        waErrorCode = WaErrorCode.UNSUPPORTED_MEDIA;
                                        str4 = "automatic WhatsApp voice conversion requires Android 10 or newer";
                                    } else if (byteArray2.length == 0 || byteArray2.length > 16777216) {
                                        waErrorCode = WaErrorCode.MEDIA_TOO_LARGE;
                                        str4 = "audio input is empty or too large";
                                    } else {
                                        File file4 = new File(file3, "watchchat-wa-voice-temp");
                                        if (!file4.isDirectory() && !file4.mkdirs()) {
                                            C0315s1.m1252a(WaErrorCode.NOT_READY, "private audio workspace is unavailable");
                                            return null;
                                        }
                                        try {
                                            File fileCreateTempFile = File.createTempFile("voice-source-", ".audio", file4);
                                            try {
                                                File fileCreateTempFile2 = File.createTempFile("voice-result-", ".ogg", file4);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                                                    try {
                                                        fileOutputStream.write(byteArray2);
                                                        fileOutputStream.close();
                                                        byte[] bArrM66519a = AbstractC12100g0.m66519a(AbstractC12100g0.m66516a(fileCreateTempFile));
                                                        iDurationSeconds2 = Math.max(1, ((bArrM66519a.length / 2) + 47999) / 48000);
                                                        AbstractC12100g0.m66517a(fileCreateTempFile2, bArrM66519a);
                                                        if (fileCreateTempFile2.length() <= 0 || fileCreateTempFile2.length() > 16777216) {
                                                            throw new WaException(WaErrorCode.MEDIA_TOO_LARGE, "converted voice exceeds the limit");
                                                        }
                                                        byteArray2 = AbstractC12100g0.m66520b(fileCreateTempFile2);
                                                        if (!AbstractC12100g0.m66518a(byteArray2)) {
                                                            throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "device encoder did not produce Ogg/Opus voice");
                                                        }
                                                        fileCreateTempFile.delete();
                                                        fileCreateTempFile2.delete();
                                                        strMimeType2 = "audio/ogg";
                                                        strFileName2 = "voice.ogg";
                                                    } catch (Throwable th5) {
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th5;
                                                        } catch (Throwable th6) {
                                                            th5.addSuppressed(th6);
                                                            throw th5;
                                                        }
                                                    }
                                                } catch (IOException e14) {
                                                    e = e14;
                                                    file2 = fileCreateTempFile2;
                                                    file = fileCreateTempFile;
                                                    try {
                                                        throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "this device cannot decode or convert the selected audio", false, 0L, e);
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        if (file != null) {
                                                            file.delete();
                                                        }
                                                        if (file2 != null) {
                                                            file2.delete();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (IllegalArgumentException e15) {
                                                    e = e15;
                                                    file2 = fileCreateTempFile2;
                                                    file = fileCreateTempFile;
                                                    throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "this device cannot decode or convert the selected audio", false, 0L, e);
                                                } catch (IllegalStateException e16) {
                                                    e = e16;
                                                    file2 = fileCreateTempFile2;
                                                    file = fileCreateTempFile;
                                                    throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "this device cannot decode or convert the selected audio", false, 0L, e);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    file2 = fileCreateTempFile2;
                                                    file = fileCreateTempFile;
                                                    if (file != null) {
                                                        file.delete();
                                                    }
                                                    if (file2 != null) {
                                                        file2.delete();
                                                    }
                                                    throw th;
                                                }
                                            } catch (IOException e17) {
                                                e = e17;
                                                file = fileCreateTempFile;
                                                file2 = null;
                                                throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "this device cannot decode or convert the selected audio", false, 0L, e);
                                            } catch (IllegalArgumentException e18) {
                                                e = e18;
                                                file = fileCreateTempFile;
                                                file2 = null;
                                                throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "this device cannot decode or convert the selected audio", false, 0L, e);
                                            } catch (IllegalStateException e19) {
                                                e = e19;
                                                file = fileCreateTempFile;
                                                file2 = null;
                                                throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "this device cannot decode or convert the selected audio", false, 0L, e);
                                            } catch (Throwable th9) {
                                                th = th9;
                                                file = fileCreateTempFile;
                                                file2 = null;
                                                if (file != null) {
                                                    file.delete();
                                                }
                                                if (file2 != null) {
                                                    file2.delete();
                                                }
                                                throw th;
                                            }
                                        } catch (IOException e20) {
                                            e = e20;
                                            file = null;
                                        } catch (IllegalArgumentException e21) {
                                            e = e21;
                                            file = null;
                                        } catch (IllegalStateException e22) {
                                            e = e22;
                                            file = null;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            file = null;
                                        }
                                    }
                                    C0315s1.m1252a(waErrorCode, str4);
                                    return null;
                                }
                                final String str8 = strFileName2;
                                final int i26 = iDurationSeconds2;
                                final byte[] bArr2 = byteArray2;
                                final String str9 = strMimeType2;
                                synchronized (this) {
                                    try {
                                        WaTypes.Receipt receiptM66382a = m66382a(chatTarget, str, strM66424a);
                                        if (receiptM66382a != null) {
                                            return receiptM66382a;
                                        }
                                        this.f69000e.m66433a(str, chatTarget.chatId, strM66424a);
                                        return m66384a(str, chatTarget, str, strM66424a, m66376a(str, chatTarget.chatId, strM66424a, new InterfaceC12086Z() { // from class: ck.g
                                            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
                                            public final Object get() {
                                                return this.f9929a.m66386a(chatTarget, str2, bArr2, str9, str8, str3, i26);
                                            }
                                        }));
                                    } catch (Throwable th11) {
                                        throw th11;
                                    }
                                }
                            } catch (NoSuchAlgorithmException e23) {
                                C3007c0.m13286a(e23);
                                return null;
                            }
                        }
                        i12 = i10 - i13;
                        if (byteArrayOutputStream.size() > i12) {
                            throw new WaException(WaErrorCode.MEDIA_TOO_LARGE, "media exceeds limit");
                        }
                        byteArrayOutputStream.write(bArr, 0, i13);
                    }
                } catch (Throwable th12) {
                    try {
                        byteArrayOutputStream.close();
                        throw th12;
                    } catch (Throwable th13) {
                        th12.addSuppressed(th13);
                        throw th12;
                    }
                }
            } catch (Throwable th14) {
                if (inputStreamOpenStream == null) {
                    throw th14;
                }
                try {
                    inputStreamOpenStream.close();
                    throw th14;
                } catch (Throwable th15) {
                    th14.addSuppressed(th15);
                    throw th14;
                }
            }
        } catch (IOException e24) {
            throw new WaException(WaErrorCode.NOT_FOUND, "media source is unreadable", false, 0L, e24);
        }
    }

    /* JADX INFO: renamed from: b */
    public final WaTypes.Contact m66398b(JsonObject jsonObject) {
        String strM66372d = m66372d(jsonObject, "jid");
        if (!m66365a(strM66372d)) {
            C0315s1.m1252a(WaErrorCode.INTERNAL, "native contact has invalid identity");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        JsonElement jsonElement = jsonObject.get("aliases");
        if (jsonElement != null && jsonElement.isJsonArray()) {
            Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
            while (it.hasNext()) {
                String asString = it.next().getAsString();
                if (m66365a(asString) && !asString.equals(strM66372d)) {
                    arrayList.add(asString);
                }
            }
        }
        return new WaTypes.Contact(this.f68996a, strM66372d, m66372d(jsonObject, "name"), strM66372d.endsWith("@s.whatsapp.net") ? strM66372d.substring(0, strM66372d.indexOf(64)) : "", arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final WaTypes.Page m66405c(WaTypes.PageRequest pageRequest) {
        int iM66373e = m66373e(pageRequest);
        C12094d0 c12094d0 = this.f68998c;
        String str = this.f68996a.slotId;
        int i10 = pageRequest.limit;
        c12094d0.getClass();
        JsonArray jsonArrayM66355a = m66355a(m66370d(m66374e(NativeWaPoc.nativeListGroups(str, i10, iM66373e))), "groups");
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArrayM66355a.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = it.next().getAsJsonObject();
            String strM66372d = m66372d(asJsonObject, "jid");
            if (m66375f(strM66372d) != null && strM66372d.endsWith("@g.us")) {
                ArrayList arrayList2 = new ArrayList();
                JsonElement jsonElement = asJsonObject.get("participantIds");
                if (jsonElement != null && jsonElement.isJsonArray()) {
                    for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
                        if (jsonElement2.isJsonPrimitive()) {
                            arrayList2.add(jsonElement2.getAsString());
                        }
                    }
                }
                arrayList.add(new WaTypes.Group(this.f68996a, strM66372d, m66372d(asJsonObject, MessageBundle.TITLE_ENTRY), Math.max(0, (int) m66369c(asJsonObject, "participantCount")), m66372d(asJsonObject, "description"), m66372d(asJsonObject, "creatorId"), Math.max(0L, m66369c(asJsonObject, "createdAt")) * 1000, m66368b(asJsonObject, "announcement"), m66368b(asJsonObject, "locked"), m66368b(asJsonObject, "membershipApproval"), arrayList2));
            }
        }
        return new WaTypes.Page(arrayList, m66362a(iM66373e, pageRequest.limit, jsonArrayM66355a.size()));
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture capabilities() {
        return m66377a(new InterfaceC12086Z() { // from class: ck.r
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9972a.m66404c();
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture chats(final WaTypes.PageRequest pageRequest) {
        return m66377a(new InterfaceC12086Z() { // from class: ck.u
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9976a.m66380a(pageRequest);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine, java.lang.AutoCloseable
    public final void close() {
        if (this.f69002g.compareAndSet(false, true)) {
            this.f69012q = true;
            m66401b();
            this.f69007l.shutdownNow();
            this.f69008m.shutdownNow();
            this.f69006k.execute(new Runnable() { // from class: ck.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9968a.m66409d();
                }
            });
            this.f69006k.shutdown();
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture confirmPasskeyPairing() {
        return m66377a(new InterfaceC12086Z() { // from class: ck.c
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9917a.m66411e();
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture contactQrUrl(final boolean z10) {
        return m66377a(new InterfaceC12086Z() { // from class: ck.i
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9941a.m66388a(z10);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture contacts(final WaTypes.PageRequest pageRequest) {
        return m66377a(new InterfaceC12086Z() { // from class: ck.d0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9922a.m66400b(pageRequest);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture disconnect() {
        m66401b();
        return m66378a(new InterfaceC12086Z() { // from class: ck.s
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9973a.m66412f();
            }
        }, false, false);
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture downloadMedia(final WaTypes.MediaRef mediaRef, final OutputStream outputStream) {
        return m66377a(new InterfaceC12086Z() { // from class: ck.m
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9960a.m66390a(mediaRef, outputStream);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX INFO: renamed from: e */
    public final WaTypes.LoginSnapshot m66410e(JsonObject jsonObject) {
        WaTypes.LoginState loginState;
        WaTypes.AccountProfile accountProfile;
        if (m66368b(jsonObject, "connected")) {
            m66392a(jsonObject);
        }
        if (m66368b(jsonObject, "connected")) {
            loginState = WaTypes.LoginState.LOGGED_IN;
        } else {
            loginState = (!m66368b(jsonObject, "started") || m66368b(jsonObject, "restartRequired")) ? WaTypes.LoginState.NEEDS_LOGIN : WaTypes.LoginState.WAITING_FOR_SCAN;
        }
        WaTypes.AccountSlot accountSlot = this.f68996a;
        if (loginState == WaTypes.LoginState.LOGGED_IN) {
            String strM66372d = m66372d(jsonObject, "accountId");
            if (strM66372d.isEmpty()) {
                accountProfile = null;
            } else {
                accountProfile = new WaTypes.AccountProfile(this.f68996a, strM66372d, m66372d(jsonObject, "displayName"), m66372d(jsonObject, "phone"));
            }
        } else {
            accountProfile = null;
        }
        return new WaTypes.LoginSnapshot(accountSlot, loginState, accountProfile, (int) Math.max(0L, Math.min(2147483647L, m66369c(jsonObject, "connectFailures"))));
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaTypes.EventPumpSnapshot eventPumpSnapshot() {
        return new WaTypes.EventPumpSnapshot(this.f68996a, this.f68981C, this.f68982D, this.f68983E, this.f68984F, this.f68985G, this.f69014s, this.f69015t, this.f68986H, this.f68992N);
    }

    /* JADX INFO: renamed from: f */
    public final Void m66412f() {
        synchronized (this) {
            C12094d0 c12094d0 = this.f68998c;
            String str = this.f68996a.slotId;
            c12094d0.getClass();
            m66370d(m66374e(NativeWaPoc.nativeStop(str)));
            this.f69015t = false;
            this.f69021z = null;
            this.f69017v = 0L;
            this.f69018w = 0L;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final WaExistingSessionSnapshot m66413g() {
        String strNativeExistingSessionCapabilities;
        this.f68998c.getClass();
        try {
            strNativeExistingSessionCapabilities = NativeWaPoc.nativeExistingSessionCapabilities();
        } catch (UnsatisfiedLinkError unused) {
            strNativeExistingSessionCapabilities = "{\"ok\":false,\"code\":\"E_EXISTING_SESSION_UNSUPPORTED\"}";
        }
        JsonObject jsonObjectM66374e = m66374e(strNativeExistingSessionCapabilities);
        if (!m66368b(jsonObjectM66374e, "ok") || m66369c(jsonObjectM66374e, "schema") != 2 || !m66368b(jsonObjectM66374e, "strictNoPairing")) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_EXISTING_SESSION_UNSUPPORTED");
            return null;
        }
        C12094d0 c12094d0 = this.f68998c;
        String str = this.f68996a.slotId;
        c12094d0.getClass();
        return m66403c(m66374e(NativeWaPoc.nativeInspectExistingSession(str)));
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture groups(final WaTypes.PageRequest pageRequest) {
        return m66377a(new InterfaceC12086Z() { // from class: ck.v
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9978a.m66405c(pageRequest);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final WaTypes.LoginSnapshot m66414h() {
        C12094d0 c12094d0 = this.f68998c;
        String str = this.f68996a.slotId;
        c12094d0.getClass();
        JsonObject jsonObjectM66374e = m66374e(NativeWaPoc.nativeStatus(str));
        if (!m66368b(jsonObjectM66374e, "ok") && "E_SLOT_NOT_STARTED".equals(m66372d(jsonObjectM66374e, "code"))) {
            return new WaTypes.LoginSnapshot(this.f68996a, WaTypes.LoginState.NEEDS_LOGIN, null);
        }
        if (m66368b(jsonObjectM66374e, "ok")) {
            return m66410e(jsonObjectM66374e);
        }
        throw m66371d(m66372d(jsonObjectM66374e, "code"));
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture history(final WaTypes.ChatTarget chatTarget, final WaTypes.PageRequest pageRequest) {
        return m66377a(new InterfaceC12086Z() { // from class: ck.w
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9980a.m66381a(pageRequest, chatTarget);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0046 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #3 {all -> 0x002d, blocks: (B:5:0x0004, B:7:0x0027, B:12:0x003a, B:14:0x0046, B:20:0x005e, B:21:0x0073, B:22:0x0078, B:24:0x0080, B:28:0x008a, B:32:0x0092, B:11:0x002f), top: B:45:0x0004, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x005e A[Catch: all -> 0x002d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x002d, blocks: (B:5:0x0004, B:7:0x0027, B:12:0x003a, B:14:0x0046, B:20:0x005e, B:21:0x0073, B:22:0x0078, B:24:0x0080, B:28:0x008a, B:32:0x0092, B:11:0x002f), top: B:45:0x0004, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #3 {all -> 0x002d, blocks: (B:5:0x0004, B:7:0x0027, B:12:0x003a, B:14:0x0046, B:20:0x005e, B:21:0x0073, B:22:0x0078, B:24:0x0080, B:28:0x008a, B:32:0x0092, B:11:0x002f), top: B:45:0x0004, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x008a A[Catch: all -> 0x002d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x002d, blocks: (B:5:0x0004, B:7:0x0027, B:12:0x003a, B:14:0x0046, B:20:0x005e, B:21:0x0073, B:22:0x0078, B:24:0x0080, B:28:0x008a, B:32:0x0092, B:11:0x002f), top: B:45:0x0004, outer: #2, inners: #1 }] */
    /* JADX INFO: renamed from: i */
    public final WaExitResult m66415i() {
        JsonObject jsonObjectM66374e;
        synchronized (this) {
            this.f69014s = false;
            try {
                C12094d0 c12094d0 = this.f68998c;
                String str = this.f68996a.slotId;
                String str2 = this.f68997b;
                c12094d0.getClass();
                String strNativeRelink = NativeWaPoc.nativeRelink(str, str2);
                JsonObject asJsonObject = JsonParser.parseString(strNativeRelink).getAsJsonObject();
                if (!asJsonObject.get("ok").getAsBoolean()) {
                    jsonObjectM66374e = m66374e(strNativeRelink);
                    if (!m66368b(jsonObjectM66374e, "ok")) {
                        WaExitResult waExitResultM66357a = m66357a(jsonObjectM66374e, m66371d(m66372d(jsonObjectM66374e, "code")).code());
                        this.f69014s = false;
                        return waExitResultM66357a;
                    }
                    this.f69015t = false;
                    this.f69021z = null;
                    this.f69017v = 0L;
                    this.f69018w = 0L;
                    this.f69009n.clear();
                    this.f69010o.clear();
                    this.f69000e.m66437b();
                    if (m66368b(jsonObjectM66374e, "localKeyCleanupFailed")) {
                        WaExitResult waExitResultM66357a2 = m66357a(jsonObjectM66374e, WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE);
                        this.f69014s = false;
                        return waExitResultM66357a2;
                    }
                    WaExitResult waExitResultM66357a3 = m66357a(jsonObjectM66374e, (WaErrorCode) null);
                    this.f69014s = false;
                    return waExitResultM66357a3;
                }
                try {
                    c12094d0.f69085a.m66536b(str);
                } catch (RuntimeException unused) {
                    asJsonObject.addProperty("localKeyCleanupFailed", Boolean.TRUE);
                    strNativeRelink = asJsonObject.toString();
                }
                jsonObjectM66374e = m66374e(strNativeRelink);
                if (!m66368b(jsonObjectM66374e, "ok")) {
                    WaExitResult waExitResultM66357a4 = m66357a(jsonObjectM66374e, m66371d(m66372d(jsonObjectM66374e, "code")).code());
                    this.f69014s = false;
                    return waExitResultM66357a4;
                }
                this.f69015t = false;
                this.f69021z = null;
                this.f69017v = 0L;
                this.f69018w = 0L;
                this.f69009n.clear();
                this.f69010o.clear();
                try {
                    this.f69000e.m66437b();
                    if (m66368b(jsonObjectM66374e, "localKeyCleanupFailed")) {
                        WaExitResult waExitResultM66357a5 = m66357a(jsonObjectM66374e, WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE);
                        this.f69014s = false;
                        return waExitResultM66357a5;
                    }
                    WaExitResult waExitResultM66357a6 = m66357a(jsonObjectM66374e, (WaErrorCode) null);
                    this.f69014s = false;
                    return waExitResultM66357a6;
                } catch (RuntimeException unused2) {
                    WaExitResult waExitResultM66357a7 = m66357a(jsonObjectM66374e, WaErrorCode.LOCAL_CLEANUP_INCOMPLETE);
                    this.f69014s = false;
                    return waExitResultM66357a7;
                }
            } catch (Throwable th2) {
                this.f69014s = false;
                throw th2;
            }
            throw th;
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture inspectExistingSession() {
        return m66377a(new InterfaceC12086Z() { // from class: ck.g0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9937a.m66413g();
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final WaTypes.AccountProfile m66416j() {
        WaErrorCode waErrorCode;
        String str;
        C12094d0 c12094d0 = this.f68998c;
        String str2 = this.f68996a.slotId;
        c12094d0.getClass();
        JsonObject jsonObjectM66370d = m66370d(m66374e(NativeWaPoc.nativeStatus(str2)));
        if (m66368b(jsonObjectM66370d, "connected")) {
            String strM66372d = m66372d(jsonObjectM66370d, "accountId");
            WaTypes.AccountProfile accountProfile = strM66372d.isEmpty() ? null : new WaTypes.AccountProfile(this.f68996a, strM66372d, m66372d(jsonObjectM66370d, "displayName"), m66372d(jsonObjectM66370d, "phone"));
            if (accountProfile != null) {
                return accountProfile;
            }
            waErrorCode = WaErrorCode.NOT_READY;
            str = "account identity is not available yet";
        } else {
            waErrorCode = WaErrorCode.NOT_LOGGED_IN;
            str = "account is not logged in";
        }
        C0315s1.m1252a(waErrorCode, str);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0066 A[Catch: all -> 0x006a, TRY_ENTER, TryCatch #1 {, blocks: (B:3:0x0001, B:13:0x0066, B:14:0x0068, B:20:0x0076, B:21:0x0078, B:4:0x0006, B:6:0x0029, B:11:0x003c, B:18:0x006c, B:19:0x0075, B:10:0x0031), top: B:26:0x0001, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x006c A[Catch: all -> 0x002f, TRY_ENTER, TryCatch #2 {all -> 0x002f, blocks: (B:4:0x0006, B:6:0x0029, B:11:0x003c, B:18:0x006c, B:19:0x0075, B:10:0x0031), top: B:27:0x0006, outer: #1, inners: #0 }] */
    /* JADX INFO: renamed from: k */
    public final Void m66417k() {
        JsonObject jsonObjectM66370d;
        synchronized (this) {
            boolean z10 = this.f69014s;
            this.f69014s = false;
            try {
                C12094d0 c12094d0 = this.f68998c;
                String str = this.f68996a.slotId;
                String str2 = this.f68997b;
                c12094d0.getClass();
                String strNativeRelink = NativeWaPoc.nativeRelink(str, str2);
                JsonObject asJsonObject = JsonParser.parseString(strNativeRelink).getAsJsonObject();
                if (asJsonObject.get("ok").getAsBoolean()) {
                    try {
                        c12094d0.f69085a.m66536b(str);
                    } catch (RuntimeException unused) {
                        asJsonObject.addProperty("localKeyCleanupFailed", Boolean.TRUE);
                        strNativeRelink = asJsonObject.toString();
                    }
                    jsonObjectM66370d = m66370d(m66374e(strNativeRelink));
                    this.f69015t = false;
                    this.f69021z = null;
                    this.f69017v = 0L;
                    this.f69018w = 0L;
                    this.f69009n.clear();
                    this.f69010o.clear();
                    this.f69000e.m66437b();
                    if (!m66368b(jsonObjectM66370d, "localKeyCleanupFailed")) {
                        throw new WaException(WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE, "native account removed, but encrypted key cleanup failed");
                    }
                    this.f69014s = z10;
                } else {
                    jsonObjectM66370d = m66370d(m66374e(strNativeRelink));
                    this.f69015t = false;
                    this.f69021z = null;
                    this.f69017v = 0L;
                    this.f69018w = 0L;
                    this.f69009n.clear();
                    this.f69010o.clear();
                    this.f69000e.m66437b();
                    if (!m66368b(jsonObjectM66370d, "localKeyCleanupFailed")) {
                        throw new WaException(WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE, "native account removed, but encrypted key cleanup failed");
                    }
                    this.f69014s = z10;
                }
            } catch (Throwable th2) {
                this.f69014s = z10;
                throw th2;
            }
            throw th;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final WaExistingSessionSnapshot m66418l() {
        String strNativeExistingSessionCapabilities;
        WaExistingSessionSnapshot waExistingSessionSnapshotM66403c;
        this.f68998c.getClass();
        try {
            strNativeExistingSessionCapabilities = NativeWaPoc.nativeExistingSessionCapabilities();
        } catch (UnsatisfiedLinkError unused) {
            strNativeExistingSessionCapabilities = "{\"ok\":false,\"code\":\"E_EXISTING_SESSION_UNSUPPORTED\"}";
        }
        JsonObject jsonObjectM66374e = m66374e(strNativeExistingSessionCapabilities);
        if (!m66368b(jsonObjectM66374e, "ok") || m66369c(jsonObjectM66374e, "schema") != 2 || !m66368b(jsonObjectM66374e, "strictNoPairing")) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_EXISTING_SESSION_UNSUPPORTED");
            return null;
        }
        synchronized (this) {
            try {
                this.f69021z = null;
                this.f69017v = 0L;
                boolean z10 = true;
                this.f68995Q = true;
                waExistingSessionSnapshotM66403c = m66403c(m66374e(this.f68998c.m66511a(this.f68996a.slotId, this.f68997b)));
                if (this.f69012q || this.f69004i) {
                    throw new WaException(WaErrorCode.CLOSED, "engine is closed");
                }
                if (!waExistingSessionSnapshotM66403c.strictNoPairing) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_EXISTING_SESSION_RESPONSE");
                }
                this.f68987I = true;
                if (waExistingSessionSnapshotM66403c.state == WaExistingSessionSnapshot.State.NO_SAVED_SESSION) {
                    z10 = false;
                }
                this.f69015t = z10;
                if (this.f69015t) {
                    m66391a();
                }
                m66407c(waExistingSessionSnapshotM66403c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return waExistingSessionSnapshotM66403c;
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture linkedDevices(final WaTypes.PageRequest pageRequest) {
        return m66377a(new InterfaceC12086Z() { // from class: ck.z
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9987a.m66408d(pageRequest);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture loginStatus() {
        return m66377a(new InterfaceC12086Z() { // from class: ck.c0
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9918a.m66414h();
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture logout() {
        return logoutWithRemoteConfirmation().thenApply(new WaFuture.Mapper() { // from class: ck.y
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return NativeDirectEngine.m66367b((Boolean) obj);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture logoutAndClear() {
        prepareExit();
        return m66378a(new InterfaceC12086Z() { // from class: ck.p
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9969a.m66415i();
            }
        }, false, true);
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture logoutWithRemoteConfirmation() {
        return logoutAndClear().thenApply(new WaFuture.Mapper() { // from class: ck.e0
            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
            public final Object apply(Object obj) {
                return NativeDirectEngine.m66361a((WaExitResult) obj);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture lookupContact(String str) {
        if (str == null) {
            C0315s1.m1252a(WaErrorCode.INVALID_ARGUMENT, "contact ID is required");
            return null;
        }
        final String strTrim = str.trim();
        if (strTrim.matches("\\+?[1-9][0-9]{5,19}")) {
            strTrim = strTrim.replace("+", "") + "@s.whatsapp.net";
        }
        if (m66365a(strTrim)) {
            return m66377a(new InterfaceC12086Z() { // from class: ck.h0
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
                public final Object get() {
                    return this.f9939a.m66399b(strTrim);
                }
            });
        }
        C0315s1.m1252a(WaErrorCode.INVALID_ARGUMENT, "invalid contact ID");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:189:0x0324  */
    /* JADX WARN: Code duplicated, block: B:226:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:376:0x0664  */
    /* JADX WARN: Code duplicated, block: B:418:0x0714 A[Catch: all -> 0x0035, LinkageError -> 0x0073, LinkageError | RuntimeException -> 0x0076, WaException -> 0x0085, TRY_ENTER, TryCatch #5 {WaException -> 0x0085, blocks: (B:30:0x0069, B:47:0x008e, B:51:0x0097, B:55:0x00a0, B:57:0x00a8, B:58:0x00c0, B:62:0x00c8, B:64:0x00d0, B:65:0x00e2, B:69:0x00f8, B:73:0x0119, B:77:0x012b, B:79:0x0135, B:81:0x013b, B:83:0x0143, B:85:0x014b, B:88:0x015a, B:90:0x015f, B:89:0x015d, B:91:0x016c, B:93:0x0173, B:97:0x017e, B:99:0x0188, B:103:0x019a, B:105:0x01a2, B:107:0x01aa, B:109:0x01b2, B:111:0x01ba, B:113:0x01c2, B:115:0x01ca, B:129:0x021d, B:131:0x0227, B:135:0x023d, B:139:0x024e, B:141:0x025a, B:142:0x0269, B:143:0x026e, B:138:0x0248, B:144:0x0291, B:146:0x0299, B:149:0x02a3, B:151:0x02ab, B:153:0x02b3, B:156:0x02bd, B:158:0x02c5, B:192:0x0329, B:195:0x0333, B:197:0x0339, B:165:0x02e9, B:170:0x02f5, B:175:0x0301, B:180:0x030d, B:185:0x0319, B:190:0x0326, B:198:0x0351, B:200:0x0359, B:228:0x03b6, B:232:0x03c0, B:236:0x03c8, B:238:0x03ce, B:240:0x03d4, B:242:0x03dc, B:245:0x03ec, B:250:0x03f7, B:252:0x0403, B:254:0x0409, B:256:0x040d, B:258:0x0411, B:263:0x0419, B:265:0x0423, B:267:0x044a, B:268:0x0454, B:270:0x045a, B:272:0x0470, B:275:0x0479, B:277:0x047f, B:279:0x0487, B:283:0x0491, B:285:0x0497, B:287:0x04bb, B:291:0x04c3, B:292:0x04c8, B:296:0x04e6, B:298:0x0501, B:299:0x050c, B:295:0x04e0, B:235:0x03c6, B:207:0x0383, B:212:0x038f, B:217:0x039b, B:222:0x03a7, B:227:0x03b4, B:304:0x0513, B:306:0x051b, B:308:0x0527, B:310:0x052f, B:311:0x0534, B:313:0x053c, B:315:0x0548, B:317:0x0550, B:318:0x055b, B:320:0x0563, B:321:0x056a, B:323:0x0572, B:324:0x059f, B:326:0x05a7, B:327:0x05b0, B:328:0x05b5, B:330:0x05bd, B:332:0x05cb, B:339:0x05f0, B:334:0x05d3, B:336:0x05e1, B:338:0x05e6, B:337:0x05e4, B:340:0x05f5, B:342:0x0607, B:345:0x060f, B:379:0x066b, B:382:0x067b, B:384:0x0681, B:389:0x069d, B:391:0x06b7, B:393:0x06c9, B:438:0x0747, B:440:0x074f, B:443:0x0757, B:448:0x076b, B:450:0x0777, B:453:0x0786, B:455:0x078e, B:457:0x0794, B:460:0x079e, B:452:0x0781, B:447:0x0764, B:442:0x0754, B:395:0x06cf, B:397:0x06d7, B:418:0x0714, B:404:0x06f1, B:409:0x06fd, B:414:0x0709, B:419:0x0717, B:421:0x071c, B:422:0x071f, B:432:0x0735, B:433:0x0738, B:434:0x073b, B:435:0x073e, B:436:0x0741, B:437:0x0744, B:388:0x0696, B:352:0x0629, B:357:0x0635, B:362:0x0641, B:367:0x064d, B:372:0x0659, B:377:0x0667, B:464:0x07b6, B:466:0x07ba, B:467:0x07bf, B:470:0x07c6, B:472:0x07d2, B:474:0x07de, B:476:0x07e6, B:477:0x07fe, B:479:0x0806, B:481:0x080c, B:482:0x081e, B:484:0x0826, B:486:0x0849, B:485:0x0840, B:117:0x01d2, B:119:0x01f1, B:121:0x01f9, B:122:0x01fb, B:124:0x020a, B:127:0x0213, B:128:0x021c, B:68:0x00e7, B:39:0x007a, B:45:0x008a, B:46:0x008d), top: B:521:0x0069, outer: #3 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:160:0x02dc. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:347:0x061c. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: m */
    public final synchronized void m66419m() {
        WaTypes.LoginSnapshot loginSnapshot;
        String strNativeExistingSessionCapabilities;
        WaTypes.MediaKind mediaKind;
        WaTypes.MediaKind mediaKind2;
        WaTypes.MediaRef mediaRef;
        WaTypes.MessageType messageType;
        WaException waExceptionM66371d;
        WaTypes.DeliveryStatus deliveryStatus;
        String str;
        WaTypes.DeliveryStatus deliveryStatus2;
        WaTypes.MediaKind mediaKind3;
        WaTypes.MediaKind mediaKind4;
        WaTypes.QrProgress qrProgress;
        try {
            this.f68979A = false;
            if (!this.f69012q && !this.f69004i && this.f69014s && this.f69015t) {
                long jNanoTime = System.nanoTime();
                if (this.f68980B > 0) {
                    this.f68982D = Math.max(this.f68982D, (jNanoTime - this.f68980B) / 1000000);
                }
                this.f68980B = jNanoTime;
                this.f68981C = System.currentTimeMillis();
                WaDiagnostics waDiagnostics = this.f69005j;
                if (waDiagnostics != null && this.f68981C >= this.f68994P) {
                    this.f68994P = this.f68981C + 30000;
                    waDiagnostics.recordPump(eventPumpSnapshot());
                }
                if (System.currentTimeMillis() < this.f69018w) {
                    return;
                }
                try {
                    try {
                        DirectAuthorization directAuthorization = this.f68999d;
                        if (directAuthorization != null) {
                            try {
                                directAuthorization.verifyCachedLease(this.f68996a);
                            } catch (WaException e10) {
                                m66395a(e10.code() == WaErrorCode.UNAUTHORIZED ? "rejected" : "awaiting-revalidation", e10);
                                throw e10;
                            }
                        }
                        m66395a(this.f68999d == null ? "ungated-test" : "valid", (WaException) null);
                        if (this.f69012q) {
                            return;
                        }
                        this.f69018w = 0L;
                        WhatsAppEngine.Events events = this.f69011p;
                        if (this.f68987I) {
                            C12094d0 c12094d0 = this.f68998c;
                            String str2 = this.f68996a.slotId;
                            c12094d0.getClass();
                            m66407c(m66403c(m66374e(NativeWaPoc.nativeInspectExistingSession(str2))));
                        }
                        long j10 = this.f69017v;
                        if (events != null && j10 > 0 && j10 <= System.currentTimeMillis()) {
                            this.f69017v = 0L;
                            events.onQrProgress(new WaTypes.QrProgress(this.f68996a, WaTypes.QrStatus.EXPIRED, System.currentTimeMillis()));
                        }
                        JsonObject jsonObjectM66374e = this.f69021z;
                        if (jsonObjectM66374e == null) {
                            C12094d0 c12094d1 = this.f68998c;
                            String str3 = this.f68996a.slotId;
                            c12094d1.getClass();
                            jsonObjectM66374e = m66374e(C12094d0.m66510a(str3));
                        }
                        this.f68983E = Math.max(this.f68983E, m66369c(jsonObjectM66374e, "nativeLastQueuedAtMillis"));
                        this.f68984F = (int) Math.max(0L, m66369c(jsonObjectM66374e, "nativeQueueDepth"));
                        if (this.f69012q) {
                            return;
                        }
                        if (this.f68996a.slotId.equals(m66372d(jsonObjectM66374e, "accountSlot"))) {
                            String strM66372d = m66372d(jsonObjectM66374e, "type");
                            WaDiagnostics waDiagnostics2 = this.f69005j;
                            if (waDiagnostics2 != null && !strM66372d.isEmpty() && !"none".equals(strM66372d)) {
                                WaException waExceptionM66371d2 = "diagnostic".equals(strM66372d) ? m66371d(m66372d(jsonObjectM66374e, "code")) : null;
                                waDiagnostics2.record(waExceptionM66371d2 == null ? WaDiagnostics.Event.NATIVE_EVENT : WaDiagnostics.Event.NATIVE_ERROR, this.f68996a, waExceptionM66371d2, 0L, System.nanoTime(), false);
                            }
                            this.f68979A = (strM66372d.isEmpty() || "none".equals(strM66372d)) ? false : true;
                            if (strM66372d.equals("logged_out")) {
                                this.f69017v = 0L;
                                this.f69016u = null;
                                this.f69009n.clear();
                                this.f69010o.clear();
                            }
                            if (events == null) {
                                return;
                            }
                            if (strM66372d.equals("connected") || strM66372d.equals(TextBundle.TEXT_ENTRY) || strM66372d.equals("media") || strM66372d.equals("media_pending") || strM66372d.equals("rich") || strM66372d.equals("receipt") || strM66372d.equals("history_indexed")) {
                                this.f69021z = jsonObjectM66374e;
                                C12094d0 c12094d2 = this.f68998c;
                                String str4 = this.f68996a.slotId;
                                c12094d2.getClass();
                                JsonObject jsonObjectM66370d = m66370d(m66374e(NativeWaPoc.nativeStatus(str4)));
                                if (!m66368b(jsonObjectM66370d, "connected") && m66368b(jsonObjectM66370d, "restartRequired")) {
                                    this.f69021z = null;
                                }
                                m66392a(jsonObjectM66370d);
                                String strM66372d2 = m66372d(jsonObjectM66374e, "storageOwnerId");
                                if (!strM66372d2.isEmpty() && !strM66372d2.equals(this.f69016u)) {
                                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "queued event owner changed");
                                }
                            }
                            this.f69021z = null;
                            if (strM66372d.equals("qr")) {
                                String strM66372d3 = m66372d(jsonObjectM66374e, "payload");
                                long jM66369c = m66369c(jsonObjectM66374e, "expiresInSeconds");
                                if (!strM66372d3.isEmpty() && jM66369c > 0) {
                                    long jM66369c2 = m66369c(jsonObjectM66374e, "expiresAtMillis");
                                    if (jM66369c2 <= 0) {
                                        jM66369c2 = System.currentTimeMillis() + (jM66369c * 1000);
                                    }
                                    this.f69017v = jM66369c2;
                                    if (this.f69017v <= System.currentTimeMillis()) {
                                        this.f69017v = 0L;
                                        qrProgress = new WaTypes.QrProgress(this.f68996a, WaTypes.QrStatus.EXPIRED, System.currentTimeMillis());
                                    } else {
                                        AbstractC12068G.m66439a(this.f68996a, "qr_observed", "succeeded");
                                        events.onQr(new WaTypes.QrChallenge(this.f68996a, strM66372d3, this.f69017v));
                                        qrProgress = new WaTypes.QrProgress(this.f68996a, WaTypes.QrStatus.READY, System.currentTimeMillis());
                                    }
                                    events.onQrProgress(qrProgress);
                                }
                            } else if (strM66372d.equals("connected") || strM66372d.equals("logged_out")) {
                                if (!this.f68987I) {
                                    this.f68998c.getClass();
                                    try {
                                        strNativeExistingSessionCapabilities = NativeWaPoc.nativeExistingSessionCapabilities();
                                    } catch (UnsatisfiedLinkError unused) {
                                        strNativeExistingSessionCapabilities = "{\"ok\":false,\"code\":\"E_EXISTING_SESSION_UNSUPPORTED\"}";
                                    }
                                    JsonObject jsonObjectM66374e2 = m66374e(strNativeExistingSessionCapabilities);
                                    if (m66368b(jsonObjectM66374e2, "ok") && m66369c(jsonObjectM66374e2, "schema") == 2 && m66368b(jsonObjectM66374e2, "strictNoPairing")) {
                                        C12094d0 c12094d3 = this.f68998c;
                                        String str5 = this.f68996a.slotId;
                                        c12094d3.getClass();
                                        m66407c(m66403c(m66374e(NativeWaPoc.nativeInspectExistingSession(str5))));
                                    }
                                }
                                if (strM66372d.equals("connected") && this.f69017v > 0) {
                                    this.f69017v = 0L;
                                    events.onQrProgress(new WaTypes.QrProgress(this.f68996a, WaTypes.QrStatus.SUCCEEDED, System.currentTimeMillis()));
                                }
                                if (strM66372d.equals("connected")) {
                                    C12094d0 c12094d4 = this.f68998c;
                                    String str6 = this.f68996a.slotId;
                                    c12094d4.getClass();
                                    loginSnapshot = m66410e(m66370d(m66374e(NativeWaPoc.nativeStatus(str6))));
                                } else {
                                    loginSnapshot = new WaTypes.LoginSnapshot(this.f68996a, WaTypes.LoginState.NEEDS_LOGIN, null);
                                }
                                events.onLogin(loginSnapshot);
                            } else {
                                if (strM66372d.equals(TextBundle.TEXT_ENTRY) || strM66372d.equals("media") || strM66372d.equals("rich")) {
                                    WaTypes.ChatTarget chatTargetM66375f = m66375f(m66372d(jsonObjectM66374e, "chatJid"));
                                    String strM66372d4 = m66372d(jsonObjectM66374e, "messageId");
                                    if (chatTargetM66375f != null && !strM66372d4.isEmpty()) {
                                        String strM66372d5 = m66372d(jsonObjectM66374e, "kind");
                                        strM66372d5.getClass();
                                        switch (strM66372d5.hashCode()) {
                                            case -1890252483:
                                                if (strM66372d5.equals("sticker")) {
                                                    mediaKind = WaTypes.MediaKind.STICKER;
                                                    mediaKind2 = mediaKind;
                                                } else {
                                                    mediaKind2 = null;
                                                }
                                                break;
                                            case 3143036:
                                                if (strM66372d5.equals("file")) {
                                                    mediaKind = WaTypes.MediaKind.FILE;
                                                    mediaKind2 = mediaKind;
                                                } else {
                                                    mediaKind2 = null;
                                                }
                                                break;
                                            case 93166550:
                                                if (strM66372d5.equals(AudioConfig.DIR_AUDIO)) {
                                                    mediaKind = WaTypes.MediaKind.AUDIO;
                                                    mediaKind2 = mediaKind;
                                                } else {
                                                    mediaKind2 = null;
                                                }
                                                break;
                                            case 100313435:
                                                if (strM66372d5.equals("image")) {
                                                    mediaKind = WaTypes.MediaKind.IMAGE;
                                                    mediaKind2 = mediaKind;
                                                } else {
                                                    mediaKind2 = null;
                                                }
                                                break;
                                            case 112202875:
                                                if (strM66372d5.equals("video")) {
                                                    mediaKind = WaTypes.MediaKind.VIDEO;
                                                    mediaKind2 = mediaKind;
                                                } else {
                                                    mediaKind2 = null;
                                                }
                                                break;
                                            case 112386354:
                                                if (strM66372d5.equals("voice")) {
                                                    mediaKind = WaTypes.MediaKind.VOICE;
                                                    mediaKind2 = mediaKind;
                                                } else {
                                                    mediaKind2 = null;
                                                }
                                                break;
                                            default:
                                                mediaKind2 = null;
                                                break;
                                        }
                                        String strM66372d6 = m66372d(jsonObjectM66374e, "path");
                                        if (!strM66372d.equals("media") || mediaKind2 == null || strM66372d6.isEmpty()) {
                                            mediaRef = null;
                                        } else {
                                            WaTypes.MediaRef mediaRef2 = new WaTypes.MediaRef(this.f68996a, chatTargetM66375f, strM66372d4, strM66372d6, mediaKind2, m66372d(jsonObjectM66374e, "mime").isEmpty() ? "application/octet-stream" : m66372d(jsonObjectM66374e, "mime"), m66372d(jsonObjectM66374e, "fileName"), -1L);
                                            chatTargetM66375f = chatTargetM66375f;
                                            strM66372d4 = strM66372d4;
                                            mediaRef = mediaRef2;
                                        }
                                        WaTypes.AccountSlot accountSlot = this.f68996a;
                                        String strM66372d7 = m66372d(jsonObjectM66374e, "senderJid");
                                        if (strM66372d.equals(TextBundle.TEXT_ENTRY)) {
                                            messageType = WaTypes.MessageType.TEXT;
                                        } else if (strM66372d.equals("rich")) {
                                            String strM66372d8 = m66372d(jsonObjectM66374e, "kind");
                                            strM66372d8.getClass();
                                            switch (strM66372d8.hashCode()) {
                                                case -867509719:
                                                    if (strM66372d8.equals("reaction")) {
                                                        messageType = WaTypes.MessageType.REACTION;
                                                    } else {
                                                        messageType = WaTypes.MessageType.TEXT;
                                                    }
                                                    break;
                                                case 3446719:
                                                    if (strM66372d8.equals("poll")) {
                                                        messageType = WaTypes.MessageType.POLL;
                                                    } else {
                                                        messageType = WaTypes.MessageType.TEXT;
                                                    }
                                                    break;
                                                case 951526432:
                                                    if (strM66372d8.equals("contact")) {
                                                        messageType = WaTypes.MessageType.CONTACT;
                                                    } else {
                                                        messageType = WaTypes.MessageType.TEXT;
                                                    }
                                                    break;
                                                case 1901043637:
                                                    if (strM66372d8.equals("location")) {
                                                        messageType = WaTypes.MessageType.LOCATION;
                                                    } else {
                                                        messageType = WaTypes.MessageType.TEXT;
                                                    }
                                                    break;
                                                default:
                                                    messageType = WaTypes.MessageType.TEXT;
                                                    break;
                                            }
                                        } else if (mediaKind2 == null) {
                                            messageType = WaTypes.MessageType.TEXT;
                                        } else {
                                            int i10 = AbstractC12085Y.f69063a[mediaKind2.ordinal()];
                                            if (i10 == 1) {
                                                messageType = WaTypes.MessageType.IMAGE;
                                            } else if (i10 == 2) {
                                                messageType = WaTypes.MessageType.VOICE;
                                            } else if (i10 == 3) {
                                                messageType = WaTypes.MessageType.AUDIO;
                                            } else if (i10 != 4) {
                                                messageType = i10 != 6 ? WaTypes.MessageType.FILE : WaTypes.MessageType.STICKER;
                                            } else {
                                                messageType = WaTypes.MessageType.VIDEO;
                                            }
                                        }
                                        WaTypes.MessageType messageType2 = messageType;
                                        WaTypes.Direction direction = m66368b(jsonObjectM66374e, "fromMe") ? WaTypes.Direction.OUTBOUND : WaTypes.Direction.INBOUND;
                                        String strM66372d9 = strM66372d.equals("media") ? "" : m66372d(jsonObjectM66374e, TextBundle.TEXT_ENTRY);
                                        long jM66369c3 = m66369c(jsonObjectM66374e, "timestamp") > 0 ? m66369c(jsonObjectM66374e, "timestamp") * 1000 : System.currentTimeMillis();
                                        JsonElement jsonElement = jsonObjectM66374e.get("richDetails");
                                        events.onMessage(new WaTypes.Message(accountSlot, strM66372d4, chatTargetM66375f, strM66372d7, messageType2, direction, strM66372d9, "", mediaRef, jM66369c3, (jsonElement == null || !jsonElement.isJsonObject()) ? "{}" : jsonElement.toString(), m66372d(jsonObjectM66374e, "senderName"), Collections.EMPTY_LIST, m66369c(jsonObjectM66374e, "nativeQueuedAtMillis")));
                                    }
                                    return;
                                }
                                if (strM66372d.equals("media_pending")) {
                                    WaTypes.ChatTarget chatTargetM66375f2 = m66375f(m66372d(jsonObjectM66374e, "chatJid"));
                                    String strM66372d10 = m66372d(jsonObjectM66374e, "kind");
                                    strM66372d10.getClass();
                                    switch (strM66372d10.hashCode()) {
                                        case -1890252483:
                                            if (strM66372d10.equals("sticker")) {
                                                mediaKind3 = WaTypes.MediaKind.STICKER;
                                                mediaKind4 = mediaKind3;
                                            } else {
                                                mediaKind4 = null;
                                            }
                                            break;
                                        case 3143036:
                                            if (strM66372d10.equals("file")) {
                                                mediaKind3 = WaTypes.MediaKind.FILE;
                                                mediaKind4 = mediaKind3;
                                            } else {
                                                mediaKind4 = null;
                                            }
                                            break;
                                        case 93166550:
                                            if (strM66372d10.equals(AudioConfig.DIR_AUDIO)) {
                                                mediaKind3 = WaTypes.MediaKind.AUDIO;
                                                mediaKind4 = mediaKind3;
                                            } else {
                                                mediaKind4 = null;
                                            }
                                            break;
                                        case 100313435:
                                            if (strM66372d10.equals("image")) {
                                                mediaKind3 = WaTypes.MediaKind.IMAGE;
                                                mediaKind4 = mediaKind3;
                                            } else {
                                                mediaKind4 = null;
                                            }
                                            break;
                                        case 112202875:
                                            if (strM66372d10.equals("video")) {
                                                mediaKind3 = WaTypes.MediaKind.VIDEO;
                                                mediaKind4 = mediaKind3;
                                            } else {
                                                mediaKind4 = null;
                                            }
                                            break;
                                        case 112386354:
                                            if (strM66372d10.equals("voice")) {
                                                mediaKind3 = WaTypes.MediaKind.VOICE;
                                                mediaKind4 = mediaKind3;
                                            } else {
                                                mediaKind4 = null;
                                            }
                                            break;
                                        default:
                                            mediaKind4 = null;
                                            break;
                                    }
                                    String strM66372d11 = m66372d(jsonObjectM66374e, "messageId");
                                    if (chatTargetM66375f2 != null && mediaKind4 != null && !strM66372d11.isEmpty()) {
                                        events.onMediaPending(new WaTypes.MediaPending(this.f68996a, chatTargetM66375f2, strM66372d11, m66372d(jsonObjectM66374e, "senderJid"), mediaKind4, m66368b(jsonObjectM66374e, "fromMe")));
                                    }
                                } else {
                                    if (strM66372d.equals("receipt")) {
                                        String strM66372d12 = m66372d(jsonObjectM66374e, "chatJid");
                                        WaTypes.ChatTarget chatTargetM66375f3 = m66375f(strM66372d12);
                                        String strM66372d13 = m66372d(jsonObjectM66374e, "messageId");
                                        String strM66372d14 = m66372d(jsonObjectM66374e, "status");
                                        strM66372d14.getClass();
                                        switch (strM66372d14.hashCode()) {
                                            case -1281977283:
                                                if (strM66372d14.equals("failed")) {
                                                    deliveryStatus = WaTypes.DeliveryStatus.FAILED;
                                                } else {
                                                    deliveryStatus = null;
                                                }
                                                break;
                                            case -985752877:
                                                if (strM66372d14.equals("played")) {
                                                    deliveryStatus = WaTypes.DeliveryStatus.PLAYED;
                                                } else {
                                                    deliveryStatus = null;
                                                }
                                                break;
                                            case -242327420:
                                                if (strM66372d14.equals("delivered")) {
                                                    deliveryStatus = WaTypes.DeliveryStatus.DELIVERED;
                                                } else {
                                                    deliveryStatus = null;
                                                }
                                                break;
                                            case 3496342:
                                                if (strM66372d14.equals("read")) {
                                                    deliveryStatus = WaTypes.DeliveryStatus.READ;
                                                } else {
                                                    deliveryStatus = null;
                                                }
                                                break;
                                            case 3526552:
                                                if (strM66372d14.equals("sent")) {
                                                    deliveryStatus = WaTypes.DeliveryStatus.SENT;
                                                } else {
                                                    deliveryStatus = null;
                                                }
                                                break;
                                            default:
                                                deliveryStatus = null;
                                                break;
                                        }
                                        if (!strM66372d13.isEmpty() && deliveryStatus != null) {
                                            C12063B c12063bM66436b = this.f69000e.m66436b(strM66372d13, chatTargetM66375f3 == null ? null : chatTargetM66375f3.chatId);
                                            if (chatTargetM66375f3 == null && ((strM66372d12.isEmpty() || "s.whatsapp.net".equals(strM66372d12)) && "server-ack".equals(m66372d(jsonObjectM66374e, "receiptType")) && c12063bM66436b != null)) {
                                                chatTargetM66375f3 = m66375f(c12063bM66436b.f69025b);
                                            }
                                            WaTypes.ChatTarget chatTarget = chatTargetM66375f3;
                                            if (chatTarget == null) {
                                                return;
                                            }
                                            String strM66372d15 = m66372d(jsonObjectM66374e, "participantId");
                                            if (chatTarget.type == WaTypes.TargetType.GROUP && strM66372d15.isEmpty() && (deliveryStatus == WaTypes.DeliveryStatus.DELIVERED || deliveryStatus == WaTypes.DeliveryStatus.READ || deliveryStatus == WaTypes.DeliveryStatus.PLAYED)) {
                                                return;
                                            }
                                            if (c12063bM66436b == null || !chatTarget.chatId.equals(c12063bM66436b.f69025b)) {
                                                WaTypes.DeliveryStatus deliveryStatus3 = deliveryStatus;
                                                str = strM66372d13;
                                                deliveryStatus2 = deliveryStatus3;
                                            } else {
                                                ConcurrentHashMap concurrentHashMap = this.f69009n;
                                                String str7 = c12063bM66436b.f69024a;
                                                deliveryStatus2 = deliveryStatus;
                                                str = strM66372d13;
                                                concurrentHashMap.putIfAbsent(str7, new WaTypes.Receipt(this.f68996a, chatTarget, str7, strM66372d13, WaTypes.DeliveryStatus.ACCEPTED, System.currentTimeMillis()));
                                            }
                                            for (Map.Entry entry : this.f69009n.entrySet()) {
                                                WaTypes.Receipt receipt = (WaTypes.Receipt) entry.getValue();
                                                if (chatTarget.equals(receipt.target) && str.equals(receipt.remoteMessageId)) {
                                                    if (strM66372d15.isEmpty() && receipt.participantId.isEmpty() && m66364a(receipt.status, deliveryStatus2)) {
                                                        return;
                                                    }
                                                    if (!strM66372d15.isEmpty()) {
                                                        String str8 = ((String) entry.getKey()) + "\u0000" + strM66372d15;
                                                        WaTypes.DeliveryStatus deliveryStatus4 = (WaTypes.DeliveryStatus) this.f69010o.get(str8);
                                                        if (deliveryStatus4 != null && m66364a(deliveryStatus4, deliveryStatus2)) {
                                                            return;
                                                        } else {
                                                            this.f69010o.put(str8, deliveryStatus2);
                                                        }
                                                    }
                                                    long jM66369c4 = m66369c(jsonObjectM66374e, "timestamp") * 1000;
                                                    WaTypes.Receipt receipt2 = new WaTypes.Receipt(this.f68996a, chatTarget, receipt.clientMessageId, str, deliveryStatus2, jM66369c4 > 0 ? jM66369c4 : System.currentTimeMillis(), strM66372d15, m66372d(jsonObjectM66374e, "receiptType"), m66372d(jsonObjectM66374e, "failureReason"));
                                                    if (strM66372d15.isEmpty()) {
                                                        this.f69009n.replace((String) entry.getKey(), receipt, receipt2);
                                                    }
                                                    events.onReceipt(receipt2);
                                                    return;
                                                }
                                            }
                                        }
                                        return;
                                    }
                                    if (strM66372d.equals("passkey_request")) {
                                        String strM66372d16 = m66372d(jsonObjectM66374e, "requestJson");
                                        if (!strM66372d16.isEmpty() && strM66372d16.length() <= 65536) {
                                            events.onPasskeyRequest(strM66372d16);
                                        }
                                    } else if (strM66372d.equals("passkey_confirmation")) {
                                        String strM66372d17 = m66372d(jsonObjectM66374e, "code");
                                        if (!strM66372d17.isEmpty() && strM66372d17.length() <= 32) {
                                            events.onPasskeyConfirmation(strM66372d17, m66368b(jsonObjectM66374e, "skipHandoffUx"));
                                        }
                                    } else if (strM66372d.equals("passkey_error")) {
                                        events.onPasskeyError("E_PASSKEY_FLOW");
                                    } else if (strM66372d.equals("history_indexed")) {
                                        events.onSync(new WaTypes.SyncProgress(this.f68996a, Math.max(0, (int) m66369c(jsonObjectM66374e, "chats")), Math.max(0, (int) m66369c(jsonObjectM66374e, WatchTestConstant.DIR_CONTACTS)), Math.max(0, (int) m66369c(jsonObjectM66374e, "messages"))));
                                    } else {
                                        if (strM66372d.equals("overflow")) {
                                            waExceptionM66371d = new WaException(WaErrorCode.INTERNAL, "native event queue overflow");
                                        } else if (strM66372d.equals("diagnostic")) {
                                            String strM66372d18 = m66372d(jsonObjectM66374e, "code");
                                            if ("E_WA_QR_EXHAUSTED".equals(strM66372d18) || "E_WA_PAIR_ERROR".equals(strM66372d18)) {
                                                this.f69017v = 0L;
                                                events.onQrProgress(new WaTypes.QrProgress(this.f68996a, "E_WA_QR_EXHAUSTED".equals(strM66372d18) ? WaTypes.QrStatus.EXPIRED : WaTypes.QrStatus.FAILED, System.currentTimeMillis()));
                                            }
                                            waExceptionM66371d = m66371d(strM66372d18);
                                        }
                                        events.onError(waExceptionM66371d);
                                    }
                                }
                            }
                        }
                    } catch (WaException e11) {
                        this.f68979A = false;
                        if (this.f68999d != null && e11.code() == WaErrorCode.UNAUTHORIZED) {
                            m66395a("rejected", e11);
                            this.f69021z = null;
                            this.f69015t = false;
                            try {
                                C12094d0 c12094d5 = this.f68998c;
                                String str9 = this.f68996a.slotId;
                                c12094d5.getClass();
                                NativeWaPoc.nativeStop(str9);
                            } catch (LinkageError | RuntimeException unused2) {
                            }
                        } else if (e11.retryable()) {
                            this.f69018w = Math.max(3000L, e11.retryAfterMillis()) + System.currentTimeMillis();
                        } else if (e11.code() == WaErrorCode.NOT_LOGGED_IN) {
                            this.f69018w = System.currentTimeMillis() + 1000;
                        } else {
                            this.f69021z = null;
                        }
                        WhatsAppEngine.Events events2 = this.f69011p;
                        if (events2 != null) {
                            events2.onError(e11);
                        }
                    }
                } catch (LinkageError | RuntimeException e12) {
                    this.f68979A = false;
                    this.f69021z = null;
                    WhatsAppEngine.Events events3 = this.f69011p;
                    if (events3 != null) {
                        events3.onError(new WaException(WaErrorCode.INTERNAL, "native event polling failed", true, 1000L, e12));
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture markRead(WaTypes.ChatTarget chatTarget, String str) {
        return m66397b(chatTarget, str, "read", "");
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m66420n() {
        long jNanoTime = System.nanoTime();
        for (int i10 = 0; i10 < 32; i10++) {
            m66419m();
            if (!this.f68979A || System.nanoTime() - jNanoTime >= 100000000) {
                break;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m66421o() {
        long jNanoTime;
        long jNanoTime2;
        long jNanoTime3;
        long jNanoTime4;
        if (this.f68999d == null || this.f69012q || this.f69004i || !this.f69014s || !this.f69015t) {
            return;
        }
        try {
            jNanoTime = SystemClock.elapsedRealtime();
        } catch (LinkageError | RuntimeException unused) {
            jNanoTime = System.nanoTime() / 1000000;
        }
        if (jNanoTime < this.f69019x) {
            return;
        }
        long jNanoTime5 = System.nanoTime();
        this.f68986H = true;
        try {
            try {
                this.f68999d.renewIfDue(this.f68996a);
                m66395a("valid", (WaException) null);
                this.f69019x = 0L;
                this.f69020y = 0;
            } catch (WaException e10) {
                try {
                    if (e10.retryable()) {
                        int i10 = this.f69020y;
                        this.f69020y = i10 + 1;
                        long jMin = Math.min(60000L, 5000 << Math.min(4, i10));
                        try {
                            jNanoTime4 = SystemClock.elapsedRealtime();
                        } catch (LinkageError | RuntimeException unused2) {
                            jNanoTime4 = System.nanoTime() / 1000000;
                        }
                        this.f69019x = jNanoTime4 + Math.max(jMin, e10.retryAfterMillis());
                        this.f68999d.verifyCachedLease(this.f68996a);
                        this.f68985G = (System.nanoTime() - jNanoTime5) / 1000000;
                        this.f68986H = false;
                        return;
                    }
                    if (e10.code() != WaErrorCode.UNAUTHORIZED && e10.code() != WaErrorCode.ACCOUNT_MISMATCH) {
                        try {
                            jNanoTime3 = SystemClock.elapsedRealtime();
                        } catch (LinkageError | RuntimeException unused3) {
                            jNanoTime3 = System.nanoTime() / 1000000;
                        }
                        this.f69019x = jNanoTime3 + BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;
                        this.f68999d.verifyCachedLease(this.f68996a);
                        this.f68985G = (System.nanoTime() - jNanoTime5) / 1000000;
                        this.f68986H = false;
                        return;
                    }
                    synchronized (this) {
                        if (!this.f69012q && this.f69015t) {
                            m66395a("rejected", e10);
                            this.f69015t = false;
                            this.f69021z = null;
                            try {
                                C12094d0 c12094d0 = this.f68998c;
                                String str = this.f68996a.slotId;
                                c12094d0.getClass();
                                NativeWaPoc.nativeStop(str);
                            } catch (LinkageError | RuntimeException unused4) {
                            }
                        }
                        m66393a(e10);
                    }
                } catch (WaException unused5) {
                }
                this.f68985G = (System.nanoTime() - jNanoTime5) / 1000000;
                this.f68986H = false;
                throw th;
            } catch (LinkageError e11) {
                e = e11;
                Throwable th2 = e;
                try {
                    jNanoTime2 = SystemClock.elapsedRealtime();
                } catch (LinkageError | RuntimeException unused6) {
                    jNanoTime2 = System.nanoTime() / 1000000;
                }
                this.f69019x = jNanoTime2 + BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;
                m66393a(new WaException(WaErrorCode.INTERNAL, "authorization refresh failed", true, 1000L, th2));
            } catch (RuntimeException e12) {
                e = e12;
                Throwable th3 = e;
                jNanoTime2 = SystemClock.elapsedRealtime();
                this.f69019x = jNanoTime2 + BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;
                m66393a(new WaException(WaErrorCode.INTERNAL, "authorization refresh failed", true, 1000L, th3));
            }
            this.f68985G = (System.nanoTime() - jNanoTime5) / 1000000;
            this.f68986H = false;
        } catch (Throwable th4) {
            this.f68985G = (System.nanoTime() - jNanoTime5) / 1000000;
            this.f68986H = false;
            throw th4;
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final void prepareExit() {
        this.f69004i = true;
        this.f69003h.incrementAndGet();
        this.f69014s = false;
        m66401b();
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture profile() {
        return m66377a(new InterfaceC12086Z() { // from class: ck.a
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9908a.m66416j();
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture react(WaTypes.ChatTarget chatTarget, String str, String str2) {
        return m66397b(chatTarget, str, "react", str2);
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture relinkForInternalTest() {
        return m66377a(new InterfaceC12086Z() { // from class: ck.h
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9938a.m66417k();
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture restoreExistingSession() {
        WaFuture waFutureFailedFuture;
        synchronized (this.f68991M) {
            try {
                if (this.f69012q || this.f69004i) {
                    waFutureFailedFuture = WaFuture.failedFuture(new WaException(WaErrorCode.CLOSED, "engine is closed"));
                } else {
                    WaFuture waFuture = this.f68990L;
                    if (waFuture != null && !waFuture.isDone()) {
                        return this.f68990L.thenApply(new WaFuture.Mapper() { // from class: ck.i0
                            @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
                            public final Object apply(Object obj) {
                                return NativeDirectEngine.m66366b((WaExistingSessionSnapshot) obj);
                            }
                        });
                    }
                    this.f68998c.f69086b.set(false);
                    final WaFuture waFutureM66377a = m66377a(new InterfaceC12086Z() { // from class: ck.j0
                        @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
                        public final Object get() {
                            return this.f9949a.m66418l();
                        }
                    });
                    this.f68990L = waFutureM66377a;
                    waFutureM66377a.whenComplete(new WaFuture.Completion() { // from class: ck.k0
                        @Override // com.watchchat.whatsapp.sdk.WaFuture.Completion
                        public final void accept(Object obj, Throwable th2) {
                            this.f9956a.m66394a(waFutureM66377a, (WaExistingSessionSnapshot) obj, th2);
                        }
                    });
                    waFutureFailedFuture = waFutureM66377a.thenApply(new WaFuture.Mapper() { // from class: ck.b
                        @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
                        public final Object apply(Object obj) {
                            return NativeDirectEngine.m66356a((WaExistingSessionSnapshot) obj);
                        }
                    });
                }
                return waFutureFailedFuture;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture revoke(WaTypes.ChatTarget chatTarget, String str) {
        return m66397b(chatTarget, str, "revoke", "");
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture sendMedia(final WaTypes.ChatTarget chatTarget, WaTypes.MediaKind mediaKind, final WaTypes.MediaSource mediaSource, final String str, final String str2, String str3) {
        String str4;
        if (!str3.isEmpty()) {
            WaException waException = new WaException(WaErrorCode.NOT_READY, "quoted reply is not implemented");
            WaFuture waFuture = new WaFuture();
            waFuture.completeExceptionally(waException);
            return waFuture;
        }
        switch (AbstractC12085Y.f69063a[mediaKind.ordinal()]) {
            case 1:
                str4 = "image";
                break;
            case 2:
                str4 = "voice";
                break;
            case 3:
                str4 = AudioConfig.DIR_AUDIO;
                break;
            case 4:
                str4 = "video";
                break;
            case 5:
                str4 = "file";
                break;
            case 6:
                str4 = "sticker";
                break;
            default:
                str4 = null;
                break;
        }
        final String str5 = str4;
        if (str5 != null) {
            return m66377a(new InterfaceC12086Z() { // from class: ck.b0
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
                public final Object get() {
                    return this.f9911a.m66385a(str2, str5, mediaSource, chatTarget, str);
                }
            });
        }
        WaException waException2 = new WaException(WaErrorCode.NOT_READY, ("media kind " + mediaKind).concat(" is not implemented"));
        WaFuture waFuture2 = new WaFuture();
        waFuture2.completeExceptionally(waException2);
        return waFuture2;
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture sendText(final WaTypes.ChatTarget chatTarget, final String str, final String str2, final String str3) {
        String strM66425a;
        if (str3.isEmpty()) {
            strM66425a = C12064C.m66425a(chatTarget.chatId, TextBundle.TEXT_ENTRY, str);
        } else {
            strM66425a = C12064C.m66425a(chatTarget.chatId, "text-quote", str3 + "\n" + str);
        }
        final String str4 = strM66425a;
        return m66377a(new InterfaceC12086Z() { // from class: ck.j
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9943a.m66383a(chatTarget, str2, str4, str3, str);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final void setEventPolling(boolean z10) {
        this.f69014s = z10;
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final void setEvents(WhatsAppEngine.Events events) {
        this.f69011p = events;
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture startLogin() {
        final WaDiagnostics waDiagnostics = this.f69005j;
        if (waDiagnostics != null) {
            waDiagnostics.record(WaDiagnostics.Event.CONNECTION, this.f68996a, null, 0L, System.nanoTime(), false);
        }
        return m66377a(new InterfaceC12086Z() { // from class: ck.t
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9974a.m66379a(waDiagnostics);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WhatsAppEngine.Status status() {
        return this.f69012q ? WhatsAppEngine.Status.NOT_READY : WhatsAppEngine.Status.READY;
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine
    public final WaFuture submitPasskeyResponse(final String str) {
        if (str != null && !str.isEmpty() && str.length() <= 65536) {
            return m66377a(new InterfaceC12086Z() { // from class: ck.a0
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
                public final Object get() {
                    return this.f9909a.m66406c(str);
                }
            });
        }
        WaException waException = new WaException(WaErrorCode.INVALID_ARGUMENT, "Passkey assertion is missing or too large");
        WaFuture waFuture = new WaFuture();
        waFuture.completeExceptionally(waException);
        return waFuture;
    }

    public static WhatsAppEngine.Factory managedTrialFactory(Context context, DirectAuthorization directAuthorization) {
        return managedTrialFactory(context, directAuthorization, WaEnvironment.TEST);
    }

    public static WhatsAppEngine.Factory managedTrialFactory(Context context, DirectAuthorization directAuthorization, WaEnvironment waEnvironment, final WaDiagnostics waDiagnostics) {
        final WhatsAppEngine.Factory factoryManagedTrialFactory = managedTrialFactory(context, directAuthorization, waEnvironment);
        return new WhatsAppEngine.Factory() { // from class: ck.q
            @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Factory
            public final WhatsAppEngine create(WaTypes.AccountSlot accountSlot) {
                return NativeDirectEngine.m66360a(factoryManagedTrialFactory, waDiagnostics, accountSlot);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    public static WaTypes.ChatTarget m66375f(String str) {
        try {
            return new WaTypes.ChatTarget(str, str.endsWith("@g.us") ? WaTypes.TargetType.GROUP : WaTypes.TargetType.DIRECT);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static JsonObject m66374e(String str) {
        try {
            return JsonParser.parseString(str).getAsJsonObject();
        } catch (RuntimeException e10) {
            throw new WaException(WaErrorCode.INTERNAL, "invalid native response", false, 0L, e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m66373e(WaTypes.PageRequest pageRequest) {
        WaErrorCode waErrorCode;
        String str;
        if (pageRequest.limit <= 100) {
            try {
                int i10 = pageRequest.cursor.isEmpty() ? 0 : Integer.parseInt(pageRequest.cursor);
                if (i10 < 0 || i10 > 10000) {
                    throw new NumberFormatException();
                }
                return i10;
            } catch (NumberFormatException unused) {
                waErrorCode = WaErrorCode.INVALID_ARGUMENT;
                str = "invalid page cursor";
            }
        } else {
            waErrorCode = WaErrorCode.INVALID_ARGUMENT;
            str = "native page limit is 100";
        }
        C0315s1.m1252a(waErrorCode, str);
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final Void m66411e() {
        C12094d0 c12094d0 = this.f68998c;
        String str = this.f68996a.slotId;
        c12094d0.getClass();
        m66370d(m66374e(NativeWaPoc.nativePasskeyConfirm(str)));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m66367b(Boolean bool) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m66368b(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        return (jsonElement == null || jsonElement.isJsonNull() || !jsonElement.getAsBoolean()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final void m66401b() {
        boolean z10;
        synchronized (this.f68991M) {
            try {
                WaFuture waFuture = this.f68990L;
                z10 = (waFuture == null || waFuture.isDone()) ? false : true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            try {
                C12094d0 c12094d0 = this.f68998c;
                String str = this.f68996a.slotId;
                c12094d0.f69086b.set(true);
                NativeWaPoc.nativeCancelExistingSessionRestore(str);
            } catch (LinkageError | RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ WaExistingSessionSnapshot m66366b(WaExistingSessionSnapshot waExistingSessionSnapshot) {
        return waExistingSessionSnapshot;
    }

    /* JADX INFO: renamed from: b */
    public final WaTypes.Page m66400b(WaTypes.PageRequest pageRequest) {
        int iM66373e = m66373e(pageRequest);
        C12094d0 c12094d0 = this.f68998c;
        String str = this.f68996a.slotId;
        int i10 = pageRequest.limit;
        c12094d0.getClass();
        JsonArray jsonArrayM66355a = m66355a(m66370d(m66374e(NativeWaPoc.nativeListContacts(str, i10, iM66373e))), WatchTestConstant.DIR_CONTACTS);
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArrayM66355a.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = it.next().getAsJsonObject();
            if (m66365a(m66372d(asJsonObject, "jid"))) {
                arrayList.add(m66398b(asJsonObject));
            }
        }
        return new WaTypes.Page(arrayList, m66362a(iM66373e, pageRequest.limit, jsonArrayM66355a.size()));
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m66402b(WaException waException) {
        WhatsAppEngine.Events events = this.f69011p;
        if (this.f69012q || events == null) {
            return;
        }
        events.onError(waException);
    }

    /* JADX INFO: renamed from: b */
    public final WaTypes.Contact m66399b(String str) {
        C12094d0 c12094d0 = this.f68998c;
        String str2 = this.f68996a.slotId;
        c12094d0.getClass();
        JsonElement jsonElement = m66370d(m66374e(NativeWaPoc.nativeLookupContact(str2, str))).get("contact");
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            return m66398b(jsonElement.getAsJsonObject());
        }
        C0315s1.m1252a(WaErrorCode.NOT_FOUND, "contact is not available");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final WaFuture m66397b(final WaTypes.ChatTarget chatTarget, final String str, final String str2, final String str3) {
        return m66377a(new InterfaceC12086Z() { // from class: ck.n
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9963a.m66389a(chatTarget, str, str2, str3);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WaTypes.Capabilities m66404c() {
        return new WaTypes.Capabilities(this.f68996a, true, true, true, true, true, true, EnumSet.of(WaTypes.MediaKind.IMAGE, WaTypes.MediaKind.VOICE, WaTypes.MediaKind.AUDIO, WaTypes.MediaKind.VIDEO, WaTypes.MediaKind.FILE, WaTypes.MediaKind.STICKER), true, true, true, true, true, true);
    }

    /* JADX INFO: renamed from: c */
    public final WaExistingSessionSnapshot m66403c(JsonObject jsonObject) {
        m66370d(jsonObject);
        if (m66369c(jsonObject, "schema") == 2 && m66369c(jsonObject, "observationSequence") > 0 && m66369c(jsonObject, "nativeGeneration") >= 0) {
            try {
                return new WaExistingSessionSnapshot(this.f68996a, WaExistingSessionSnapshot.State.valueOf(m66372d(jsonObject, LocationConst.HDYawConst.KEY_HD_YAW_STATE)), m66368b(jsonObject, "strictNoPairing"), m66369c(jsonObject, "nativeGeneration"), m66369c(jsonObject, "observationSequence"));
            } catch (IllegalArgumentException unused) {
            }
        }
        C0315s1.m1252a(WaErrorCode.NOT_READY, "E_EXISTING_SESSION_RESPONSE");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Void m66406c(String str) {
        C12094d0 c12094d0 = this.f68998c;
        String str2 = this.f68996a.slotId;
        c12094d0.getClass();
        m66370d(m66374e(NativeWaPoc.nativePasskeyResponse(str2, str)));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static long m66369c(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            try {
                if (!jsonElement.isJsonNull()) {
                    return jsonElement.getAsLong();
                }
            } catch (RuntimeException unused) {
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m66407c(WaExistingSessionSnapshot waExistingSessionSnapshot) {
        try {
            if (!this.f69012q && !this.f69004i) {
                long j10 = waExistingSessionSnapshot.observationSequence;
                if (j10 <= this.f68989K) {
                    return;
                }
                this.f68989K = j10;
                WaExistingSessionSnapshot waExistingSessionSnapshot2 = this.f68988J;
                this.f68988J = waExistingSessionSnapshot;
                WhatsAppEngine.Events events = this.f69011p;
                if (events != null && (waExistingSessionSnapshot2 == null || waExistingSessionSnapshot2.state != waExistingSessionSnapshot.state || waExistingSessionSnapshot2.strictNoPairing != waExistingSessionSnapshot.strictNoPairing || waExistingSessionSnapshot2.nativeGeneration != waExistingSessionSnapshot.nativeGeneration)) {
                    events.onExistingSession(waExistingSessionSnapshot);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final WaTypes.Page m66408d(WaTypes.PageRequest pageRequest) {
        int iM66373e = m66373e(pageRequest);
        C12094d0 c12094d0 = this.f68998c;
        String str = this.f68996a.slotId;
        int i10 = pageRequest.limit;
        c12094d0.getClass();
        JsonArray jsonArrayM66355a = m66355a(m66370d(m66374e(NativeWaPoc.nativeListLinkedDevices(str, i10, iM66373e))), "devices");
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArrayM66355a.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = it.next().getAsJsonObject();
            String strM66372d = m66372d(asJsonObject, "jid");
            if (strM66372d.matches("[1-9][0-9]*(?::[0-9]+)?@(s\\.whatsapp\\.net|lid)")) {
                arrayList.add(new WaTypes.LinkedDevice(this.f68996a, strM66372d, m66368b(asJsonObject, "current")));
            }
        }
        return new WaTypes.Page(arrayList, m66362a(iM66373e, pageRequest.limit, jsonArrayM66355a.size()));
    }

    /* JADX INFO: renamed from: d */
    public final void m66409d() {
        synchronized (this) {
            try {
                try {
                    if (this.f69015t || this.f68995Q) {
                        C12094d0 c12094d0 = this.f68998c;
                        String str = this.f68996a.slotId;
                        c12094d0.getClass();
                        NativeWaPoc.nativeStop(str);
                    }
                } catch (LinkageError | RuntimeException unused) {
                } catch (Throwable th2) {
                    this.f69001f.run();
                    throw th2;
                }
                this.f69001f.run();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static JsonObject m66370d(JsonObject jsonObject) {
        if (m66368b(jsonObject, "ok")) {
            return jsonObject;
        }
        throw m66371d(m66372d(jsonObject, "code"));
    }

    /* JADX INFO: renamed from: d */
    public static String m66372d(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        return (jsonElement == null || jsonElement.isJsonNull()) ? "" : jsonElement.getAsString();
    }

    /* JADX INFO: renamed from: a */
    public final WaTypes.Receipt m66382a(WaTypes.ChatTarget chatTarget, String str, String str2) {
        WaErrorCode waErrorCode;
        String str3;
        C12063B c12063bM66435b = this.f69000e.m66435b(str);
        if (c12063bM66435b == null) {
            return null;
        }
        if (!chatTarget.chatId.equals(c12063bM66435b.f69025b)) {
            waErrorCode = WaErrorCode.INVALID_TARGET;
            str3 = "client message ID was already used for another target";
        } else if (!str2.equals(c12063bM66435b.f69026c)) {
            waErrorCode = WaErrorCode.INVALID_ARGUMENT;
            str3 = "client message ID was already used for different content";
        } else {
            if (c12063bM66435b.m66422a()) {
                WaTypes.Receipt receipt = (WaTypes.Receipt) this.f69009n.get(str);
                if (receipt != null) {
                    return receipt;
                }
                WaTypes.Receipt receipt2 = new WaTypes.Receipt(this.f68996a, chatTarget, str, c12063bM66435b.f69027d, WaTypes.DeliveryStatus.ACCEPTED, System.currentTimeMillis());
                this.f69009n.put(str, receipt2);
                return receipt2;
            }
            waErrorCode = WaErrorCode.SEND_OUTCOME_UNKNOWN;
            str3 = "prior send outcome is unknown; do not retry with this client message ID";
        }
        C0315s1.m1252a(waErrorCode, str3);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static JsonArray m66355a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null && jsonElement.isJsonArray()) {
            return jsonElement.getAsJsonArray();
        }
        C0315s1.m1252a(WaErrorCode.INTERNAL, "native response missing ".concat(str));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66391a() {
        if (this.f69013r) {
            return;
        }
        this.f69013r = true;
        this.f69007l.scheduleWithFixedDelay(new Runnable() { // from class: ck.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f9924a.m66420n();
            }
        }, 0L, 500L, TimeUnit.MILLISECONDS);
        if (this.f68999d != null) {
            this.f69008m.scheduleWithFixedDelay(new Runnable() { // from class: ck.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9925a.m66421o();
                }
            }, 1L, 1L, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66392a(JsonObject jsonObject) {
        if (!m66368b(jsonObject, "connected")) {
            C0315s1.m1252a(WaErrorCode.NOT_LOGGED_IN, "WhatsApp account is not authenticated");
            return;
        }
        String strM66372d = m66372d(jsonObject, "accountId");
        String strM66372d2 = m66372d(jsonObject, "storageOwnerId");
        if (!strM66372d.matches("[1-9][0-9]*@(s\\.whatsapp\\.net|lid)") || strM66372d2.isEmpty()) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "verified WhatsApp storage owner is not available");
            return;
        }
        if (this.f69016u != null && !this.f69016u.equals(strM66372d2)) {
            this.f69009n.clear();
            this.f69010o.clear();
        }
        this.f69000e.m66432a(strM66372d2);
        this.f69016u = strM66372d2;
    }

    /* JADX INFO: renamed from: a */
    public final void m66393a(final WaException waException) {
        try {
            this.f69007l.execute(new Runnable() { // from class: ck.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9958a.m66402b(waException);
                }
            });
        } catch (RuntimeException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static WaExitResult m66357a(JsonObject jsonObject, WaErrorCode waErrorCode) {
        return new WaExitResult(waErrorCode == null ? WaExitResult.Phase.COMPLETE : WaExitResult.Phase.PENDING, WaExitResult.Phase.NOT_REQUESTED, m66368b(jsonObject, "remoteUnlinkConfirmed") ? WaExitResult.Phase.COMPLETE : WaExitResult.Phase.UNCONFIRMED, waErrorCode, null, m66368b(jsonObject, "remoteUnlinkAttempted"));
    }

    /* JADX INFO: renamed from: a */
    public static WhatsAppEngine.Factory m66358a(Context context, final DirectAuthorization directAuthorization, final WaEnvironment waEnvironment) {
        final Context applicationContext = context.getApplicationContext();
        return new WhatsAppEngine.Factory() { // from class: ck.d
            @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Factory
            public final WhatsAppEngine create(WaTypes.AccountSlot accountSlot) {
                return NativeDirectEngine.m66359a(applicationContext, waEnvironment, directAuthorization, accountSlot);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66365a(String str) {
        return (m66375f(str) == null || str.endsWith("@g.us")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final WaTypes.Page m66380a(WaTypes.PageRequest pageRequest) {
        int iM66373e = m66373e(pageRequest);
        C12094d0 c12094d0 = this.f68998c;
        String str = this.f68996a.slotId;
        int i10 = pageRequest.limit;
        c12094d0.getClass();
        JsonArray jsonArrayM66355a = m66355a(m66370d(m66374e(NativeWaPoc.nativeListConversations(str, i10, iM66373e))), "conversations");
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArrayM66355a.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = it.next().getAsJsonObject();
            WaTypes.ChatTarget chatTargetM66375f = m66375f(m66372d(asJsonObject, "jid"));
            if (chatTargetM66375f != null) {
                arrayList.add(new WaTypes.Chat(this.f68996a, chatTargetM66375f, m66372d(asJsonObject, "name"), m66372d(asJsonObject, "preview"), 0, Math.max(0L, m66369c(asJsonObject, "lastAt") * 1000)));
            }
        }
        return new WaTypes.Page(arrayList, m66362a(iM66373e, pageRequest.limit, jsonArrayM66355a.size()));
    }

    /* JADX INFO: renamed from: a */
    public final String m66388a(boolean z10) {
        WaErrorCode waErrorCode;
        String str;
        C12094d0 c12094d0 = this.f68998c;
        String str2 = this.f68996a.slotId;
        c12094d0.getClass();
        if (m66368b(m66370d(m66374e(NativeWaPoc.nativeStatus(str2))), "connected")) {
            C12094d0 c12094d1 = this.f68998c;
            String str3 = this.f68996a.slotId;
            c12094d1.getClass();
            String strM66372d = m66372d(m66370d(m66374e(NativeWaPoc.nativeContactQr(str3, z10 ? 1 : 0))), "url");
            if (strM66372d.matches("https://wa\\.me/qr/[A-Za-z0-9_-]{1,128}")) {
                return strM66372d;
            }
            waErrorCode = WaErrorCode.INTERNAL;
            str = "WhatsApp did not return a valid contact QR URL";
        } else {
            waErrorCode = WaErrorCode.NOT_LOGGED_IN;
            str = "account is not logged in";
        }
        C0315s1.m1252a(waErrorCode, str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final Void m66390a(WaTypes.MediaRef mediaRef, OutputStream outputStream) {
        if (this.f68996a.equals(mediaRef.slot)) {
            String str = mediaRef.mediaId;
            try {
                C12094d0 c12094d0 = this.f68998c;
                String str2 = this.f68996a.slotId;
                c12094d0.getClass();
                m66392a(m66370d(m66374e(NativeWaPoc.nativeStatus(str2))));
                File canonicalFile = new File(this.f68997b, "watchchat-wa-native-poc/" + this.f68996a.slotId + ".media-v2").getCanonicalFile();
                File canonicalFile2 = new File(str).getCanonicalFile();
                if (canonicalFile.equals(canonicalFile2.getParentFile()) && canonicalFile2.getName().matches("[0-9a-f]{32}\\.[a-z0-9]{2,8}") && canonicalFile2.isFile() && canonicalFile2.length() > 0 && canonicalFile2.length() <= 26214400) {
                    C12094d0 c12094d1 = this.f68998c;
                    String str3 = this.f68996a.slotId;
                    String str4 = mediaRef.target.chatId;
                    String str5 = mediaRef.messageId;
                    String str6 = mediaRef.mediaId;
                    c12094d1.getClass();
                    JsonObject jsonObjectM66370d = m66370d(m66374e(NativeWaPoc.nativeMessageAction(str3, str4, str5, "verifyMedia", str6)));
                    if (!mediaRef.target.chatId.equals(m66372d(jsonObjectM66370d, "chatJid")) || !mediaRef.messageId.equals(m66372d(jsonObjectM66370d, "messageId")) || !"verifyMedia".equals(m66372d(jsonObjectM66370d, C11902a.f67838w)) || !m66368b(jsonObjectM66370d, "authorized")) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "native media verification returned a different target");
                        return null;
                    }
                    try {
                        FileInputStream fileInputStream = new FileInputStream(canonicalFile2);
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i10 = fileInputStream.read(bArr);
                                if (i10 == -1) {
                                    fileInputStream.close();
                                    return null;
                                }
                                outputStream.write(bArr, 0, i10);
                                throw new WaException(WaErrorCode.NOT_FOUND, "media is not available", false, 0L, e);
                            }
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (IOException e10) {
                        throw new WaException(WaErrorCode.NOT_FOUND, "media is not available", false, 0L, e10);
                    }
                }
                throw new WaException(WaErrorCode.NOT_FOUND, "media is outside this SDK store");
            } catch (IOException e11) {
                throw new WaException(WaErrorCode.NOT_FOUND, "media is not available", false, 0L, e11);
            }
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "media belongs to another slot");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m66363a(DirectAuthorization directAuthorization, WaTypes.AccountSlot accountSlot, C12090b0 c12090b0) {
        try {
            directAuthorization.unbindNative(accountSlot, c12090b0);
            HashMap map = f68978R;
            synchronized (map) {
                try {
                    if (map.get(accountSlot.slotId) == accountSlot) {
                        map.remove(accountSlot.slotId);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            synchronized (f68978R) {
                try {
                    if (f68978R.get(accountSlot.slotId) == accountSlot) {
                        f68978R.remove(accountSlot.slotId);
                    }
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WhatsAppEngine m66359a(Context context, WaEnvironment waEnvironment, final DirectAuthorization directAuthorization, final WaTypes.AccountSlot accountSlot) {
        try {
            Class.forName("com.watchchat.whatsapp.sdk.poc.NativeWaPoc", true, NativeDirectEngine.class.getClassLoader());
            final C12090b0 c12090b0 = new C12090b0(context, waEnvironment, directAuthorization, accountSlot);
            HashMap map = f68978R;
            synchronized (map) {
                if (map.containsKey(accountSlot.slotId)) {
                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "native account slot is already owned by another engine");
                }
                map.put(accountSlot.slotId, accountSlot);
            }
            Runnable runnable = new Runnable() { // from class: ck.f0
                @Override // java.lang.Runnable
                public final void run() {
                    NativeDirectEngine.m66363a(directAuthorization, accountSlot, c12090b0);
                }
            };
            try {
                directAuthorization.bindNative(accountSlot, c12090b0);
                return new NativeDirectEngine(accountSlot, AbstractC12096e0.m66512a(context, waEnvironment).getAbsolutePath(), new C12094d0(context, waEnvironment), directAuthorization, runnable);
            } catch (LinkageError | RuntimeException e10) {
                runnable.run();
                throw e10;
            }
        } catch (ClassNotFoundException | LinkageError e11) {
            throw new WaException(WaErrorCode.NOT_READY, "Android native WhatsApp engine is unavailable", false, 0L, e11);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public final WaTypes.Page m66381a(WaTypes.PageRequest pageRequest, WaTypes.ChatTarget chatTarget) {
        WaTypes.MediaKind mediaKind;
        WaTypes.MediaKind mediaKind2;
        int i10;
        WaTypes.MediaRef mediaRef;
        WaTypes.MessageType messageType;
        WaTypes.MessageType messageType2;
        WaTypes.DeliveryStatus deliveryStatus;
        WaTypes.DeliveryStatus deliveryStatus2;
        int i11;
        WaTypes.MessageType messageType3;
        NativeDirectEngine nativeDirectEngine = this;
        WaTypes.ChatTarget chatTarget2 = chatTarget;
        int iM66373e = m66373e(pageRequest);
        C12094d0 c12094d0 = nativeDirectEngine.f68998c;
        String str = nativeDirectEngine.f68996a.slotId;
        String str2 = chatTarget2.chatId;
        int i12 = pageRequest.limit;
        c12094d0.getClass();
        JsonObject jsonObjectM66370d = m66370d(m66374e(NativeWaPoc.nativeListHistory(str, str2, i12, iM66373e)));
        if (!chatTarget2.chatId.equals(m66372d(jsonObjectM66370d, "chatJid"))) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "history target changed");
            return null;
        }
        JsonArray jsonArrayM66355a = m66355a(jsonObjectM66370d, "messages");
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArrayM66355a.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = it.next().getAsJsonObject();
            String strM66372d = m66372d(asJsonObject, "id");
            if (!strM66372d.isEmpty()) {
                String strM66372d2 = m66372d(asJsonObject, "mediaKind");
                strM66372d2.getClass();
                switch (strM66372d2) {
                    case "sticker":
                        mediaKind = WaTypes.MediaKind.STICKER;
                        break;
                    case "file":
                        mediaKind = WaTypes.MediaKind.FILE;
                        break;
                    case "audio":
                        mediaKind = WaTypes.MediaKind.AUDIO;
                        break;
                    case "image":
                        mediaKind = WaTypes.MediaKind.IMAGE;
                        break;
                    case "video":
                        mediaKind = WaTypes.MediaKind.VIDEO;
                        break;
                    case "voice":
                        mediaKind = WaTypes.MediaKind.VOICE;
                        break;
                    default:
                        mediaKind = null;
                        break;
                }
                String strM66372d3 = m66372d(asJsonObject, "mediaPath");
                if (mediaKind == null || strM66372d3.isEmpty()) {
                    mediaKind2 = mediaKind;
                    i10 = 1;
                    mediaRef = null;
                } else {
                    mediaKind2 = mediaKind;
                    i10 = 1;
                    mediaRef = new WaTypes.MediaRef(nativeDirectEngine.f68996a, chatTarget2, strM66372d, strM66372d3, mediaKind2, m66372d(asJsonObject, "mediaMime").isEmpty() ? "application/octet-stream" : m66372d(asJsonObject, "mediaMime"), m66372d(asJsonObject, "mediaName"), -1L);
                }
                if (mediaKind2 == null) {
                    String strM66372d4 = m66372d(asJsonObject, "richKind");
                    strM66372d4.getClass();
                    switch (strM66372d4.hashCode()) {
                        case -867509719:
                            i11 = !strM66372d4.equals("reaction") ? -1 : 0;
                            break;
                        case 3446719:
                            i11 = !strM66372d4.equals("poll") ? -1 : i10;
                            break;
                        case 951526432:
                            i11 = !strM66372d4.equals("contact") ? -1 : 2;
                            break;
                        case 1901043637:
                            i11 = !strM66372d4.equals("location") ? -1 : 3;
                            break;
                        default:
                            i11 = -1;
                            break;
                    }
                    switch (i11) {
                        case 0:
                            messageType3 = WaTypes.MessageType.REACTION;
                            break;
                        case 1:
                            messageType3 = WaTypes.MessageType.POLL;
                            break;
                        case 2:
                            messageType3 = WaTypes.MessageType.CONTACT;
                            break;
                        case 3:
                            messageType3 = WaTypes.MessageType.LOCATION;
                            break;
                        default:
                            messageType3 = WaTypes.MessageType.TEXT;
                            break;
                    }
                    messageType2 = messageType3;
                } else {
                    int i13 = AbstractC12085Y.f69063a[mediaKind2.ordinal()];
                    if (i13 == i10) {
                        messageType = WaTypes.MessageType.IMAGE;
                    } else if (i13 == 2) {
                        messageType = WaTypes.MessageType.VOICE;
                    } else if (i13 == 3) {
                        messageType = WaTypes.MessageType.AUDIO;
                    } else if (i13 != 4) {
                        messageType = i13 != 6 ? WaTypes.MessageType.FILE : WaTypes.MessageType.STICKER;
                    } else {
                        messageType = WaTypes.MessageType.VIDEO;
                    }
                    messageType2 = messageType;
                }
                long jMax = Math.max(1L, m66369c(asJsonObject, "timestamp") * 1000);
                ArrayList arrayList2 = new ArrayList();
                JsonElement jsonElement = asJsonObject.get("receipts");
                if (jsonElement != null && !jsonElement.isJsonNull()) {
                    if (!jsonElement.isJsonArray()) {
                        C0315s1.m1252a(WaErrorCode.INTERNAL, "native history receipts are malformed");
                        return null;
                    }
                    Iterator<JsonElement> it2 = jsonElement.getAsJsonArray().iterator();
                    while (it2.hasNext()) {
                        JsonElement next = it2.next();
                        if (next.isJsonObject()) {
                            JsonObject asJsonObject2 = next.getAsJsonObject();
                            String strM66372d5 = m66372d(asJsonObject2, "status");
                            strM66372d5.getClass();
                            switch (strM66372d5) {
                                case "failed":
                                    deliveryStatus = WaTypes.DeliveryStatus.FAILED;
                                    deliveryStatus2 = deliveryStatus;
                                    break;
                                case "played":
                                    deliveryStatus = WaTypes.DeliveryStatus.PLAYED;
                                    deliveryStatus2 = deliveryStatus;
                                    break;
                                case "delivered":
                                    deliveryStatus = WaTypes.DeliveryStatus.DELIVERED;
                                    deliveryStatus2 = deliveryStatus;
                                    break;
                                case "read":
                                    deliveryStatus = WaTypes.DeliveryStatus.READ;
                                    deliveryStatus2 = deliveryStatus;
                                    break;
                                case "sent":
                                    deliveryStatus = WaTypes.DeliveryStatus.SENT;
                                    deliveryStatus2 = deliveryStatus;
                                    break;
                                default:
                                    deliveryStatus2 = null;
                                    break;
                            }
                            if (deliveryStatus2 != null) {
                                arrayList2.add(new WaTypes.MessageReceipt(deliveryStatus2, Math.max(0L, m66369c(asJsonObject2, "timestamp")) * 1000, m66372d(asJsonObject2, "participantId"), m66372d(asJsonObject2, "receiptType"), m66372d(asJsonObject2, "failureReason")));
                                messageType2 = messageType2;
                                it2 = it2;
                                jMax = jMax;
                            }
                        }
                    }
                }
                long j10 = jMax;
                WaTypes.MessageType messageType4 = messageType2;
                WaTypes.AccountSlot accountSlot = nativeDirectEngine.f68996a;
                String strM66372d6 = m66372d(asJsonObject, "sender");
                WaTypes.Direction direction = m66368b(asJsonObject, "fromMe") ? WaTypes.Direction.OUTBOUND : WaTypes.Direction.INBOUND;
                String strM66372d7 = m66372d(asJsonObject, TextBundle.TEXT_ENTRY);
                JsonElement jsonElement2 = asJsonObject.get("richDetails");
                ArrayList arrayList3 = arrayList;
                arrayList3.add(new WaTypes.Message(accountSlot, strM66372d, chatTarget, strM66372d6, messageType4, direction, strM66372d7, "", mediaRef, j10, (jsonElement2 == null || !jsonElement2.isJsonObject()) ? "{}" : jsonElement2.toString(), m66372d(asJsonObject, "senderName"), arrayList2));
                chatTarget2 = chatTarget;
                arrayList = arrayList3;
                iM66373e = iM66373e;
                nativeDirectEngine = this;
            }
        }
        return new WaTypes.Page(arrayList, m66362a(iM66373e, pageRequest.limit, jsonArrayM66355a.size()));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Boolean m66361a(WaExitResult waExitResult) {
        WaExitResult.Phase phase = waExitResult.localCleanup;
        WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
        if (phase == phase2) {
            return Boolean.valueOf(waExitResult.thirdPartyLogout == phase2);
        }
        WaErrorCode waErrorCode = waExitResult.localError;
        if (waErrorCode == null) {
            waErrorCode = WaErrorCode.LOCAL_CLEANUP_INCOMPLETE;
        }
        throw new WaException(waErrorCode, "account cleanup is pending");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WhatsAppEngine m66360a(WhatsAppEngine.Factory factory, WaDiagnostics waDiagnostics, WaTypes.AccountSlot accountSlot) {
        NativeDirectEngine nativeDirectEngine = (NativeDirectEngine) factory.create(accountSlot);
        nativeDirectEngine.f69005j = waDiagnostics;
        return nativeDirectEngine;
    }

    /* JADX INFO: renamed from: a */
    public final Void m66389a(WaTypes.ChatTarget chatTarget, String str, String str2, String str3) {
        C12094d0 c12094d0 = this.f68998c;
        String str4 = this.f68996a.slotId;
        String str5 = chatTarget.chatId;
        c12094d0.getClass();
        JsonObject jsonObjectM66370d = m66370d(m66374e(NativeWaPoc.nativeMessageAction(str4, str5, str, str2, str3)));
        if (chatTarget.chatId.equals(m66372d(jsonObjectM66370d, "chatJid")) && str2.equals(m66372d(jsonObjectM66370d, C11902a.f67838w))) {
            return null;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "native message action returned a different target");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66394a(WaFuture waFuture, WaExistingSessionSnapshot waExistingSessionSnapshot, Throwable th2) {
        synchronized (this.f68991M) {
            try {
                if (this.f68990L == waFuture) {
                    this.f68990L = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m66386a(WaTypes.ChatTarget chatTarget, String str, byte[] bArr, String str2, String str3, String str4, int i10) {
        C12094d0 c12094d0 = this.f68998c;
        String str5 = this.f68996a.slotId;
        String str6 = chatTarget.chatId;
        c12094d0.getClass();
        return NativeWaPoc.nativeSendMedia(str5, str6, str, bArr, str2, str3, str4, i10);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WaExistingSessionSnapshot m66356a(WaExistingSessionSnapshot waExistingSessionSnapshot) {
        return waExistingSessionSnapshot;
    }

    /* JADX INFO: renamed from: a */
    public final String m66387a(String str, WaTypes.ChatTarget chatTarget, String str2) {
        boolean zIsEmpty = str.isEmpty();
        C12094d0 c12094d0 = this.f68998c;
        if (zIsEmpty) {
            String str3 = this.f68996a.slotId;
            String str4 = chatTarget.chatId;
            c12094d0.getClass();
            return NativeWaPoc.nativeSendText(str3, str4, str2);
        }
        String str5 = this.f68996a.slotId;
        String str6 = chatTarget.chatId;
        c12094d0.getClass();
        return NativeWaPoc.nativeSendTextQuoted(str5, str6, str2, str);
    }

    /* JADX INFO: renamed from: a */
    public final WaTypes.Receipt m66383a(final WaTypes.ChatTarget chatTarget, String str, String str2, final String str3, final String str4) throws Throwable {
        InterfaceC12086Z interfaceC12086Z = new InterfaceC12086Z() { // from class: ck.x
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12086Z
            public final Object get() {
                return this.f9983a.m66387a(str3, chatTarget, str4);
            }
        };
        synchronized (this) {
            try {
                C12094d0 c12094d0 = this.f68998c;
                String str5 = this.f68996a.slotId;
                c12094d0.getClass();
                m66392a(m66370d(m66374e(NativeWaPoc.nativeStatus(str5))));
                WaTypes.Receipt receiptM66382a = m66382a(chatTarget, str, str2);
                if (receiptM66382a != null) {
                    return receiptM66382a;
                }
                this.f69000e.m66433a(str, chatTarget.chatId, str2);
                try {
                    return m66384a(str, chatTarget, str, str2, m66376a(str, chatTarget.chatId, str2, interfaceC12086Z));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final WaTypes.LoginSnapshot m66379a(WaDiagnostics waDiagnostics) {
        this.f69018w = 0L;
        C12094d0 c12094d0 = this.f68998c;
        String str = this.f68996a.slotId;
        m66370d(m66374e(NativeWaPoc.nativeStart(str, this.f68997b, c12094d0.f69085a.m66541g(str))));
        AbstractC12068G.m66439a(this.f68996a, "platform_start", "succeeded");
        this.f68987I = false;
        this.f68988J = null;
        this.f69015t = true;
        m66391a();
        if (waDiagnostics != null) {
            waDiagnostics.record(WaDiagnostics.Event.CONNECTION, this.f68996a, null, 0L, System.nanoTime(), false);
        }
        C12094d0 c12094d1 = this.f68998c;
        String str2 = this.f68996a.slotId;
        c12094d1.getClass();
        return m66410e(m66370d(m66374e(NativeWaPoc.nativeStatus(str2))));
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6 A[PHI: r0 r5
      0x00a6: PHI (r0v14 com.watchchat.whatsapp.sdk.WaDiagnostics) = (r0v11 com.watchchat.whatsapp.sdk.WaDiagnostics), (r0v18 com.watchchat.whatsapp.sdk.WaDiagnostics) binds: [B:58:0x00a4, B:41:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r5v8 java.lang.Throwable) = (r5v7 java.lang.Throwable), (r5v0 java.lang.Throwable) binds: [B:58:0x00a4, B:41:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66396a(boolean z10, long j10, WaFuture waFuture, boolean z11, InterfaceC12086Z interfaceC12086Z) throws Throwable {
        WaDiagnostics waDiagnostics;
        WaDiagnostics.Event event;
        Throwable th2;
        WaDiagnostics waDiagnostics2;
        WaDiagnostics.Event event2;
        if (this.f69012q || (!z10 && (this.f69004i || j10 != this.f69003h.get()))) {
            waFuture.completeExceptionally(new WaException(WaErrorCode.CLOSED, "engine is closed"));
            return;
        }
        long jNanoTime = System.nanoTime();
        Throwable waException = null;
        if (z11) {
            try {
                DirectAuthorization directAuthorization = this.f68999d;
                if (directAuthorization != null) {
                    directAuthorization.verify(this.f68996a);
                }
            } catch (LinkageError e10) {
                e = e10;
                waException = e;
                try {
                    if (waException instanceof LinkageError) {
                        try {
                            th2 = waException;
                            try {
                                waException = new WaException(WaErrorCode.NOT_READY, "native engine unavailable", false, 0L, th2);
                            } catch (Throwable th3) {
                                th = th3;
                                waException = th2;
                                waDiagnostics = this.f69005j;
                                if (waDiagnostics != null) {
                                    if (z10) {
                                        event = WaDiagnostics.Event.LOCAL_LOGOUT;
                                    } else {
                                        event = WaDiagnostics.Event.NATIVE_CALL;
                                    }
                                    waDiagnostics.record(event, this.f68996a, waException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, z10);
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            waDiagnostics = this.f69005j;
                            if (waDiagnostics != null) {
                                if (z10) {
                                    event = WaDiagnostics.Event.LOCAL_LOGOUT;
                                } else {
                                    event = WaDiagnostics.Event.NATIVE_CALL;
                                }
                                waDiagnostics.record(event, this.f68996a, waException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, z10);
                            }
                            throw th;
                        }
                    } else {
                        th2 = waException;
                    }
                    waFuture.completeExceptionally(waException);
                    waDiagnostics2 = this.f69005j;
                    if (waDiagnostics2 != null) {
                        waException = th2;
                        if (z10) {
                            event2 = WaDiagnostics.Event.LOCAL_LOGOUT;
                        }
                        WaDiagnostics.Event event3 = event2;
                        waDiagnostics2.record(event3, this.f68996a, waException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, z10);
                    }
                    return;
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (RuntimeException e11) {
                e = e11;
                waException = e;
                if (waException instanceof LinkageError) {
                    th2 = waException;
                    waException = new WaException(WaErrorCode.NOT_READY, "native engine unavailable", false, 0L, th2);
                } else {
                    th2 = waException;
                }
                waFuture.completeExceptionally(waException);
                waDiagnostics2 = this.f69005j;
                if (waDiagnostics2 != null) {
                    waException = th2;
                    if (z10) {
                        event2 = WaDiagnostics.Event.LOCAL_LOGOUT;
                    }
                    WaDiagnostics.Event event4 = event2;
                    waDiagnostics2.record(event4, this.f68996a, waException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, z10);
                }
                return;
            } catch (Throwable th6) {
                th = th6;
                waDiagnostics = this.f69005j;
                if (waDiagnostics != null) {
                    if (z10) {
                        event = WaDiagnostics.Event.LOCAL_LOGOUT;
                    } else {
                        event = WaDiagnostics.Event.NATIVE_CALL;
                    }
                    waDiagnostics.record(event, this.f68996a, waException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, z10);
                }
                throw th;
            }
        }
        if (!z10 && (this.f69004i || j10 != this.f69003h.get())) {
            throw new WaException(WaErrorCode.CLOSED, "account is exiting");
        }
        Object obj = interfaceC12086Z.get();
        if (!z10 && (this.f69004i || j10 != this.f69003h.get())) {
            throw new WaException(WaErrorCode.CLOSED, "account exited during request");
        }
        waFuture.complete(obj);
        waDiagnostics2 = this.f69005j;
        if (waDiagnostics2 != null) {
            if (z10) {
                event2 = WaDiagnostics.Event.LOCAL_LOGOUT;
            } else {
                event2 = WaDiagnostics.Event.NATIVE_CALL;
            }
            WaDiagnostics.Event event5 = event2;
            waDiagnostics2.record(event5, this.f68996a, waException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66362a(int i10, int i11, int i12) {
        int i13;
        return (i12 != i11 || (i13 = i10 + i12) > 10000) ? "" : Integer.toString(i13);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:4:0x0003, B:6:0x000b, B:10:0x0010, B:12:0x001a, B:13:0x0020, B:19:0x0036, B:22:0x003c, B:23:0x004b, B:15:0x0026), top: B:26:0x0003 }] */
    /* JADX INFO: renamed from: a */
    public final void m66395a(String str, WaException waException) {
        WaTypes.AccountSlot accountSlot;
        String str2;
        String str3;
        WaDiagnostics waDiagnostics;
        synchronized (this.f68993O) {
            try {
                if (!str.equals(this.f68992N)) {
                    this.f68992N = str;
                    if ("valid".equals(str)) {
                        accountSlot = this.f68996a;
                        str2 = "native_authorized";
                        str3 = "succeeded";
                    } else if (waException != null) {
                        accountSlot = this.f68996a;
                        str2 = "native_authorized";
                        str3 = waException.retryable() ? "pending" : "failed";
                    } else {
                        waDiagnostics = this.f69005j;
                        if (waDiagnostics != null) {
                            if (waException != null) {
                                waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, this.f68996a, waException, 0L, System.nanoTime(), false);
                            }
                            waDiagnostics.recordPump(eventPumpSnapshot());
                        }
                    }
                    AbstractC12068G.m66439a(accountSlot, str2, str3);
                    waDiagnostics = this.f69005j;
                    if (waDiagnostics != null) {
                        if (waException != null) {
                            waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, this.f68996a, waException, 0L, System.nanoTime(), false);
                        }
                        waDiagnostics.recordPump(eventPumpSnapshot());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final WaTypes.Receipt m66384a(String str, WaTypes.ChatTarget chatTarget, String str2, String str3, JsonObject jsonObject) {
        String strM66372d = m66372d(jsonObject, "messageId");
        if (!strM66372d.isEmpty() && chatTarget.chatId.equals(m66372d(jsonObject, "to"))) {
            C12064C c12064c = this.f69000e;
            String str4 = chatTarget.chatId;
            synchronized (c12064c) {
                try {
                    if (c12064c.f69030c != null) {
                        if (!strM66372d.isEmpty()) {
                            C12063B c12063b = new C12063B(str, str4, str3, strM66372d);
                            c12064c.m66431a(c12064c.m66429a(str, ".accepted"), c12063b);
                            HashMap map = c12064c.f69031d;
                            if (map != null) {
                                List arrayList = (List) map.get(strM66372d);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    map.put(strM66372d, arrayList);
                                }
                                arrayList.add(c12063b);
                            }
                            if (c12064c.m66429a(str, ".pending").delete()) {
                                try {
                                    C12064C.m66428c(c12064c.f69028a);
                                } catch (IOException e10) {
                                    throw C12064C.m66423a(e10);
                                }
                            }
                        } else {
                            throw new WaException(WaErrorCode.SEND_OUTCOME_UNKNOWN, "native send returned no remote message ID");
                        }
                    } else {
                        throw new WaException(WaErrorCode.NOT_LOGGED_IN, "verified WhatsApp account is required for send journal access");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            WaTypes.Receipt receipt = new WaTypes.Receipt(this.f68996a, chatTarget, str2, strM66372d, WaTypes.DeliveryStatus.ACCEPTED, System.currentTimeMillis());
            this.f69009n.put(str, receipt);
            return receipt;
        }
        C0315s1.m1252a(WaErrorCode.SEND_OUTCOME_UNKNOWN, "native send response cannot establish the remote outcome");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66376a(String str, String str2, String str3, InterfaceC12086Z interfaceC12086Z) {
        try {
            return m66370d(m66374e((String) interfaceC12086Z.get()));
        } catch (WaException e10) {
            if (e10.code() != WaErrorCode.INVALID_TARGET && e10.code() != WaErrorCode.UNSUPPORTED_MEDIA && e10.code() != WaErrorCode.MEDIA_TOO_LARGE) {
                throw new WaException(WaErrorCode.SEND_OUTCOME_UNKNOWN, "send outcome cannot be established; inspect the recipient before retrying", false, 0L, e10);
            }
            C12064C c12064c = this.f69000e;
            synchronized (c12064c) {
                C12063B c12063bM66435b = c12064c.m66435b(str);
                File fileM66429a = c12064c.m66429a(str, ".pending");
                if (c12063bM66435b == null || c12063bM66435b.m66422a() || !str2.equals(c12063bM66435b.f69025b) || !str3.equals(c12063bM66435b.f69026c) || !fileM66429a.delete()) {
                    throw C12064C.m66423a((IOException) null);
                }
                try {
                    C12064C.m66428c(c12064c.f69028a);
                    throw e10;
                } catch (IOException e11) {
                    throw C12064C.m66423a(e11);
                }
            }
        } catch (LinkageError e12) {
            e = e12;
            throw new WaException(WaErrorCode.SEND_OUTCOME_UNKNOWN, "send outcome cannot be established; inspect the recipient before retrying", false, 0L, e);
        } catch (RuntimeException e13) {
            e = e13;
            throw new WaException(WaErrorCode.SEND_OUTCOME_UNKNOWN, "send outcome cannot be established; inspect the recipient before retrying", false, 0L, e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66364a(WaTypes.DeliveryStatus deliveryStatus, WaTypes.DeliveryStatus deliveryStatus2) {
        if (deliveryStatus == deliveryStatus2) {
            return true;
        }
        WaTypes.DeliveryStatus deliveryStatus3 = WaTypes.DeliveryStatus.FAILED;
        if (deliveryStatus2 == deliveryStatus3) {
            return deliveryStatus == WaTypes.DeliveryStatus.DELIVERED || deliveryStatus == WaTypes.DeliveryStatus.READ || deliveryStatus == WaTypes.DeliveryStatus.PLAYED;
        }
        return deliveryStatus != deliveryStatus3 && deliveryStatus.ordinal() >= deliveryStatus2.ordinal();
    }

    /* JADX INFO: renamed from: a */
    public final WaFuture m66377a(InterfaceC12086Z interfaceC12086Z) {
        return m66378a(interfaceC12086Z, true, false);
    }

    /* JADX INFO: renamed from: a */
    public final WaFuture m66378a(final InterfaceC12086Z interfaceC12086Z, final boolean z10, final boolean z11) {
        if (this.f69012q || (this.f69004i && !z11)) {
            WaException waException = new WaException(WaErrorCode.CLOSED, "engine is closed");
            WaFuture waFuture = new WaFuture();
            waFuture.completeExceptionally(waException);
            return waFuture;
        }
        final long j10 = this.f69003h.get();
        final WaFuture waFuture2 = new WaFuture();
        try {
            this.f69006k.execute(new Runnable() { // from class: ck.k
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f9950a.m66396a(z11, j10, waFuture2, z10, interfaceC12086Z);
                }
            });
            return waFuture2;
        } catch (RuntimeException unused) {
            waFuture2.completeExceptionally(new WaException(WaErrorCode.CLOSED, "engine is closed"));
            return waFuture2;
        }
    }
}
