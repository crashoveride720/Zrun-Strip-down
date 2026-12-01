package p346g5;

import androidx.room.AbstractC1189c0;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.Arrays;
import no.InterfaceC16567l;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p406j5.C14758b;
import p451l5.InterfaceC15633b;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: g5.k */
/* JADX INFO: loaded from: classes.dex */
public final class C13861k {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: g5.k$a */
    public static final class a<R> implements InterfaceC2026d<R> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f77071a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC1189c0 f77072b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f77073c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f77074d;

        /* JADX INFO: renamed from: g5.k$a$a, reason: collision with other inner class name */
        public static final class C21707a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2028e f77075a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC1189c0 f77076b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ boolean f77077c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC16567l f77078d;

            /* JADX INFO: renamed from: g5.k$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", m71961f = "FlowBuilder.kt", m71962l = {220, 219}, m71963m = "emit")
            public static final class C21708a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public /* synthetic */ Object f77079h;

                /* JADX INFO: renamed from: i */
                public int f77080i;

                /* JADX INFO: renamed from: j */
                public Object f77081j;

                public C21708a(InterfaceC2014e interfaceC2014e) {
                    super(interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f77079h = obj;
                    this.f77080i |= Integer.MIN_VALUE;
                    return C21707a.this.emit(null, this);
                }
            }

            public C21707a(InterfaceC2028e interfaceC2028e, AbstractC1189c0 abstractC1189c0, boolean z10, InterfaceC16567l interfaceC16567l) {
                this.f77075a = interfaceC2028e;
                this.f77076b = abstractC1189c0;
                this.f77077c = z10;
                this.f77078d = interfaceC16567l;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
            
                if (r8.emit(r9, r0) == r1) goto L22;
             */
            @Override // p035bp.InterfaceC2028e
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                C21708a c21708a;
                InterfaceC2028e interfaceC2028e;
                if (interfaceC2014e instanceof C21708a) {
                    c21708a = (C21708a) interfaceC2014e;
                    int i10 = c21708a.f77080i;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21708a.f77080i = i10 - Integer.MIN_VALUE;
                    } else {
                        c21708a = new C21708a(interfaceC2014e);
                    }
                } else {
                    c21708a = new C21708a(interfaceC2014e);
                }
                Object obj2 = c21708a.f77079h;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21708a.f77080i;
                if (i11 != 0) {
                    if (i11 == 1) {
                        InterfaceC2028e interfaceC2028e2 = (InterfaceC2028e) c21708a.f77081j;
                        C20234p.m95621b(obj2);
                        interfaceC2028e = interfaceC2028e2;
                    } else {
                        if (i11 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj2);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj2);
                InterfaceC2028e interfaceC2028e3 = this.f77075a;
                AbstractC1189c0 abstractC1189c0 = this.f77076b;
                boolean z10 = this.f77077c;
                InterfaceC16567l interfaceC16567l = this.f77078d;
                c21708a.f77081j = interfaceC2028e3;
                c21708a.f77080i = 1;
                Object objM76510f = C14758b.m76510f(abstractC1189c0, true, z10, interfaceC16567l, c21708a);
                if (objM76510f != objM10689f) {
                    obj2 = objM76510f;
                    interfaceC2028e = interfaceC2028e3;
                }
                return objM10689f;
                c21708a.f77081j = null;
                c21708a.f77080i = 2;
            }
        }

        public a(InterfaceC2026d interfaceC2026d, AbstractC1189c0 abstractC1189c0, boolean z10, InterfaceC16567l interfaceC16567l) {
            this.f77071a = interfaceC2026d;
            this.f77072b = abstractC1189c0;
            this.f77073c = z10;
            this.f77074d = interfaceC16567l;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e interfaceC2028e, InterfaceC2014e interfaceC2014e) {
            Object objMo1397a = this.f77071a.mo1397a(new C21707a(interfaceC2028e, this.f77072b, this.f77073c, this.f77074d), interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <R> InterfaceC2026d<R> m73575a(AbstractC1189c0 abstractC1189c0, boolean z10, String[] strArr, InterfaceC16567l<? super InterfaceC15633b, ? extends R> interfaceC16567l) {
        abstractC1189c0.getClass();
        strArr.getClass();
        interfaceC16567l.getClass();
        return new a(C2030f.m8705k(abstractC1189c0.getInvalidationTracker().m6555i((String[]) Arrays.copyOf(strArr, strArr.length), true)), abstractC1189c0, z10, interfaceC16567l);
    }
}
