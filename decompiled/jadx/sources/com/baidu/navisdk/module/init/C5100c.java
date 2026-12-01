package com.baidu.navisdk.module.init;

import android.text.TextUtils;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4676b;
import com.baidu.navisdk.framework.interfaces.voice.InterfaceC4741a;
import com.baidu.navisdk.framework.interfaces.walk.InterfaceC4743a;
import com.baidu.navisdk.module.page.InterfaceC5202b;
import com.baidu.navisdk.util.http.center.InterfaceC7337k;
import com.baidu.navisdk.util.worker.AbstractC7419d;
import com.baidu.navisdk.util.worker.loop.InterfaceC7430e;

/* JADX INFO: renamed from: com.baidu.navisdk.module.init.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5100c {

    /* JADX INFO: renamed from: a */
    public final String f24591a;

    /* JADX INFO: renamed from: b */
    public final String f24592b;

    /* JADX INFO: renamed from: c */
    public final String f24593c;

    /* JADX INFO: renamed from: d */
    public final String f24594d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4676b f24595e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC7430e f24596f;

    /* JADX INFO: renamed from: g */
    public final AbstractC7419d f24597g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC7337k f24598h;

    /* JADX INFO: renamed from: i */
    public final C4666b.a f24599i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC5202b f24600j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC4741a f24601k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC4743a f24602l;

    /* JADX INFO: renamed from: m */
    public final String f24603m;

    /* JADX INFO: renamed from: n */
    public final String f24604n;

    /* JADX INFO: renamed from: o */
    public final int f24605o;

    /* JADX INFO: renamed from: p */
    public C4658d.f f24606p;

    public C5100c(String str, String str2, String str3, String str4, InterfaceC4676b interfaceC4676b, InterfaceC7430e interfaceC7430e, AbstractC7419d abstractC7419d, InterfaceC7337k interfaceC7337k, C4666b.a aVar, InterfaceC5202b interfaceC5202b, String str5, String str6, int i10, C4658d.f fVar, InterfaceC4741a interfaceC4741a, InterfaceC4743a interfaceC4743a) {
        this.f24591a = str;
        this.f24592b = str2;
        this.f24593c = str3;
        this.f24594d = str4;
        this.f24595e = interfaceC4676b;
        this.f24596f = interfaceC7430e;
        this.f24597g = abstractC7419d;
        this.f24598h = interfaceC7337k;
        this.f24599i = aVar;
        this.f24600j = interfaceC5202b;
        this.f24603m = str5;
        this.f24604n = str6;
        this.f24605o = i10;
        this.f24606p = fVar;
        this.f24601k = interfaceC4741a;
        this.f24602l = interfaceC4743a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m23447a() {
        return (TextUtils.isEmpty(this.f24591a) || TextUtils.isEmpty(this.f24592b) || TextUtils.isEmpty(this.f24593c) || TextUtils.isEmpty(this.f24594d) || this.f24595e == null || this.f24596f == null || this.f24597g == null || this.f24598h == null || this.f24599i == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4741a m23448b() {
        return this.f24601k;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC4743a m23449c() {
        return this.f24602l;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f24607a;

        /* JADX INFO: renamed from: b */
        private String f24608b;

        /* JADX INFO: renamed from: c */
        private String f24609c;

        /* JADX INFO: renamed from: d */
        private String f24610d;

        /* JADX INFO: renamed from: e */
        private InterfaceC4676b f24611e;

        /* JADX INFO: renamed from: f */
        private InterfaceC7430e f24612f;

        /* JADX INFO: renamed from: g */
        private AbstractC7419d f24613g;

        /* JADX INFO: renamed from: h */
        private InterfaceC7337k f24614h;

        /* JADX INFO: renamed from: i */
        private C4666b.a f24615i;

        /* JADX INFO: renamed from: j */
        private InterfaceC5202b f24616j;

        /* JADX INFO: renamed from: k */
        private String f24617k;

        /* JADX INFO: renamed from: l */
        private String f24618l;

        /* JADX INFO: renamed from: m */
        private InterfaceC4741a f24619m;

        /* JADX INFO: renamed from: n */
        private InterfaceC4743a f24620n;

        /* JADX INFO: renamed from: o */
        private int f24621o = -1;

        /* JADX INFO: renamed from: p */
        public C4658d.f f24622p;

        /* JADX INFO: renamed from: a */
        public C5100c m23456a() {
            return new C5100c(this.f24607a, this.f24608b, this.f24609c, this.f24610d, this.f24611e, this.f24612f, this.f24613g, this.f24614h, this.f24615i, this.f24616j, this.f24617k, this.f24618l, this.f24621o, this.f24622p, this.f24619m, this.f24620n);
        }

        /* JADX INFO: renamed from: b */
        public a m23457b(String str) {
            this.f24608b = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m23458c(String str) {
            this.f24610d = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m23459d(String str) {
            this.f24609c = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m23451a(InterfaceC4676b interfaceC4676b) {
            this.f24611e = interfaceC4676b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m23454a(InterfaceC7430e interfaceC7430e) {
            this.f24612f = interfaceC7430e;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m23453a(AbstractC7419d abstractC7419d) {
            this.f24613g = abstractC7419d;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m23452a(InterfaceC7337k interfaceC7337k) {
            this.f24614h = interfaceC7337k;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m23450a(C4666b.a aVar) {
            this.f24615i = aVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m23455a(String str) {
            this.f24607a = str;
            return this;
        }
    }
}
