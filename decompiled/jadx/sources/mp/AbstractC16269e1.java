package mp;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import p687vo.C19604b0;
import p765yn.C20803r;

/* JADX INFO: renamed from: mp.e1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16269e1 implements InterfaceC15559f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15559f f85445a;

    /* JADX INFO: renamed from: b */
    public final int f85446b;

    public AbstractC16269e1(InterfaceC15559f interfaceC15559f) {
        this.f85445a = interfaceC15559f;
        this.f85446b = 1;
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
        Integer numM93802v = C19604b0.m93802v(str);
        if (numM93802v != null) {
            return numM93802v.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid list index");
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: d */
    public AbstractC15565l mo79985d() {
        return AbstractC15566m.b.f83419a;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: e */
    public int mo79986e() {
        return this.f85446b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC16269e1)) {
            return false;
        }
        AbstractC16269e1 abstractC16269e1 = (AbstractC16269e1) obj;
        return C15526s.m79938b(this.f85445a, abstractC16269e1.f85445a) && C15526s.m79938b(mo79990i(), abstractC16269e1.mo79990i());
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: f */
    public String mo79987f(int i10) {
        return String.valueOf(i10);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: g */
    public List<Annotation> mo79988g(int i10) {
        if (i10 >= 0) {
            return C20803r.m97725l();
        }
        C16299k1.m82335a(i10, mo79990i());
        return null;
    }

    @Override // kp.InterfaceC15559f
    public List<Annotation> getAnnotations() {
        return super.getAnnotations();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: h */
    public InterfaceC15559f mo79989h(int i10) {
        if (i10 >= 0) {
            return this.f85445a;
        }
        C16299k1.m82335a(i10, mo79990i());
        return null;
    }

    public int hashCode() {
        return (this.f85445a.hashCode() * 31) + mo79990i().hashCode();
    }

    @Override // kp.InterfaceC15559f
    public boolean isInline() {
        return super.isInline();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: j */
    public boolean mo79991j(int i10) {
        if (i10 >= 0) {
            return false;
        }
        C16299k1.m82335a(i10, mo79990i());
        return false;
    }

    public String toString() {
        return mo79990i() + '(' + this.f85445a + ')';
    }

    public /* synthetic */ AbstractC16269e1(InterfaceC15559f interfaceC15559f, C15509j c15509j) {
        this(interfaceC15559f);
    }
}
