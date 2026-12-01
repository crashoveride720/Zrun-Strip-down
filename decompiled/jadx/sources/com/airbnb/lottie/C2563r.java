package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p509o7.C16695c;
import p509o7.C16699g;
import p614rp.C18219e0;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18262y0;
import p623s7.C18415g;
import p636t7.C18735w;
import p652u7.AbstractC18971c;
import p676v7.C19220e;
import p676v7.C19239x;

/* JADX INFO: renamed from: com.airbnb.lottie.r */
/* JADX INFO: loaded from: classes.dex */
public class C2563r {

    /* JADX INFO: renamed from: a */
    public static final Map<String, C2566s0<C2547j>> f12095a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final Set<InterfaceC2568t0> f12096b = new HashSet();

    /* JADX INFO: renamed from: c */
    public static final byte[] f12097c = {CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 3, 4};

    /* JADX INFO: renamed from: d */
    public static final byte[] f12098d = {BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_PAY_AUTH_STATUS, 8};

    /* JADX INFO: renamed from: A */
    public static C2562q0<C2547j> m10872A(Context context, int i10, String str) {
        C2547j c2547jM83571b = str == null ? null : C16699g.m83569c().m83571b(str);
        if (c2547jM83571b != null) {
            return new C2562q0<>(c2547jM83571b);
        }
        try {
            InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(C18219e0.m88570m(context.getResources().openRawResource(i10)));
            if (m10880I(interfaceC18235lM88561d).booleanValue()) {
                return m10875D(context, new ZipInputStream(interfaceC18235lM88561d.mo88662u1()), str);
            }
            if (!m10878G(interfaceC18235lM88561d).booleanValue()) {
                return m10903t(AbstractC18971c.m92172Z(interfaceC18235lM88561d), str);
            }
            try {
                return m10901r(new GZIPInputStream(interfaceC18235lM88561d.mo88662u1()), str);
            } catch (IOException e10) {
                return new C2562q0<>((Throwable) e10);
            }
        } catch (Resources.NotFoundException e11) {
            return new C2562q0<>((Throwable) e11);
        }
    }

    /* JADX INFO: renamed from: B */
    public static C2566s0<C2547j> m10873B(Context context, String str) {
        return m10874C(context, str, "url_" + str);
    }

    /* JADX INFO: renamed from: C */
    public static C2566s0<C2547j> m10874C(final Context context, final String str, final String str2) {
        return m10891h(str2, new Callable() { // from class: com.airbnb.lottie.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2563r.m10885b(context, str, str2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: D */
    public static C2562q0<C2547j> m10875D(Context context, ZipInputStream zipInputStream, String str) {
        return m10876E(context, zipInputStream, str, true);
    }

    /* JADX INFO: renamed from: E */
    public static C2562q0<C2547j> m10876E(Context context, ZipInputStream zipInputStream, String str, boolean z10) {
        try {
            return m10877F(context, zipInputStream, str);
        } finally {
            if (z10) {
                C19239x.m92869c(zipInputStream);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x014b A[Catch: IOException -> 0x02ad, TryCatch #4 {IOException -> 0x02ad, blocks: (B:7:0x0019, B:9:0x001f, B:12:0x0028, B:14:0x0034, B:75:0x017b, B:15:0x0039, B:17:0x0045, B:18:0x004a, B:20:0x0056, B:21:0x006f, B:24:0x0079, B:26:0x0081, B:28:0x0089, B:31:0x0093, B:33:0x009b, B:36:0x00a4, B:37:0x00a9, B:39:0x00bb, B:41:0x00dc, B:70:0x0141, B:72:0x014b, B:73:0x0168, B:69:0x0120, B:74:0x016c, B:5:0x000f, B:42:0x00e5, B:53:0x0106, B:68:0x011f, B:67:0x011c, B:64:0x0117, B:43:0x00ea, B:52:0x0103, B:63:0x0116, B:62:0x0113), top: B:131:0x000f, inners: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x014b, please report this as an issue */
    /* JADX INFO: renamed from: F */
    public static C2562q0<C2547j> m10877F(Context context, ZipInputStream zipInputStream, String str) {
        C2547j c2547jM83571b;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c2547jM83571b = null;
        } else {
            try {
                c2547jM83571b = C16699g.m83569c().m83571b(str);
            } catch (IOException e10) {
                return new C2562q0<>((Throwable) e10);
            }
        }
        if (c2547jM83571b != null) {
            return new C2562q0<>(c2547jM83571b);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C2547j c2547jM10871b = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                c2547jM10871b = m10905v(AbstractC18971c.m92172Z(C18219e0.m88561d(C18219e0.m88570m(zipInputStream))), null, false).m10871b();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split(WatchConstant.FAT_FS_ROOT);
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split(WatchConstant.FAT_FS_ROOT);
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new C2562q0<>((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i10 = zipInputStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i10);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (Throwable th6) {
                    C19220e.m92799d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th6);
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        C19220e.m92798c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile);
                    nextEntry = zipInputStream.getNextEntry();
                }
                Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                if (!file.delete()) {
                    C19220e.m92798c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile2);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c2547jM10871b == null) {
            return new C2562q0<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            C2552l0 c2552l0M10894k = m10894k(c2547jM10871b, (String) entry.getKey());
            if (c2552l0M10894k != null) {
                c2552l0M10894k.m10864g(C19239x.m92879m((Bitmap) entry.getValue(), c2552l0M10894k.m10863f(), c2552l0M10894k.m10861d()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z10 = false;
            for (C16695c c16695c : c2547jM10871b.m10839g().values()) {
                if (c16695c.m83552a().equals(entry2.getKey())) {
                    c16695c.m83556e((Typeface) entry2.getValue());
                    z10 = true;
                }
            }
            if (!z10) {
                C19220e.m92798c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator<Map.Entry<String, C2552l0>> it = c2547jM10871b.m10842j().entrySet().iterator();
            while (it.hasNext()) {
                C2552l0 value = it.next().getValue();
                if (value == null) {
                    return null;
                }
                String strM10860c = value.m10860c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strM10860c.startsWith("data:") && strM10860c.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strM10860c.substring(strM10860c.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            value.m10864g(C19239x.m92879m(bitmapDecodeByteArray, value.m10863f(), value.m10861d()));
                        }
                    } catch (IllegalArgumentException e11) {
                        C19220e.m92799d("data URL did not have correct base64 format.", e11);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C16699g.m83569c().m83572d(str, c2547jM10871b);
        }
        return new C2562q0<>(c2547jM10871b);
    }

    /* JADX INFO: renamed from: G */
    public static Boolean m10878G(InterfaceC18235l interfaceC18235l) {
        return m10881J(interfaceC18235l, f12098d);
    }

    /* JADX INFO: renamed from: H */
    public static boolean m10879H(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: I */
    public static Boolean m10880I(InterfaceC18235l interfaceC18235l) {
        return m10881J(interfaceC18235l, f12097c);
    }

    /* JADX INFO: renamed from: J */
    public static Boolean m10881J(InterfaceC18235l interfaceC18235l, byte[] bArr) {
        try {
            InterfaceC18235l interfaceC18235lPeek = interfaceC18235l.peek();
            for (byte b10 : bArr) {
                if (interfaceC18235lPeek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            interfaceC18235lPeek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            C19220e.m92797b("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m10882K(boolean z10) {
        ArrayList arrayList = new ArrayList(f12096b);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((InterfaceC2568t0) arrayList.get(i10)).m10922a(z10);
        }
    }

    /* JADX INFO: renamed from: L */
    public static String m10883L(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder("rawRes");
        sb2.append(m10879H(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m10884a(String str, AtomicBoolean atomicBoolean, Throwable th2) {
        Map<String, C2566s0<C2547j>> map = f12095a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m10882K(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2562q0 m10885b(Context context, String str, String str2) {
        C2562q0<C2547j> c2562q0M89361c = C2537e.m10730j(context).m89361c(context, str, str2);
        if (str2 != null && c2562q0M89361c.m10871b() != null) {
            C16699g.m83569c().m83572d(str2, c2562q0M89361c.m10871b());
        }
        return c2562q0M89361c;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C2562q0 m10886c(WeakReference weakReference, Context context, int i10, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m10872A(context, i10, str);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m10890g(String str, AtomicBoolean atomicBoolean, C2547j c2547j) {
        Map<String, C2566s0<C2547j>> map = f12095a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m10882K(true);
        }
    }

    /* JADX INFO: renamed from: h */
    public static C2566s0<C2547j> m10891h(final String str, Callable<C2562q0<C2547j>> callable, Runnable runnable) {
        C2547j c2547jM83571b = str == null ? null : C16699g.m83569c().m83571b(str);
        C2566s0<C2547j> c2566s0 = c2547jM83571b != null ? new C2566s0<>(c2547jM83571b) : null;
        if (str != null) {
            Map<String, C2566s0<C2547j>> map = f12095a;
            if (map.containsKey(str)) {
                c2566s0 = map.get(str);
            }
        }
        if (c2566s0 != null) {
            if (runnable != null) {
                runnable.run();
            }
            return c2566s0;
        }
        C2566s0<C2547j> c2566s1 = new C2566s0<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c2566s1.m10913d(new InterfaceC2554m0() { // from class: com.airbnb.lottie.o
                @Override // com.airbnb.lottie.InterfaceC2554m0
                public final void onResult(Object obj) {
                    C2563r.m10890g(str, atomicBoolean, (C2547j) obj);
                }
            });
            c2566s1.m10912c(new InterfaceC2554m0() { // from class: com.airbnb.lottie.p
                @Override // com.airbnb.lottie.InterfaceC2554m0
                public final void onResult(Object obj) {
                    C2563r.m10884a(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, C2566s0<C2547j>> map2 = f12095a;
                map2.put(str, c2566s1);
                if (map2.size() == 1) {
                    m10882K(false);
                }
            }
        }
        return c2566s1;
    }

    /* JADX INFO: renamed from: i */
    public static void m10892i(Context context) {
        m10893j(context, true);
    }

    /* JADX INFO: renamed from: j */
    public static void m10893j(Context context, boolean z10) {
        C18415g c18415gM10729i;
        f12095a.clear();
        C16699g.m83569c().m83570a();
        if (!z10 || (c18415gM10729i = C2537e.m10729i(context)) == null) {
            return;
        }
        c18415gM10729i.m89353a();
    }

    /* JADX INFO: renamed from: k */
    public static C2552l0 m10894k(C2547j c2547j, String str) {
        for (C2552l0 c2552l0 : c2547j.m10842j().values()) {
            if (c2552l0.m10860c().equals(str)) {
                return c2552l0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static C2566s0<C2547j> m10895l(Context context, String str) {
        return m10896m(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: m */
    public static C2566s0<C2547j> m10896m(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m10891h(str2, new Callable() { // from class: com.airbnb.lottie.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2563r.m10898o(applicationContext, str, str2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: n */
    public static C2562q0<C2547j> m10897n(Context context, String str) {
        return m10898o(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: o */
    public static C2562q0<C2547j> m10898o(Context context, String str, String str2) {
        C2547j c2547jM83571b = str2 == null ? null : C16699g.m83569c().m83571b(str2);
        if (c2547jM83571b != null) {
            return new C2562q0<>(c2547jM83571b);
        }
        try {
            return m10899p(context, context.getAssets().open(str), str2);
        } catch (IOException e10) {
            return new C2562q0<>((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public static C2562q0<C2547j> m10899p(Context context, InputStream inputStream, String str) {
        C2547j c2547jM83571b = str == null ? null : C16699g.m83569c().m83571b(str);
        if (c2547jM83571b != null) {
            return new C2562q0<>(c2547jM83571b);
        }
        try {
            InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(C18219e0.m88570m(inputStream));
            if (m10880I(interfaceC18235lM88561d).booleanValue()) {
                return m10875D(context, new ZipInputStream(interfaceC18235lM88561d.mo88662u1()), str);
            }
            return m10878G(interfaceC18235lM88561d).booleanValue() ? m10901r(new GZIPInputStream(interfaceC18235lM88561d.mo88662u1()), str) : m10903t(AbstractC18971c.m92172Z(interfaceC18235lM88561d), str);
        } catch (IOException e10) {
            return new C2562q0<>((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: q */
    public static C2566s0<C2547j> m10900q(final InputStream inputStream, final String str) {
        return m10891h(str, new Callable() { // from class: com.airbnb.lottie.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2563r.m10901r(inputStream, str);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.m
            @Override // java.lang.Runnable
            public final void run() {
                C19239x.m92869c(inputStream);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static C2562q0<C2547j> m10901r(InputStream inputStream, String str) {
        return m10902s(inputStream, str, true);
    }

    /* JADX INFO: renamed from: s */
    public static C2562q0<C2547j> m10902s(InputStream inputStream, String str, boolean z10) {
        return m10906w(C18219e0.m88570m(inputStream), str, z10);
    }

    /* JADX INFO: renamed from: t */
    public static C2562q0<C2547j> m10903t(AbstractC18971c abstractC18971c, String str) {
        return m10904u(abstractC18971c, str, true);
    }

    /* JADX INFO: renamed from: u */
    public static C2562q0<C2547j> m10904u(AbstractC18971c abstractC18971c, String str, boolean z10) {
        return m10905v(abstractC18971c, str, z10);
    }

    /* JADX INFO: renamed from: v */
    public static C2562q0<C2547j> m10905v(AbstractC18971c abstractC18971c, String str, boolean z10) {
        try {
            C2547j c2547jM83571b = str == null ? null : C16699g.m83569c().m83571b(str);
            if (c2547jM83571b != null) {
                return new C2562q0<>(c2547jM83571b);
            }
            C2547j c2547jM90862a = C18735w.m90862a(abstractC18971c);
            if (str != null) {
                C16699g.m83569c().m83572d(str, c2547jM90862a);
            }
            return new C2562q0<>(c2547jM90862a);
        } catch (Exception e10) {
            return new C2562q0<>((Throwable) e10);
        } finally {
            if (z10) {
                C19239x.m92869c(abstractC18971c);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static C2562q0<C2547j> m10906w(InterfaceC18262y0 interfaceC18262y0, String str, boolean z10) {
        return m10905v(AbstractC18971c.m92172Z(C18219e0.m88561d(interfaceC18262y0)), str, z10);
    }

    /* JADX INFO: renamed from: x */
    public static C2566s0<C2547j> m10907x(Context context, int i10) {
        return m10908y(context, i10, m10883L(context, i10));
    }

    /* JADX INFO: renamed from: y */
    public static C2566s0<C2547j> m10908y(Context context, final int i10, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m10891h(str, new Callable() { // from class: com.airbnb.lottie.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2563r.m10886c(weakReference, applicationContext, i10, str);
            }
        }, null);
    }

    /* JADX INFO: renamed from: z */
    public static C2562q0<C2547j> m10909z(Context context, int i10) {
        return m10872A(context, i10, m10883L(context, i10));
    }
}
