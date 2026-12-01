package np;

import java.lang.annotation.Annotation;
import java.util.List;
import jp.C15114a;
import kp.AbstractC15565l;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: np.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C16587e implements InterfaceC14675b<C16583c> {

    /* JADX INFO: renamed from: a */
    public static final C16587e f86306a = new C16587e();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f86307b = a.f86308b;

    /* JADX INFO: renamed from: np.e$a */
    public static final class a implements InterfaceC15559f {

        /* JADX INFO: renamed from: b */
        public static final a f86308b = new a();

        /* JADX INFO: renamed from: c */
        public static final String f86309c = "kotlinx.serialization.json.JsonArray";

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15559f f86310a = C15114a.m78161h(C16608s.f86354a).getDescriptor();

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: b */
        public boolean mo79983b() {
            return this.f86310a.mo79983b();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: c */
        public int mo79984c(String str) {
            str.getClass();
            return this.f86310a.mo79984c(str);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: d */
        public AbstractC15565l mo79985d() {
            return this.f86310a.mo79985d();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: e */
        public int mo79986e() {
            return this.f86310a.mo79986e();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: f */
        public String mo79987f(int i10) {
            return this.f86310a.mo79987f(i10);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: g */
        public List<Annotation> mo79988g(int i10) {
            return this.f86310a.mo79988g(i10);
        }

        @Override // kp.InterfaceC15559f
        public List<Annotation> getAnnotations() {
            return this.f86310a.getAnnotations();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: h */
        public InterfaceC15559f mo79989h(int i10) {
            return this.f86310a.mo79989h(i10);
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: i */
        public String mo79990i() {
            return f86309c;
        }

        @Override // kp.InterfaceC15559f
        public boolean isInline() {
            return this.f86310a.isInline();
        }

        @Override // kp.InterfaceC15559f
        /* JADX INFO: renamed from: j */
        public boolean mo79991j(int i10) {
            return this.f86310a.mo79991j(i10);
        }
    }

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16583c deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        C16609t.m83259g(interfaceC15834e);
        return new C16583c((List) C15114a.m78161h(C16608s.f86354a).deserialize(interfaceC15834e));
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, C16583c c16583c) {
        interfaceC15835f.getClass();
        c16583c.getClass();
        C16609t.m83260h(interfaceC15835f);
        C15114a.m78161h(C16608s.f86354a).serialize(interfaceC15835f, c16583c);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f86307b;
    }
}
