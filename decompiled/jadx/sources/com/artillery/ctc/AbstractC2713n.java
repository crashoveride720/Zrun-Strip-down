package com.artillery.ctc;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.artillery.ctc.uitls.FileIOUtils;
import com.artillery.ctc.uitls.FileUtils;
import com.artillery.ctc.uitls.SDCardUtils;
import com.artillery.ctc.uitls.StringUtils;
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
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import p278d8.AbstractC13025b;
import p278d8.AbstractC13030g;
import p278d8.AbstractC13032i;
import p278d8.AbstractC13035l;
import p278d8.AbstractC13036m;
import p278d8.AbstractC13037n;
import p278d8.AbstractC13041r;
import p614rp.C18229i;
import p743y0.C20374l;

/* JADX INFO: renamed from: com.artillery.ctc.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2713n {

    /* JADX INFO: renamed from: e */
    public static SimpleDateFormat f12722e;

    /* JADX INFO: renamed from: a */
    public static final char[] f12718a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* JADX INFO: renamed from: b */
    public static final String f12719b = System.getProperty("file.separator");

    /* JADX INFO: renamed from: c */
    public static final String f12720c = System.getProperty("line.separator");

    /* JADX INFO: renamed from: d */
    public static final d f12721d = new d(null);

    /* JADX INFO: renamed from: f */
    public static final ExecutorService f12723f = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: g */
    public static final C20374l f12724g = new C20374l();

    /* JADX INFO: renamed from: com.artillery.ctc.n$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f12725a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ j f12726b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f12727c;

        public a(int i10, j jVar, String str) {
            this.f12725a = i10;
            this.f12726b = jVar;
            this.f12727c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC2713n.m11551v(this.f12725a, this.f12726b.f12751a, this.f12726b.f12753c + this.f12727c);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$b */
    public class b implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return AbstractC2713n.m11553x(str);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ File f12728a;

        public c(File file) {
            this.f12728a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12728a.delete()) {
                return;
            }
            Log.e("LogUtils", "delete " + this.f12728a + " failed!");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public String f12748a;

        /* JADX INFO: renamed from: b */
        public LinkedHashMap f12749b = new LinkedHashMap();

        /* JADX INFO: renamed from: c */
        public LinkedHashMap f12750c = new LinkedHashMap();

        public e(String str) {
            this.f12748a = str;
        }

        /* JADX INFO: renamed from: a */
        public String m11584a() {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : this.f12750c.entrySet()) {
                sb2.append((String) entry.getKey());
                sb2.append(": ");
                sb2.append((String) entry.getValue());
                sb2.append("\n");
            }
            return sb2.toString();
        }

        /* JADX INFO: renamed from: b */
        public void m11585b(String str, String str2) {
            m11586c(this.f12749b, str, str2);
        }

        /* JADX INFO: renamed from: c */
        public final void m11586c(Map map, String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            int length = 19 - str.length();
            if (length > 0) {
                str = str.concat("                   ".substring(0, length));
            }
            map.put(str, str2);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = "************* " + this.f12748a + " Head ****************\n";
            sb2.append(str);
            for (Map.Entry entry : this.f12749b.entrySet()) {
                sb2.append((String) entry.getKey());
                sb2.append(": ");
                sb2.append((String) entry.getValue());
                sb2.append("\n");
            }
            sb2.append("Rom Info           : ");
            sb2.append(AbstractC2703d.m11133f());
            sb2.append("\nDevice Manufacturer: ");
            sb2.append(Build.MANUFACTURER);
            sb2.append("\nDevice Model       : ");
            sb2.append(Build.MODEL);
            sb2.append("\nAndroid Version    : ");
            sb2.append(Build.VERSION.RELEASE);
            sb2.append("\nAndroid SDK        : ");
            sb2.append(Build.VERSION.SDK_INT);
            sb2.append("\nApp VersionName    : ");
            sb2.append(AbstractC13025b.m70179e());
            sb2.append("\nApp VersionCode    : ");
            sb2.append(AbstractC13025b.m70177c());
            sb2.append("\n");
            sb2.append(m11584a());
            sb2.append(str);
            sb2.append("\n");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$f */
    public interface f {
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$g */
    public static final class g {
        /* JADX INFO: renamed from: a */
        public static String m11587a(Intent intent) {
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
                m11592f(clipData, sb2);
                z10 = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z10) {
                    sb2.append(' ');
                }
                sb2.append("extras={");
                sb2.append(m11588b(extras));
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
                sb2.append(selector == intent ? "(this Intent)" : m11587a(selector));
                sb2.append("}");
            }
            sb2.append(" }");
            return sb2.toString();
        }

        /* JADX INFO: renamed from: b */
        public static String m11588b(Bundle bundle) {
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
                    sb2.append(obj == bundle ? "(this Bundle)" : m11588b((Bundle) obj));
                } else {
                    sb2.append(AbstractC2713n.m11545p(obj));
                }
                if (!it.hasNext()) {
                    sb2.append(" }");
                    return sb2.toString();
                }
                sb2.append(", ");
            }
        }

        /* JADX INFO: renamed from: c */
        public static String m11589c(Object obj) {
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

        /* JADX INFO: renamed from: d */
        public static String m11590d(Object obj, int i10) {
            if (obj.getClass().isArray()) {
                return m11589c(obj);
            }
            if (obj instanceof Throwable) {
                return AbstractC13030g.m70185a((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return m11588b((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return m11587a((Intent) obj);
            }
            if (i10 == 32) {
                return m11593g(obj);
            }
            return i10 == 48 ? m11591e(obj.toString()) : obj.toString();
        }

        /* JADX INFO: renamed from: e */
        public static String m11591e(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("indent", "yes");
                transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                transformerNewTransformer.transform(streamSource, streamResult);
                return streamResult.getWriter().toString().replaceFirst(">", ">" + AbstractC2713n.f12720c);
            } catch (Exception e10) {
                e10.printStackTrace();
                return str;
            }
        }

        /* JADX INFO: renamed from: f */
        public static void m11592f(ClipData clipData, StringBuilder sb2) {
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
                sb2.append(m11587a(intent));
                sb2.append("}");
            }
        }

        /* JADX INFO: renamed from: g */
        public static String m11593g(Object obj) {
            if (obj instanceof CharSequence) {
                return AbstractC13036m.m70204a(obj.toString());
            }
            try {
                return AbstractC13035l.m70203g().toJson(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* JADX INFO: renamed from: h */
        public static String m11594h(Object obj) {
            return m11590d(obj, -1);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$h */
    public interface h {
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$i */
    public interface i {
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$j */
    public static final class j {

        /* JADX INFO: renamed from: a */
        public String f12751a;

        /* JADX INFO: renamed from: b */
        public String[] f12752b;

        /* JADX INFO: renamed from: c */
        public String f12753c;

        public j(String str, String[] strArr, String str2) {
            this.f12751a = str;
            this.f12752b = strArr;
            this.f12753c = str2;
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m11524B(int i10, String str, String str2) {
        int length = str2.length();
        int i11 = length / FeatureCodes.BASIC_FILTER;
        if (i11 <= 0) {
            m11529G(i10, str, str2);
            return;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i13 + FeatureCodes.BASIC_FILTER;
            m11529G(i10, str, str2.substring(i13, i14));
            i12++;
            i13 = i14;
        }
        if (i13 != length) {
            m11529G(i10, str, str2.substring(i13, length));
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m11525C(String str, String str2) {
        d dVar = f12721d;
        dVar.f12747s.m11585b("Date of Log", str2);
        m11552w(str, dVar.f12747s.toString());
    }

    /* JADX INFO: renamed from: D */
    public static d m11526D() {
        return f12721d;
    }

    /* JADX INFO: renamed from: E */
    public static void m11527E(int i10, String str, String str2) {
        int length = str2.length();
        d dVar = f12721d;
        boolean zM11582y = dVar.m11582y();
        int i11 = FeatureCodes.BASIC_FILTER;
        int i12 = zM11582y ? (length - 113) / FeatureCodes.BASIC_FILTER : length / FeatureCodes.BASIC_FILTER;
        if (i12 <= 0) {
            m11548s(i10, str, str2);
            return;
        }
        int i13 = 1;
        if (!dVar.m11582y()) {
            m11548s(i10, str, str2.substring(0, FeatureCodes.BASIC_FILTER));
            while (i13 < i12) {
                StringBuilder sb2 = new StringBuilder(" ");
                sb2.append(f12720c);
                int i14 = i11 + FeatureCodes.BASIC_FILTER;
                sb2.append(str2.substring(i11, i14));
                m11548s(i10, str, sb2.toString());
                i13++;
                i11 = i14;
            }
            if (i11 != length) {
                m11548s(i10, str, " " + f12720c + str2.substring(i11, length));
                return;
            }
            return;
        }
        m11548s(i10, str, str2.substring(0, FeatureCodes.BASIC_FILTER) + f12720c + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        while (i13 < i12) {
            StringBuilder sb3 = new StringBuilder(" ");
            String str3 = f12720c;
            sb3.append(str3);
            sb3.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb3.append(str3);
            sb3.append("│ ");
            int i15 = i11 + FeatureCodes.BASIC_FILTER;
            sb3.append(str2.substring(i11, i15));
            sb3.append(str3);
            sb3.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            m11548s(i10, str, sb3.toString());
            i13++;
            i11 = i15;
        }
        if (i11 != length - 113) {
            StringBuilder sb4 = new StringBuilder(" ");
            String str4 = f12720c;
            sb4.append(str4);
            sb4.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb4.append(str4);
            sb4.append("│ ");
            sb4.append(str2.substring(i11, length));
            m11548s(i10, str, sb4.toString());
        }
    }

    /* JADX INFO: renamed from: F */
    public static SimpleDateFormat m11528F() {
        if (f12722e == null) {
            f12722e = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f12722e;
    }

    /* JADX INFO: renamed from: G */
    public static void m11529G(int i10, String str, String str2) {
        if (!f12721d.m11582y()) {
            m11548s(i10, str, str2);
            return;
        }
        for (String str3 : str2.split(f12720c)) {
            m11548s(i10, str, "│ " + str3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m11531b(int i10, Object obj) {
        if (obj == null) {
            return "null";
        }
        if (i10 == 32) {
            return g.m11590d(obj, 32);
        }
        return i10 == 48 ? g.m11590d(obj, 48) : m11545p(obj);
    }

    /* JADX INFO: renamed from: c */
    public static String m11532c(int i10, Object... objArr) {
        String string;
        if (objArr != null) {
            if (objArr.length == 1) {
                string = m11531b(i10, objArr[0]);
            } else {
                StringBuilder sb2 = new StringBuilder();
                int length = objArr.length;
                for (int i11 = 0; i11 < length; i11++) {
                    Object obj = objArr[i11];
                    sb2.append("args[");
                    sb2.append(i11);
                    sb2.append("] = ");
                    sb2.append(m11545p(obj));
                    sb2.append(f12720c);
                }
                string = sb2.toString();
            }
        } else {
            string = "null";
        }
        return string.length() == 0 ? "log nothing" : string;
    }

    /* JADX INFO: renamed from: e */
    public static String m11534e(StackTraceElement stackTraceElement) {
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

    /* JADX INFO: renamed from: f */
    public static String m11535f(Date date) {
        String strSubstring = m11528F().format(date).substring(0, 10);
        StringBuilder sb2 = new StringBuilder();
        d dVar = f12721d;
        sb2.append(dVar.m11571i());
        sb2.append(dVar.m11574o());
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb2.append(strSubstring);
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb2.append(dVar.m11576s());
        sb2.append(dVar.m11572j());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public static void m11537h(int i10, String str, boolean z10) {
        if (f12721d.m11582y()) {
            m11548s(i10, str, z10 ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m11538i(int i10, String str, Object... objArr) {
        d dVar = f12721d;
        if (dVar.m11563A()) {
            int i11 = i10 & 15;
            int i12 = i10 & 240;
            if (dVar.m11580w() || dVar.m11581x() || i12 == 16) {
                if (i11 >= dVar.f12741m || i11 >= dVar.f12742n) {
                    j jVarM11555z = m11555z(str);
                    String strM11532c = m11532c(i12, objArr);
                    if (dVar.m11580w() && i12 != 16 && i11 >= dVar.f12741m) {
                        m11540k(i11, jVarM11555z.f12751a, jVarM11555z.f12752b, strM11532c);
                    }
                    if ((dVar.m11581x() || i12 == 16) && i11 >= dVar.f12742n) {
                        f12723f.execute(new a(i11, jVarM11555z, strM11532c));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m11539j(int i10, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f12721d.m11582y()) {
                    str2 = "│ " + str2;
                }
                m11548s(i10, str, str2);
            }
            if (f12721d.m11582y()) {
                m11548s(i10, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m11540k(int i10, String str, String[] strArr, String str2) {
        if (f12721d.m11564B()) {
            m11527E(i10, str, m11544o(i10, str, strArr, str2));
            return;
        }
        m11537h(i10, str, true);
        m11539j(i10, str, strArr);
        m11524B(i10, str, str2);
        m11537h(i10, str, false);
    }

    /* JADX INFO: renamed from: l */
    public static void m11541l(Object... objArr) {
        m11538i(4, f12721d.m11575q(), objArr);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m11543n(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!FileUtils.createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            m11549t(str, str2);
            boolean zCreateNewFile = file.createNewFile();
            if (!zCreateNewFile) {
                return zCreateNewFile;
            }
            m11525C(str, str2);
            return zCreateNewFile;
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m11544o(int i10, String str, String[] strArr, String str2) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (f12721d.m11582y()) {
            sb2.append(" ");
            String str3 = f12720c;
            sb2.append(str3);
            sb2.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb2.append(str3);
            if (strArr != null) {
                for (String str4 : strArr) {
                    sb2.append("│ ");
                    sb2.append(str4);
                    sb2.append(f12720c);
                }
                sb2.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb2.append(f12720c);
            }
            String[] strArrSplit = str2.split(f12720c);
            int length = strArrSplit.length;
            while (i11 < length) {
                String str5 = strArrSplit[i11];
                sb2.append("│ ");
                sb2.append(str5);
                sb2.append(f12720c);
                i11++;
            }
            sb2.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb2.append(" ");
                sb2.append(f12720c);
                int length2 = strArr.length;
                while (i11 < length2) {
                    sb2.append(strArr[i11]);
                    sb2.append(f12720c);
                    i11++;
                }
            }
            sb2.append(str2);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public static String m11545p(Object obj) {
        if (obj == null) {
            return "null";
        }
        C20374l c20374l = f12724g;
        if (!c20374l.isEmpty()) {
            AbstractC13037n.m70206a(c20374l.get(m11550u(obj)));
        }
        return g.m11594h(obj);
    }

    /* JADX INFO: renamed from: q */
    public static String m11546q(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* JADX INFO: renamed from: s */
    public static void m11548s(int i10, String str, String str2) {
        Log.println(i10, str, str2);
        d.m11559m(f12721d);
    }

    /* JADX INFO: renamed from: t */
    public static void m11549t(String str, String str2) {
        File[] fileArrListFiles;
        d dVar = f12721d;
        if (dVar.m11577t() > 0 && (fileArrListFiles = new File(str).getParentFile().listFiles(new b())) != null && fileArrListFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (((long) dVar.m11577t()) * 86400000);
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    name.getClass();
                    if (simpleDateFormat.parse(m11546q(name)).getTime() <= time) {
                        f12723f.execute(new c(file));
                    }
                }
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static Class m11550u(Object obj) {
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

    /* JADX INFO: renamed from: v */
    public static void m11551v(int i10, String str, String str2) {
        Date date = new Date();
        String str3 = m11528F().format(date);
        String strSubstring = str3.substring(0, 10);
        String strM11535f = m11535f(date);
        if (!m11543n(strM11535f, strSubstring)) {
            Log.e("LogUtils", "create " + strM11535f + " failed!");
            return;
        }
        m11552w(strM11535f, str3.substring(11) + f12718a[i10 - 2] + WatchConstant.FAT_FS_ROOT + str + str2 + f12720c);
    }

    /* JADX INFO: renamed from: w */
    public static void m11552w(String str, String str2) {
        d dVar = f12721d;
        d.m11561p(dVar);
        FileIOUtils.writeFileFromString(str, str2, true);
        d.m11562r(dVar);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m11553x(String str) {
        return str.matches("^" + f12721d.m11574o() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    /* JADX INFO: renamed from: z */
    public static j m11555z(String str) {
        d dVar = f12721d;
        if (dVar.f12736h || dVar.m11583z()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int iM11579v = dVar.m11579v() + 3;
            if (iM11579v >= stackTrace.length) {
                String strM11534e = m11534e(stackTrace[3]);
                if (dVar.f12736h && StringUtils.isEmpty(str)) {
                    int iIndexOf = strM11534e.indexOf(46);
                    str = iIndexOf == -1 ? strM11534e : strM11534e.substring(0, iIndexOf);
                }
                return new j(str, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[iM11579v];
            String strM11534e2 = m11534e(stackTraceElement);
            if (dVar.f12736h && StringUtils.isEmpty(str)) {
                int iIndexOf2 = strM11534e2.indexOf(46);
                str = iIndexOf2 == -1 ? strM11534e2 : strM11534e2.substring(0, iIndexOf2);
            }
            if (dVar.m11583z()) {
                String name = Thread.currentThread().getName();
                String string = new Formatter().format("%s, %s.%s(%s:%d)", name, stackTraceElement.getClassName(), stackTraceElement.getMethodName(), strM11534e2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str2 = " [" + string + "]: ";
                if (dVar.m11578u() <= 1) {
                    return new j(str, new String[]{string}, str2);
                }
                int iMin = Math.min(dVar.m11578u(), stackTrace.length - iM11579v);
                String[] strArr = new String[iMin];
                strArr[0] = string;
                int length = name.length() + 2;
                String string2 = new Formatter().format("%" + length + "s", "").toString();
                for (int i10 = 1; i10 < iMin; i10++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i10 + iM11579v];
                    strArr[i10] = new Formatter().format("%s%s.%s(%s:%d)", string2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m11534e(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new j(str, strArr, str2);
            }
        } else {
            str = dVar.m11575q();
        }
        return new j(str, null, ": ");
    }

    /* JADX INFO: renamed from: com.artillery.ctc.n$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public String f12729a;

        /* JADX INFO: renamed from: b */
        public String f12730b;

        /* JADX INFO: renamed from: c */
        public String f12731c;

        /* JADX INFO: renamed from: d */
        public String f12732d;

        /* JADX INFO: renamed from: e */
        public boolean f12733e;

        /* JADX INFO: renamed from: f */
        public boolean f12734f;

        /* JADX INFO: renamed from: g */
        public String f12735g;

        /* JADX INFO: renamed from: h */
        public boolean f12736h;

        /* JADX INFO: renamed from: i */
        public boolean f12737i;

        /* JADX INFO: renamed from: j */
        public boolean f12738j;

        /* JADX INFO: renamed from: k */
        public boolean f12739k;

        /* JADX INFO: renamed from: l */
        public boolean f12740l;

        /* JADX INFO: renamed from: m */
        public int f12741m;

        /* JADX INFO: renamed from: n */
        public int f12742n;

        /* JADX INFO: renamed from: o */
        public int f12743o;

        /* JADX INFO: renamed from: p */
        public int f12744p;

        /* JADX INFO: renamed from: q */
        public int f12745q;

        /* JADX INFO: renamed from: r */
        public String f12746r;

        /* JADX INFO: renamed from: s */
        public e f12747s;

        public d() {
            this.f12731c = "util";
            this.f12732d = ".txt";
            this.f12733e = true;
            this.f12734f = true;
            this.f12735g = "";
            this.f12736h = true;
            this.f12737i = true;
            this.f12738j = false;
            this.f12739k = true;
            this.f12740l = true;
            this.f12741m = 2;
            this.f12742n = 2;
            this.f12743o = 1;
            this.f12744p = 0;
            this.f12745q = -1;
            this.f12746r = AbstractC13041r.m70210a();
            this.f12747s = new e("Log");
            if (!SDCardUtils.isSDCardEnableByEnvironment() || AbstractC13032i.m70189a().getExternalFilesDir(null) == null) {
                this.f12729a = AbstractC13032i.m70189a().getFilesDir() + AbstractC2713n.f12719b + "log" + AbstractC2713n.f12719b;
                return;
            }
            this.f12729a = AbstractC13032i.m70189a().getExternalFilesDir(null) + AbstractC2713n.f12719b + "log" + AbstractC2713n.f12719b;
        }

        /* JADX INFO: renamed from: m */
        public static /* synthetic */ h m11559m(d dVar) {
            dVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: p */
        public static /* synthetic */ f m11561p(d dVar) {
            dVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: r */
        public static /* synthetic */ i m11562r(d dVar) {
            dVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: A */
        public final boolean m11563A() {
            return this.f12733e;
        }

        /* JADX INFO: renamed from: B */
        public final boolean m11564B() {
            return this.f12740l;
        }

        /* JADX INFO: renamed from: a */
        public final char m11565a() {
            return AbstractC2713n.f12718a[this.f12741m - 2];
        }

        /* JADX INFO: renamed from: c */
        public final d m11566c(int i10) {
            this.f12745q = i10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final d m11567d(String str) {
            if (StringUtils.isSpace(str)) {
                this.f12730b = null;
                return this;
            }
            if (!str.endsWith(AbstractC2713n.f12719b)) {
                str = str + AbstractC2713n.f12719b;
            }
            this.f12730b = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final d m11568e(boolean z10) {
            this.f12739k = z10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final d m11569g(String str) {
            if (StringUtils.isSpace(str)) {
                this.f12735g = "";
                this.f12736h = true;
                return this;
            }
            this.f12735g = str;
            this.f12736h = false;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final d m11570h(boolean z10) {
            this.f12738j = z10;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final String m11571i() {
            String str = this.f12730b;
            return str == null ? this.f12729a : str;
        }

        /* JADX INFO: renamed from: j */
        public final String m11572j() {
            return this.f12732d;
        }

        /* JADX INFO: renamed from: l */
        public final char m11573l() {
            return AbstractC2713n.f12718a[this.f12742n - 2];
        }

        /* JADX INFO: renamed from: o */
        public final String m11574o() {
            return this.f12731c;
        }

        /* JADX INFO: renamed from: q */
        public final String m11575q() {
            return StringUtils.isSpace(this.f12735g) ? "" : this.f12735g;
        }

        /* JADX INFO: renamed from: s */
        public final String m11576s() {
            String str = this.f12746r;
            return str == null ? "" : str.replace(SystemInfoUtil.COLON, JNISearchConst.LAYER_ID_DIVIDER);
        }

        /* JADX INFO: renamed from: t */
        public final int m11577t() {
            return this.f12745q;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("process: ");
            sb2.append(m11576s());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("logSwitch: ");
            sb2.append(m11563A());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("consoleSwitch: ");
            sb2.append(m11580w());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("tag: ");
            sb2.append(m11575q().equals("") ? "null" : m11575q());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("headSwitch: ");
            sb2.append(m11583z());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("fileSwitch: ");
            sb2.append(m11581x());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("dir: ");
            sb2.append(m11571i());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("filePrefix: ");
            sb2.append(m11574o());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("borderSwitch: ");
            sb2.append(m11582y());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("singleTagSwitch: ");
            sb2.append(m11564B());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("consoleFilter: ");
            sb2.append(m11565a());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("fileFilter: ");
            sb2.append(m11573l());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("stackDeep: ");
            sb2.append(m11578u());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("stackOffset: ");
            sb2.append(m11579v());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("saveDays: ");
            sb2.append(m11577t());
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("formatter: ");
            sb2.append(AbstractC2713n.f12724g);
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("fileWriter: null");
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("onConsoleOutputListener: null");
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("onFileOutputListener: null");
            sb2.append(AbstractC2713n.f12720c);
            sb2.append("fileExtraHeader: ");
            sb2.append(this.f12747s.m11584a());
            return sb2.toString();
        }

        /* JADX INFO: renamed from: u */
        public final int m11578u() {
            return this.f12743o;
        }

        /* JADX INFO: renamed from: v */
        public final int m11579v() {
            return this.f12744p;
        }

        /* JADX INFO: renamed from: w */
        public final boolean m11580w() {
            return this.f12734f;
        }

        /* JADX INFO: renamed from: x */
        public final boolean m11581x() {
            return this.f12738j;
        }

        /* JADX INFO: renamed from: y */
        public final boolean m11582y() {
            return this.f12739k;
        }

        /* JADX INFO: renamed from: z */
        public final boolean m11583z() {
            return this.f12737i;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }
}
