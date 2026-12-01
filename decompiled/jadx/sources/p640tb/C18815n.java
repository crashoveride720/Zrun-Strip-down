package p640tb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.metadata.C8549a;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import md.C15959h;
import md.InterfaceC15975x;
import p278d8.C13026c;
import p413jc.C14824j;
import p413jc.InterfaceC14826l;
import p413jc.InterfaceC14831q;
import p437kc.InterfaceC15290d;
import p456ld.C15710s;
import p495nd.C16451b;
import p679vb.C19291d0;
import p679vb.C19294f;
import p679vb.C19321z;
import p679vb.InterfaceC19313r;
import p679vb.InterfaceC19314s;
import p755yc.C20620m;
import p755yc.InterfaceC20619l;

/* JADX INFO: renamed from: tb.n */
/* JADX INFO: loaded from: classes3.dex */
public class C18815n implements InterfaceC18764c3 {

    /* JADX INFO: renamed from: a */
    public final Context f95580a;

    /* JADX INFO: renamed from: e */
    public boolean f95584e;

    /* JADX INFO: renamed from: g */
    public boolean f95586g;

    /* JADX INFO: renamed from: h */
    public boolean f95587h;

    /* JADX INFO: renamed from: i */
    public boolean f95588i;

    /* JADX INFO: renamed from: b */
    public final C14824j f95581b = new C14824j();

    /* JADX INFO: renamed from: c */
    public int f95582c = 0;

    /* JADX INFO: renamed from: d */
    public long f95583d = 5000;

    /* JADX INFO: renamed from: f */
    public InterfaceC14831q f95585f = InterfaceC14831q.f80875a;

    public C18815n(Context context) {
        this.f95580a = context;
    }

    @Override // p640tb.InterfaceC18764c3
    /* JADX INFO: renamed from: a */
    public InterfaceC18872z2[] mo91033a(Handler handler, InterfaceC15975x interfaceC15975x, InterfaceC19313r interfaceC19313r, InterfaceC20619l interfaceC20619l, InterfaceC15290d interfaceC15290d) {
        Handler handler2;
        ArrayList<InterfaceC18872z2> arrayList = new ArrayList<>();
        m91403h(this.f95580a, this.f95582c, this.f95585f, this.f95584e, handler, interfaceC15975x, this.f95583d, arrayList);
        InterfaceC19314s interfaceC19314sM91398c = m91398c(this.f95580a, this.f95586g, this.f95587h, this.f95588i);
        if (interfaceC19314sM91398c != null) {
            handler2 = handler;
            m91397b(this.f95580a, this.f95582c, this.f95585f, this.f95584e, interfaceC19314sM91398c, handler2, interfaceC19313r, arrayList);
        } else {
            handler2 = handler;
        }
        m91402g(this.f95580a, interfaceC20619l, handler2.getLooper(), this.f95582c, arrayList);
        m91400e(this.f95580a, interfaceC15290d, handler2.getLooper(), this.f95582c, arrayList);
        m91399d(this.f95580a, this.f95582c, arrayList);
        m91401f(this.f95580a, handler2, this.f95582c, arrayList);
        return (InterfaceC18872z2[]) arrayList.toArray(new InterfaceC18872z2[0]);
    }

    /* JADX INFO: renamed from: b */
    public void m91397b(Context context, int i10, InterfaceC14831q interfaceC14831q, boolean z10, InterfaceC19314s interfaceC19314s, Handler handler, InterfaceC19313r interfaceC19313r, ArrayList<InterfaceC18872z2> arrayList) {
        int i11;
        int i12;
        arrayList.add(new C19291d0(context, m91404i(), interfaceC14831q, z10, handler, interfaceC19313r, interfaceC19314s));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    arrayList.add(size, (InterfaceC18872z2) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC19313r.class, InterfaceC19314s.class).newInstance(handler, interfaceC19313r, interfaceC19314s));
                    C15710s.m80714f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i11;
                    i11 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i12 = i11 + 1;
                    try {
                        arrayList.add(i11, (InterfaceC18872z2) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC19313r.class, InterfaceC19314s.class).newInstance(handler, interfaceC19313r, interfaceC19314s));
                        C15710s.m80714f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i11 = i12;
                        i12 = i11;
                    }
                } catch (Exception e10) {
                    C13026c.m70180a("Error instantiating FLAC extension", e10);
                    return;
                }
            } catch (ClassNotFoundException unused4) {
            }
            try {
                arrayList.add(i12, (InterfaceC18872z2) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC19313r.class, InterfaceC19314s.class).newInstance(handler, interfaceC19313r, interfaceC19314s));
                C15710s.m80714f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e11) {
                C13026c.m70180a("Error instantiating FFmpeg extension", e11);
            }
        } catch (Exception e12) {
            C13026c.m70180a("Error instantiating Opus extension", e12);
        }
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC19314s m91398c(Context context, boolean z10, boolean z11, boolean z12) {
        return new C19321z.e().m93429g(C19294f.m93226c(context)).m93431i(z10).m93430h(z11).m93432j(z12 ? 1 : 0).m93428f();
    }

    /* JADX INFO: renamed from: d */
    public void m91399d(Context context, int i10, ArrayList<InterfaceC18872z2> arrayList) {
        arrayList.add(new C16451b());
    }

    /* JADX INFO: renamed from: e */
    public void m91400e(Context context, InterfaceC15290d interfaceC15290d, Looper looper, int i10, ArrayList<InterfaceC18872z2> arrayList) {
        arrayList.add(new C8549a(interfaceC15290d, looper));
    }

    /* JADX INFO: renamed from: f */
    public void m91401f(Context context, Handler handler, int i10, ArrayList<InterfaceC18872z2> arrayList) {
    }

    /* JADX INFO: renamed from: g */
    public void m91402g(Context context, InterfaceC20619l interfaceC20619l, Looper looper, int i10, ArrayList<InterfaceC18872z2> arrayList) {
        arrayList.add(new C20620m(interfaceC20619l, looper));
    }

    /* JADX INFO: renamed from: h */
    public void m91403h(Context context, int i10, InterfaceC14831q interfaceC14831q, boolean z10, Handler handler, InterfaceC15975x interfaceC15975x, long j10, ArrayList<InterfaceC18872z2> arrayList) {
        String str;
        Integer num;
        int i11;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        arrayList.add(new C15959h(context, m91404i(), interfaceC14831q, j10, z10, handler, interfaceC15975x, 50));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                Constructor<?> constructor = Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, InterfaceC15975x.class, cls);
                num = 50;
                try {
                    i11 = size + 1;
                    try {
                        arrayList.add(size, (InterfaceC18872z2) constructor.newInstance(Long.valueOf(j10), handler, interfaceC15975x, 50));
                        str = "DefaultRenderersFactory";
                        try {
                            C15710s.m80714f(str, "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i11;
                            i11 = size;
                        }
                    } catch (ClassNotFoundException unused2) {
                        str = "DefaultRenderersFactory";
                    }
                } catch (ClassNotFoundException unused3) {
                    str = "DefaultRenderersFactory";
                }
            } catch (ClassNotFoundException unused4) {
                str = "DefaultRenderersFactory";
                num = 50;
            }
            try {
                arrayList.add(i11, (InterfaceC18872z2) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, InterfaceC15975x.class, cls).newInstance(Long.valueOf(j10), handler, interfaceC15975x, num));
                C15710s.m80714f(str, "Loaded Libgav1VideoRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e10) {
                C13026c.m70180a("Error instantiating AV1 extension", e10);
            }
        } catch (Exception e11) {
            C13026c.m70180a("Error instantiating VP9 extension", e11);
        }
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC14826l.b m91404i() {
        return this.f95581b;
    }
}
