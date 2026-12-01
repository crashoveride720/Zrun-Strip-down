package com.zijun.zrun.model;

import com.zijun.zrun.model.WeatherResponse;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16258c0;
import mp.C16265d2;
import mp.C16272f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import no.InterfaceC16556a;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class WeatherResponse {
    public static final C12370a Companion = new C12370a(null);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f69752e = {null, null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.m1
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return WeatherResponse.m67118b();
        }
    })};

    /* JADX INFO: renamed from: a */
    public final String f69753a;

    /* JADX INFO: renamed from: b */
    public final String f69754b;

    /* JADX INFO: renamed from: c */
    public final String f69755c;

    /* JADX INFO: renamed from: d */
    public final List<C12371b> f69756d;

    public /* synthetic */ WeatherResponse(int i10, String str, String str2, String str3, List list, C16340s2 c16340s2) {
        if (15 != (i10 & 15)) {
            C16265d2.m82246a(i10, 15, WeatherResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.f69753a = str;
        this.f69754b = str2;
        this.f69755c = str3;
        this.f69756d = list;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m67118b() {
        return new C16272f(C12371b.a.f69763a);
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ void m67120f(WeatherResponse weatherResponse, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f69752e;
        interfaceC15833d.mo80917F(interfaceC15559f, 0, weatherResponse.f69753a);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, weatherResponse.f69754b);
        interfaceC15833d.mo80917F(interfaceC15559f, 2, weatherResponse.f69755c);
        interfaceC15833d.mo80928k(interfaceC15559f, 3, interfaceC20227iArr[3].getValue(), weatherResponse.f69756d);
    }

    /* JADX INFO: renamed from: d */
    public final List<C12371b> m67121d() {
        return this.f69756d;
    }

    /* JADX INFO: renamed from: e */
    public final String m67122e() {
        return this.f69755c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeatherResponse)) {
            return false;
        }
        WeatherResponse weatherResponse = (WeatherResponse) obj;
        return C15526s.m79938b(this.f69753a, weatherResponse.f69753a) && C15526s.m79938b(this.f69754b, weatherResponse.f69754b) && C15526s.m79938b(this.f69755c, weatherResponse.f69755c) && C15526s.m79938b(this.f69756d, weatherResponse.f69756d);
    }

    public int hashCode() {
        return (((((this.f69753a.hashCode() * 31) + this.f69754b.hashCode()) * 31) + this.f69755c.hashCode()) * 31) + this.f69756d.hashCode();
    }

    public String toString() {
        return "WeatherResponse(code=" + this.f69753a + ", msg=" + this.f69754b + ", source=" + this.f69755c + ", data=" + this.f69756d + ")";
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.WeatherResponse$b */
    @InterfaceC14683j
    public static final class C12371b {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: a */
        public final String f69757a;

        /* JADX INFO: renamed from: b */
        public final double f69758b;

        /* JADX INFO: renamed from: c */
        public final int f69759c;

        /* JADX INFO: renamed from: d */
        public final double f69760d;

        /* JADX INFO: renamed from: e */
        public final String f69761e;

        /* JADX INFO: renamed from: f */
        public final double f69762f;

        /* JADX INFO: renamed from: com.zijun.zrun.model.WeatherResponse$b$a */
        public static final /* synthetic */ class a implements InterfaceC16308m0<C12371b> {

            /* JADX INFO: renamed from: a */
            public static final a f69763a;
            private static final InterfaceC15559f descriptor;

            static {
                a aVar = new a();
                f69763a = aVar;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.WeatherResponse.Data", aVar, 6);
                c16285h2.m82291n("date", false);
                c16285h2.m82291n("temp_cur", false);
                c16285h2.m82291n("weather_id", false);
                c16285h2.m82291n("temp_min", false);
                c16285h2.m82291n("description", false);
                c16285h2.m82291n("temp_max", false);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final C12371b deserialize(InterfaceC15834e interfaceC15834e) {
                String strMo80888H;
                int i10;
                String strMo80888H2;
                int i11;
                double d10;
                double d11;
                double dMo80883C;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                if (interfaceC15832cMo80893c.mo80902o()) {
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    double dMo80883C2 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 1);
                    int iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                    double dMo80883C3 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 3);
                    i10 = 63;
                    strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                    i11 = iMo80894e;
                    d10 = dMo80883C2;
                    d11 = dMo80883C3;
                    dMo80883C = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 5);
                } else {
                    strMo80888H = null;
                    boolean z10 = true;
                    int iMo80894e2 = 0;
                    double dMo80883C4 = 0.0d;
                    double dMo80883C5 = 0.0d;
                    double dMo80883C6 = 0.0d;
                    String strMo80888H3 = null;
                    int i12 = 0;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        switch (iMo80945g) {
                            case -1:
                                z10 = false;
                                break;
                            case 0:
                                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                                i12 |= 1;
                                break;
                            case 1:
                                dMo80883C4 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 1);
                                i12 |= 2;
                                break;
                            case 2:
                                iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                                i12 |= 4;
                                break;
                            case 3:
                                dMo80883C5 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 3);
                                i12 |= 8;
                                break;
                            case 4:
                                strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                                i12 |= 16;
                                break;
                            case 5:
                                dMo80883C6 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 5);
                                i12 |= 32;
                                break;
                            default:
                                C14528d0.m75867a(iMo80945g);
                                return null;
                        }
                    }
                    i10 = i12;
                    strMo80888H2 = strMo80888H3;
                    i11 = iMo80894e2;
                    d10 = dMo80883C4;
                    d11 = dMo80883C5;
                    dMo80883C = dMo80883C6;
                }
                String str = strMo80888H;
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new C12371b(i10, str, d10, i11, d11, strMo80888H2, dMo80883C, null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, C12371b c12371b) {
                interfaceC15835f.getClass();
                c12371b.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                C12371b.m67125e(c12371b, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                C16360x2 c16360x2 = C16360x2.f85588a;
                C16258c0 c16258c0 = C16258c0.f85428a;
                return new InterfaceC14675b[]{c16360x2, c16258c0, C16354w0.f85579a, c16258c0, c16360x2, c16258c0};
            }

            @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
            public final InterfaceC15559f getDescriptor() {
                return descriptor;
            }

            @Override // mp.InterfaceC16308m0
            public InterfaceC14675b<?>[] typeParametersSerializers() {
                return super.typeParametersSerializers();
            }
        }

        public /* synthetic */ C12371b(int i10, String str, double d10, int i11, double d11, String str2, double d12, C16340s2 c16340s2) {
            if (63 != (i10 & 63)) {
                C16265d2.m82246a(i10, 63, a.f69763a.getDescriptor());
            }
            this.f69757a = str;
            this.f69758b = d10;
            this.f69759c = i11;
            this.f69760d = d11;
            this.f69761e = str2;
            this.f69762f = d12;
        }

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ void m67125e(C12371b c12371b, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c12371b.f69757a);
            interfaceC15833d.mo80925h(interfaceC15559f, 1, c12371b.f69758b);
            interfaceC15833d.mo80932o(interfaceC15559f, 2, c12371b.f69759c);
            interfaceC15833d.mo80925h(interfaceC15559f, 3, c12371b.f69760d);
            interfaceC15833d.mo80917F(interfaceC15559f, 4, c12371b.f69761e);
            interfaceC15833d.mo80925h(interfaceC15559f, 5, c12371b.f69762f);
        }

        /* JADX INFO: renamed from: a */
        public final double m67126a() {
            return this.f69758b;
        }

        /* JADX INFO: renamed from: b */
        public final double m67127b() {
            return this.f69762f;
        }

        /* JADX INFO: renamed from: c */
        public final double m67128c() {
            return this.f69760d;
        }

        /* JADX INFO: renamed from: d */
        public final int m67129d() {
            return this.f69759c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12371b)) {
                return false;
            }
            C12371b c12371b = (C12371b) obj;
            return C15526s.m79938b(this.f69757a, c12371b.f69757a) && Double.compare(this.f69758b, c12371b.f69758b) == 0 && this.f69759c == c12371b.f69759c && Double.compare(this.f69760d, c12371b.f69760d) == 0 && C15526s.m79938b(this.f69761e, c12371b.f69761e) && Double.compare(this.f69762f, c12371b.f69762f) == 0;
        }

        public int hashCode() {
            return (((((((((this.f69757a.hashCode() * 31) + Double.hashCode(this.f69758b)) * 31) + Integer.hashCode(this.f69759c)) * 31) + Double.hashCode(this.f69760d)) * 31) + this.f69761e.hashCode()) * 31) + Double.hashCode(this.f69762f);
        }

        public String toString() {
            return "Data(date=" + this.f69757a + ", tempCur=" + this.f69758b + ", weatherId=" + this.f69759c + ", tempMin=" + this.f69760d + ", description=" + this.f69761e + ", tempMax=" + this.f69762f + ")";
        }

        /* JADX INFO: renamed from: com.zijun.zrun.model.WeatherResponse$b$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<C12371b> serializer() {
                return a.f69763a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }

        public C12371b(String str, double d10, int i10, double d11, String str2, double d12) {
            str.getClass();
            str2.getClass();
            this.f69757a = str;
            this.f69758b = d10;
            this.f69759c = i10;
            this.f69760d = d11;
            this.f69761e = str2;
            this.f69762f = d12;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.WeatherResponse$a */
    public static final class C12370a {
        public C12370a() {
        }

        public final InterfaceC14675b<WeatherResponse> serializer() {
            return WeatherResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ C12370a(C15509j c15509j) {
            this();
        }
    }
}
