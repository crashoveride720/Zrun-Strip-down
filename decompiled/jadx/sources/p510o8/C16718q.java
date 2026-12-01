package p510o8;

import android.util.Log;
import com.baidu.p057b.p065d.C3573d;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p477m8.EnumC15919a;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: o8.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C16718q extends Exception {

    /* JADX INFO: renamed from: g */
    public static final StackTraceElement[] f86863g = new StackTraceElement[0];

    /* JADX INFO: renamed from: a */
    public final List<Throwable> f86864a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15924f f86865b;

    /* JADX INFO: renamed from: c */
    public EnumC15919a f86866c;

    /* JADX INFO: renamed from: d */
    public Class<?> f86867d;

    /* JADX INFO: renamed from: e */
    public String f86868e;

    /* JADX INFO: renamed from: f */
    public Exception f86869f;

    public C16718q(String str, List<Throwable> list) {
        this.f86868e = str;
        setStackTrace(f86863g);
        this.f86864a = list;
    }

    /* JADX INFO: renamed from: b */
    public static void m83708b(List<Throwable> list, Appendable appendable) {
        try {
            m83709c(list, appendable);
        } catch (IOException e10) {
            C3573d.m15456a(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m83709c(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            appendable.append("Cause (").append(String.valueOf(i11)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th2 = list.get(i10);
            if (th2 instanceof C16718q) {
                ((C16718q) th2).m83715h(appendable);
            } else {
                m83710d(th2, appendable);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m83710d(Throwable th2, Appendable appendable) {
        try {
            appendable.append(th2.getClass().toString()).append(": ").append(th2.getMessage()).append('\n');
        } catch (IOException unused) {
            C3573d.m15456a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83711a(Throwable th2, List<Throwable> list) {
        if (!(th2 instanceof C16718q)) {
            list.add(th2);
            return;
        }
        Iterator<Throwable> it = ((C16718q) th2).m83712e().iterator();
        while (it.hasNext()) {
            m83711a(it.next(), list);
        }
    }

    /* JADX INFO: renamed from: e */
    public List<Throwable> m83712e() {
        return this.f86864a;
    }

    /* JADX INFO: renamed from: f */
    public List<Throwable> m83713f() {
        ArrayList arrayList = new ArrayList();
        m83711a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m83714g(String str) {
        List<Throwable> listM83713f = m83713f();
        int size = listM83713f.size();
        int i10 = 0;
        while (i10 < size) {
            StringBuilder sb2 = new StringBuilder("Root cause (");
            int i11 = i10 + 1;
            sb2.append(i11);
            sb2.append(" of ");
            sb2.append(size);
            sb2.append(")");
            Log.i(str, sb2.toString(), listM83713f.get(i10));
            i10 = i11;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder(71);
        sb2.append(this.f86868e);
        sb2.append(this.f86867d != null ? ", " + this.f86867d : "");
        sb2.append(this.f86866c != null ? ", " + this.f86866c : "");
        sb2.append(this.f86865b != null ? ", " + this.f86865b : "");
        List<Throwable> listM83713f = m83713f();
        if (listM83713f.isEmpty()) {
            return sb2.toString();
        }
        if (listM83713f.size() == 1) {
            sb2.append("\nThere was 1 root cause:");
        } else {
            sb2.append("\nThere were ");
            sb2.append(listM83713f.size());
            sb2.append(" root causes:");
        }
        for (Throwable th2 : listM83713f) {
            sb2.append('\n');
            sb2.append(th2.getClass().getName());
            sb2.append('(');
            sb2.append(th2.getMessage());
            sb2.append(')');
        }
        sb2.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public final void m83715h(Appendable appendable) {
        m83710d(this, appendable);
        m83708b(m83712e(), new a(appendable));
    }

    /* JADX INFO: renamed from: i */
    public void m83716i(InterfaceC15924f interfaceC15924f, EnumC15919a enumC15919a) {
        m83717j(interfaceC15924f, enumC15919a, null);
    }

    /* JADX INFO: renamed from: j */
    public void m83717j(InterfaceC15924f interfaceC15924f, EnumC15919a enumC15919a, Class<?> cls) {
        this.f86865b = interfaceC15924f;
        this.f86866c = enumC15919a;
        this.f86867d = cls;
    }

    /* JADX INFO: renamed from: k */
    public void m83718k(Exception exc) {
        this.f86869f = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m83715h(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m83715h(printWriter);
    }

    public C16718q(String str, Throwable th2) {
        this(str, (List<Throwable>) Collections.singletonList(th2));
    }

    public C16718q(String str) {
        this(str, (List<Throwable>) Collections.EMPTY_LIST);
    }

    /* JADX INFO: renamed from: o8.q$a */
    public static final class a implements Appendable {

        /* JADX INFO: renamed from: a */
        public final Appendable f86870a;

        /* JADX INFO: renamed from: b */
        public boolean f86871b = true;

        public a(Appendable appendable) {
            this.f86870a = appendable;
        }

        /* JADX INFO: renamed from: a */
        public final CharSequence m83719a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i10, int i11) throws IOException {
            CharSequence charSequenceM83719a = m83719a(charSequence);
            boolean z10 = false;
            if (this.f86871b) {
                this.f86871b = false;
                this.f86870a.append("  ");
            }
            if (charSequenceM83719a.length() > 0 && charSequenceM83719a.charAt(i11 - 1) == '\n') {
                z10 = true;
            }
            this.f86871b = z10;
            this.f86870a.append(charSequenceM83719a, i10, i11);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) throws IOException {
            CharSequence charSequenceM83719a = m83719a(charSequence);
            return append(charSequenceM83719a, 0, charSequenceM83719a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(char c10) throws IOException {
            if (this.f86871b) {
                this.f86871b = false;
                this.f86870a.append("  ");
            }
            this.f86871b = c10 == '\n';
            this.f86870a.append(c10);
            return this;
        }
    }
}
