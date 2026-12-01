package p767yp;

import android.util.Log;
import com.jieli.jl_filebrowse.FileBrowseManager;
import java.io.PrintWriter;
import java.io.StringWriter;
import p444kq.C15579m;

/* JADX INFO: renamed from: yp.b */
/* JADX INFO: loaded from: classes6.dex */
public class C20929b {

    /* JADX INFO: renamed from: a */
    public static final C20929b f102144a = m98084a();

    /* JADX INFO: renamed from: yp.b$b */
    public static final class b extends C20929b {
        public b() {
            super();
        }

        @Override // p767yp.C20929b
        /* JADX INFO: renamed from: c */
        public boolean mo98086c() {
            return true;
        }

        @Override // p767yp.C20929b
        /* JADX INFO: renamed from: d */
        public void mo98087d(String str, String str2) {
            m98090g(3, str, str2);
        }

        @Override // p767yp.C20929b
        /* JADX INFO: renamed from: e */
        public void mo98088e(String str, Throwable th2) {
            m98091h(th2, str);
        }

        @Override // p767yp.C20929b
        /* JADX INFO: renamed from: f */
        public void mo98089f(String str, String str2) {
            m98090g(4, str, str2);
        }

        /* JADX INFO: renamed from: g */
        public final void m98090g(int i10, String str, String str2) {
            int i11 = 0;
            while (str2.getBytes().length > 3072) {
                String str3 = new String(str2.getBytes(), 0, FileBrowseManager.f64829y);
                String strSubstring = str3.substring(0, str3.length() - 1);
                Log.println(i10, str, strSubstring);
                if (!C15579m.m80055i()) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder("<---------------------------------- Segment ");
                i11++;
                sb2.append(i11);
                sb2.append(" ---------------------------------->");
                Log.v(str, sb2.toString());
                str2 = str2.substring(strSubstring.length());
            }
            if (str2.length() > 0) {
                Log.println(i10, str, str2);
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m98091h(Throwable th2, String str) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            int length = string.length();
            int i10 = 0;
            while (i10 < length) {
                int iIndexOf = string.indexOf(10, i10);
                if (iIndexOf == -1) {
                    iIndexOf = length;
                }
                m98090g(6, str, string.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C20929b m98084a() {
        try {
            Class.forName("android.os.Build");
            return new b();
        } catch (ClassNotFoundException unused) {
            return new C20929b();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C20929b m98085b() {
        return f102144a;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo98086c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void mo98087d(String str, String str2) {
        System.out.println(str + ": " + str2);
    }

    /* JADX INFO: renamed from: e */
    public void mo98088e(String str, Throwable th2) {
        th2.printStackTrace();
    }

    /* JADX INFO: renamed from: f */
    public void mo98089f(String str, String str2) {
        System.out.println(str + ": " + str2);
    }

    public C20929b() {
    }
}
