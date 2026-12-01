package p691w1;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: w1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C19646d {

    /* JADX INFO: renamed from: a */
    public final b f98228a;

    /* JADX INFO: renamed from: w1.d$a */
    public static final class a implements b {

        /* JADX INFO: renamed from: a */
        public final InputContentInfo f98229a;

        public a(Object obj) {
            this.f98229a = (InputContentInfo) obj;
        }

        @Override // p691w1.C19646d.b
        /* JADX INFO: renamed from: a */
        public Object mo94037a() {
            return this.f98229a;
        }

        @Override // p691w1.C19646d.b
        /* JADX INFO: renamed from: b */
        public Uri mo94038b() {
            return this.f98229a.getContentUri();
        }

        @Override // p691w1.C19646d.b
        /* JADX INFO: renamed from: c */
        public void mo94039c() {
            this.f98229a.requestPermission();
        }

        @Override // p691w1.C19646d.b
        /* JADX INFO: renamed from: d */
        public Uri mo94040d() {
            return this.f98229a.getLinkUri();
        }

        @Override // p691w1.C19646d.b
        public ClipDescription getDescription() {
            return this.f98229a.getDescription();
        }
    }

    /* JADX INFO: renamed from: w1.d$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        Object mo94037a();

        /* JADX INFO: renamed from: b */
        Uri mo94038b();

        /* JADX INFO: renamed from: c */
        void mo94039c();

        /* JADX INFO: renamed from: d */
        Uri mo94040d();

        ClipDescription getDescription();
    }

    public C19646d(b bVar) {
        this.f98228a = bVar;
    }

    /* JADX INFO: renamed from: f */
    public static C19646d m94031f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C19646d(new a(obj));
    }

    /* JADX INFO: renamed from: a */
    public Uri m94032a() {
        return this.f98228a.mo94038b();
    }

    /* JADX INFO: renamed from: b */
    public ClipDescription m94033b() {
        return this.f98228a.getDescription();
    }

    /* JADX INFO: renamed from: c */
    public Uri m94034c() {
        return this.f98228a.mo94040d();
    }

    /* JADX INFO: renamed from: d */
    public void m94035d() {
        this.f98228a.mo94039c();
    }

    /* JADX INFO: renamed from: e */
    public Object m94036e() {
        return this.f98228a.mo94037a();
    }
}
