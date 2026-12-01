package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p267cp.C12900t;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: bp.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C2024c<T> implements InterfaceC2026d<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2026d<T> f9305a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<T, Object> f9306b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16571p<Object, Object, Boolean> f9307c;

    /* JADX INFO: renamed from: bp.c$a */
    public static final class a<T> implements InterfaceC2028e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2024c<T> f9308a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15510j0<Object> f9309b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC2028e<T> f9310c;

        /* JADX INFO: renamed from: bp.c$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", m71961f = "Distinct.kt", m71962l = {PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER}, m71963m = "emit")
        public static final class C21441a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public /* synthetic */ Object f9311h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a<T> f9312i;

            /* JADX INFO: renamed from: j */
            public int f9313j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C21441a(a<? super T> aVar, InterfaceC2014e<? super C21441a> interfaceC2014e) {
                super(interfaceC2014e);
                this.f9312i = aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f9311h = obj;
                this.f9313j |= Integer.MIN_VALUE;
                return this.f9312i.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C2024c<T> c2024c, C15510j0<Object> c15510j0, InterfaceC2028e<? super T> interfaceC2028e) {
            this.f9308a = c2024c;
            this.f9309b = c15510j0;
            this.f9310c = interfaceC2028e;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p035bp.InterfaceC2028e
        public final Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            C21441a c21441a;
            if (interfaceC2014e instanceof C21441a) {
                c21441a = (C21441a) interfaceC2014e;
                int i10 = c21441a.f9313j;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c21441a.f9313j = i10 - Integer.MIN_VALUE;
                } else {
                    c21441a = new C21441a(this, interfaceC2014e);
                }
            } else {
                c21441a = new C21441a(this, interfaceC2014e);
            }
            Object obj = c21441a.f9311h;
            Object objM10689f = C2524c.m10689f();
            int i11 = c21441a.f9313j;
            if (i11 == 0) {
                C20234p.m95621b(obj);
                T t11 = (T) this.f9308a.f9306b.invoke(t10);
                Object obj2 = this.f9309b.f83335a;
                if (obj2 != C12900t.f73137a && this.f9308a.f9307c.invoke(obj2, t11).booleanValue()) {
                    return C20221e0.f100007a;
                }
                this.f9309b.f83335a = t11;
                InterfaceC2028e<T> interfaceC2028e = this.f9310c;
                c21441a.f9313j = 1;
                if (interfaceC2028e.emit(t10, c21441a) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2024c(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16567l<? super T, ? extends Object> interfaceC16567l, InterfaceC16571p<Object, Object, Boolean> interfaceC16571p) {
        this.f9305a = interfaceC2026d;
        this.f9306b = interfaceC16567l;
        this.f9307c = interfaceC16571p;
    }

    @Override // p035bp.InterfaceC2026d
    /* JADX INFO: renamed from: a */
    public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C15510j0 c15510j0 = new C15510j0();
        c15510j0.f83335a = (T) C12900t.f73137a;
        Object objMo1397a = this.f9305a.mo1397a(new a(this, c15510j0, interfaceC2028e), interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }
}
