package tk;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.zijun.oboelib.oboe.OboePlayer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2057v;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import sk.EnumC18512g;

/* JADX INFO: renamed from: tk.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C18900b {

    /* JADX INFO: renamed from: a */
    public final Context f96031a;

    /* JADX INFO: renamed from: b */
    public final int f96032b;

    /* JADX INFO: renamed from: c */
    public final int f96033c;

    /* JADX INFO: renamed from: d */
    public final EnumC18512g f96034d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20877n0 f96035e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f96036f;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f96037g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC2057v<a> f96038h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2021a0<a> f96039i;

    /* JADX INFO: renamed from: j */
    public OboePlayer f96040j;

    /* JADX INFO: renamed from: k */
    public int f96041k;

    /* JADX INFO: renamed from: l */
    public int f96042l;

    /* JADX INFO: renamed from: tk.b$b */
    @InterfaceC13435f(m71960c = "com.zijun.oboelib.oboe.OboePlayerManager", m71961f = "OboePlayerManager.kt", m71962l = {PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER, 89, 91}, m71963m = "stop")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f96045h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f96046i;

        /* JADX INFO: renamed from: k */
        public int f96048k;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f96046i = obj;
            this.f96048k |= Integer.MIN_VALUE;
            return C18900b.this.m91851c(this);
        }
    }

    public C18900b(Context context, int i10, int i11, EnumC18512g enumC18512g) {
        context.getClass();
        enumC18512g.getClass();
        this.f96031a = context;
        this.f96032b = i10;
        this.f96033c = i11;
        this.f96034d = enumC18512g;
        this.f96035e = C20881o0.m98017a(C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)));
        this.f96036f = new AtomicBoolean(false);
        this.f96037g = new AtomicBoolean(false);
        InterfaceC2057v<a> interfaceC2057vM8676b = C2025c0.m8676b(0, 32, null, 5, null);
        this.f96038h = interfaceC2057vM8676b;
        this.f96039i = C2030f.m8695a(interfaceC2057vM8676b);
        this.f96041k = i10;
        this.f96042l = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m91849a() {
        try {
            this.f96037g.set(false);
            this.f96036f.set(false);
            OboePlayer oboePlayer = this.f96040j;
            if (oboePlayer != null) {
                oboePlayer.close();
            }
            this.f96040j = null;
            C20881o0.m98020d(this.f96035e, null, 1, null);
        } catch (Exception e10) {
            C15836a.f84054a.mo80960o(e10, "Error closing OboePlayerManager", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2021a0<a> m91850b() {
        return this.f96039i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (r7.emit(r2, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008a, code lost:
    
        if (r2.emit(r4, r0) == r1) goto L36;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m91851c(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        b bVar;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f96048k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f96048k = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object obj = bVar.f96046i;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f96048k;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C20234p.m95621b(obj);
                } else if (i11 == 2) {
                    C20234p.m95621b(obj);
                } else {
                    if (i11 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            if (!this.f96037g.get()) {
                return C20221e0.f100007a;
            }
            this.f96037g.set(false);
            this.f96036f.set(false);
            OboePlayer oboePlayer = this.f96040j;
            if (oboePlayer != null) {
                bVar.f96048k = 1;
                if (oboePlayer.m66806k(bVar) == objM10689f) {
                }
            }
            return objM10689f;
            InterfaceC2057v<a> interfaceC2057v = this.f96038h;
            a.b bVar2 = a.b.f96044a;
            bVar.f96048k = 2;
        } catch (Exception e10) {
            InterfaceC2057v<a> interfaceC2057v2 = this.f96038h;
            a.C21779a c21779a = new a.C21779a(e10);
            bVar.f96045h = C13441l.m71974a(e10);
            bVar.f96048k = 3;
        }
    }

    /* JADX INFO: renamed from: tk.b$a */
    public static abstract class a {

        /* JADX INFO: renamed from: tk.b$a$a, reason: collision with other inner class name */
        public static final class C21779a extends a {

            /* JADX INFO: renamed from: a */
            public final Throwable f96043a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21779a(Throwable th2) {
                super(null);
                th2.getClass();
                this.f96043a = th2;
            }

            /* JADX INFO: renamed from: a */
            public final Throwable m91852a() {
                return this.f96043a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C21779a) && C15526s.m79938b(this.f96043a, ((C21779a) obj).f96043a);
            }

            public int hashCode() {
                return this.f96043a.hashCode();
            }

            public String toString() {
                return "Error(throwable=" + this.f96043a + ")";
            }
        }

        /* JADX INFO: renamed from: tk.b$a$b */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public static final b f96044a = new b();

            public b() {
                super(null);
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
