package p510o8;

import android.util.Log;
import com.bumptech.glide.load.data.InterfaceC8217d;
import com.bumptech.glide.load.data.InterfaceC8218e;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import p365h9.C14192g;
import p477m8.EnumC15919a;
import p477m8.InterfaceC15922d;
import p477m8.InterfaceC15924f;
import p573q8.InterfaceC17637a;
import p624s8.InterfaceC18431o;

/* JADX INFO: renamed from: o8.z */
/* JADX INFO: loaded from: classes3.dex */
public class C16727z implements InterfaceC16707f, InterfaceC16707f.a {

    /* JADX INFO: renamed from: a */
    public final C16708g<?> f86904a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16707f.a f86905b;

    /* JADX INFO: renamed from: c */
    public volatile int f86906c;

    /* JADX INFO: renamed from: d */
    public volatile C16704c f86907d;

    /* JADX INFO: renamed from: e */
    public volatile Object f86908e;

    /* JADX INFO: renamed from: f */
    public volatile InterfaceC18431o.a<?> f86909f;

    /* JADX INFO: renamed from: g */
    public volatile C16705d f86910g;

    /* JADX INFO: renamed from: o8.z$a */
    public class a implements InterfaceC8217d.a<Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC18431o.a f86911a;

        public a(InterfaceC18431o.a aVar) {
            this.f86911a = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d.a
        /* JADX INFO: renamed from: c */
        public void mo43696c(Exception exc) {
            if (C16727z.this.m83737g(this.f86911a)) {
                C16727z.this.m83739i(this.f86911a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d.a
        /* JADX INFO: renamed from: f */
        public void mo43697f(Object obj) {
            if (C16727z.this.m83737g(this.f86911a)) {
                C16727z.this.m83738h(this.f86911a, obj);
            }
        }
    }

    public C16727z(C16708g<?> c16708g, InterfaceC16707f.a aVar) {
        this.f86904a = c16708g;
        this.f86905b = aVar;
    }

    @Override // p510o8.InterfaceC16707f
    /* JADX INFO: renamed from: a */
    public boolean mo83584a() {
        if (this.f86908e != null) {
            Object obj = this.f86908e;
            this.f86908e = null;
            try {
                if (!m83735d(obj)) {
                    return true;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e10);
                }
            }
        }
        if (this.f86907d != null && this.f86907d.mo83584a()) {
            return true;
        }
        this.f86907d = null;
        this.f86909f = null;
        boolean z10 = false;
        while (!z10 && m83736f()) {
            List<InterfaceC18431o.a<?>> listM83595g = this.f86904a.m83595g();
            int i10 = this.f86906c;
            this.f86906c = i10 + 1;
            this.f86909f = listM83595g.get(i10);
            if (this.f86909f != null && (this.f86904a.m83593e().mo83660c(this.f86909f.f94020c.mo43690d()) || this.f86904a.m83609u(this.f86909f.f94020c.mo43683a()))) {
                m83740j(this.f86909f);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // p510o8.InterfaceC16707f.a
    /* JADX INFO: renamed from: b */
    public void mo83586b(InterfaceC15924f interfaceC15924f, Exception exc, InterfaceC8217d<?> interfaceC8217d, EnumC15919a enumC15919a) {
        this.f86905b.mo83586b(interfaceC15924f, exc, interfaceC8217d, this.f86909f.f94020c.mo43690d());
    }

    @Override // p510o8.InterfaceC16707f.a
    /* JADX INFO: renamed from: c */
    public void mo83587c() {
        throw new UnsupportedOperationException();
    }

    @Override // p510o8.InterfaceC16707f
    public void cancel() {
        InterfaceC18431o.a<?> aVar = this.f86909f;
        if (aVar != null) {
            aVar.f94020c.cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m83735d(Object obj) throws Throwable {
        Throwable th2;
        long jM74640b = C14192g.m74640b();
        boolean z10 = false;
        try {
            InterfaceC8218e<T> interfaceC8218eM83603o = this.f86904a.m83603o(obj);
            Object objMo43677a = interfaceC8218eM83603o.mo43677a();
            InterfaceC15922d<X> interfaceC15922dM83605q = this.f86904a.m83605q(objMo43677a);
            C16706e c16706e = new C16706e(interfaceC15922dM83605q, objMo43677a, this.f86904a.m83599k());
            C16705d c16705d = new C16705d(this.f86909f.f94018a, this.f86904a.m83604p());
            InterfaceC17637a interfaceC17637aM83592d = this.f86904a.m83592d();
            interfaceC17637aM83592d.mo86139b(c16705d, c16706e);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + c16705d + ", data: " + obj + ", encoder: " + interfaceC15922dM83605q + ", duration: " + C14192g.m74639a(jM74640b));
            }
            if (interfaceC17637aM83592d.mo86138a(c16705d) != null) {
                this.f86910g = c16705d;
                this.f86907d = new C16704c(Collections.singletonList(this.f86909f.f94018a), this.f86904a, this);
                this.f86909f.f94020c.mo43688b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f86910g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f86905b.mo83588e(this.f86909f.f94018a, interfaceC8218eM83603o.mo43677a(), this.f86909f.f94020c, this.f86909f.f94020c.mo43690d(), this.f86909f.f94018a);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z10 = true;
                if (z10) {
                    throw th2;
                }
                this.f86909f.f94020c.mo43688b();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    @Override // p510o8.InterfaceC16707f.a
    /* JADX INFO: renamed from: e */
    public void mo83588e(InterfaceC15924f interfaceC15924f, Object obj, InterfaceC8217d<?> interfaceC8217d, EnumC15919a enumC15919a, InterfaceC15924f interfaceC15924f2) {
        this.f86905b.mo83588e(interfaceC15924f, obj, interfaceC8217d, this.f86909f.f94020c.mo43690d(), interfaceC15924f);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m83736f() {
        return this.f86906c < this.f86904a.m83595g().size();
    }

    /* JADX INFO: renamed from: g */
    public boolean m83737g(InterfaceC18431o.a<?> aVar) {
        InterfaceC18431o.a<?> aVar2 = this.f86909f;
        return aVar2 != null && aVar2 == aVar;
    }

    /* JADX INFO: renamed from: h */
    public void m83738h(InterfaceC18431o.a<?> aVar, Object obj) {
        AbstractC16711j abstractC16711jM83593e = this.f86904a.m83593e();
        if (obj != null && abstractC16711jM83593e.mo83660c(aVar.f94020c.mo43690d())) {
            this.f86908e = obj;
            this.f86905b.mo83587c();
        } else {
            InterfaceC16707f.a aVar2 = this.f86905b;
            InterfaceC15924f interfaceC15924f = aVar.f94018a;
            InterfaceC8217d<?> interfaceC8217d = aVar.f94020c;
            aVar2.mo83588e(interfaceC15924f, obj, interfaceC8217d, interfaceC8217d.mo43690d(), this.f86910g);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m83739i(InterfaceC18431o.a<?> aVar, Exception exc) {
        InterfaceC16707f.a aVar2 = this.f86905b;
        C16705d c16705d = this.f86910g;
        InterfaceC8217d<?> interfaceC8217d = aVar.f94020c;
        aVar2.mo83586b(c16705d, exc, interfaceC8217d, interfaceC8217d.mo43690d());
    }

    /* JADX INFO: renamed from: j */
    public final void m83740j(InterfaceC18431o.a<?> aVar) {
        this.f86909f.f94020c.mo43691e(this.f86904a.m83600l(), new a(aVar));
    }
}
