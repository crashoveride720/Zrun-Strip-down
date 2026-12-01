package p633t4;

import androidx.media3.common.C1072a;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11759a0;
import java.util.Arrays;
import java.util.Collections;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p647u2.C18949g;

/* JADX INFO: renamed from: t4.o */
/* JADX INFO: loaded from: classes.dex */
public final class C18677o implements InterfaceC18673m {

    /* JADX INFO: renamed from: m */
    public static final float[] f94791m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    public final C18678o0 f94792a;

    /* JADX INFO: renamed from: b */
    public final String f94793b;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f94794c;

    /* JADX INFO: renamed from: f */
    public final C18686w f94797f;

    /* JADX INFO: renamed from: g */
    public b f94798g;

    /* JADX INFO: renamed from: h */
    public long f94799h;

    /* JADX INFO: renamed from: i */
    public String f94800i;

    /* JADX INFO: renamed from: j */
    public InterfaceC15888o0 f94801j;

    /* JADX INFO: renamed from: k */
    public boolean f94802k;

    /* JADX INFO: renamed from: d */
    public final boolean[] f94795d = new boolean[4];

    /* JADX INFO: renamed from: e */
    public final a f94796e = new a(128);

    /* JADX INFO: renamed from: l */
    public long f94803l = -9223372036854775807L;

    /* JADX INFO: renamed from: t4.o$a */
    public static final class a {

        /* JADX INFO: renamed from: f */
        public static final byte[] f94804f = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        public boolean f94805a;

        /* JADX INFO: renamed from: b */
        public int f94806b;

        /* JADX INFO: renamed from: c */
        public int f94807c;

        /* JADX INFO: renamed from: d */
        public int f94808d;

        /* JADX INFO: renamed from: e */
        public byte[] f94809e;

        public a(int i10) {
            this.f94809e = new byte[i10];
        }

        /* JADX INFO: renamed from: a */
        public void m90625a(byte[] bArr, int i10, int i11) {
            if (this.f94805a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f94809e;
                int length = bArr2.length;
                int i13 = this.f94807c;
                if (length < i13 + i12) {
                    this.f94809e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f94809e, this.f94807c, i12);
                this.f94807c += i12;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m90626b(int i10, int i11) {
            int i12 = this.f94806b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                C11759a0.m64510a();
                                return false;
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f94807c -= i11;
                                this.f94805a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            C18642w.m90344i("H263Reader", "Unexpected start code value");
                            m90627c();
                        } else {
                            this.f94808d = this.f94807c;
                            this.f94806b = 4;
                        }
                    } else if (i10 > 31) {
                        C18642w.m90344i("H263Reader", "Unexpected start code value");
                        m90627c();
                    } else {
                        this.f94806b = 3;
                    }
                } else if (i10 != 181) {
                    C18642w.m90344i("H263Reader", "Unexpected start code value");
                    m90627c();
                } else {
                    this.f94806b = 2;
                }
            } else if (i10 == 176) {
                this.f94806b = 1;
                this.f94805a = true;
            }
            byte[] bArr = f94804f;
            m90625a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m90627c() {
            this.f94805a = false;
            this.f94807c = 0;
            this.f94806b = 0;
        }
    }

    /* JADX INFO: renamed from: t4.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15888o0 f94810a;

        /* JADX INFO: renamed from: b */
        public boolean f94811b;

        /* JADX INFO: renamed from: c */
        public boolean f94812c;

        /* JADX INFO: renamed from: d */
        public boolean f94813d;

        /* JADX INFO: renamed from: e */
        public int f94814e;

        /* JADX INFO: renamed from: f */
        public int f94815f;

        /* JADX INFO: renamed from: g */
        public long f94816g;

        /* JADX INFO: renamed from: h */
        public long f94817h;

        public b(InterfaceC15888o0 interfaceC15888o0) {
            this.f94810a = interfaceC15888o0;
        }

        /* JADX INFO: renamed from: a */
        public void m90628a(byte[] bArr, int i10, int i11) {
            if (this.f94812c) {
                int i12 = this.f94815f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f94815f = i12 + (i11 - i10);
                } else {
                    this.f94813d = ((bArr[i13] & CommandCode.COMMAND_REQ_UPDATE) >> 6) == 0;
                    this.f94812c = false;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: b */
        public void m90629b(long j10, int i10, boolean z10) {
            C18598a.m90018g(this.f94817h != -9223372036854775807L);
            if (this.f94814e == 182 && z10 && this.f94811b) {
                this.f94810a.mo72593b(this.f94817h, this.f94813d ? 1 : 0, (int) (j10 - this.f94816g), i10, null);
            }
            if (this.f94814e != 179) {
                this.f94816g = j10;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m90630c(int i10, long j10) {
            this.f94814e = i10;
            this.f94813d = false;
            this.f94811b = i10 == 182 || i10 == 179;
            this.f94812c = i10 == 182;
            this.f94815f = 0;
            this.f94817h = j10;
        }

        /* JADX INFO: renamed from: d */
        public void m90631d() {
            this.f94811b = false;
            this.f94812c = false;
            this.f94813d = false;
            this.f94814e = -1;
        }
    }

    public C18677o(C18678o0 c18678o0, String str) {
        this.f94792a = c18678o0;
        this.f94793b = str;
        if (c18678o0 != null) {
            this.f94797f = new C18686w(178, 128);
            this.f94794c = new C18615i0();
        } else {
            this.f94797f = null;
            this.f94794c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1072a m90624b(a aVar, int i10, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f94809e, aVar.f94807c);
        C18613h0 c18613h0 = new C18613h0(bArrCopyOf);
        c18613h0.m90076s(i10);
        c18613h0.m90076s(4);
        c18613h0.m90074q();
        c18613h0.m90075r(8);
        if (c18613h0.m90064g()) {
            c18613h0.m90075r(4);
            c18613h0.m90075r(3);
        }
        int iM90065h = c18613h0.m90065h(4);
        float f10 = 1.0f;
        if (iM90065h == 15) {
            int iM90065h2 = c18613h0.m90065h(8);
            int iM90065h3 = c18613h0.m90065h(8);
            if (iM90065h3 == 0) {
                C18642w.m90344i("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = iM90065h2 / iM90065h3;
            }
        } else {
            float[] fArr = f94791m;
            if (iM90065h < fArr.length) {
                f10 = fArr[iM90065h];
            } else {
                C18642w.m90344i("H263Reader", "Invalid aspect ratio");
            }
        }
        if (c18613h0.m90064g()) {
            c18613h0.m90075r(2);
            c18613h0.m90075r(1);
            if (c18613h0.m90064g()) {
                c18613h0.m90075r(15);
                c18613h0.m90074q();
                c18613h0.m90075r(15);
                c18613h0.m90074q();
                c18613h0.m90075r(15);
                c18613h0.m90074q();
                c18613h0.m90075r(3);
                c18613h0.m90075r(11);
                c18613h0.m90074q();
                c18613h0.m90075r(15);
                c18613h0.m90074q();
            }
        }
        if (c18613h0.m90065h(2) != 0) {
            C18642w.m90344i("H263Reader", "Unhandled video object layer shape");
        }
        c18613h0.m90074q();
        int iM90065h4 = c18613h0.m90065h(16);
        c18613h0.m90074q();
        if (c18613h0.m90064g()) {
            if (iM90065h4 == 0) {
                C18642w.m90344i("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iM90065h4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                c18613h0.m90075r(i11);
            }
        }
        c18613h0.m90074q();
        int iM90065h5 = c18613h0.m90065h(13);
        c18613h0.m90074q();
        int iM90065h6 = c18613h0.m90065h(13);
        c18613h0.m90074q();
        c18613h0.m90074q();
        return new C1072a.b().m5474j0(str).m5461W(str2).m5489y0("video/mp4v-es").m5453D0(iM90065h5).m5472h0(iM90065h6).m5485u0(f10).m5475k0(Collections.singletonList(bArrCopyOf)).m5454P();
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        C18949g.m92071c(this.f94795d);
        this.f94796e.m90627c();
        b bVar = this.f94798g;
        if (bVar != null) {
            bVar.m90631d();
        }
        C18686w c18686w = this.f94797f;
        if (c18686w != null) {
            c18686w.m90703d();
        }
        this.f94799h = 0L;
        this.f94803l = -9223372036854775807L;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        C18598a.m90020i(this.f94798g);
        C18598a.m90020i(this.f94801j);
        int iM90120g = c18615i0.m90120g();
        int iM90121j = c18615i0.m90121j();
        byte[] bArrM90119f = c18615i0.m90119f();
        this.f94799h += (long) c18615i0.m90111a();
        this.f94801j.m81268f(c18615i0, c18615i0.m90111a());
        while (true) {
            int iM92073e = C18949g.m92073e(bArrM90119f, iM90120g, iM90121j, this.f94795d);
            if (iM92073e == iM90121j) {
                break;
            }
            int i10 = iM92073e + 3;
            int i11 = c18615i0.m90119f()[i10] & 255;
            int i12 = iM92073e - iM90120g;
            int i13 = 0;
            if (!this.f94802k) {
                if (i12 > 0) {
                    this.f94796e.m90625a(bArrM90119f, iM90120g, iM92073e);
                }
                if (this.f94796e.m90626b(i11, i12 < 0 ? -i12 : 0)) {
                    InterfaceC15888o0 interfaceC15888o0 = this.f94801j;
                    a aVar = this.f94796e;
                    interfaceC15888o0.mo72592a(m90624b(aVar, aVar.f94808d, (String) C18598a.m90016e(this.f94800i), this.f94793b));
                    this.f94802k = true;
                }
            }
            this.f94798g.m90628a(bArrM90119f, iM90120g, iM92073e);
            C18686w c18686w = this.f94797f;
            if (c18686w != null) {
                if (i12 > 0) {
                    c18686w.m90700a(bArrM90119f, iM90120g, iM92073e);
                } else {
                    i13 = -i12;
                }
                if (this.f94797f.m90701b(i13)) {
                    C18686w c18686w2 = this.f94797f;
                    ((C18615i0) C18643w0.m90423h(this.f94794c)).m90109Y(this.f94797f.f94977d, C18949g.m92068L(c18686w2.f94977d, c18686w2.f94978e));
                    ((C18678o0) C18643w0.m90423h(this.f94792a)).m90633b(this.f94803l, this.f94794c);
                }
                if (i11 == 178 && c18615i0.m90119f()[iM92073e + 2] == 1) {
                    this.f94797f.m90704e(i11);
                }
            }
            int i14 = iM90121j - iM92073e;
            this.f94798g.m90629b(this.f94799h - ((long) i14), i14, this.f94802k);
            this.f94798g.m90630c(i11, this.f94803l);
            iM90120g = i10;
        }
        if (!this.f94802k) {
            this.f94796e.m90625a(bArrM90119f, iM90120g, iM90121j);
        }
        this.f94798g.m90628a(bArrM90119f, iM90120g, iM90121j);
        C18686w c18686w3 = this.f94797f;
        if (c18686w3 != null) {
            c18686w3.m90700a(bArrM90119f, iM90120g, iM90121j);
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94803l = j10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
        C18598a.m90020i(this.f94798g);
        if (z10) {
            this.f94798g.m90629b(this.f94799h, 0, this.f94802k);
            this.f94798g.m90631d();
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94800i = dVar.m90613b();
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 2);
        this.f94801j = interfaceC15888o0Mo72503l;
        this.f94798g = new b(interfaceC15888o0Mo72503l);
        C18678o0 c18678o0 = this.f94792a;
        if (c18678o0 != null) {
            c18678o0.m90634c(interfaceC15893r, dVar);
        }
    }
}
