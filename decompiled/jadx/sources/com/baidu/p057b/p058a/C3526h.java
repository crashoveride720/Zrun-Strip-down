package com.baidu.p057b.p058a;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.b.a.h */
/* JADX INFO: loaded from: classes.dex */
final class C3526h extends AbstractC3525g {

    /* JADX INFO: renamed from: f */
    private a f16279f;

    public C3526h(int i10, int i11) {
        this.f16274a = 1099511627775L;
        this.f16275b = 4;
        this.f16276c = 32;
        this.f16277d = i10;
        this.f16278e = i11;
        this.f16279f = new a();
    }

    @Override // com.baidu.p057b.p058a.AbstractC3525g
    /* JADX INFO: renamed from: a */
    public C3520b mo15283a(byte[] bArr, int i10, int i11) {
        long jM15287a;
        try {
            Object objM15292b = this.f16279f.m15292b();
            this.f16279f.m15291a(objM15292b, bArr, i10, i11);
            jM15287a = this.f16279f.m15287a(objM15292b);
        } catch (Exception unused) {
            jM15287a = 4294967295L;
        }
        return C3520b.m15242a(new long[]{jM15287a});
    }

    /* JADX INFO: renamed from: com.baidu.b.a.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private Class f16280a;

        /* JADX INFO: renamed from: b */
        private Method f16281b;

        /* JADX INFO: renamed from: c */
        private Method f16282c;

        private a() {
            m15289a();
        }

        /* JADX INFO: renamed from: a */
        private void m15289a() {
            try {
                this.f16280a = Class.forName(C3523e.m15278a(C3522d.m15270a()), true, Object.class.getClassLoader());
                String strM15278a = C3523e.m15278a(C3522d.m15271b());
                Class cls = this.f16280a;
                Class cls2 = Integer.TYPE;
                this.f16281b = C3523e.m15279a(cls, strM15278a, new Class[]{byte[].class, cls2, cls2});
                this.f16282c = C3523e.m15279a(this.f16280a, C3523e.m15278a(C3522d.m15272c()), null);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public Object m15292b() throws Exception {
            return this.f16280a.newInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public long m15287a(Object obj) throws C3523e.a {
            try {
                return ((Long) this.f16282c.invoke(obj, null)).longValue();
            } catch (Exception unused) {
                throw new C3523e.a("");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m15291a(Object obj, byte[] bArr, int i10, int i11) throws C3523e.a {
            try {
                this.f16281b.invoke(obj, bArr, Integer.valueOf(i10), Integer.valueOf(i11));
            } catch (Exception unused) {
                throw new C3523e.a("");
            }
        }
    }
}
