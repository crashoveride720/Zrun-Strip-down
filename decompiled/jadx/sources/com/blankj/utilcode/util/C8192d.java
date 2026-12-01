package com.blankj.utilcode.util;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import p614rp.C18229i;
import p743y0.C20374l;

/* JADX INFO: renamed from: com.blankj.utilcode.util.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8192d {

    /* JADX INFO: renamed from: e */
    public static SimpleDateFormat f39652e;

    /* JADX INFO: renamed from: a */
    public static final char[] f39648a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* JADX INFO: renamed from: b */
    public static final String f39649b = System.getProperty("file.separator");

    /* JADX INFO: renamed from: c */
    public static final String f39650c = System.getProperty("line.separator");

    /* JADX INFO: renamed from: d */
    public static final d f39651d = new d(null);

    /* JADX INFO: renamed from: f */
    public static final ExecutorService f39653f = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: g */
    public static final C20374l<Class, f> f39654g = new C20374l<>();

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f39655a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ j f39656b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f39657c;

        public a(int i10, j jVar, String str) {
            this.f39655a = i10;
            this.f39656b = jVar;
            this.f39657c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C8192d.m43410x(this.f39655a, this.f39656b.f39678a, this.f39656b.f39680c + this.f39657c);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$b */
    public class b implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return C8192d.m43406t(str);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ File f39658a;

        public c(File file) {
            this.f39658a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f39658a.delete()) {
                return;
            }
            Log.e("LogUtils", "delete " + this.f39658a + " failed!");
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$e */
    public interface e {
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$f */
    public static abstract class f<T> {
        /* JADX INFO: renamed from: a */
        public abstract String m43442a(T t10);
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$g */
    public static final class g {
        /* JADX INFO: renamed from: a */
        public static String m43443a(Object obj) {
            if (obj instanceof Object[]) {
                return Arrays.deepToString((Object[]) obj);
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            C18229i.m88596a("Array has incompatible type: ", obj.getClass());
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static String m43444b(Bundle bundle) {
            Iterator<String> it = bundle.keySet().iterator();
            if (!it.hasNext()) {
                return "Bundle {}";
            }
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Bundle { ");
            while (true) {
                String next = it.next();
                Object obj = bundle.get(next);
                sb2.append(next);
                sb2.append('=');
                if (obj instanceof Bundle) {
                    sb2.append(obj == bundle ? "(this Bundle)" : m43444b((Bundle) obj));
                } else {
                    sb2.append(C8192d.m43398l(obj));
                }
                if (!it.hasNext()) {
                    sb2.append(" }");
                    return sb2.toString();
                }
                sb2.append(", ");
            }
        }

        /* JADX INFO: renamed from: c */
        public static void m43445c(ClipData clipData, StringBuilder sb2) {
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null) {
                sb2.append("ClipData.Item {}");
                return;
            }
            sb2.append("ClipData.Item { ");
            String htmlText = itemAt.getHtmlText();
            if (htmlText != null) {
                sb2.append("H:");
                sb2.append(htmlText);
                sb2.append("}");
                return;
            }
            CharSequence text = itemAt.getText();
            if (text != null) {
                sb2.append("T:");
                sb2.append(text);
                sb2.append("}");
                return;
            }
            Uri uri = itemAt.getUri();
            if (uri != null) {
                sb2.append("U:");
                sb2.append(uri);
                sb2.append("}");
                return;
            }
            Intent intent = itemAt.getIntent();
            if (intent == null) {
                sb2.append("NULL");
                sb2.append("}");
            } else {
                sb2.append("I:");
                sb2.append(m43447e(intent));
                sb2.append("}");
            }
        }

        /* JADX INFO: renamed from: d */
        public static String m43446d(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("indent", "yes");
                transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                transformerNewTransformer.transform(streamSource, streamResult);
                return streamResult.getWriter().toString().replaceFirst(">", ">" + C8192d.f39650c);
            } catch (Exception e10) {
                e10.printStackTrace();
                return str;
            }
        }

        /* JADX INFO: renamed from: e */
        public static String m43447e(Intent intent) {
            boolean z10;
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Intent { ");
            String action = intent.getAction();
            boolean z11 = false;
            boolean z12 = true;
            if (action != null) {
                sb2.append("act=");
                sb2.append(action);
                z10 = false;
            } else {
                z10 = true;
            }
            Set<String> categories = intent.getCategories();
            if (categories != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("cat=[");
                for (String str : categories) {
                    if (!z12) {
                        sb2.append(',');
                    }
                    sb2.append(str);
                    z12 = false;
                }
                sb2.append("]");
                z10 = false;
            }
            Uri data = intent.getData();
            if (data != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("dat=");
                sb2.append(data);
                z10 = false;
            }
            String type = intent.getType();
            if (type != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("typ=");
                sb2.append(type);
                z10 = false;
            }
            int flags = intent.getFlags();
            if (flags != 0) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("flg=0x");
                sb2.append(Integer.toHexString(flags));
                z10 = false;
            }
            String str2 = intent.getPackage();
            if (str2 != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("pkg=");
                sb2.append(str2);
                z10 = false;
            }
            ComponentName component = intent.getComponent();
            if (component != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("cmp=");
                sb2.append(component.flattenToShortString());
                z10 = false;
            }
            Rect sourceBounds = intent.getSourceBounds();
            if (sourceBounds != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("bnds=");
                sb2.append(sourceBounds.toShortString());
                z10 = false;
            }
            ClipData clipData = intent.getClipData();
            if (clipData != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                m43445c(clipData, sb2);
                z10 = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("extras={");
                sb2.append(m43444b(extras));
                sb2.append('}');
            } else {
                z11 = z10;
            }
            Intent selector = intent.getSelector();
            if (selector != null) {
                if (!z11) {
                    sb2.append(' ');
                }
                sb2.append("sel={");
                sb2.append(selector == intent ? "(this Intent)" : m43447e(selector));
                sb2.append("}");
            }
            sb2.append(" }");
            return sb2.toString();
        }

        /* JADX INFO: renamed from: f */
        public static String m43448f(Object obj) {
            if (obj instanceof CharSequence) {
                return C8198j.m43517g(obj.toString());
            }
            try {
                return C8198j.m43524n().toJson(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* JADX INFO: renamed from: g */
        public static String m43449g(Object obj) {
            return m43450h(obj, -1);
        }

        /* JADX INFO: renamed from: h */
        public static String m43450h(Object obj, int i10) {
            if (obj.getClass().isArray()) {
                return m43443a(obj);
            }
            if (obj instanceof Throwable) {
                return C8198j.m43523m((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return m43444b((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return m43447e((Intent) obj);
            }
            if (i10 == 32) {
                return m43448f(obj);
            }
            return i10 == 48 ? m43446d(obj.toString()) : obj.toString();
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$h */
    public interface h {
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$i */
    public interface i {
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$j */
    public static final class j {

        /* JADX INFO: renamed from: a */
        public String f39678a;

        /* JADX INFO: renamed from: b */
        public String[] f39679b;

        /* JADX INFO: renamed from: c */
        public String f39680c;

        public j(String str, String[] strArr, String str2) {
            this.f39678a = str;
            this.f39679b = strArr;
            this.f39680c = str2;
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m43380A(int i10, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f39651d.m43435t()) {
                    str2 = "│ " + str2;
                }
                m43408v(i10, str, str2);
            }
            if (f39651d.m43435t()) {
                m43408v(i10, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m43381B(int i10, String str, String str2) {
        int length = str2.length();
        int i11 = length / FeatureCodes.BASIC_FILTER;
        if (i11 <= 0) {
            m43383D(i10, str, str2);
            return;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i13 + FeatureCodes.BASIC_FILTER;
            m43383D(i10, str, str2.substring(i13, i14));
            i12++;
            i13 = i14;
        }
        if (i13 != length) {
            m43383D(i10, str, str2.substring(i13, length));
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m43382C(int i10, String str, String str2) {
        int length = str2.length();
        d dVar = f39651d;
        boolean zM43435t = dVar.m43435t();
        int i11 = FeatureCodes.BASIC_FILTER;
        int i12 = zM43435t ? (length - 113) / FeatureCodes.BASIC_FILTER : length / FeatureCodes.BASIC_FILTER;
        if (i12 <= 0) {
            m43408v(i10, str, str2);
            return;
        }
        int i13 = 1;
        if (!dVar.m43435t()) {
            m43408v(i10, str, str2.substring(0, FeatureCodes.BASIC_FILTER));
            while (i13 < i12) {
                StringBuilder sb2 = new StringBuilder(" ");
                sb2.append(f39650c);
                int i14 = i11 + FeatureCodes.BASIC_FILTER;
                sb2.append(str2.substring(i11, i14));
                m43408v(i10, str, sb2.toString());
                i13++;
                i11 = i14;
            }
            if (i11 != length) {
                m43408v(i10, str, " " + f39650c + str2.substring(i11, length));
                return;
            }
            return;
        }
        m43408v(i10, str, str2.substring(0, FeatureCodes.BASIC_FILTER) + f39650c + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        while (i13 < i12) {
            StringBuilder sb3 = new StringBuilder(" ");
            String str3 = f39650c;
            sb3.append(str3);
            sb3.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb3.append(str3);
            sb3.append("│ ");
            int i15 = i11 + FeatureCodes.BASIC_FILTER;
            sb3.append(str2.substring(i11, i15));
            sb3.append(str3);
            sb3.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            m43408v(i10, str, sb3.toString());
            i13++;
            i11 = i15;
        }
        if (i11 != length - 113) {
            StringBuilder sb4 = new StringBuilder(" ");
            String str4 = f39650c;
            sb4.append(str4);
            sb4.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb4.append(str4);
            sb4.append("│ ");
            sb4.append(str2.substring(i11, length));
            m43408v(i10, str, sb4.toString());
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m43383D(int i10, String str, String str2) {
        if (!f39651d.m43435t()) {
            m43408v(i10, str, str2);
            return;
        }
        for (String str3 : str2.split(f39650c)) {
            m43408v(i10, str, "│ " + str3);
        }
    }

    /* JADX INFO: renamed from: E */
    public static String m43384E(int i10, Object... objArr) {
        String string;
        if (objArr != null) {
            if (objArr.length == 1) {
                string = m43397k(i10, objArr[0]);
            } else {
                StringBuilder sb2 = new StringBuilder();
                int length = objArr.length;
                for (int i11 = 0; i11 < length; i11++) {
                    Object obj = objArr[i11];
                    sb2.append("args[");
                    sb2.append(i11);
                    sb2.append("] = ");
                    sb2.append(m43398l(obj));
                    sb2.append(f39650c);
                }
                string = sb2.toString();
            }
        } else {
            string = "null";
        }
        return string.length() == 0 ? "log nothing" : string;
    }

    /* JADX INFO: renamed from: F */
    public static String m43385F(int i10, String str, String[] strArr, String str2) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (f39651d.m43435t()) {
            sb2.append(" ");
            String str3 = f39650c;
            sb2.append(str3);
            sb2.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb2.append(str3);
            if (strArr != null) {
                for (String str4 : strArr) {
                    sb2.append("│ ");
                    sb2.append(str4);
                    sb2.append(f39650c);
                }
                sb2.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb2.append(f39650c);
            }
            String[] strArrSplit = str2.split(f39650c);
            int length = strArrSplit.length;
            while (i11 < length) {
                String str5 = strArrSplit[i11];
                sb2.append("│ ");
                sb2.append(str5);
                sb2.append(f39650c);
                i11++;
            }
            sb2.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb2.append(" ");
                sb2.append(f39650c);
                int length2 = strArr.length;
                while (i11 < length2) {
                    sb2.append(strArr[i11]);
                    sb2.append(f39650c);
                    i11++;
                }
            }
            sb2.append(str2);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: G */
    public static j m43386G(String str) {
        d dVar = f39651d;
        if (dVar.f39666h || dVar.m43436u()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int iM43432q = dVar.m43432q() + 3;
            if (iM43432q >= stackTrace.length) {
                String strM43402p = m43402p(stackTrace[3]);
                if (dVar.f39666h && C8198j.m43536z(str)) {
                    int iIndexOf = strM43402p.indexOf(46);
                    str = iIndexOf == -1 ? strM43402p : strM43402p.substring(0, iIndexOf);
                }
                return new j(str, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[iM43432q];
            String strM43402p2 = m43402p(stackTraceElement);
            if (dVar.f39666h && C8198j.m43536z(str)) {
                int iIndexOf2 = strM43402p2.indexOf(46);
                str = iIndexOf2 == -1 ? strM43402p2 : strM43402p2.substring(0, iIndexOf2);
            }
            if (dVar.m43436u()) {
                String name = Thread.currentThread().getName();
                String string = new Formatter().format("%s, %s.%s(%s:%d)", name, stackTraceElement.getClassName(), stackTraceElement.getMethodName(), strM43402p2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str2 = " [" + string + "]: ";
                if (dVar.m43431p() <= 1) {
                    return new j(str, new String[]{string}, str2);
                }
                int iMin = Math.min(dVar.m43431p(), stackTrace.length - iM43432q);
                String[] strArr = new String[iMin];
                strArr[0] = string;
                int length = name.length() + 2;
                String string2 = new Formatter().format("%" + length + "s", "").toString();
                for (int i10 = 1; i10 < iMin; i10++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i10 + iM43432q];
                    strArr[i10] = new Formatter().format("%s%s.%s(%s:%d)", string2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m43402p(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new j(str, strArr, str2);
            }
        } else {
            str = dVar.m43428m();
        }
        return new j(str, null, ": ");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m43394h(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!C8198j.m43512b(file.getParentFile())) {
            return false;
        }
        try {
            m43395i(str, str2);
            boolean zCreateNewFile = file.createNewFile();
            if (!zCreateNewFile) {
                return zCreateNewFile;
            }
            m43412z(str, str2);
            return zCreateNewFile;
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m43395i(String str, String str2) {
        File[] fileArrListFiles;
        d dVar = f39651d;
        if (dVar.m43430o() > 0 && (fileArrListFiles = new File(str).getParentFile().listFiles(new b())) != null && fileArrListFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (((long) dVar.m43430o()) * 86400000);
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    name.getClass();
                    if (simpleDateFormat.parse(m43396j(name)).getTime() <= time) {
                        f39653f.execute(new c(file));
                    }
                }
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m43396j(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* JADX INFO: renamed from: k */
    public static String m43397k(int i10, Object obj) {
        if (obj == null) {
            return "null";
        }
        if (i10 == 32) {
            return g.m43450h(obj, 32);
        }
        return i10 == 48 ? g.m43450h(obj, 48) : m43398l(obj);
    }

    /* JADX INFO: renamed from: l */
    public static String m43398l(Object obj) {
        f fVar;
        if (obj == null) {
            return "null";
        }
        C20374l<Class, f> c20374l = f39654g;
        return (c20374l.isEmpty() || (fVar = c20374l.get(m43399m(obj))) == null) ? g.m43449g(obj) : fVar.m43442a(obj);
    }

    /* JADX INFO: renamed from: m */
    public static Class m43399m(Object obj) {
        String string;
        Class<?> cls = obj.getClass();
        if (!cls.isAnonymousClass() && !cls.isSynthetic()) {
            return cls;
        }
        Type[] genericInterfaces = cls.getGenericInterfaces();
        if (genericInterfaces.length == 1) {
            Type rawType = genericInterfaces[0];
            while (rawType instanceof ParameterizedType) {
                rawType = ((ParameterizedType) rawType).getRawType();
            }
            string = rawType.toString();
        } else {
            Type genericSuperclass = cls.getGenericSuperclass();
            while (genericSuperclass instanceof ParameterizedType) {
                genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
            }
            string = genericSuperclass.toString();
        }
        if (string.startsWith("class ")) {
            string = string.substring(6);
        } else if (string.startsWith("interface ")) {
            string = string.substring(10);
        }
        try {
            return Class.forName(string);
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
            return cls;
        }
    }

    /* JADX INFO: renamed from: n */
    public static d m43400n() {
        return f39651d;
    }

    /* JADX INFO: renamed from: o */
    public static String m43401o(Date date) {
        String strSubstring = m43403q().format(date).substring(0, 10);
        StringBuilder sb2 = new StringBuilder();
        d dVar = f39651d;
        sb2.append(dVar.m43424i());
        sb2.append(dVar.m43427l());
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb2.append(strSubstring);
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb2.append(dVar.m43429n());
        sb2.append(dVar.m43425j());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public static String m43402p(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        if (fileName != null) {
            return fileName;
        }
        String className = stackTraceElement.getClassName();
        String[] strArrSplit = className.split("\\.");
        if (strArrSplit.length > 0) {
            className = strArrSplit[strArrSplit.length - 1];
        }
        int iIndexOf = className.indexOf(36);
        if (iIndexOf != -1) {
            className = className.substring(0, iIndexOf);
        }
        return className.concat(".java");
    }

    /* JADX INFO: renamed from: q */
    public static SimpleDateFormat m43403q() {
        if (f39652e == null) {
            f39652e = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f39652e;
    }

    /* JADX INFO: renamed from: r */
    public static void m43404r(Object... objArr) {
        m43407u(4, f39651d.m43428m(), objArr);
    }

    /* JADX INFO: renamed from: s */
    public static void m43405s(String str, String str2) {
        d dVar = f39651d;
        d.m43418f(dVar);
        C8198j.m43510I(str, str2, true);
        d.m43419g(dVar);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m43406t(String str) {
        return str.matches("^" + f39651d.m43427l() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    /* JADX INFO: renamed from: u */
    public static void m43407u(int i10, String str, Object... objArr) {
        d dVar = f39651d;
        if (dVar.m43437v()) {
            int i11 = i10 & 15;
            int i12 = i10 & 240;
            if (dVar.m43433r() || dVar.m43434s() || i12 == 16) {
                if (i11 >= dVar.f39671m || i11 >= dVar.f39672n) {
                    j jVarM43386G = m43386G(str);
                    String strM43384E = m43384E(i12, objArr);
                    if (dVar.m43433r() && i12 != 16 && i11 >= dVar.f39671m) {
                        m43409w(i11, jVarM43386G.f39678a, jVarM43386G.f39679b, strM43384E);
                    }
                    if ((dVar.m43434s() || i12 == 16) && i11 >= dVar.f39672n) {
                        f39653f.execute(new a(i11, jVarM43386G, strM43384E));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m43408v(int i10, String str, String str2) {
        Log.println(i10, str, str2);
        d.m43416d(f39651d);
    }

    /* JADX INFO: renamed from: w */
    public static void m43409w(int i10, String str, String[] strArr, String str2) {
        if (f39651d.m43438w()) {
            m43382C(i10, str, m43385F(i10, str, strArr, str2));
            return;
        }
        m43411y(i10, str, true);
        m43380A(i10, str, strArr);
        m43381B(i10, str, str2);
        m43411y(i10, str, false);
    }

    /* JADX INFO: renamed from: x */
    public static void m43410x(int i10, String str, String str2) {
        Date date = new Date();
        String str3 = m43403q().format(date);
        String strSubstring = str3.substring(0, 10);
        String strM43401o = m43401o(date);
        if (!m43394h(strM43401o, strSubstring)) {
            Log.e("LogUtils", "create " + strM43401o + " failed!");
            return;
        }
        m43405s(strM43401o, str3.substring(11) + f39648a[i10 - 2] + WatchConstant.FAT_FS_ROOT + str + str2 + f39650c);
    }

    /* JADX INFO: renamed from: y */
    public static void m43411y(int i10, String str, boolean z10) {
        if (f39651d.m43435t()) {
            m43408v(i10, str, z10 ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m43412z(String str, String str2) {
        d dVar = f39651d;
        dVar.f39677s.m43537a("Date of Log", str2);
        m43405s(str, dVar.f39677s.toString());
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.d$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public String f39659a;

        /* JADX INFO: renamed from: b */
        public String f39660b;

        /* JADX INFO: renamed from: c */
        public String f39661c;

        /* JADX INFO: renamed from: d */
        public String f39662d;

        /* JADX INFO: renamed from: e */
        public boolean f39663e;

        /* JADX INFO: renamed from: f */
        public boolean f39664f;

        /* JADX INFO: renamed from: g */
        public String f39665g;

        /* JADX INFO: renamed from: h */
        public boolean f39666h;

        /* JADX INFO: renamed from: i */
        public boolean f39667i;

        /* JADX INFO: renamed from: j */
        public boolean f39668j;

        /* JADX INFO: renamed from: k */
        public boolean f39669k;

        /* JADX INFO: renamed from: l */
        public boolean f39670l;

        /* JADX INFO: renamed from: m */
        public int f39671m;

        /* JADX INFO: renamed from: n */
        public int f39672n;

        /* JADX INFO: renamed from: o */
        public int f39673o;

        /* JADX INFO: renamed from: p */
        public int f39674p;

        /* JADX INFO: renamed from: q */
        public int f39675q;

        /* JADX INFO: renamed from: r */
        public String f39676r;

        /* JADX INFO: renamed from: s */
        public C8198j.a f39677s;

        public d() {
            this.f39661c = "util";
            this.f39662d = ".txt";
            this.f39663e = true;
            this.f39664f = true;
            this.f39665g = "";
            this.f39666h = true;
            this.f39667i = true;
            this.f39668j = false;
            this.f39669k = true;
            this.f39670l = true;
            this.f39671m = 2;
            this.f39672n = 2;
            this.f39673o = 1;
            this.f39674p = 0;
            this.f39675q = -1;
            this.f39676r = C8198j.m43521k();
            this.f39677s = new C8198j.a("Log");
            if (!C8198j.m43535y() || C8196h.m43469a().getExternalFilesDir(null) == null) {
                this.f39659a = C8196h.m43469a().getFilesDir() + C8192d.f39649b + "log" + C8192d.f39649b;
                return;
            }
            this.f39659a = C8196h.m43469a().getExternalFilesDir(null) + C8192d.f39649b + "log" + C8192d.f39649b;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ h m43416d(d dVar) {
            dVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ e m43418f(d dVar) {
            dVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ i m43419g(d dVar) {
            dVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: A */
        public final d m43420A(boolean z10) {
            this.f39667i = z10;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public final d m43421B(boolean z10) {
            this.f39663e = z10;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public final d m43422C(int i10) {
            this.f39675q = i10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final char m43423h() {
            return C8192d.f39648a[this.f39671m - 2];
        }

        /* JADX INFO: renamed from: i */
        public final String m43424i() {
            String str = this.f39660b;
            return str == null ? this.f39659a : str;
        }

        /* JADX INFO: renamed from: j */
        public final String m43425j() {
            return this.f39662d;
        }

        /* JADX INFO: renamed from: k */
        public final char m43426k() {
            return C8192d.f39648a[this.f39672n - 2];
        }

        /* JADX INFO: renamed from: l */
        public final String m43427l() {
            return this.f39661c;
        }

        /* JADX INFO: renamed from: m */
        public final String m43428m() {
            return C8198j.m43536z(this.f39665g) ? "" : this.f39665g;
        }

        /* JADX INFO: renamed from: n */
        public final String m43429n() {
            String str = this.f39676r;
            return str == null ? "" : str.replace(SystemInfoUtil.COLON, JNISearchConst.LAYER_ID_DIVIDER);
        }

        /* JADX INFO: renamed from: o */
        public final int m43430o() {
            return this.f39675q;
        }

        /* JADX INFO: renamed from: p */
        public final int m43431p() {
            return this.f39673o;
        }

        /* JADX INFO: renamed from: q */
        public final int m43432q() {
            return this.f39674p;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m43433r() {
            return this.f39664f;
        }

        /* JADX INFO: renamed from: s */
        public final boolean m43434s() {
            return this.f39668j;
        }

        /* JADX INFO: renamed from: t */
        public final boolean m43435t() {
            return this.f39669k;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("process: ");
            sb2.append(m43429n());
            sb2.append(C8192d.f39650c);
            sb2.append("logSwitch: ");
            sb2.append(m43437v());
            sb2.append(C8192d.f39650c);
            sb2.append("consoleSwitch: ");
            sb2.append(m43433r());
            sb2.append(C8192d.f39650c);
            sb2.append("tag: ");
            sb2.append(m43428m().equals("") ? "null" : m43428m());
            sb2.append(C8192d.f39650c);
            sb2.append("headSwitch: ");
            sb2.append(m43436u());
            sb2.append(C8192d.f39650c);
            sb2.append("fileSwitch: ");
            sb2.append(m43434s());
            sb2.append(C8192d.f39650c);
            sb2.append("dir: ");
            sb2.append(m43424i());
            sb2.append(C8192d.f39650c);
            sb2.append("filePrefix: ");
            sb2.append(m43427l());
            sb2.append(C8192d.f39650c);
            sb2.append("borderSwitch: ");
            sb2.append(m43435t());
            sb2.append(C8192d.f39650c);
            sb2.append("singleTagSwitch: ");
            sb2.append(m43438w());
            sb2.append(C8192d.f39650c);
            sb2.append("consoleFilter: ");
            sb2.append(m43423h());
            sb2.append(C8192d.f39650c);
            sb2.append("fileFilter: ");
            sb2.append(m43426k());
            sb2.append(C8192d.f39650c);
            sb2.append("stackDeep: ");
            sb2.append(m43431p());
            sb2.append(C8192d.f39650c);
            sb2.append("stackOffset: ");
            sb2.append(m43432q());
            sb2.append(C8192d.f39650c);
            sb2.append("saveDays: ");
            sb2.append(m43430o());
            sb2.append(C8192d.f39650c);
            sb2.append("formatter: ");
            sb2.append(C8192d.f39654g);
            sb2.append(C8192d.f39650c);
            sb2.append("fileWriter: null");
            sb2.append(C8192d.f39650c);
            sb2.append("onConsoleOutputListener: null");
            sb2.append(C8192d.f39650c);
            sb2.append("onFileOutputListener: null");
            sb2.append(C8192d.f39650c);
            sb2.append("fileExtraHeader: ");
            sb2.append(this.f39677s.m43539c());
            return sb2.toString();
        }

        /* JADX INFO: renamed from: u */
        public final boolean m43436u() {
            return this.f39667i;
        }

        /* JADX INFO: renamed from: v */
        public final boolean m43437v() {
            return this.f39663e;
        }

        /* JADX INFO: renamed from: w */
        public final boolean m43438w() {
            return this.f39670l;
        }

        /* JADX INFO: renamed from: x */
        public final d m43439x(boolean z10) {
            this.f39669k = z10;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public final d m43440y(String str) {
            if (C8198j.m43536z(str)) {
                this.f39660b = null;
                return this;
            }
            if (!str.endsWith(C8192d.f39649b)) {
                str = str + C8192d.f39649b;
            }
            this.f39660b = str;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public final d m43441z(boolean z10) {
            this.f39668j = z10;
            return this;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }
}
