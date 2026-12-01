package p379hq;

import aq.C1333c;
import aq.EnumC1331a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.RequestBody;
import p036bq.InterfaceC2062a;
import p316eq.C13448d;
import p379hq.AbstractC14426j;
import p444kq.C15567a;
import p444kq.C15568b;
import p767yp.C20930c;

/* JADX INFO: renamed from: hq.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC14418b<P extends AbstractC14426j<P>> extends AbstractC14426j<P> {

    /* JADX INFO: renamed from: b */
    public String f79231b;

    /* JADX INFO: renamed from: c */
    public Headers.Builder f79232c;

    /* JADX INFO: renamed from: d */
    public final EnumC14425i f79233d;

    /* JADX INFO: renamed from: f */
    public List<C13448d> f79235f;

    /* JADX INFO: renamed from: g */
    public List<C13448d> f79236g;

    /* JADX INFO: renamed from: h */
    public final Request.Builder f79237h = new Request.Builder();

    /* JADX INFO: renamed from: i */
    public boolean f79238i = true;

    /* JADX INFO: renamed from: e */
    public final C1333c f79234e = C20930c.m98093b();

    public AbstractC14418b(String str, EnumC14425i enumC14425i) {
        this.f79231b = str;
        this.f79233d = enumC14425i;
    }

    @Override // p379hq.InterfaceC14423g
    /* JADX INFO: renamed from: a */
    public final Headers mo75325a() {
        Headers.Builder builder = this.f79232c;
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    @Override // p379hq.InterfaceC14422f
    /* JADX INFO: renamed from: b */
    public final boolean mo75326b() {
        return this.f79238i;
    }

    @Override // p379hq.InterfaceC14422f
    /* JADX INFO: renamed from: c */
    public P mo75327c(String str, Object obj) {
        return (P) m75333p(new C13448d(str, obj));
    }

    @Override // p379hq.InterfaceC14423g
    /* JADX INFO: renamed from: e */
    public final String mo75328e() {
        return this.f79231b;
    }

    @Override // p379hq.InterfaceC14422f
    /* JADX INFO: renamed from: f */
    public <T> P mo75329f(Class<? super T> cls, T t10) {
        this.f79237h.tag(cls, t10);
        return (P) m75342y();
    }

    @Override // p379hq.InterfaceC14423g
    /* JADX INFO: renamed from: g */
    public final Request mo75330g() {
        C20930c.m98099h(this);
        return C15567a.m80006c(this, this.f79237h);
    }

    @Override // p379hq.InterfaceC14421e
    public final EnumC1331a getCacheMode() {
        return this.f79234e.m7159b();
    }

    @Override // p379hq.InterfaceC14423g
    public EnumC14425i getMethod() {
        return this.f79233d;
    }

    @Override // p379hq.InterfaceC14423g
    /* JADX INFO: renamed from: j */
    public HttpUrl mo75331j() {
        return C15567a.m80007d(this.f79231b, this.f79235f, this.f79236g);
    }

    @Override // p379hq.InterfaceC14421e
    /* JADX INFO: renamed from: k */
    public final C1333c mo75332k() {
        if (m75336s() == null) {
            m75343z(mo75334q());
        }
        return this.f79234e;
    }

    /* JADX INFO: renamed from: p */
    public final P m75333p(C13448d c13448d) {
        if (this.f79235f == null) {
            this.f79235f = new ArrayList();
        }
        this.f79235f.add(c13448d);
        return (P) m75342y();
    }

    /* JADX INFO: renamed from: q */
    public String mo75334q() {
        return C15567a.m80007d(mo75328e(), C15568b.m80009b(m75339v()), this.f79236g).toString();
    }

    /* JADX INFO: renamed from: r */
    public final RequestBody m75335r(Object obj) {
        try {
            return mo75337t().convert(obj);
        } catch (IOException e10) {
            throw new IllegalArgumentException("Unable to convert " + obj + " to RequestBody", e10);
        }
    }

    /* JADX INFO: renamed from: s */
    public final String m75336s() {
        return this.f79234e.m7158a();
    }

    @Override // p379hq.InterfaceC14422f
    public P setUrl(String str) {
        this.f79231b = str;
        return (P) m75342y();
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC2062a mo75337t() {
        InterfaceC2062a interfaceC2062a = (InterfaceC2062a) m75340w().build().tag(InterfaceC2062a.class);
        Objects.requireNonNull(interfaceC2062a, "converter can not be null");
        return interfaceC2062a;
    }

    /* JADX INFO: renamed from: u */
    public List<C13448d> m75338u() {
        return this.f79236g;
    }

    /* JADX INFO: renamed from: v */
    public List<C13448d> m75339v() {
        return this.f79235f;
    }

    /* JADX INFO: renamed from: w */
    public Request.Builder m75340w() {
        return this.f79237h;
    }

    /* JADX INFO: renamed from: x */
    public final String m75341x() {
        return mo75331j().toString();
    }

    /* JADX INFO: renamed from: y */
    public P m75342y() {
        return this;
    }

    /* JADX INFO: renamed from: z */
    public final P m75343z(String str) {
        this.f79234e.m7161d(str);
        return (P) m75342y();
    }
}
