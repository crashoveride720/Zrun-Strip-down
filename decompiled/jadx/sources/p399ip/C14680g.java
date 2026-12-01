package p399ip;

import java.lang.annotation.Annotation;
import java.util.List;
import jp.C15114a;
import kotlin.jvm.internal.C15518n0;
import kotlin.reflect.InterfaceC15538d;
import kp.AbstractC15557d;
import kp.AbstractC15565l;
import kp.C15554a;
import kp.C15555b;
import kp.C15564k;
import kp.InterfaceC15559f;
import mp.AbstractC16252b;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: renamed from: ip.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14680g<T> extends AbstractC16252b<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15538d<T> f80222a;

    /* JADX INFO: renamed from: b */
    public List<? extends Annotation> f80223b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f80224c;

    public C14680g(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        this.f80222a = interfaceC15538d;
        this.f80223b = C20803r.m97725l();
        this.f80224c = C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: ip.e
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C14680g.m76317g(this.f80220a);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC15559f m76317g(final C14680g c14680g) {
        return C15555b.m79982c(C15564k.m80002d("kotlinx.serialization.Polymorphic", AbstractC15557d.a.f83386a, new InterfaceC15559f[0], new InterfaceC16567l() { // from class: ip.f
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C14680g.m76318h(this.f80221a, (C15554a) obj);
            }
        }), c14680g.mo76319f());
    }

    /* JADX INFO: renamed from: h */
    public static C20221e0 m76318h(C14680g c14680g, C15554a c15554a) {
        c15554a.getClass();
        C15554a.m79972b(c15554a, "type", C15114a.m78145C(C15518n0.f83341a).getDescriptor(), null, false, 12, null);
        C15554a.m79972b(c15554a, "value", C15564k.m80003e("kotlinx.serialization.Polymorphic<" + c14680g.mo76319f().mo79884h() + '>', AbstractC15565l.a.f83416a, new InterfaceC15559f[0], null, 8, null), null, false, 12, null);
        c15554a.m79979h(c14680g.f80223b);
        return C20221e0.f100007a;
    }

    @Override // mp.AbstractC16252b
    /* JADX INFO: renamed from: f */
    public InterfaceC15538d<T> mo76319f() {
        return this.f80222a;
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return (InterfaceC15559f) this.f80224c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + mo76319f() + ')';
    }
}
