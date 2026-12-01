package p592r1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p447l1.C15616k;
import p596r5.C17995a;
import p630t1.InterfaceC18587a;
import p742y.C20298g0;
import p743y0.C20373k;
import p743y0.C20374l;

/* JADX INFO: renamed from: r1.f */
/* JADX INFO: loaded from: classes.dex */
public class C17970f {

    /* JADX INFO: renamed from: a */
    public static final C20373k<String, Typeface> f92211a = new C20373k<>(16);

    /* JADX INFO: renamed from: b */
    public static final ExecutorService f92212b = C17972h.m87624a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c */
    public static final Object f92213c = new Object();

    /* JADX INFO: renamed from: d */
    public static final C20374l<String, ArrayList<InterfaceC18587a<e>>> f92214d = new C20374l<>();

    /* JADX INFO: renamed from: r1.f$a */
    public class a implements Callable<e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f92215a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f92216b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C17969e f92217c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f92218d;

        public a(String str, Context context, C17969e c17969e, int i10) {
            this.f92215a = str;
            this.f92216b = context;
            this.f92217c = c17969e;
            this.f92218d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return C17970f.m87601c(this.f92215a, this.f92216b, C20298g0.m95767a(new Object[]{this.f92217c}), this.f92218d);
        }
    }

    /* JADX INFO: renamed from: r1.f$b */
    public class b implements InterfaceC18587a<e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C17965a f92219a;

        public b(C17965a c17965a) {
            this.f92219a = c17965a;
        }

        @Override // p630t1.InterfaceC18587a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f92219a.m87580b(eVar);
        }
    }

    /* JADX INFO: renamed from: r1.f$c */
    public class c implements Callable<e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f92220a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f92221b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List f92222c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f92223d;

        public c(String str, Context context, List list, int i10) {
            this.f92220a = str;
            this.f92221b = context;
            this.f92222c = list;
            this.f92223d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return C17970f.m87601c(this.f92220a, this.f92221b, this.f92222c, this.f92223d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: renamed from: r1.f$d */
    public class d implements InterfaceC18587a<e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f92224a;

        public d(String str) {
            this.f92224a = str;
        }

        @Override // p630t1.InterfaceC18587a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (C17970f.f92213c) {
                try {
                    C20374l<String, ArrayList<InterfaceC18587a<e>>> c20374l = C17970f.f92214d;
                    ArrayList<InterfaceC18587a<e>> arrayList = c20374l.get(this.f92224a);
                    if (arrayList == null) {
                        return;
                    }
                    c20374l.remove(this.f92224a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        arrayList.get(i10).accept(eVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m87599a(List<C17969e> list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(list.get(i11).m87595d());
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: b */
    public static int m87600b(C17971g.a aVar) {
        int i10 = 1;
        if (aVar.m87616e() != 0) {
            return aVar.m87616e() != 1 ? -3 : -2;
        }
        C17971g.b[] bVarArrM87614c = aVar.m87614c();
        if (bVarArrM87614c != null && bVarArrM87614c.length != 0) {
            i10 = 0;
            for (C17971g.b bVar : bVarArrM87614c) {
                int iM87619b = bVar.m87619b();
                if (iM87619b != 0) {
                    if (iM87619b < 0) {
                        return -3;
                    }
                    return iM87619b;
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static e m87601c(String str, Context context, List<C17969e> list, int i10) {
        C17995a.m87751a("getFontSync");
        try {
            C20373k<String, Typeface> c20373k = f92211a;
            Typeface typefaceM96035d = c20373k.m96035d(str);
            if (typefaceM96035d != null) {
                e eVar = new e(typefaceM96035d);
                C17995a.m87752b();
                return eVar;
            }
            try {
                C17971g.a aVarM87587e = C17968d.m87587e(context, list, null);
                int iM87600b = m87600b(aVarM87587e);
                if (iM87600b != 0) {
                    e eVar2 = new e(iM87600b);
                    C17995a.m87752b();
                    return eVar2;
                }
                Typeface typefaceM80165b = (!aVarM87587e.m87617f() || Build.VERSION.SDK_INT < 29) ? C15616k.m80165b(context, null, aVarM87587e.m87614c(), i10) : C15616k.m80166c(context, null, aVarM87587e.m87615d(), i10);
                if (typefaceM80165b == null) {
                    e eVar3 = new e(-3);
                    C17995a.m87752b();
                    return eVar3;
                }
                c20373k.m96036e(str, typefaceM80165b);
                e eVar4 = new e(typefaceM80165b);
                C17995a.m87752b();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                C17995a.m87752b();
                return eVar5;
            }
        } catch (Throwable th2) {
            C17995a.m87752b();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Typeface m87602d(Context context, List<C17969e> list, int i10, Executor executor, C17965a c17965a) {
        String strM87599a = m87599a(list, i10);
        Typeface typefaceM96035d = f92211a.m96035d(strM87599a);
        if (typefaceM96035d != null) {
            c17965a.m87580b(new e(typefaceM96035d));
            return typefaceM96035d;
        }
        b bVar = new b(c17965a);
        synchronized (f92213c) {
            try {
                C20374l<String, ArrayList<InterfaceC18587a<e>>> c20374l = f92214d;
                ArrayList<InterfaceC18587a<e>> arrayList = c20374l.get(strM87599a);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<InterfaceC18587a<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                c20374l.put(strM87599a, arrayList2);
                c cVar = new c(strM87599a, context, list, i10);
                if (executor == null) {
                    executor = f92212b;
                }
                C17972h.m87626c(executor, cVar, new d(strM87599a));
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static Typeface m87603e(Context context, C17969e c17969e, C17965a c17965a, int i10, int i11) {
        String strM87599a = m87599a(C20298g0.m95767a(new Object[]{c17969e}), i10);
        Typeface typefaceM96035d = f92211a.m96035d(strM87599a);
        if (typefaceM96035d != null) {
            c17965a.m87580b(new e(typefaceM96035d));
            return typefaceM96035d;
        }
        if (i11 == -1) {
            e eVarM87601c = m87601c(strM87599a, context, C20298g0.m95767a(new Object[]{c17969e}), i10);
            c17965a.m87580b(eVarM87601c);
            return eVarM87601c.f92225a;
        }
        try {
            e eVar = (e) C17972h.m87627d(f92212b, new a(strM87599a, context, c17969e, i10), i11);
            c17965a.m87580b(eVar);
            return eVar.f92225a;
        } catch (InterruptedException unused) {
            c17965a.m87580b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: renamed from: r1.f$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final Typeface f92225a;

        /* JADX INFO: renamed from: b */
        public final int f92226b;

        public e(int i10) {
            this.f92225a = null;
            this.f92226b = i10;
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: a */
        public boolean m87608a() {
            return this.f92226b == 0;
        }

        @SuppressLint({"WrongConstant"})
        public e(Typeface typeface) {
            this.f92225a = typeface;
            this.f92226b = 0;
        }
    }
}
