package com.bumptech.glide.load.data;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.IOException;
import java.io.InputStream;
import p555p8.InterfaceC17417b;
import p677v8.C19269y;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C8224k implements InterfaceC8218e<InputStream> {

    /* JADX INFO: renamed from: a */
    public final C19269y f39878a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.k$a */
    public static final class a implements InterfaceC8218e.a<InputStream> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17417b f39879a;

        public a(InterfaceC17417b interfaceC17417b) {
            this.f39879a = interfaceC17417b;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8218e.a
        /* JADX INFO: renamed from: a */
        public Class<InputStream> mo43680a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8218e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8218e<InputStream> mo43681b(InputStream inputStream) {
            return new C8224k(inputStream, this.f39879a);
        }
    }

    public C8224k(InputStream inputStream, InterfaceC17417b interfaceC17417b) {
        C19269y c19269y = new C19269y(inputStream, interfaceC17417b);
        this.f39878a = c19269y;
        c19269y.mark(BmLocated.ALIGN_LEFT_TOP);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8218e
    /* JADX INFO: renamed from: b */
    public void mo43678b() {
        this.f39878a.m93021j();
    }

    /* JADX INFO: renamed from: c */
    public void m43711c() {
        this.f39878a.m93020g();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8218e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream mo43677a() throws IOException {
        this.f39878a.reset();
        return this.f39878a;
    }
}
