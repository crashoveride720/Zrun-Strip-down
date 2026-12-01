package tk;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.zijun.oboelib.oboe.OboeRecorder;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p490n6.C16412h0;
import p508o6.C16666h;
import p614rp.C18248r0;
import p687vo.C19605c;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20847h;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: tk.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C18901c {

    /* JADX INFO: renamed from: w */
    public static final a f96049w = new a(null);

    /* JADX INFO: renamed from: a */
    public final Context f96050a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2058w<e> f96051b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2041k0<e> f96052c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2058w<Long> f96053d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2041k0<Long> f96054e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC2057v<byte[]> f96055f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2021a0<byte[]> f96056g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20877n0 f96057h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20820b2 f96058i;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f96059j;

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f96060k;

    /* JADX INFO: renamed from: l */
    public final AtomicLong f96061l;

    /* JADX INFO: renamed from: m */
    public final AtomicLong f96062m;

    /* JADX INFO: renamed from: n */
    public OboeRecorder f96063n;

    /* JADX INFO: renamed from: o */
    public c f96064o;

    /* JADX INFO: renamed from: p */
    public int f96065p;

    /* JADX INFO: renamed from: q */
    public int f96066q;

    /* JADX INFO: renamed from: r */
    public File f96067r;

    /* JADX INFO: renamed from: s */
    public File f96068s;

    /* JADX INFO: renamed from: t */
    public b f96069t;

    /* JADX INFO: renamed from: u */
    public FileOutputStream f96070u;

    /* JADX INFO: renamed from: v */
    public RandomAccessFile f96071v;

    /* JADX INFO: renamed from: tk.c$b */
    public enum b {
        PCM,
        WAV;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC13781a f96075d = C13782b.m73170a(m91859a());
    }

    /* JADX INFO: renamed from: tk.c$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final File f96082a;

        /* JADX INFO: renamed from: b */
        public final File f96083b;

        /* JADX INFO: renamed from: c */
        public final File f96084c;

        /* JADX INFO: renamed from: d */
        public final long f96085d;

        /* JADX INFO: renamed from: e */
        public final long f96086e;

        /* JADX INFO: renamed from: f */
        public final int f96087f;

        /* JADX INFO: renamed from: g */
        public final int f96088g;

        public d(File file, File file2, File file3, long j10, long j11, int i10, int i11) {
            this.f96082a = file;
            this.f96083b = file2;
            this.f96084c = file3;
            this.f96085d = j10;
            this.f96086e = j11;
            this.f96087f = i10;
            this.f96088g = i11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C15526s.m79938b(this.f96082a, dVar.f96082a) && C15526s.m79938b(this.f96083b, dVar.f96083b) && C15526s.m79938b(this.f96084c, dVar.f96084c) && this.f96085d == dVar.f96085d && this.f96086e == dVar.f96086e && this.f96087f == dVar.f96087f && this.f96088g == dVar.f96088g;
        }

        public int hashCode() {
            File file = this.f96082a;
            int iHashCode = (file == null ? 0 : file.hashCode()) * 31;
            File file2 = this.f96083b;
            int iHashCode2 = (iHashCode + (file2 == null ? 0 : file2.hashCode())) * 31;
            File file3 = this.f96084c;
            return ((((((((iHashCode2 + (file3 != null ? file3.hashCode() : 0)) * 31) + Long.hashCode(this.f96085d)) * 31) + Long.hashCode(this.f96086e)) * 31) + Integer.hashCode(this.f96087f)) * 31) + Integer.hashCode(this.f96088g);
        }

        public String toString() {
            return "RecordResult(file=" + this.f96082a + ", pcmFile=" + this.f96083b + ", wavFile=" + this.f96084c + ", durationMs=" + this.f96085d + ", bytesWritten=" + this.f96086e + ", sampleRate=" + this.f96087f + ", channelCount=" + this.f96088g + ")";
        }
    }

    /* JADX INFO: renamed from: tk.c$e */
    public enum e {
        IDLE,
        INITIALIZING,
        RECORDING,
        PAUSED,
        STOPPING,
        CLOSED;


        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ InterfaceC13781a f96096h = C13782b.m73170a(m91863a());
    }

    /* JADX INFO: renamed from: tk.c$f */
    public static final /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f96097a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.WAV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.PCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f96097a = iArr;
        }
    }

    /* JADX INFO: renamed from: tk.c$g */
    @InterfaceC13435f(m71960c = "com.zijun.oboelib.oboe.OboeRecordManager$close$1", m71961f = "OboeRecordManager.kt", m71962l = {FAUEnum.PR_TRACK_NO_RESULT}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super d>, Object> {

        /* JADX INFO: renamed from: h */
        public int f96098h;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C18901c.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super d> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f96098h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C18901c c18901c = C18901c.this;
            this.f96098h = 1;
            Object objM91858f = c18901c.m91858f(false, this);
            return objM91858f == objM10689f ? objM10689f : objM91858f;
        }
    }

    /* JADX INFO: renamed from: tk.c$h */
    @InterfaceC13435f(m71960c = "com.zijun.oboelib.oboe.OboeRecordManager", m71961f = "OboeRecordManager.kt", m71962l = {310}, m71963m = "stopInternal")
    public static final class h extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public boolean f96100h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f96101i;

        /* JADX INFO: renamed from: k */
        public int f96103k;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f96101i = obj;
            this.f96103k |= Integer.MIN_VALUE;
            return C18901c.this.m91858f(false, this);
        }
    }

    /* JADX INFO: renamed from: tk.c$i */
    @InterfaceC13435f(m71960c = "com.zijun.oboelib.oboe.OboeRecordManager$stopInternal$3", m71961f = "OboeRecordManager.kt", m71962l = {311}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f96104h;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C18901c.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f96104h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                OboeRecorder oboeRecorder = C18901c.this.f96063n;
                if (oboeRecorder == null) {
                    return null;
                }
                this.f96104h = 1;
                if (oboeRecorder.m66809k(this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    public C18901c(Context context) {
        context.getClass();
        this.f96050a = context;
        InterfaceC2058w<e> interfaceC2058wM8759a = C2045m0.m8759a(e.IDLE);
        this.f96051b = interfaceC2058wM8759a;
        this.f96052c = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Long> interfaceC2058wM8759a2 = C2045m0.m8759a(0L);
        this.f96053d = interfaceC2058wM8759a2;
        this.f96054e = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2057v<byte[]> interfaceC2057vM8676b = C2025c0.m8676b(0, 128, null, 4, null);
        this.f96055f = interfaceC2057vM8676b;
        this.f96056g = C2030f.m8695a(interfaceC2057vM8676b);
        this.f96057h = C20881o0.m98017a(C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)));
        this.f96059j = new AtomicBoolean(false);
        this.f96060k = new AtomicBoolean(false);
        this.f96061l = new AtomicLong(0L);
        this.f96062m = new AtomicLong(0L);
        c cVar = new c(0, 0, false, false, null, null, 63, null);
        this.f96064o = cVar;
        this.f96065p = cVar.m91862c();
        this.f96066q = this.f96064o.m91860a();
        this.f96069t = this.f96064o.m91861b();
    }

    /* JADX INFO: renamed from: c */
    public final void m91855c() {
        try {
            C20847h.m97847b(null, new g(null), 1, null);
            this.f96051b.setValue(e.CLOSED);
            C20881o0.m98020d(this.f96057h, null, 1, null);
        } catch (Exception e10) {
            C15836a.f84054a.mo80960o(e10, "Error closing OboeRecordManager", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m91856d(long j10) {
        RandomAccessFile randomAccessFile = this.f96071v;
        if (randomAccessFile == null) {
            return;
        }
        try {
            try {
                int i10 = this.f96065p;
                int i11 = this.f96066q;
                randomAccessFile.seek(0L);
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
                Charset charset = C19605c.f98122b;
                byte[] bytes = "RIFF".getBytes(charset);
                bytes.getClass();
                byteBufferOrder.put(bytes);
                byteBufferOrder.putInt((int) (((long) 36) + j10));
                byte[] bytes2 = "WAVE".getBytes(charset);
                bytes2.getClass();
                byteBufferOrder.put(bytes2);
                byte[] bytes3 = "fmt ".getBytes(charset);
                bytes3.getClass();
                byteBufferOrder.put(bytes3);
                byteBufferOrder.putInt(16);
                byteBufferOrder.putShort((short) 1);
                byteBufferOrder.putShort((short) this.f96066q);
                byteBufferOrder.putInt(this.f96065p);
                byteBufferOrder.putInt(i10 * i11 * 2);
                byteBufferOrder.putShort((short) (i11 * 2));
                byteBufferOrder.putShort((short) 16);
                byte[] bytes4 = "data".getBytes(charset);
                bytes4.getClass();
                byteBufferOrder.put(bytes4);
                byteBufferOrder.putInt((int) j10);
                randomAccessFile.write(byteBufferOrder.array());
                File file = this.f96067r;
                if (file != null) {
                    C18899a c18899a = new C18899a(file);
                    try {
                        byte[] bArr = new byte[65536];
                        for (int i12 = c18899a.read(bArr); i12 > 0; i12 = c18899a.read(bArr)) {
                            randomAccessFile.write(bArr, 0, i12);
                        }
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        C15099c.m78093a(c18899a, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(c18899a, th2);
                            throw th3;
                        }
                    }
                }
                C15836a.a aVar = C15836a.f84054a;
                File file2 = this.f96068s;
                aVar.mo80956h("WAV header finalized: " + (file2 != null ? file2.getAbsolutePath() : null), new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.mo80955c(e10, "Failed to finalize WAV header", new Object[0]);
            }
            try {
                randomAccessFile.close();
            } catch (Exception unused) {
            }
            this.f96071v = null;
        } catch (Throwable th4) {
            try {
                randomAccessFile.close();
            } catch (Exception unused2) {
            }
            this.f96071v = null;
            throw th4;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m91857e(InterfaceC2014e<? super d> interfaceC2014e) {
        this.f96051b.setValue(e.STOPPING);
        return m91858f(true, interfaceC2014e);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: f */
    public final Object m91858f(boolean z10, InterfaceC2014e<? super d> interfaceC2014e) throws Throwable {
        h hVar;
        boolean z11;
        boolean z12;
        File file;
        if (interfaceC2014e instanceof h) {
            hVar = (h) interfaceC2014e;
            int i10 = hVar.f96103k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f96103k = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2014e);
            }
        } else {
            hVar = new h(interfaceC2014e);
        }
        Object objM97842g = hVar.f96101i;
        Object objM10689f = C2524c.m10689f();
        int i11 = hVar.f96103k;
        if (i11 == 0) {
            C20234p.m95621b(objM97842g);
            try {
                InterfaceC20820b2 interfaceC20820b2 = this.f96058i;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                this.f96058i = null;
            } catch (Exception unused) {
            }
            try {
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                i iVar = new i(null);
                z11 = z10;
                try {
                    hVar.f96100h = z11;
                    hVar.f96103k = 1;
                    objM97842g = C20842g.m97842g(abstractC20858j0M97804b, iVar, hVar);
                    if (objM97842g == objM10689f) {
                        return objM10689f;
                    }
                    z12 = z11;
                } catch (Exception unused2) {
                    z12 = z11;
                }
            } catch (Exception unused3) {
                z11 = z10;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z12 = hVar.f96100h;
            try {
                C20234p.m95621b(objM97842g);
            } catch (Exception unused4) {
                z11 = z12;
                z12 = z11;
            }
        }
        try {
            OboeRecorder oboeRecorder = this.f96063n;
            if (oboeRecorder != null) {
                oboeRecorder.close();
            }
        } catch (Exception unused5) {
        }
        this.f96063n = null;
        try {
            FileOutputStream fileOutputStream = this.f96070u;
            if (fileOutputStream != null) {
                fileOutputStream.flush();
            }
        } catch (Exception unused6) {
        }
        try {
            FileOutputStream fileOutputStream2 = this.f96070u;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Exception unused7) {
        }
        this.f96070u = null;
        if (z12 && this.f96069t == b.WAV) {
            m91856d(this.f96061l.get());
        } else {
            try {
                RandomAccessFile randomAccessFile = this.f96071v;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (Exception unused8) {
            }
            this.f96071v = null;
        }
        int i12 = f.f96097a[this.f96069t.ordinal()];
        if (i12 == 1) {
            file = this.f96068s;
            if (file == null) {
            }
            d dVar = new d(file, this.f96067r, this.f96069t == b.WAV ? this.f96068s : null, this.f96053d.getValue().longValue(), this.f96061l.get(), this.f96065p, this.f96066q);
            this.f96060k.set(false);
            this.f96059j.set(false);
            this.f96051b.setValue(e.IDLE);
            return dVar;
        }
        if (i12 != 2) {
            C16666h.m83504a();
            return null;
        }
        file = this.f96067r;
        d dVar2 = new d(file, this.f96067r, this.f96069t == b.WAV ? this.f96068s : null, this.f96053d.getValue().longValue(), this.f96061l.get(), this.f96065p, this.f96066q);
        this.f96060k.set(false);
        this.f96059j.set(false);
        this.f96051b.setValue(e.IDLE);
        return dVar2;
    }

    /* JADX INFO: renamed from: tk.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: tk.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f96076a;

        /* JADX INFO: renamed from: b */
        public final int f96077b;

        /* JADX INFO: renamed from: c */
        public final boolean f96078c;

        /* JADX INFO: renamed from: d */
        public final boolean f96079d;

        /* JADX INFO: renamed from: e */
        public final b f96080e;

        /* JADX INFO: renamed from: f */
        public final String f96081f;

        public c(int i10, int i11, boolean z10, boolean z11, b bVar, String str) {
            bVar.getClass();
            str.getClass();
            this.f96076a = i10;
            this.f96077b = i11;
            this.f96078c = z10;
            this.f96079d = z11;
            this.f96080e = bVar;
            this.f96081f = str;
            if (1 > i11 || i11 >= 3) {
                C16412h0.m82600a("声道数必须为1或2");
                throw null;
            }
            if (8000 > i10 || i10 >= 192001) {
                C16412h0.m82600a("采样率必须在 8k~192k 之间");
                throw null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final int m91860a() {
            return this.f96077b;
        }

        /* JADX INFO: renamed from: b */
        public final b m91861b() {
            return this.f96080e;
        }

        /* JADX INFO: renamed from: c */
        public final int m91862c() {
            return this.f96076a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f96076a == cVar.f96076a && this.f96077b == cVar.f96077b && this.f96078c == cVar.f96078c && this.f96079d == cVar.f96079d && this.f96080e == cVar.f96080e && C15526s.m79938b(this.f96081f, cVar.f96081f);
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.f96076a) * 31) + Integer.hashCode(this.f96077b)) * 31) + Boolean.hashCode(this.f96078c)) * 31) + Boolean.hashCode(this.f96079d)) * 31) + this.f96080e.hashCode()) * 31) + this.f96081f.hashCode();
        }

        public String toString() {
            return "RecordConfig(sampleRate=" + this.f96076a + ", channelCount=" + this.f96077b + ", enableNoiseSuppress=" + this.f96078c + ", enableEchoCancellation=" + this.f96079d + ", outputFormat=" + this.f96080e + ", subDirName=" + this.f96081f + ")";
        }

        public /* synthetic */ c(int i10, int i11, boolean z10, boolean z11, b bVar, String str, int i12, C15509j c15509j) {
            this((i12 & 1) != 0 ? 16000 : i10, (i12 & 2) != 0 ? 1 : i11, (i12 & 4) != 0 ? true : z10, (i12 & 8) != 0 ? true : z11, (i12 & 16) != 0 ? b.WAV : bVar, (i12 & 32) != 0 ? "recordings" : str);
        }
    }
}
