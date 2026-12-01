package p528op;

import androidx.fragment.app.C0989o;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15538d;
import kp.AbstractC15557d;
import kp.AbstractC15558e;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import no.InterfaceC16567l;
import np.C16593h;
import np.EnumC16579a;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14685l;
import p563pp.InterfaceC17525f;
import p630t1.C18594h;

/* JADX INFO: renamed from: op.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C17046z implements InterfaceC17525f {

    /* JADX INFO: renamed from: a */
    public final String f87672a;

    /* JADX INFO: renamed from: b */
    public final boolean f87673b;

    /* JADX INFO: renamed from: c */
    public final boolean f87674c;

    public C17046z(C16593h c16593h) {
        c16593h.getClass();
        this.f87672a = c16593h.m83203e();
        this.f87673b = c16593h.m83214p();
        this.f87674c = c16593h.m83204f() != EnumC16579a.NONE;
    }

    @Override // p563pp.InterfaceC17525f
    /* JADX INFO: renamed from: b */
    public <T> void mo84651b(InterfaceC15538d<T> interfaceC15538d, InterfaceC16567l<? super List<? extends InterfaceC14675b<?>>, ? extends InterfaceC14675b<?>> interfaceC16567l) {
        interfaceC15538d.getClass();
        interfaceC16567l.getClass();
    }

    @Override // p563pp.InterfaceC17525f
    /* JADX INFO: renamed from: c */
    public <Base> void mo84652c(InterfaceC15538d<Base> interfaceC15538d, InterfaceC16567l<? super String, ? extends InterfaceC14674a<? extends Base>> interfaceC16567l) {
        interfaceC15538d.getClass();
        interfaceC16567l.getClass();
    }

    @Override // p563pp.InterfaceC17525f
    /* JADX INFO: renamed from: d */
    public <T> void mo84653d(InterfaceC15538d<T> interfaceC15538d, InterfaceC14675b<T> interfaceC14675b) {
        super.mo84653d(interfaceC15538d, interfaceC14675b);
    }

    @Override // p563pp.InterfaceC17525f
    /* JADX INFO: renamed from: e */
    public <Base, Sub extends Base> void mo84654e(InterfaceC15538d<Base> interfaceC15538d, InterfaceC15538d<Sub> interfaceC15538d2, InterfaceC14675b<Sub> interfaceC14675b) {
        interfaceC15538d.getClass();
        interfaceC15538d2.getClass();
        interfaceC14675b.getClass();
        InterfaceC15559f descriptor = interfaceC14675b.getDescriptor();
        m84657h(descriptor, interfaceC15538d2);
        if (this.f87673b || !this.f87674c) {
            return;
        }
        m84656g(descriptor, interfaceC15538d2);
    }

    @Override // p563pp.InterfaceC17525f
    /* JADX INFO: renamed from: f */
    public <Base> void mo84655f(InterfaceC15538d<Base> interfaceC15538d, InterfaceC16567l<? super Base, ? extends InterfaceC14685l<? super Base>> interfaceC16567l) {
        interfaceC15538d.getClass();
        interfaceC16567l.getClass();
    }

    /* JADX INFO: renamed from: g */
    public final void m84656g(InterfaceC15559f interfaceC15559f, InterfaceC15538d<?> interfaceC15538d) {
        int iMo79986e = interfaceC15559f.mo79986e();
        for (int i10 = 0; i10 < iMo79986e; i10++) {
            String strMo79987f = interfaceC15559f.mo79987f(i10);
            if (C15526s.m79938b(strMo79987f, this.f87672a)) {
                C0989o.m5060a("Polymorphic serializer for ", interfaceC15538d, " has property '", strMo79987f, "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m84657h(InterfaceC15559f interfaceC15559f, InterfaceC15538d<?> interfaceC15538d) {
        AbstractC15565l abstractC15565lMo79985d = interfaceC15559f.mo79985d();
        if ((abstractC15565lMo79985d instanceof AbstractC15557d) || C15526s.m79938b(abstractC15565lMo79985d, AbstractC15565l.a.f83416a)) {
            C18594h.m90000a("Serializer for ", interfaceC15538d.mo79884h(), " can't be registered as a subclass for polymorphic serialization because its kind ", abstractC15565lMo79985d, " is not concrete. To work with multiple hierarchies, register it as a base class.");
            return;
        }
        if (!this.f87673b && this.f87674c) {
            if (C15526s.m79938b(abstractC15565lMo79985d, AbstractC15566m.b.f83419a) || C15526s.m79938b(abstractC15565lMo79985d, AbstractC15566m.c.f83420a) || (abstractC15565lMo79985d instanceof AbstractC15558e) || (abstractC15565lMo79985d instanceof AbstractC15565l.b)) {
                C18594h.m90000a("Serializer for ", interfaceC15538d.mo79884h(), " of kind ", abstractC15565lMo79985d, " cannot be serialized polymorphically with class discriminator.");
            }
        }
    }
}
