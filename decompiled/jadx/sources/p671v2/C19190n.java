package p671v2;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p278d8.C13026c;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: v2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C19190n implements InterfaceC19182f {

    /* JADX INFO: renamed from: a */
    public final Context f97043a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC19176a0> f97044b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC19182f f97045c;

    /* JADX INFO: renamed from: d */
    public InterfaceC19182f f97046d;

    /* JADX INFO: renamed from: e */
    public InterfaceC19182f f97047e;

    /* JADX INFO: renamed from: f */
    public InterfaceC19182f f97048f;

    /* JADX INFO: renamed from: g */
    public InterfaceC19182f f97049g;

    /* JADX INFO: renamed from: h */
    public InterfaceC19182f f97050h;

    /* JADX INFO: renamed from: i */
    public InterfaceC19182f f97051i;

    /* JADX INFO: renamed from: j */
    public InterfaceC19182f f97052j;

    /* JADX INFO: renamed from: k */
    public InterfaceC19182f f97053k;

    public C19190n(Context context, String str, int i10, int i11, boolean z10) {
        this(context, new C19191o.b().m92722f(str).m92720d(i10).m92721e(i11).m92719c(z10).mo92679a());
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: c */
    public Map<String, List<String>> mo72530c() {
        InterfaceC19182f interfaceC19182f = this.f97053k;
        return interfaceC19182f == null ? Collections.EMPTY_MAP : interfaceC19182f.mo72530c();
    }

    @Override // p671v2.InterfaceC19182f
    public void close() throws IOException {
        InterfaceC19182f interfaceC19182f = this.f97053k;
        if (interfaceC19182f != null) {
            try {
                interfaceC19182f.close();
            } finally {
                this.f97053k = null;
            }
        }
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        InterfaceC19182f interfaceC19182f = this.f97053k;
        if (interfaceC19182f == null) {
            return null;
        }
        return interfaceC19182f.getUri();
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) throws IOException {
        C18598a.m90018g(this.f97053k == null);
        String scheme = c19189m.f97022a.getScheme();
        if (C18643w0.m90351A0(c19189m.f97022a)) {
            String path = c19189m.f97022a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f97053k = m92704s();
            } else {
                this.f97053k = m92701p();
            }
        } else if ("asset".equals(scheme)) {
            this.f97053k = m92701p();
        } else if ("content".equals(scheme)) {
            this.f97053k = m92702q();
        } else if ("rtmp".equals(scheme)) {
            this.f97053k = m92706u();
        } else if ("udp".equals(scheme)) {
            this.f97053k = m92707v();
        } else if ("data".equals(scheme)) {
            this.f97053k = m92703r();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f97053k = m92705t();
        } else {
            this.f97053k = this.f97045c;
        }
        return this.f97053k.mo72531l(c19189m);
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: n */
    public void mo72532n(InterfaceC19176a0 interfaceC19176a0) {
        C18598a.m90016e(interfaceC19176a0);
        this.f97045c.mo72532n(interfaceC19176a0);
        this.f97044b.add(interfaceC19176a0);
        m92708w(this.f97046d, interfaceC19176a0);
        m92708w(this.f97047e, interfaceC19176a0);
        m92708w(this.f97048f, interfaceC19176a0);
        m92708w(this.f97049g, interfaceC19176a0);
        m92708w(this.f97050h, interfaceC19176a0);
        m92708w(this.f97051i, interfaceC19176a0);
        m92708w(this.f97052j, interfaceC19176a0);
    }

    /* JADX INFO: renamed from: o */
    public final void m92700o(InterfaceC19182f interfaceC19182f) {
        for (int i10 = 0; i10 < this.f97044b.size(); i10++) {
            interfaceC19182f.mo72532n(this.f97044b.get(i10));
        }
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC19182f m92701p() {
        if (this.f97047e == null) {
            C19175a c19175a = new C19175a(this.f97043a);
            this.f97047e = c19175a;
            m92700o(c19175a);
        }
        return this.f97047e;
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC19182f m92702q() {
        if (this.f97048f == null) {
            C19180d c19180d = new C19180d(this.f97043a);
            this.f97048f = c19180d;
            m92700o(c19180d);
        }
        return this.f97048f;
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC19182f m92703r() {
        if (this.f97051i == null) {
            C19181e c19181e = new C19181e();
            this.f97051i = c19181e;
            m92700o(c19181e);
        }
        return this.f97051i;
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return ((InterfaceC19182f) C18598a.m90016e(this.f97053k)).read(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC19182f m92704s() {
        if (this.f97046d == null) {
            C19194r c19194r = new C19194r();
            this.f97046d = c19194r;
            m92700o(c19194r);
        }
        return this.f97046d;
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC19182f m92705t() {
        if (this.f97052j == null) {
            C19201y c19201y = new C19201y(this.f97043a);
            this.f97052j = c19201y;
            m92700o(c19201y);
        }
        return this.f97052j;
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC19182f m92706u() {
        if (this.f97049g == null) {
            try {
                InterfaceC19182f interfaceC19182f = (InterfaceC19182f) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f97049g = interfaceC19182f;
                m92700o(interfaceC19182f);
            } catch (ClassNotFoundException unused) {
                C18642w.m90344i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                C13026c.m70180a("Error instantiating RTMP extension", e10);
                return null;
            }
            if (this.f97049g == null) {
                this.f97049g = this.f97045c;
            }
        }
        return this.f97049g;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC19182f m92707v() {
        if (this.f97050h == null) {
            C19178b0 c19178b0 = new C19178b0();
            this.f97050h = c19178b0;
            m92700o(c19178b0);
        }
        return this.f97050h;
    }

    /* JADX INFO: renamed from: w */
    public final void m92708w(InterfaceC19182f interfaceC19182f, InterfaceC19176a0 interfaceC19176a0) {
        if (interfaceC19182f != null) {
            interfaceC19182f.mo72532n(interfaceC19176a0);
        }
    }

    /* JADX INFO: renamed from: v2.n$a */
    public static final class a implements InterfaceC19182f.a {

        /* JADX INFO: renamed from: a */
        public final Context f97054a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC19182f.a f97055b;

        /* JADX INFO: renamed from: c */
        public InterfaceC19176a0 f97056c;

        public a(Context context, InterfaceC19182f.a aVar) {
            this.f97054a = context.getApplicationContext();
            this.f97055b = (InterfaceC19182f.a) C18598a.m90016e(aVar);
        }

        @Override // p671v2.InterfaceC19182f.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C19190n mo92679a() {
            C19190n c19190n = new C19190n(this.f97054a, this.f97055b.mo92679a());
            InterfaceC19176a0 interfaceC19176a0 = this.f97056c;
            if (interfaceC19176a0 != null) {
                c19190n.mo72532n(interfaceC19176a0);
            }
            return c19190n;
        }

        public a(Context context) {
            this(context, new C19191o.b());
        }
    }

    public C19190n(Context context, boolean z10) {
        this(context, null, 8000, 8000, z10);
    }

    public C19190n(Context context, InterfaceC19182f interfaceC19182f) {
        this.f97043a = context.getApplicationContext();
        this.f97045c = (InterfaceC19182f) C18598a.m90016e(interfaceC19182f);
        this.f97044b = new ArrayList();
    }
}
