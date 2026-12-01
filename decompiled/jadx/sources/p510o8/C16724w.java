package p510o8;

import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.File;
import java.util.List;
import p390i9.C14574b;
import p477m8.EnumC15919a;
import p477m8.InterfaceC15924f;
import p624s8.InterfaceC18431o;

/* JADX INFO: renamed from: o8.w */
/* JADX INFO: loaded from: classes3.dex */
public class C16724w implements InterfaceC16707f, InterfaceC8217d.a<Object> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16707f.a f86883a;

    /* JADX INFO: renamed from: b */
    public final C16708g<?> f86884b;

    /* JADX INFO: renamed from: c */
    public int f86885c;

    /* JADX INFO: renamed from: d */
    public int f86886d = -1;

    /* JADX INFO: renamed from: e */
    public InterfaceC15924f f86887e;

    /* JADX INFO: renamed from: f */
    public List<InterfaceC18431o<File, ?>> f86888f;

    /* JADX INFO: renamed from: g */
    public int f86889g;

    /* JADX INFO: renamed from: h */
    public volatile InterfaceC18431o.a<?> f86890h;

    /* JADX INFO: renamed from: i */
    public File f86891i;

    /* JADX INFO: renamed from: j */
    public C16725x f86892j;

    public C16724w(C16708g<?> c16708g, InterfaceC16707f.a aVar) {
        this.f86884b = c16708g;
        this.f86883a = aVar;
    }

    /* JADX INFO: renamed from: b */
    private boolean m83732b() {
        return this.f86889g < this.f86888f.size();
    }

    @Override // p510o8.InterfaceC16707f
    /* JADX INFO: renamed from: a */
    public boolean mo83584a() {
        C14574b.m75881a("ResourceCacheGenerator.startNext");
        try {
            List<InterfaceC15924f> listM83591c = this.f86884b.m83591c();
            boolean z10 = false;
            if (listM83591c.isEmpty()) {
                C14574b.m75885e();
                return false;
            }
            List<Class<?>> listM83601m = this.f86884b.m83601m();
            if (listM83601m.isEmpty()) {
                if (File.class.equals(this.f86884b.m83606r())) {
                    C14574b.m75885e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f86884b.m83597i() + " to " + this.f86884b.m83606r());
            }
            while (true) {
                if (this.f86888f != null && m83732b()) {
                    this.f86890h = null;
                    while (!z10 && m83732b()) {
                        List<InterfaceC18431o<File, ?>> list = this.f86888f;
                        int i10 = this.f86889g;
                        this.f86889g = i10 + 1;
                        this.f86890h = list.get(i10).mo89367b(this.f86891i, this.f86884b.m83608t(), this.f86884b.m83594f(), this.f86884b.m83599k());
                        if (this.f86890h != null && this.f86884b.m83609u(this.f86890h.f94020c.mo43683a())) {
                            this.f86890h.f94020c.mo43691e(this.f86884b.m83600l(), this);
                            z10 = true;
                        }
                    }
                    C14574b.m75885e();
                    return z10;
                }
                int i11 = this.f86886d + 1;
                this.f86886d = i11;
                if (i11 >= listM83601m.size()) {
                    int i12 = this.f86885c + 1;
                    this.f86885c = i12;
                    if (i12 >= listM83591c.size()) {
                        C14574b.m75885e();
                        return false;
                    }
                    this.f86886d = 0;
                }
                InterfaceC15924f interfaceC15924f = listM83591c.get(this.f86885c);
                Class<?> cls = listM83601m.get(this.f86886d);
                this.f86892j = new C16725x(this.f86884b.m83590b(), interfaceC15924f, this.f86884b.m83604p(), this.f86884b.m83608t(), this.f86884b.m83594f(), this.f86884b.m83607s(cls), cls, this.f86884b.m83599k());
                File fileMo86138a = this.f86884b.m83592d().mo86138a(this.f86892j);
                this.f86891i = fileMo86138a;
                if (fileMo86138a != null) {
                    this.f86887e = interfaceC15924f;
                    this.f86888f = this.f86884b.m83598j(fileMo86138a);
                    this.f86889g = 0;
                }
            }
        } catch (Throwable th2) {
            C14574b.m75885e();
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d.a
    /* JADX INFO: renamed from: c */
    public void mo43696c(Exception exc) {
        this.f86883a.mo83586b(this.f86892j, exc, this.f86890h.f94020c, EnumC15919a.RESOURCE_DISK_CACHE);
    }

    @Override // p510o8.InterfaceC16707f
    public void cancel() {
        InterfaceC18431o.a<?> aVar = this.f86890h;
        if (aVar != null) {
            aVar.f94020c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d.a
    /* JADX INFO: renamed from: f */
    public void mo43697f(Object obj) {
        this.f86883a.mo83588e(this.f86887e, obj, this.f86890h.f94020c, EnumC15919a.RESOURCE_DISK_CACHE, this.f86892j);
    }
}
