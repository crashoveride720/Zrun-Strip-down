package np;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import jp.C15114a;
import kotlin.jvm.internal.C15518n0;
import kp.AbstractC15565l;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: np.h0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16594h0 implements InterfaceC14675b<C16590f0> {

    /* JADX INFO: renamed from: a */
    public static final C16594h0 f86346a = new C16594h0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f86347b = a.f86348b;

    /* JADX INFO: renamed from: np.h0$a */
    public static final class a implements InterfaceC15559f {

        /* JADX INFO: renamed from: b */
        public static final a f86348b = new a();

        /* JADX INFO: renamed from: c */
        public static final String f86349c = "kotlinx.serialization.json.JsonObject";

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15559f f86350a = C15114a.m78164k(C15114a.m78145C(C15518n0.f83341a), C16608s.f86354a).getDescriptor();

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: b */
        public boolean mo79983b() {
            return this.f86350a.mo79983b();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: c */
        public int mo79984c(String str) {
            str.getClass();
            return this.f86350a.mo79984c(str);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: d */
        public AbstractC15565l mo79985d() {
            return this.f86350a.mo79985d();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: e */
        public int mo79986e() {
            return this.f86350a.mo79986e();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: f */
        public String mo79987f(int i10) {
            return this.f86350a.mo79987f(i10);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: g */
        public List<Annotation> mo79988g(int i10) {
            return this.f86350a.mo79988g(i10);
        }

        @Override // kp.InterfaceC15559f
        public List<Annotation> getAnnotations() {
            return this.f86350a.getAnnotations();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: h */
        public InterfaceC15559f mo79989h(int i10) {
            return this.f86350a.mo79989h(i10);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: i */
        public String mo79990i() {
            return f86349c;
        }

        @Override // kp.InterfaceC15559f
        public boolean isInline() {
            return this.f86350a.isInline();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: j */
        public boolean mo79991j(int i10) {
            return this.f86350a.mo79991j(i10);
        }
    }

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16590f0 deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        C16609t.m83259g(interfaceC15834e);
        return new C16590f0((Map) C15114a.m78164k(C15114a.m78145C(C15518n0.f83341a), C16608s.f86354a).deserialize(interfaceC15834e));
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, C16590f0 c16590f0) {
        interfaceC15835f.getClass();
        c16590f0.getClass();
        C16609t.m83260h(interfaceC15835f);
        C15114a.m78164k(C15114a.m78145C(C15518n0.f83341a), C16608s.f86354a).serialize(interfaceC15835f, c16590f0);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f86347b;
    }
}
