package p444kq;

import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import iq.InterfaceC14698b;
import java.io.IOException;
import java.lang.reflect.Type;
import no.InterfaceC16567l;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import p314eo.C13437h;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: kq.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C15582p {

    /* JADX INFO: renamed from: kq.p$a */
    public static final class a implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Call f83444a;

        public a(Call call) {
            this.f83444a = call;
        }

        /* JADX INFO: renamed from: b */
        public final void m80073b(Throwable th2) {
            this.f83444a.cancel();
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m80073b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: kq.p$b */
    public static final class b implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20867l<T> f83445a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC14698b<T> f83446b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC20867l<? super T> interfaceC20867l, InterfaceC14698b<T> interfaceC14698b) {
            this.f83445a = interfaceC20867l;
            this.f83446b = interfaceC14698b;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            call.getClass();
            iOException.getClass();
            InterfaceC2014e interfaceC2014e = this.f83445a;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC2014e.resumeWith(C20233o.m95611b(C20234p.m95620a(iOException)));
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            call.getClass();
            response.getClass();
            try {
                InterfaceC2014e interfaceC2014e = this.f83445a;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC2014e.resumeWith(C20233o.m95611b(this.f83446b.mo76348a(response)));
            } catch (Throwable th2) {
                InterfaceC2014e interfaceC2014e2 = this.f83445a;
                C20233o.a aVar2 = C20233o.f100018b;
                interfaceC2014e2.resumeWith(C20233o.m95611b(C20234p.m95620a(th2)));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> Object m80071a(Call call, InterfaceC14698b<T> interfaceC14698b, InterfaceC2014e<? super T> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        c20876n.mo75287q(new a(call));
        call.enqueue(new b(c20876n, interfaceC14698b));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:52:0x0087 A[RETURN] */
    /* JADX INFO: renamed from: b */
    public static final Type m80072b(Type type) {
        type.getClass();
        if (!(type instanceof Class)) {
            return type;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return type;
        }
        switch (cls.getName()) {
            case "double":
                return Double.class;
            case "int":
                return Integer.class;
            case "byte":
                return Byte.class;
            case "char":
                return Character.class;
            case "long":
                return Long.class;
            case "void":
                return Void.class;
            case "boolean":
                return Boolean.class;
            case "float":
                return Float.class;
            case "short":
                return Short.class;
            default:
                return type;
        }
    }
}
