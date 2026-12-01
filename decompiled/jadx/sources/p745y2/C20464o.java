package p745y2;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.baidu.p055ar.C3119f0;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import p004a3.C0103p0;
import p004a3.C0123z0;
import p004a3.InterfaceC0120y;
import p004a3.InterfaceC0122z;
import p041c3.C2101a;
import p041c3.C2106f;
import p041c3.InterfaceC2102b;
import p273d3.C12969j;
import p273d3.InterfaceC12960e0;
import p273d3.InterfaceC12983q;
import p296e3.C13263c;
import p296e3.InterfaceC13262b;
import p344g3.C13826i;
import p344g3.InterfaceC13825h;
import p428k3.C15211k;
import p428k3.InterfaceC15214l0;
import p449l3.C15628b;
import p631t2.C18642w;

/* JADX INFO: renamed from: y2.o */
/* JADX INFO: loaded from: classes.dex */
public class C20464o implements InterfaceC20385a4 {

    /* JADX INFO: renamed from: a */
    public final Context f100808a;

    /* JADX INFO: renamed from: b */
    public final C12969j f100809b;

    /* JADX INFO: renamed from: e */
    public boolean f100812e;

    /* JADX INFO: renamed from: g */
    public boolean f100814g;

    /* JADX INFO: renamed from: h */
    public boolean f100815h;

    /* JADX INFO: renamed from: i */
    public boolean f100816i;

    /* JADX INFO: renamed from: j */
    public boolean f100817j;

    /* JADX INFO: renamed from: l */
    public boolean f100819l;

    /* JADX INFO: renamed from: c */
    public int f100810c = 0;

    /* JADX INFO: renamed from: d */
    public long f100811d = 5000;

    /* JADX INFO: renamed from: f */
    public InterfaceC12960e0 f100813f = InterfaceC12960e0.f73381a;

    /* JADX INFO: renamed from: k */
    public long f100818k = -9223372036854775807L;

    public C20464o(Context context) {
        this.f100808a = context;
        this.f100809b = new C12969j(context);
    }

    @Override // p745y2.InterfaceC20385a4
    /* JADX INFO: renamed from: a */
    public InterfaceC20513w3[] mo94963a(Handler handler, InterfaceC15214l0 interfaceC15214l0, InterfaceC0120y interfaceC0120y, InterfaceC13825h interfaceC13825h, InterfaceC13262b interfaceC13262b) {
        Handler handler2;
        ArrayList<InterfaceC20513w3> arrayList = new ArrayList<>();
        m96523l(this.f100808a, this.f100810c, this.f100813f, this.f100812e, handler, interfaceC15214l0, this.f100811d, arrayList);
        InterfaceC0122z interfaceC0122zM96515d = m96515d(this.f100808a, this.f100814g, this.f100815h);
        if (interfaceC0122zM96515d != null) {
            handler2 = handler;
            m96514c(this.f100808a, this.f100810c, this.f100813f, this.f100812e, interfaceC0122zM96515d, handler2, interfaceC0120y, arrayList);
        } else {
            handler2 = handler;
        }
        m96522k(this.f100808a, interfaceC13825h, handler2.getLooper(), this.f100810c, arrayList);
        m96519h(this.f100808a, interfaceC13262b, handler2.getLooper(), this.f100810c, arrayList);
        m96516e(this.f100808a, this.f100810c, arrayList);
        m96517f(this.f100808a, arrayList);
        m96520i(this.f100808a, handler2, this.f100810c, arrayList);
        return (InterfaceC20513w3[]) arrayList.toArray(new InterfaceC20513w3[0]);
    }

    @Override // p745y2.InterfaceC20385a4
    /* JADX INFO: renamed from: b */
    public InterfaceC20513w3 mo96201b(InterfaceC20513w3 interfaceC20513w3, Handler handler, InterfaceC15214l0 interfaceC15214l0, InterfaceC0120y interfaceC0120y, InterfaceC13825h interfaceC13825h, InterfaceC13262b interfaceC13262b) {
        if (interfaceC20513w3.mo96434f() == 2) {
            return m96521j(interfaceC20513w3, this.f100808a, this.f100810c, this.f100813f, this.f100812e, handler, interfaceC15214l0, this.f100811d);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m96514c(Context context, int i10, InterfaceC12960e0 interfaceC12960e0, boolean z10, InterfaceC0122z interfaceC0122z, Handler handler, InterfaceC0120y interfaceC0120y, ArrayList<InterfaceC20513w3> arrayList) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        arrayList.add(new C0123z0(context, m96524m(), interfaceC12960e0, z10, handler, interfaceC0120y, interfaceC0122z));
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
                    arrayList.add(size, (InterfaceC20513w3) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, InterfaceC0120y.class, InterfaceC0122z.class).newInstance(context, handler, interfaceC0120y, interfaceC0122z));
                    C18642w.m90342g("DefaultRenderersFactory", "Loaded MidiRenderer.");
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
                        arrayList.add(i11, (InterfaceC20513w3) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC0120y.class, InterfaceC0122z.class).newInstance(handler, interfaceC0120y, interfaceC0122z));
                        C18642w.m90342g("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i11 = i12;
                        i12 = i11;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    try {
                        i13 = i12 + 1;
                        try {
                            arrayList.add(i12, (InterfaceC20513w3) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC0120y.class, InterfaceC0122z.class).newInstance(handler, interfaceC0120y, interfaceC0122z));
                            C18642w.m90342g("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i12 = i13;
                            i13 = i12;
                        }
                    } catch (ClassNotFoundException unused6) {
                    }
                    try {
                        try {
                            i14 = i13 + 1;
                            try {
                                arrayList.add(i13, (InterfaceC20513w3) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC0120y.class, InterfaceC0122z.class).newInstance(handler, interfaceC0120y, interfaceC0122z));
                                C18642w.m90342g("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused7) {
                                i13 = i14;
                                i14 = i13;
                            }
                        } catch (Exception e10) {
                            C3119f0.m13693a("Error instantiating FFmpeg extension", e10);
                            return;
                        }
                    } catch (ClassNotFoundException unused8) {
                    }
                    try {
                        try {
                            i15 = i14 + 1;
                            try {
                                arrayList.add(i14, (InterfaceC20513w3) Class.forName("androidx.media3.decoder.iamf.LibiamfAudioRenderer").getConstructor(Context.class, Handler.class, InterfaceC0120y.class, InterfaceC0122z.class).newInstance(context, handler, interfaceC0120y, interfaceC0122z));
                                C18642w.m90342g("DefaultRenderersFactory", "Loaded LibiamfAudioRenderer.");
                            } catch (ClassNotFoundException unused9) {
                                i14 = i15;
                                i15 = i14;
                            }
                        } catch (Exception e11) {
                            C3119f0.m13693a("Error instantiating IAMF extension", e11);
                            return;
                        }
                    } catch (ClassNotFoundException unused10) {
                    }
                    try {
                        arrayList.add(i15, (InterfaceC20513w3) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, InterfaceC0120y.class, InterfaceC0122z.class).newInstance(handler, interfaceC0120y, interfaceC0122z));
                        C18642w.m90342g("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                    } catch (ClassNotFoundException unused11) {
                    } catch (Exception e12) {
                        C3119f0.m13693a("Error instantiating MPEG-H extension", e12);
                    }
                } catch (Exception e13) {
                    C3119f0.m13693a("Error instantiating FLAC extension", e13);
                }
            } catch (Exception e14) {
                C3119f0.m13693a("Error instantiating Opus extension", e14);
            }
        } catch (Exception e15) {
            C3119f0.m13693a("Error instantiating MIDI extension", e15);
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0122z m96515d(Context context, boolean z10, boolean z11) {
        return new C0103p0.g(context).m517m(z10).m516l(z11).m515k();
    }

    /* JADX INFO: renamed from: e */
    public void m96516e(Context context, int i10, ArrayList<InterfaceC20513w3> arrayList) {
        arrayList.add(new C15628b());
    }

    /* JADX INFO: renamed from: f */
    public void m96517f(Context context, ArrayList<InterfaceC20513w3> arrayList) {
        m96518g(arrayList);
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public void m96518g(ArrayList<InterfaceC20513w3> arrayList) {
        arrayList.add(new C2106f(m96525n(this.f100808a), null));
    }

    /* JADX INFO: renamed from: h */
    public void m96519h(Context context, InterfaceC13262b interfaceC13262b, Looper looper, int i10, ArrayList<InterfaceC20513w3> arrayList) {
        arrayList.add(new C13263c(interfaceC13262b, looper));
        arrayList.add(new C13263c(interfaceC13262b, looper));
    }

    /* JADX INFO: renamed from: i */
    public void m96520i(Context context, Handler handler, int i10, ArrayList<InterfaceC20513w3> arrayList) {
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC20513w3 m96521j(InterfaceC20513w3 interfaceC20513w3, Context context, int i10, InterfaceC12960e0 interfaceC12960e0, boolean z10, Handler handler, InterfaceC15214l0 interfaceC15214l0, long j10) {
        if (!this.f100816i || interfaceC20513w3.getClass() != C15211k.class) {
            return null;
        }
        C15211k.d dVarM78602p = new C15211k.d(context).m78605s(m96524m()).m78610x(interfaceC12960e0).m78604r(j10).m78606t(z10).m78607u(handler).m78608v(interfaceC15214l0).m78609w(50).m78603q(this.f100817j).m78602p(this.f100818k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarM78602p = dVarM78602p.m78601o(this.f100819l);
        }
        return dVarM78602p.m78600n();
    }

    /* JADX INFO: renamed from: k */
    public void m96522k(Context context, InterfaceC13825h interfaceC13825h, Looper looper, int i10, ArrayList<InterfaceC20513w3> arrayList) {
        arrayList.add(new C13826i(interfaceC13825h, looper));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /* JADX INFO: renamed from: l */
    public void m96523l(Context context, int i10, InterfaceC12960e0 interfaceC12960e0, boolean z10, Handler handler, InterfaceC15214l0 interfaceC15214l0, long j10, ArrayList<InterfaceC20513w3> arrayList) {
        char c10;
        int i11;
        int i12;
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        C15211k.d dVarM78602p = new C15211k.d(context).m78605s(m96524m()).m78610x(interfaceC12960e0).m78604r(j10).m78606t(z10).m78607u(handler).m78608v(interfaceC15214l0).m78609w(50).m78603q(this.f100817j).m78602p(this.f100818k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarM78602p = dVarM78602p.m78601o(this.f100819l);
        }
        arrayList.add(dVarM78602p.m78600n());
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                c10 = 2;
                try {
                    i11 = size + 1;
                    try {
                        arrayList.add(size, (InterfaceC20513w3) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, InterfaceC15214l0.class, cls).newInstance(Long.valueOf(j10), handler, interfaceC15214l0, 50));
                        C18642w.m90342g("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i11;
                        i11 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                }
            } catch (Exception e10) {
                C3119f0.m13693a("Error instantiating VP9 extension", e10);
                return;
            }
        } catch (ClassNotFoundException unused3) {
            c10 = 2;
        }
        try {
            try {
                Class<?> cls3 = Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer");
                Class<?>[] clsArr = new Class[4];
                clsArr[0] = cls2;
                clsArr[1] = Handler.class;
                clsArr[c10] = InterfaceC15214l0.class;
                clsArr[3] = cls;
                Constructor<?> constructor = cls3.getConstructor(clsArr);
                Object[] objArr = new Object[4];
                objArr[0] = Long.valueOf(j10);
                objArr[1] = handler;
                objArr[c10] = interfaceC15214l0;
                objArr[3] = 50;
                InterfaceC20513w3 interfaceC20513w3 = (InterfaceC20513w3) constructor.newInstance(objArr);
                i12 = i11 + 1;
                try {
                    arrayList.add(i11, interfaceC20513w3);
                    C18642w.m90342g("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                } catch (ClassNotFoundException unused4) {
                    i11 = i12;
                    i12 = i11;
                }
            } catch (ClassNotFoundException unused5) {
            }
            try {
                Class<?> cls4 = Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer");
                Class<?>[] clsArr2 = new Class[4];
                clsArr2[0] = cls2;
                clsArr2[1] = Handler.class;
                clsArr2[c10] = InterfaceC15214l0.class;
                clsArr2[3] = cls;
                Constructor<?> constructor2 = cls4.getConstructor(clsArr2);
                Object[] objArr2 = new Object[4];
                objArr2[0] = Long.valueOf(j10);
                objArr2[1] = handler;
                objArr2[c10] = interfaceC15214l0;
                objArr2[3] = 50;
                arrayList.add(i12, (InterfaceC20513w3) constructor2.newInstance(objArr2));
                C18642w.m90342g("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
            } catch (ClassNotFoundException unused6) {
            } catch (Exception e11) {
                C3119f0.m13693a("Error instantiating FFmpeg extension", e11);
            }
        } catch (Exception e12) {
            C3119f0.m13693a("Error instantiating AV1 extension", e12);
        }
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC12983q.b m96524m() {
        return this.f100809b;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC2102b.a m96525n(Context context) {
        return new C2101a.c(context);
    }
}
