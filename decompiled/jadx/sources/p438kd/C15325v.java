package p438kd;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p278d8.C13026c;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: kd.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C15325v implements InterfaceC15317n {

    /* JADX INFO: renamed from: a */
    public final Context f82851a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC15313k0> f82852b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final InterfaceC15317n f82853c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15317n f82854d;

    /* JADX INFO: renamed from: e */
    public InterfaceC15317n f82855e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15317n f82856f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15317n f82857g;

    /* JADX INFO: renamed from: h */
    public InterfaceC15317n f82858h;

    /* JADX INFO: renamed from: i */
    public InterfaceC15317n f82859i;

    /* JADX INFO: renamed from: j */
    public InterfaceC15317n f82860j;

    /* JADX INFO: renamed from: k */
    public InterfaceC15317n f82861k;

    public C15325v(Context context, InterfaceC15317n interfaceC15317n) {
        this.f82851a = context.getApplicationContext();
        this.f82853c = (InterfaceC15317n) C15678a.m80393e(interfaceC15317n);
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: c */
    public Map<String, List<String>> mo79212c() {
        InterfaceC15317n interfaceC15317n = this.f82861k;
        return interfaceC15317n == null ? Collections.EMPTY_MAP : interfaceC15317n.mo79212c();
    }

    @Override // p438kd.InterfaceC15317n
    public void close() throws IOException {
        InterfaceC15317n interfaceC15317n = this.f82861k;
        if (interfaceC15317n != null) {
            try {
                interfaceC15317n.close();
            } finally {
                this.f82861k = null;
            }
        }
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        InterfaceC15317n interfaceC15317n = this.f82861k;
        if (interfaceC15317n == null) {
            return null;
        }
        return interfaceC15317n.getUri();
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws IOException {
        C15678a.m80394f(this.f82861k == null);
        String scheme = c15321r.f82795a.getScheme();
        if (C15703m0.m80649q0(c15321r.f82795a)) {
            String path = c15321r.f82795a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f82861k = m79255r();
            } else {
                this.f82861k = m79252o();
            }
        } else if ("asset".equals(scheme)) {
            this.f82861k = m79252o();
        } else if ("content".equals(scheme)) {
            this.f82861k = m79253p();
        } else if ("rtmp".equals(scheme)) {
            this.f82861k = m79257t();
        } else if ("udp".equals(scheme)) {
            this.f82861k = m79258u();
        } else if ("data".equals(scheme)) {
            this.f82861k = m79254q();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f82861k = m79256s();
        } else {
            this.f82861k = this.f82853c;
        }
        return this.f82861k.mo79138l(c15321r);
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: m */
    public void mo79196m(InterfaceC15313k0 interfaceC15313k0) {
        C15678a.m80393e(interfaceC15313k0);
        this.f82853c.mo79196m(interfaceC15313k0);
        this.f82852b.add(interfaceC15313k0);
        m79259v(this.f82854d, interfaceC15313k0);
        m79259v(this.f82855e, interfaceC15313k0);
        m79259v(this.f82856f, interfaceC15313k0);
        m79259v(this.f82857g, interfaceC15313k0);
        m79259v(this.f82858h, interfaceC15313k0);
        m79259v(this.f82859i, interfaceC15313k0);
        m79259v(this.f82860j, interfaceC15313k0);
    }

    /* JADX INFO: renamed from: n */
    public final void m79251n(InterfaceC15317n interfaceC15317n) {
        for (int i10 = 0; i10 < this.f82852b.size(); i10++) {
            interfaceC15317n.mo79196m(this.f82852b.get(i10));
        }
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC15317n m79252o() {
        if (this.f82855e == null) {
            C15296c c15296c = new C15296c(this.f82851a);
            this.f82855e = c15296c;
            m79251n(c15296c);
        }
        return this.f82855e;
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC15317n m79253p() {
        if (this.f82856f == null) {
            C15312k c15312k = new C15312k(this.f82851a);
            this.f82856f = c15312k;
            m79251n(c15312k);
        }
        return this.f82856f;
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC15317n m79254q() {
        if (this.f82859i == null) {
            C15316m c15316m = new C15316m();
            this.f82859i = c15316m;
            m79251n(c15316m);
        }
        return this.f82859i;
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC15317n m79255r() {
        if (this.f82854d == null) {
            C15293a0 c15293a0 = new C15293a0();
            this.f82854d = c15293a0;
            m79251n(c15293a0);
        }
        return this.f82854d;
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return ((InterfaceC15317n) C15678a.m80393e(this.f82861k)).read(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC15317n m79256s() {
        if (this.f82860j == null) {
            C15303f0 c15303f0 = new C15303f0(this.f82851a);
            this.f82860j = c15303f0;
            m79251n(c15303f0);
        }
        return this.f82860j;
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC15317n m79257t() {
        if (this.f82857g == null) {
            try {
                InterfaceC15317n interfaceC15317n = (InterfaceC15317n) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f82857g = interfaceC15317n;
                m79251n(interfaceC15317n);
            } catch (ClassNotFoundException unused) {
                C15710s.m80717i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                C13026c.m70180a("Error instantiating RTMP extension", e10);
                return null;
            }
            if (this.f82857g == null) {
                this.f82857g = this.f82853c;
            }
        }
        return this.f82857g;
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC15317n m79258u() {
        if (this.f82858h == null) {
            C15315l0 c15315l0 = new C15315l0();
            this.f82858h = c15315l0;
            m79251n(c15315l0);
        }
        return this.f82858h;
    }

    /* JADX INFO: renamed from: v */
    public final void m79259v(InterfaceC15317n interfaceC15317n, InterfaceC15313k0 interfaceC15313k0) {
        if (interfaceC15317n != null) {
            interfaceC15317n.mo79196m(interfaceC15313k0);
        }
    }

    /* JADX INFO: renamed from: kd.v$a */
    public static final class a implements InterfaceC15317n.a {

        /* JADX INFO: renamed from: a */
        public final Context f82862a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC15317n.a f82863b;

        /* JADX INFO: renamed from: c */
        public InterfaceC15313k0 f82864c;

        public a(Context context, InterfaceC15317n.a aVar) {
            this.f82862a = context.getApplicationContext();
            this.f82863b = aVar;
        }

        @Override // p438kd.InterfaceC15317n.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C15325v mo79147a() {
            C15325v c15325v = new C15325v(this.f82862a, this.f82863b.mo79147a());
            InterfaceC15313k0 interfaceC15313k0 = this.f82864c;
            if (interfaceC15313k0 != null) {
                c15325v.mo79196m(interfaceC15313k0);
            }
            return c15325v;
        }

        public a(Context context) {
            this(context, new C15326w.b());
        }
    }
}
