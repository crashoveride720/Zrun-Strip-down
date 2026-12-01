package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.request.target.AbstractC8231d;
import com.bumptech.glide.request.target.Target;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p031b9.C1567q;
import p031b9.C1569s;
import p031b9.InterfaceC1552b;
import p031b9.InterfaceC1553c;
import p031b9.InterfaceC1560j;
import p031b9.InterfaceC1562l;
import p031b9.InterfaceC1566p;
import p302e9.C13318i;
import p302e9.InterfaceC13314e;
import p302e9.InterfaceC13317h;
import p327f9.InterfaceC13632f;
import p365h9.C14197l;
import p510o8.AbstractC16711j;
import p777z8.C21105c;

/* JADX INFO: renamed from: com.bumptech.glide.k */
/* JADX INFO: loaded from: classes3.dex */
public class ComponentCallbacks2C8209k implements ComponentCallbacks2, InterfaceC1562l {

    /* JADX INFO: renamed from: m */
    public static final C13318i f39823m = C13318i.m71665r0(Bitmap.class).m71596R();

    /* JADX INFO: renamed from: n */
    public static final C13318i f39824n = C13318i.m71665r0(C21105c.class).m71596R();

    /* JADX INFO: renamed from: o */
    public static final C13318i f39825o = C13318i.m71666s0(AbstractC16711j.f86785c).m71606b0(EnumC8205g.LOW).m71620j0(true);

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacks2C8200b f39826a;

    /* JADX INFO: renamed from: b */
    public final Context f39827b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1560j f39828c;

    /* JADX INFO: renamed from: d */
    public final C1567q f39829d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1566p f39830e;

    /* JADX INFO: renamed from: f */
    public final C1569s f39831f;

    /* JADX INFO: renamed from: g */
    public final Runnable f39832g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC1552b f39833h;

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList<InterfaceC13317h<Object>> f39834i;

    /* JADX INFO: renamed from: j */
    public C13318i f39835j;

    /* JADX INFO: renamed from: k */
    public boolean f39836k;

    /* JADX INFO: renamed from: l */
    public boolean f39837l;

    /* JADX INFO: renamed from: com.bumptech.glide.k$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C8209k componentCallbacks2C8209k = ComponentCallbacks2C8209k.this;
            componentCallbacks2C8209k.f39828c.mo8171b(componentCallbacks2C8209k);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.k$b */
    public static class b extends AbstractC8231d<View, Object> {
        public b(View view) {
            super(view);
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadFailed(Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.AbstractC8231d
        public void onResourceCleared(Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onResourceReady(Object obj, InterfaceC13632f<? super Object> interfaceC13632f) {
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.k$c */
    public class c implements InterfaceC1552b.a {

        /* JADX INFO: renamed from: a */
        public final C1567q f39839a;

        public c(C1567q c1567q) {
            this.f39839a = c1567q;
        }

        @Override // p031b9.InterfaceC1552b.a
        /* JADX INFO: renamed from: a */
        public void mo8172a(boolean z10) {
            if (z10) {
                synchronized (ComponentCallbacks2C8209k.this) {
                    this.f39839a.m8194e();
                }
            }
        }
    }

    public ComponentCallbacks2C8209k(ComponentCallbacks2C8200b componentCallbacks2C8200b, InterfaceC1560j interfaceC1560j, InterfaceC1566p interfaceC1566p, C1567q c1567q, InterfaceC1553c interfaceC1553c, Context context) {
        this.f39831f = new C1569s();
        a aVar = new a();
        this.f39832g = aVar;
        this.f39826a = componentCallbacks2C8200b;
        this.f39828c = interfaceC1560j;
        this.f39830e = interfaceC1566p;
        this.f39829d = c1567q;
        this.f39827b = context;
        InterfaceC1552b interfaceC1552bMo8173a = interfaceC1553c.mo8173a(context.getApplicationContext(), new c(c1567q));
        this.f39833h = interfaceC1552bMo8173a;
        componentCallbacks2C8200b.m43560p(this);
        if (C14197l.m74676s()) {
            C14197l.m74680w(aVar);
        } else {
            interfaceC1560j.mo8171b(this);
        }
        interfaceC1560j.mo8171b(interfaceC1552bMo8173a);
        this.f39834i = new CopyOnWriteArrayList<>(componentCallbacks2C8200b.m43557j().m43568c());
        m43653v(componentCallbacks2C8200b.m43557j().m43569d());
    }

    /* JADX INFO: renamed from: a */
    public <ResourceType> C8208j<ResourceType> m43632a(Class<ResourceType> cls) {
        return new C8208j<>(this.f39826a, this, cls, this.f39827b);
    }

    /* JADX INFO: renamed from: b */
    public C8208j<Bitmap> m43633b() {
        return m43632a(Bitmap.class).mo43621a(f39823m);
    }

    /* JADX INFO: renamed from: c */
    public C8208j<Drawable> m43634c() {
        return m43632a(Drawable.class);
    }

    /* JADX INFO: renamed from: d */
    public C8208j<File> m43635d() {
        return m43632a(File.class).mo43621a(C13318i.m71668u0(true));
    }

    /* JADX INFO: renamed from: e */
    public C8208j<C21105c> m43636e() {
        return m43632a(C21105c.class).mo43621a(f39824n);
    }

    /* JADX INFO: renamed from: f */
    public void m43637f(View view) {
        m43638g(new b(view));
    }

    /* JADX INFO: renamed from: g */
    public void m43638g(Target<?> target) {
        if (target == null) {
            return;
        }
        m43656y(target);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m43639h() {
        try {
            Iterator<Target<?>> it = this.f39831f.m8208b().iterator();
            while (it.hasNext()) {
                m43638g(it.next());
            }
            this.f39831f.m8207a();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public List<InterfaceC13317h<Object>> m43640i() {
        return this.f39834i;
    }

    /* JADX INFO: renamed from: j */
    public synchronized C13318i m43641j() {
        return this.f39835j;
    }

    /* JADX INFO: renamed from: k */
    public <T> AbstractC8210l<?, T> m43642k(Class<T> cls) {
        return this.f39826a.m43557j().m43570e(cls);
    }

    /* JADX INFO: renamed from: l */
    public C8208j<Drawable> m43643l(Uri uri) {
        return m43634c().m43609G0(uri);
    }

    /* JADX INFO: renamed from: m */
    public C8208j<Drawable> m43644m(Integer num) {
        return m43634c().m43610H0(num);
    }

    /* JADX INFO: renamed from: n */
    public C8208j<Drawable> m43645n(Object obj) {
        return m43634c().m43611I0(obj);
    }

    /* JADX INFO: renamed from: o */
    public C8208j<Drawable> m43646o(String str) {
        return m43634c().m43612K0(str);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // p031b9.InterfaceC1562l
    public synchronized void onDestroy() {
        this.f39831f.onDestroy();
        m43639h();
        this.f39829d.m8191b();
        this.f39828c.mo8170a(this);
        this.f39828c.mo8170a(this.f39833h);
        C14197l.m74681x(this.f39832g);
        this.f39826a.m43563t(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // p031b9.InterfaceC1562l
    public synchronized void onStart() {
        m43651t();
        this.f39831f.onStart();
    }

    @Override // p031b9.InterfaceC1562l
    public synchronized void onStop() {
        try {
            this.f39831f.onStop();
            if (this.f39837l) {
                m43639h();
            } else {
                m43649r();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f39836k) {
            m43648q();
        }
    }

    /* JADX INFO: renamed from: p */
    public synchronized void m43647p() {
        this.f39829d.m8192c();
    }

    /* JADX INFO: renamed from: q */
    public synchronized void m43648q() {
        m43647p();
        Iterator<ComponentCallbacks2C8209k> it = this.f39830e.mo8177a().iterator();
        while (it.hasNext()) {
            it.next().m43647p();
        }
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m43649r() {
        this.f39829d.m8193d();
    }

    /* JADX INFO: renamed from: s */
    public synchronized void m43650s() {
        m43649r();
        Iterator<ComponentCallbacks2C8209k> it = this.f39830e.mo8177a().iterator();
        while (it.hasNext()) {
            it.next().m43649r();
        }
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m43651t() {
        this.f39829d.m8195f();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f39829d + ", treeNode=" + this.f39830e + "}";
    }

    /* JADX INFO: renamed from: u */
    public synchronized void m43652u() {
        C14197l.m74659b();
        m43651t();
        Iterator<ComponentCallbacks2C8209k> it = this.f39830e.mo8177a().iterator();
        while (it.hasNext()) {
            it.next().m43651t();
        }
    }

    /* JADX INFO: renamed from: v */
    public synchronized void m43653v(C13318i c13318i) {
        this.f39835j = c13318i.clone().m71605b();
    }

    /* JADX INFO: renamed from: w */
    public synchronized void m43654w(Target<?> target, InterfaceC13314e interfaceC13314e) {
        this.f39831f.m8209c(target);
        this.f39829d.m8196g(interfaceC13314e);
    }

    /* JADX INFO: renamed from: x */
    public synchronized boolean m43655x(Target<?> target) {
        InterfaceC13314e request = target.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f39829d.m8190a(request)) {
            return false;
        }
        this.f39831f.m8210d(target);
        target.setRequest(null);
        return true;
    }

    /* JADX INFO: renamed from: y */
    public final void m43656y(Target<?> target) {
        boolean zM43655x = m43655x(target);
        InterfaceC13314e request = target.getRequest();
        if (zM43655x || this.f39826a.m43561q(target) || request == null) {
            return;
        }
        target.setRequest(null);
        request.clear();
    }

    public ComponentCallbacks2C8209k(ComponentCallbacks2C8200b componentCallbacks2C8200b, InterfaceC1560j interfaceC1560j, InterfaceC1566p interfaceC1566p, Context context) {
        this(componentCallbacks2C8200b, interfaceC1560j, interfaceC1566p, new C1567q(), componentCallbacks2C8200b.m43555h(), context);
    }
}
