package np;

import androidx.room.C1207l0;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import kp.AbstractC15565l;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: np.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C16609t {

    /* JADX INFO: renamed from: np.t$a */
    public static final class a implements InterfaceC15559f {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20227i f86356a;

        public a(InterfaceC16556a<? extends InterfaceC15559f> interfaceC16556a) {
            this.f86356a = C20228j.m95603a(interfaceC16556a);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC15559f m83261a() {
            return (InterfaceC15559f) this.f86356a.getValue();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: b */
        public boolean mo79983b() {
            return super.mo79983b();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: c */
        public int mo79984c(String str) {
            str.getClass();
            return m83261a().mo79984c(str);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: d */
        public AbstractC15565l mo79985d() {
            return m83261a().mo79985d();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: e */
        public int mo79986e() {
            return m83261a().mo79986e();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: f */
        public String mo79987f(int i10) {
            return m83261a().mo79987f(i10);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: g */
        public List<Annotation> mo79988g(int i10) {
            return m83261a().mo79988g(i10);
        }

        @Override // kp.InterfaceC15559f
        public List<Annotation> getAnnotations() {
            return super.getAnnotations();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: h */
        public InterfaceC15559f mo79989h(int i10) {
            return m83261a().mo79989h(i10);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: i */
        public String mo79990i() {
            return m83261a().mo79990i();
        }

        @Override // kp.InterfaceC15559f
        public boolean isInline() {
            return super.isInline();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: j */
        public boolean mo79991j(int i10) {
            return m83261a().mo79991j(i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC16595i m83256d(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        InterfaceC16595i interfaceC16595i = interfaceC15834e instanceof InterfaceC16595i ? (InterfaceC16595i) interfaceC15834e : null;
        if (interfaceC16595i != null) {
            return interfaceC16595i;
        }
        C1207l0.m6522a("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ", C15512k0.m79893b(interfaceC15834e.getClass()));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC16610u m83257e(InterfaceC15835f interfaceC15835f) {
        interfaceC15835f.getClass();
        InterfaceC16610u interfaceC16610u = interfaceC15835f instanceof InterfaceC16610u ? (InterfaceC16610u) interfaceC15835f : null;
        if (interfaceC16610u != null) {
            return interfaceC16610u;
        }
        C1207l0.m6522a("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ", C15512k0.m79893b(interfaceC15835f.getClass()));
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC15559f m83258f(InterfaceC16556a<? extends InterfaceC15559f> interfaceC16556a) {
        return new a(interfaceC16556a);
    }

    /* JADX INFO: renamed from: g */
    public static final void m83259g(InterfaceC15834e interfaceC15834e) {
        m83256d(interfaceC15834e);
    }

    /* JADX INFO: renamed from: h */
    public static final void m83260h(InterfaceC15835f interfaceC15835f) {
        m83257e(interfaceC15835f);
    }
}
