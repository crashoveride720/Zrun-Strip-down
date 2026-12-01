package p510o8;

import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.File;
import java.util.List;
import p390i9.C14574b;
import p477m8.EnumC15919a;
import p477m8.InterfaceC15924f;
import p624s8.InterfaceC18431o;

/* JADX INFO: renamed from: o8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C16704c implements InterfaceC16707f, InterfaceC8217d.a<Object> {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC15924f> f86692a;

    /* JADX INFO: renamed from: b */
    public final C16708g<?> f86693b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16707f.a f86694c;

    /* JADX INFO: renamed from: d */
    public int f86695d;

    /* JADX INFO: renamed from: e */
    public InterfaceC15924f f86696e;

    /* JADX INFO: renamed from: f */
    public List<InterfaceC18431o<File, ?>> f86697f;

    /* JADX INFO: renamed from: g */
    public int f86698g;

    /* JADX INFO: renamed from: h */
    public volatile InterfaceC18431o.a<?> f86699h;

    /* JADX INFO: renamed from: i */
    public File f86700i;

    public C16704c(List<InterfaceC15924f> list, C16708g<?> c16708g, InterfaceC16707f.a aVar) {
        this.f86695d = -1;
        this.f86692a = list;
        this.f86693b = c16708g;
        this.f86694c = aVar;
    }

    /* JADX INFO: renamed from: b */
    private boolean m83583b() {
        return this.f86698g < this.f86697f.size();
    }

    @Override // p510o8.InterfaceC16707f
    /* JADX INFO: renamed from: a */
    public boolean mo83584a() {
        C14574b.m75881a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z10 = false;
                if (this.f86697f != null && m83583b()) {
                    this.f86699h = null;
                    while (!z10 && m83583b()) {
                        List<InterfaceC18431o<File, ?>> list = this.f86697f;
                        int i10 = this.f86698g;
                        this.f86698g = i10 + 1;
                        this.f86699h = list.get(i10).mo89367b(this.f86700i, this.f86693b.m83608t(), this.f86693b.m83594f(), this.f86693b.m83599k());
                        if (this.f86699h != null && this.f86693b.m83609u(this.f86699h.f94020c.mo43683a())) {
                            this.f86699h.f94020c.mo43691e(this.f86693b.m83600l(), this);
                            z10 = true;
                        }
                    }
                    C14574b.m75885e();
                    return z10;
                }
                int i11 = this.f86695d + 1;
                this.f86695d = i11;
                if (i11 >= this.f86692a.size()) {
                    C14574b.m75885e();
                    return false;
                }
                InterfaceC15924f interfaceC15924f = this.f86692a.get(this.f86695d);
                File fileMo86138a = this.f86693b.m83592d().mo86138a(new C16705d(interfaceC15924f, this.f86693b.m83604p()));
                this.f86700i = fileMo86138a;
                if (fileMo86138a != null) {
                    this.f86696e = interfaceC15924f;
                    this.f86697f = this.f86693b.m83598j(fileMo86138a);
                    this.f86698g = 0;
                }
            } catch (Throwable th2) {
                C14574b.m75885e();
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d.a
    /* JADX INFO: renamed from: c */
    public void mo43696c(Exception exc) {
        this.f86694c.mo83586b(this.f86696e, exc, this.f86699h.f94020c, EnumC15919a.DATA_DISK_CACHE);
    }

    @Override // p510o8.InterfaceC16707f
    public void cancel() {
        InterfaceC18431o.a<?> aVar = this.f86699h;
        if (aVar != null) {
            aVar.f94020c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d.a
    /* JADX INFO: renamed from: f */
    public void mo43697f(Object obj) {
        this.f86694c.mo83588e(this.f86696e, obj, this.f86699h.f94020c, EnumC15919a.DATA_DISK_CACHE, this.f86696e);
    }

    public C16704c(C16708g<?> c16708g, InterfaceC16707f.a aVar) {
        this(c16708g.m83591c(), c16708g, aVar);
    }
}
