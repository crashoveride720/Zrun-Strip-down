package p467lq;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import p490n6.C16412h0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: lq.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C15836a {

    /* JADX INFO: renamed from: a */
    public static final a f84054a = new a(null);

    /* JADX INFO: renamed from: b */
    public static final ArrayList<b> f84055b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public static volatile b[] f84056c = new b[0];

    /* JADX INFO: renamed from: lq.a$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public final ThreadLocal<String> f84057a = new ThreadLocal<>();

        /* JADX INFO: renamed from: a */
        public void mo80953a(String str, Object... objArr) {
            objArr.getClass();
            m80969l(3, null, str, Arrays.copyOf(objArr, objArr.length));
        }

        /* JADX INFO: renamed from: b */
        public void mo80954b(String str, Object... objArr) {
            objArr.getClass();
            m80969l(6, null, str, Arrays.copyOf(objArr, objArr.length));
        }

        /* JADX INFO: renamed from: c */
        public void mo80955c(Throwable th2, String str, Object... objArr) {
            objArr.getClass();
            m80969l(6, th2, str, Arrays.copyOf(objArr, objArr.length));
        }

        /* JADX INFO: renamed from: d */
        public String m80963d(String str, Object[] objArr) {
            str.getClass();
            objArr.getClass();
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            return String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        }

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ThreadLocal m80964e() {
            return this.f84057a;
        }

        /* JADX INFO: renamed from: f */
        public final String m80965f(Throwable th2) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th2.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            string.getClass();
            return string;
        }

        /* JADX INFO: renamed from: g */
        public /* synthetic */ String m80966g() {
            String str = this.f84057a.get();
            if (str != null) {
                this.f84057a.remove();
            }
            return str;
        }

        /* JADX INFO: renamed from: h */
        public void mo80956h(String str, Object... objArr) {
            objArr.getClass();
            m80969l(4, null, str, Arrays.copyOf(objArr, objArr.length));
        }

        /* JADX INFO: renamed from: i */
        public boolean m80967i(int i10) {
            return true;
        }

        /* JADX INFO: renamed from: j */
        public boolean m80968j(String str, int i10) {
            return m80967i(i10);
        }

        /* JADX INFO: renamed from: k */
        public abstract void mo80957k(int i10, String str, String str2, Throwable th2);

        /* JADX INFO: renamed from: l */
        public final void m80969l(int i10, Throwable th2, String str, Object... objArr) {
            String strM80966g = m80966g();
            if (m80968j(strM80966g, i10)) {
                if (str != null && str.length() != 0) {
                    if (!(objArr.length == 0)) {
                        str = m80963d(str, objArr);
                    }
                    if (th2 != null) {
                        str = ((Object) str) + '\n' + m80965f(th2);
                    }
                } else if (th2 == null) {
                    return;
                } else {
                    str = m80965f(th2);
                }
                mo80957k(i10, strM80966g, str, th2);
            }
        }

        /* JADX INFO: renamed from: m */
        public void mo80958m(String str, Object... objArr) {
            objArr.getClass();
            m80969l(2, null, str, Arrays.copyOf(objArr, objArr.length));
        }

        /* JADX INFO: renamed from: n */
        public void mo80959n(String str, Object... objArr) {
            objArr.getClass();
            m80969l(5, null, str, Arrays.copyOf(objArr, objArr.length));
        }

        /* JADX INFO: renamed from: o */
        public void mo80960o(Throwable th2, String str, Object... objArr) {
            objArr.getClass();
            m80969l(5, th2, str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final b m80952d(String str) {
        return f84054a.m80962q(str);
    }

    /* JADX INFO: renamed from: lq.a$a */
    public static final class a extends b {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        @Override // p467lq.C15836a.b
        /* JADX INFO: renamed from: a */
        public void mo80953a(String str, Object... objArr) {
            objArr.getClass();
            for (b bVar : C15836a.f84056c) {
                bVar.mo80953a(str, Arrays.copyOf(objArr, objArr.length));
            }
        }

        @Override // p467lq.C15836a.b
        /* JADX INFO: renamed from: b */
        public void mo80954b(String str, Object... objArr) {
            objArr.getClass();
            for (b bVar : C15836a.f84056c) {
                bVar.mo80954b(str, Arrays.copyOf(objArr, objArr.length));
            }
        }

        @Override // p467lq.C15836a.b
        /* JADX INFO: renamed from: c */
        public void mo80955c(Throwable th2, String str, Object... objArr) {
            objArr.getClass();
            for (b bVar : C15836a.f84056c) {
                bVar.mo80955c(th2, str, Arrays.copyOf(objArr, objArr.length));
            }
        }

        @Override // p467lq.C15836a.b
        /* JADX INFO: renamed from: h */
        public void mo80956h(String str, Object... objArr) {
            objArr.getClass();
            for (b bVar : C15836a.f84056c) {
                bVar.mo80956h(str, Arrays.copyOf(objArr, objArr.length));
            }
        }

        @Override // p467lq.C15836a.b
        /* JADX INFO: renamed from: k */
        public void mo80957k(int i10, String str, String str2, Throwable th2) {
            str2.getClass();
            throw new AssertionError();
        }

        @Override // p467lq.C15836a.b
        /* JADX INFO: renamed from: m */
        public void mo80958m(String str, Object... objArr) {
            objArr.getClass();
            for (b bVar : C15836a.f84056c) {
                bVar.mo80958m(str, Arrays.copyOf(objArr, objArr.length));
            }
        }

        @Override // p467lq.C15836a.b
        /* JADX INFO: renamed from: n */
        public void mo80959n(String str, Object... objArr) {
            objArr.getClass();
            for (b bVar : C15836a.f84056c) {
                bVar.mo80959n(str, Arrays.copyOf(objArr, objArr.length));
            }
        }

        @Override // p467lq.C15836a.b
        /* JADX INFO: renamed from: o */
        public void mo80960o(Throwable th2, String str, Object... objArr) {
            objArr.getClass();
            for (b bVar : C15836a.f84056c) {
                bVar.mo80960o(th2, str, Arrays.copyOf(objArr, objArr.length));
            }
        }

        /* JADX INFO: renamed from: p */
        public final void m80961p(b bVar) {
            bVar.getClass();
            if (!(bVar != this)) {
                C16412h0.m82600a("Cannot plant Timber into itself.");
                return;
            }
            synchronized (C15836a.f84055b) {
                C15836a.f84055b.add(bVar);
                Object[] array = C15836a.f84055b.toArray(new b[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                C15836a.f84056c = (b[]) array;
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: q */
        public final b m80962q(String str) {
            str.getClass();
            b[] bVarArr = C15836a.f84056c;
            int length = bVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                b bVar = bVarArr[i10];
                i10++;
                bVar.m80964e().set(str);
            }
            return this;
        }

        public a() {
        }
    }
}
