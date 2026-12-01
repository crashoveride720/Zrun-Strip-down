package p528op;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16572q;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16583c;
import np.C16584c0;
import np.C16590f0;
import np.C16593h;
import np.C16614y;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13440k;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.AbstractC20216c;
import p739xn.C20212a;
import p739xn.C20214b;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: op.f0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17015f0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17004a f87599a;

    /* JADX INFO: renamed from: b */
    public final boolean f87600b;

    /* JADX INFO: renamed from: c */
    public final boolean f87601c;

    /* JADX INFO: renamed from: d */
    public int f87602d;

    /* JADX INFO: renamed from: op.f0$a */
    @InterfaceC13435f(m71960c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", m71961f = "JsonTreeReader.kt", m71962l = {115}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13440k implements InterfaceC16572q<AbstractC20216c<C20221e0, AbstractC16597j>, C20221e0, InterfaceC2014e<? super AbstractC16597j>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87603h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f87604i;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            AbstractC20216c abstractC20216c = (AbstractC20216c) this.f87604i;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87603h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                byte bMo84475F = C17015f0.this.f87599a.mo84475F();
                if (bMo84475F == 1) {
                    return C17015f0.this.m84556j(true);
                }
                if (bMo84475F == 0) {
                    return C17015f0.this.m84556j(false);
                }
                if (bMo84475F != 6) {
                    C17015f0 c17015f0 = C17015f0.this;
                    if (bMo84475F == 8) {
                        return c17015f0.m84552f();
                    }
                    AbstractC17004a.m84469z(c17015f0.f87599a, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    C19620j0.m93943a();
                    return null;
                }
                C17015f0 c17015f1 = C17015f0.this;
                this.f87604i = C13441l.m71974a(abstractC20216c);
                this.f87603h = 1;
                obj = c17015f1.m84554h(abstractC20216c, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return (AbstractC16597j) obj;
        }

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC20216c<C20221e0, AbstractC16597j> abstractC20216c, C20221e0 c20221e0, InterfaceC2014e<? super AbstractC16597j> interfaceC2014e) {
            a aVar = C17015f0.this.new a(interfaceC2014e);
            aVar.f87604i = abstractC20216c;
            return aVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: op.f0$b */
    @InterfaceC13435f(m71960c = "kotlinx.serialization.json.internal.JsonTreeReader", m71961f = "JsonTreeReader.kt", m71962l = {24}, m71963m = "readObject")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f87606h;

        /* JADX INFO: renamed from: i */
        public Object f87607i;

        /* JADX INFO: renamed from: j */
        public Object f87608j;

        /* JADX INFO: renamed from: k */
        public Object f87609k;

        /* JADX INFO: renamed from: l */
        public int f87610l;

        /* JADX INFO: renamed from: m */
        public int f87611m;

        /* JADX INFO: renamed from: n */
        public byte f87612n;

        /* JADX INFO: renamed from: o */
        public /* synthetic */ Object f87613o;

        /* JADX INFO: renamed from: q */
        public int f87615q;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f87613o = obj;
            this.f87615q |= Integer.MIN_VALUE;
            return C17015f0.this.m84554h(null, this);
        }
    }

    public C17015f0(C16593h c16593h, AbstractC17004a abstractC17004a) {
        c16593h.getClass();
        abstractC17004a.getClass();
        this.f87599a = abstractC17004a;
        this.f87600b = c16593h.m83215q();
        this.f87601c = c16593h.m83202d();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC16597j m84551e() {
        byte bMo84475F = this.f87599a.mo84475F();
        if (bMo84475F == 1) {
            return m84556j(true);
        }
        if (bMo84475F == 0) {
            return m84556j(false);
        }
        if (bMo84475F == 6) {
            int i10 = this.f87602d + 1;
            this.f87602d = i10;
            AbstractC16597j abstractC16597jM84553g = i10 == 200 ? m84553g() : m84555i();
            this.f87602d--;
            return abstractC16597jM84553g;
        }
        if (bMo84475F == 8) {
            return m84552f();
        }
        AbstractC17004a.m84469z(this.f87599a, "Cannot read Json element because of unexpected " + C17006b.m84512c(bMo84475F), 0, null, 6, null);
        C19620j0.m93943a();
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC16597j m84552f() {
        byte bMo84495k = this.f87599a.mo84495k();
        if (this.f87599a.mo84475F() == 4) {
            AbstractC17004a.m84469z(this.f87599a, "Unexpected leading comma", 0, null, 6, null);
            C19620j0.m93943a();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (this.f87599a.mo84490f()) {
            arrayList.add(m84551e());
            bMo84495k = this.f87599a.mo84495k();
            if (bMo84495k != 4) {
                AbstractC17004a abstractC17004a = this.f87599a;
                boolean z10 = bMo84495k == 9;
                int i10 = abstractC17004a.f87574a;
                if (!z10) {
                    AbstractC17004a.m84469z(abstractC17004a, "Expected end of the array or comma", i10, null, 4, null);
                    C19620j0.m93943a();
                    return null;
                }
            }
        }
        if (bMo84495k == 8) {
            this.f87599a.m84496l((byte) 9);
        } else if (bMo84495k == 4) {
            boolean z11 = this.f87601c;
            AbstractC17004a abstractC17004a2 = this.f87599a;
            if (!z11) {
                C17041u.m84625f(abstractC17004a2, "array");
                C19620j0.m93943a();
                return null;
            }
            abstractC17004a2.m84496l((byte) 9);
        }
        return new C16583c(arrayList);
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC16597j m84553g() {
        return (AbstractC16597j) C20214b.m95572b(new C20212a(new a(null)), C20221e0.f100007a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a2 -> B:27:0x00a9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public final java.lang.Object m84554h(p739xn.AbstractC20216c<p739xn.C20221e0, np.AbstractC16597j> r22, bo.InterfaceC2014e<? super np.AbstractC16597j> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p528op.C17015f0.m84554h(xn.c, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC16597j m84555i() {
        byte bM84496l = this.f87599a.m84496l((byte) 6);
        if (this.f87599a.mo84475F() == 4) {
            AbstractC17004a.m84469z(this.f87599a, "Unexpected leading comma", 0, null, 6, null);
            C19620j0.m93943a();
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (this.f87599a.mo84490f()) {
            boolean z10 = this.f87600b;
            AbstractC17004a abstractC17004a = this.f87599a;
            String strM84502s = z10 ? abstractC17004a.m84502s() : abstractC17004a.m84500q();
            this.f87599a.m84496l((byte) 5);
            linkedHashMap.put(strM84502s, m84551e());
            bM84496l = this.f87599a.mo84495k();
            if (bM84496l != 4) {
                if (bM84496l == 7) {
                    break;
                }
                AbstractC17004a.m84469z(this.f87599a, "Expected end of the object or comma", 0, null, 6, null);
                C19620j0.m93943a();
                return null;
            }
        }
        if (bM84496l == 6) {
            this.f87599a.m84496l((byte) 7);
        } else if (bM84496l == 4) {
            boolean z11 = this.f87601c;
            AbstractC17004a abstractC17004a2 = this.f87599a;
            if (!z11) {
                C17041u.m84626g(abstractC17004a2, null, 1, null);
                C19620j0.m93943a();
                return null;
            }
            abstractC17004a2.m84496l((byte) 7);
        }
        return new C16590f0(linkedHashMap);
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC16596i0 m84556j(boolean z10) {
        String strM84502s = (this.f87600b || !z10) ? this.f87599a.m84502s() : this.f87599a.m84500q();
        return (z10 || !C15526s.m79938b(strM84502s, "null")) ? new C16614y(strM84502s, z10, null, 4, null) : C16584c0.INSTANCE;
    }
}
