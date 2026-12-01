package p681vf;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.p259uc.crashsdk.export.CrashStatKey;
import java.util.Objects;
import p269d.C12910b;

/* JADX INFO: renamed from: vf.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C19495c {

    /* JADX INFO: renamed from: a */
    public final d f97926a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19494b f97927b;

    /* JADX INFO: renamed from: c */
    public final View f97928c;

    /* JADX INFO: renamed from: vf.c$b */
    public static class b implements d {

        /* JADX INFO: renamed from: a */
        public OnBackInvokedCallback f97929a;

        public b() {
        }

        @Override // p681vf.C19495c.d
        /* JADX INFO: renamed from: a */
        public void mo93659a(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f97929a);
            this.f97929a = null;
        }

        @Override // p681vf.C19495c.d
        /* JADX INFO: renamed from: b */
        public void mo93660b(InterfaceC19494b interfaceC19494b, View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f97929a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackMo93661c = mo93661c(interfaceC19494b);
                this.f97929a = onBackInvokedCallbackMo93661c;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z10 ? CrashStatKey.STATS_REPORT_FINISHED : 0, onBackInvokedCallbackMo93661c);
            }
        }

        /* JADX INFO: renamed from: c */
        public OnBackInvokedCallback mo93661c(final InterfaceC19494b interfaceC19494b) {
            Objects.requireNonNull(interfaceC19494b);
            return new OnBackInvokedCallback() { // from class: vf.e
                public final void onBackInvoked() {
                    interfaceC19494b.mo59855c();
                }
            };
        }

        /* JADX INFO: renamed from: d */
        public boolean m93662d() {
            return this.f97929a != null;
        }
    }

    /* JADX INFO: renamed from: vf.c$c */
    public static class c extends b {

        /* JADX INFO: renamed from: vf.c$c$a */
        public class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC19494b f97930a;

            public a(InterfaceC19494b interfaceC19494b) {
                this.f97930a = interfaceC19494b;
            }

            public void onBackCancelled() {
                if (c.this.m93662d()) {
                    this.f97930a.mo59852b();
                }
            }

            public void onBackInvoked() {
                this.f97930a.mo59855c();
            }

            public void onBackProgressed(BackEvent backEvent) {
                if (c.this.m93662d()) {
                    this.f97930a.mo59850a(new C12910b(backEvent));
                }
            }

            public void onBackStarted(BackEvent backEvent) {
                if (c.this.m93662d()) {
                    this.f97930a.mo59858d(new C12910b(backEvent));
                }
            }
        }

        public c() {
            super();
        }

        @Override // p681vf.C19495c.b
        /* JADX INFO: renamed from: c */
        public OnBackInvokedCallback mo93661c(InterfaceC19494b interfaceC19494b) {
            return new a(interfaceC19494b);
        }
    }

    /* JADX INFO: renamed from: vf.c$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo93659a(View view);

        /* JADX INFO: renamed from: b */
        void mo93660b(InterfaceC19494b interfaceC19494b, View view, boolean z10);
    }

    public C19495c(InterfaceC19494b interfaceC19494b, View view) {
        this.f97926a = m93653a();
        this.f97927b = interfaceC19494b;
        this.f97928c = view;
    }

    /* JADX INFO: renamed from: a */
    public static d m93653a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return new c();
        }
        if (i10 >= 33) {
            return new b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m93654b() {
        return this.f97926a != null;
    }

    /* JADX INFO: renamed from: c */
    public void m93655c() {
        m93656d(false);
    }

    /* JADX INFO: renamed from: d */
    public final void m93656d(boolean z10) {
        d dVar = this.f97926a;
        if (dVar != null) {
            dVar.mo93660b(this.f97927b, this.f97928c, z10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m93657e() {
        m93656d(true);
    }

    /* JADX INFO: renamed from: f */
    public void m93658f() {
        d dVar = this.f97926a;
        if (dVar != null) {
            dVar.mo93659a(this.f97928c);
        }
    }

    public <T extends View & InterfaceC19494b> C19495c(T t10) {
        this(t10, t10);
    }
}
