package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.core.view.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0765d {

    /* JADX INFO: renamed from: a */
    public final f f3767a;

    /* JADX INFO: renamed from: androidx.core.view.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final c f3768a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f3768a = new b(clipData, i10);
            } else {
                this.f3768a = new d(clipData, i10);
            }
        }

        /* JADX INFO: renamed from: a */
        public C0765d m4120a() {
            return this.f3768a.build();
        }

        /* JADX INFO: renamed from: b */
        public a m4121b(Bundle bundle) {
            this.f3768a.setExtras(bundle);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m4122c(int i10) {
            this.f3768a.mo4125b(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m4123d(Uri uri) {
            this.f3768a.mo4124a(uri);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$b */
    public static final class b implements c {

        /* JADX INFO: renamed from: a */
        public final ContentInfo.Builder f3769a;

        public b(ClipData clipData, int i10) {
            this.f3769a = C0778g.m4171a(clipData, i10);
        }

        @Override // androidx.core.view.C0765d.c
        /* JADX INFO: renamed from: a */
        public void mo4124a(Uri uri) {
            this.f3769a.setLinkUri(uri);
        }

        @Override // androidx.core.view.C0765d.c
        /* JADX INFO: renamed from: b */
        public void mo4125b(int i10) {
            this.f3769a.setFlags(i10);
        }

        @Override // androidx.core.view.C0765d.c
        public C0765d build() {
            return new C0765d(new e(this.f3769a.build()));
        }

        @Override // androidx.core.view.C0765d.c
        public void setExtras(Bundle bundle) {
            this.f3769a.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo4124a(Uri uri);

        /* JADX INFO: renamed from: b */
        void mo4125b(int i10);

        C0765d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: androidx.core.view.d$d */
    public static final class d implements c {

        /* JADX INFO: renamed from: a */
        public ClipData f3770a;

        /* JADX INFO: renamed from: b */
        public int f3771b;

        /* JADX INFO: renamed from: c */
        public int f3772c;

        /* JADX INFO: renamed from: d */
        public Uri f3773d;

        /* JADX INFO: renamed from: e */
        public Bundle f3774e;

        public d(ClipData clipData, int i10) {
            this.f3770a = clipData;
            this.f3771b = i10;
        }

        @Override // androidx.core.view.C0765d.c
        /* JADX INFO: renamed from: a */
        public void mo4124a(Uri uri) {
            this.f3773d = uri;
        }

        @Override // androidx.core.view.C0765d.c
        /* JADX INFO: renamed from: b */
        public void mo4125b(int i10) {
            this.f3772c = i10;
        }

        @Override // androidx.core.view.C0765d.c
        public C0765d build() {
            return new C0765d(new g(this));
        }

        @Override // androidx.core.view.C0765d.c
        public void setExtras(Bundle bundle) {
            this.f3774e = bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$e */
    public static final class e implements f {

        /* JADX INFO: renamed from: a */
        public final ContentInfo f3775a;

        public e(ContentInfo contentInfo) {
            this.f3775a = C0760c.m3947a(C18595i.m90007g(contentInfo));
        }

        @Override // androidx.core.view.C0765d.f
        /* JADX INFO: renamed from: a */
        public ContentInfo mo4126a() {
            return this.f3775a;
        }

        @Override // androidx.core.view.C0765d.f
        /* JADX INFO: renamed from: b */
        public int mo4127b() {
            return this.f3775a.getSource();
        }

        @Override // androidx.core.view.C0765d.f
        /* JADX INFO: renamed from: c */
        public ClipData mo4128c() {
            return this.f3775a.getClip();
        }

        @Override // androidx.core.view.C0765d.f
        /* JADX INFO: renamed from: d */
        public int mo4129d() {
            return this.f3775a.getFlags();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f3775a + "}";
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        ContentInfo mo4126a();

        /* JADX INFO: renamed from: b */
        int mo4127b();

        /* JADX INFO: renamed from: c */
        ClipData mo4128c();

        /* JADX INFO: renamed from: d */
        int mo4129d();
    }

    /* JADX INFO: renamed from: androidx.core.view.d$g */
    public static final class g implements f {

        /* JADX INFO: renamed from: a */
        public final ClipData f3776a;

        /* JADX INFO: renamed from: b */
        public final int f3777b;

        /* JADX INFO: renamed from: c */
        public final int f3778c;

        /* JADX INFO: renamed from: d */
        public final Uri f3779d;

        /* JADX INFO: renamed from: e */
        public final Bundle f3780e;

        public g(d dVar) {
            this.f3776a = (ClipData) C18595i.m90007g(dVar.f3770a);
            this.f3777b = C18595i.m90003c(dVar.f3771b, 0, 5, "source");
            this.f3778c = C18595i.m90006f(dVar.f3772c, 1);
            this.f3779d = dVar.f3773d;
            this.f3780e = dVar.f3774e;
        }

        @Override // androidx.core.view.C0765d.f
        /* JADX INFO: renamed from: a */
        public ContentInfo mo4126a() {
            return null;
        }

        @Override // androidx.core.view.C0765d.f
        /* JADX INFO: renamed from: b */
        public int mo4127b() {
            return this.f3777b;
        }

        @Override // androidx.core.view.C0765d.f
        /* JADX INFO: renamed from: c */
        public ClipData mo4128c() {
            return this.f3776a;
        }

        @Override // androidx.core.view.C0765d.f
        /* JADX INFO: renamed from: d */
        public int mo4129d() {
            return this.f3778c;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
            sb2.append(this.f3776a.getDescription());
            sb2.append(", source=");
            sb2.append(C0765d.m4114e(this.f3777b));
            sb2.append(", flags=");
            sb2.append(C0765d.m4113a(this.f3778c));
            if (this.f3779d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f3779d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f3780e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    public C0765d(f fVar) {
        this.f3767a = fVar;
    }

    /* JADX INFO: renamed from: a */
    public static String m4113a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    /* JADX INFO: renamed from: e */
    public static String m4114e(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    /* JADX INFO: renamed from: g */
    public static C0765d m4115g(ContentInfo contentInfo) {
        return new C0765d(new e(contentInfo));
    }

    /* JADX INFO: renamed from: b */
    public ClipData m4116b() {
        return this.f3767a.mo4128c();
    }

    /* JADX INFO: renamed from: c */
    public int m4117c() {
        return this.f3767a.mo4129d();
    }

    /* JADX INFO: renamed from: d */
    public int m4118d() {
        return this.f3767a.mo4127b();
    }

    /* JADX INFO: renamed from: f */
    public ContentInfo m4119f() {
        ContentInfo contentInfoMo4126a = this.f3767a.mo4126a();
        Objects.requireNonNull(contentInfoMo4126a);
        return C0760c.m3947a(contentInfoMo4126a);
    }

    public String toString() {
        return this.f3767a.toString();
    }
}
