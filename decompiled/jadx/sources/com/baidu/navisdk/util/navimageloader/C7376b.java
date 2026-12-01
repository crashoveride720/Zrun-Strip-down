package com.baidu.navisdk.util.navimageloader;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;

/* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C7376b {

    /* JADX INFO: renamed from: a */
    private final int f35208a;

    /* JADX INFO: renamed from: b */
    private final int f35209b;

    /* JADX INFO: renamed from: c */
    private final boolean f35210c;

    /* JADX INFO: renamed from: d */
    private final boolean f35211d;

    /* JADX INFO: renamed from: e */
    private final boolean f35212e;

    /* JADX INFO: renamed from: f */
    private final boolean f35213f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC7375a f35214g;

    private C7376b(b bVar) {
        this.f35208a = bVar.f35215a;
        this.f35209b = bVar.f35216b;
        this.f35210c = bVar.f35217c;
        this.f35211d = bVar.f35218d;
        Handler unused = bVar.f35220f;
        this.f35213f = bVar.f35221g;
        this.f35214g = bVar.f35219e;
        this.f35212e = bVar.f35222h;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7375a m38815a() {
        return this.f35214g;
    }

    /* JADX INFO: renamed from: b */
    public Drawable m38816b() {
        return C7080b.m37806f(this.f35209b);
    }

    /* JADX INFO: renamed from: c */
    public Drawable m38817c() {
        return C7080b.m37806f(this.f35208a);
    }

    /* JADX INFO: renamed from: d */
    public boolean m38818d() {
        return this.f35210c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m38819e() {
        return this.f35211d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m38820f() {
        return this.f35212e;
    }

    /* JADX INFO: renamed from: g */
    public boolean m38821g() {
        return this.f35213f;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private int f35215a = C4662R.drawable.nsdk_ugc_default_pic;

        /* JADX INFO: renamed from: b */
        private int f35216b = -1;

        /* JADX INFO: renamed from: c */
        private boolean f35217c = true;

        /* JADX INFO: renamed from: d */
        private boolean f35218d = true;

        /* JADX INFO: renamed from: e */
        private InterfaceC7375a f35219e = C7377c.m38836d().m38839a();

        /* JADX INFO: renamed from: f */
        private Handler f35220f = null;

        /* JADX INFO: renamed from: g */
        private boolean f35221g = false;

        /* JADX INFO: renamed from: h */
        private boolean f35222h = false;

        /* JADX INFO: renamed from: a */
        public C7376b m38831a() {
            return new C7376b(this);
        }

        /* JADX INFO: renamed from: b */
        public b m38832b(int i10) {
            this.f35215a = i10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m38830a(int i10) {
            this.f35216b = i10;
            return this;
        }
    }
}
