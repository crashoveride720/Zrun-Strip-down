package p486n2;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p504o2.C16639a;
import p630t1.C18588b;
import p743y0.C20375m;

/* JADX INFO: renamed from: n2.b */
/* JADX INFO: loaded from: classes.dex */
public class C16379b extends AbstractC16378a {

    /* JADX INFO: renamed from: c */
    public static boolean f85620c = false;

    /* JADX INFO: renamed from: a */
    public final LifecycleOwner f85621a;

    /* JADX INFO: renamed from: b */
    public final b f85622b;

    /* JADX INFO: renamed from: n2.b$a */
    public static class a<D> extends C1014a0<D> {

        /* JADX INFO: renamed from: d */
        public final int f85623d;

        /* JADX INFO: renamed from: e */
        public final Bundle f85624e;

        /* JADX INFO: renamed from: f */
        public LifecycleOwner f85625f;

        /* JADX INFO: renamed from: a */
        public C16639a<D> m82482a(boolean z10) {
            if (C16379b.f85620c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public void m82483b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f85623d);
            printWriter.print(" mArgs=");
            printWriter.println(this.f85624e);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("  ");
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public void m82484d() {
        }

        @Override // androidx.lifecycle.AbstractC1063x
        public void onActive() {
            if (C16379b.f85620c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.lifecycle.AbstractC1063x
        public void onInactive() {
            if (C16379b.f85620c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.AbstractC1063x
        public void removeObserver(InterfaceC1017b0<? super D> interfaceC1017b0) {
            super.removeObserver(interfaceC1017b0);
            this.f85625f = null;
        }

        @Override // androidx.lifecycle.C1014a0, androidx.lifecycle.AbstractC1063x
        public void setValue(D d10) {
            super.setValue(d10);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f85623d);
            sb2.append(" : ");
            C18588b.m89992a(null, sb2);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: n2.b$b */
    public static class b extends AbstractC1062w0 {

        /* JADX INFO: renamed from: t */
        public static final C1068z0.c f85626t = new a();

        /* JADX INFO: renamed from: r */
        public C20375m<a> f85627r = new C20375m<>();

        /* JADX INFO: renamed from: s */
        public boolean f85628s = false;

        /* JADX INFO: renamed from: n2.b$b$a */
        public static class a implements C1068z0.c {
            @Override // androidx.lifecycle.C1068z0.c
            public <T extends AbstractC1062w0> T create(Class<T> cls) {
                return new b();
            }
        }

        /* JADX INFO: renamed from: b */
        public static b m82485b(C1015a1 c1015a1) {
            return (b) new C1068z0(c1015a1, f85626t).m5379a(b.class);
        }

        /* JADX INFO: renamed from: O */
        public void m82486O() {
            int iM96055i = this.f85627r.m96055i();
            for (int i10 = 0; i10 < iM96055i; i10++) {
                this.f85627r.m96056j(i10).m82484d();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m82487a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f85627r.m96055i() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f85627r.m96055i(); i10++) {
                    a aVarM96056j = this.f85627r.m96056j(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f85627r.m96053g(i10));
                    printWriter.print(": ");
                    printWriter.println(aVarM96056j.toString());
                    aVarM96056j.m82483b(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        @Override // androidx.lifecycle.AbstractC1062w0
        public void onCleared() {
            super.onCleared();
            int iM96055i = this.f85627r.m96055i();
            int i10 = 0;
            while (true) {
                C20375m<a> c20375m = this.f85627r;
                if (i10 >= iM96055i) {
                    c20375m.m96049b();
                    return;
                } else {
                    c20375m.m96056j(i10).m82482a(true);
                    i10++;
                }
            }
        }
    }

    public C16379b(LifecycleOwner lifecycleOwner, C1015a1 c1015a1) {
        this.f85621a = lifecycleOwner;
        this.f85622b = b.m82485b(c1015a1);
    }

    @Override // p486n2.AbstractC16378a
    @Deprecated
    /* JADX INFO: renamed from: a */
    public void mo82480a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f85622b.m82487a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p486n2.AbstractC16378a
    /* JADX INFO: renamed from: c */
    public void mo82481c() {
        this.f85622b.m82486O();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        C18588b.m89992a(this.f85621a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}
