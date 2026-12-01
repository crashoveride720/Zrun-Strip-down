package com.baidu.navisdk.widget.naviimageloader;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.baidu.navisdk.p159ui.util.C7080b;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C7444b {

    /* JADX INFO: renamed from: a */
    private final int f35636a;

    /* JADX INFO: renamed from: b */
    private final int f35637b;

    /* JADX INFO: renamed from: c */
    private final boolean f35638c;

    /* JADX INFO: renamed from: d */
    private final boolean f35639d;

    /* JADX INFO: renamed from: e */
    private final boolean f35640e;

    /* JADX INFO: renamed from: f */
    private final boolean f35641f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC7443a f35642g;

    private C7444b(b bVar) {
        this.f35636a = bVar.f35643a;
        this.f35637b = bVar.f35644b;
        this.f35638c = bVar.f35645c;
        this.f35639d = bVar.f35646d;
        Handler unused = bVar.f35648f;
        this.f35641f = bVar.f35649g;
        this.f35642g = bVar.f35647e;
        this.f35640e = bVar.f35650h;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7443a m39171a() {
        return this.f35642g;
    }

    /* JADX INFO: renamed from: b */
    public Drawable m39172b() {
        return C7080b.m37806f(this.f35637b);
    }

    /* JADX INFO: renamed from: c */
    public Drawable m39173c() {
        return C7080b.m37806f(this.f35636a);
    }

    /* JADX INFO: renamed from: d */
    public boolean m39174d() {
        return this.f35638c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m39175e() {
        return this.f35639d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m39176f() {
        return this.f35640e;
    }

    /* JADX INFO: renamed from: g */
    public boolean m39177g() {
        return this.f35641f;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private int f35643a = 0;

        /* JADX INFO: renamed from: b */
        private int f35644b = -1;

        /* JADX INFO: renamed from: c */
        private boolean f35645c = true;

        /* JADX INFO: renamed from: d */
        private boolean f35646d = true;

        /* JADX INFO: renamed from: e */
        private InterfaceC7443a f35647e = C7445c.m39191d().m39194a();

        /* JADX INFO: renamed from: f */
        private Handler f35648f = null;

        /* JADX INFO: renamed from: g */
        private boolean f35649g = false;

        /* JADX INFO: renamed from: h */
        private boolean f35650h = false;

        /* JADX INFO: renamed from: a */
        public C7444b m39187a() {
            return new C7444b(this);
        }

        /* JADX INFO: renamed from: a */
        public b m39186a(int i10) {
            this.f35643a = i10;
            return this;
        }
    }
}
