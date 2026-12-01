package mp;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import p614rp.C18248r0;
import p687vo.C19604b0;
import p765yn.C20803r;

/* JADX INFO: renamed from: mp.l1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16304l1 implements InterfaceC15559f {

    /* JADX INFO: renamed from: a */
    public final String f85512a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15559f f85513b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15559f f85514c;

    /* JADX INFO: renamed from: d */
    public final int f85515d;

    public AbstractC16304l1(String str, InterfaceC15559f interfaceC15559f, InterfaceC15559f interfaceC15559f2) {
        this.f85512a = str;
        this.f85513b = interfaceC15559f;
        this.f85514c = interfaceC15559f2;
        this.f85515d = 2;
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
        throw new IllegalArgumentException(str + " is not a valid map index");
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: d */
    public AbstractC15565l mo79985d() {
        return AbstractC15566m.c.f83420a;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: e */
    public int mo79986e() {
        return this.f85515d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC16304l1)) {
            return false;
        }
        AbstractC16304l1 abstractC16304l1 = (AbstractC16304l1) obj;
        return C15526s.m79938b(mo79990i(), abstractC16304l1.mo79990i()) && C15526s.m79938b(this.f85513b, abstractC16304l1.f85513b) && C15526s.m79938b(this.f85514c, abstractC16304l1.f85514c);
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
        if (i10 < 0) {
            C16299k1.m82335a(i10, mo79990i());
            return null;
        }
        int i11 = i10 % 2;
        if (i11 == 0) {
            return this.f85513b;
        }
        if (i11 == 1) {
            return this.f85514c;
        }
        C18248r0.m88772a("Unreached");
        return null;
    }

    public int hashCode() {
        return (((mo79990i().hashCode() * 31) + this.f85513b.hashCode()) * 31) + this.f85514c.hashCode();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: i */
    public String mo79990i() {
        return this.f85512a;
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
        return mo79990i() + '(' + this.f85513b + ", " + this.f85514c + ')';
    }

    public /* synthetic */ AbstractC16304l1(String str, InterfaceC15559f interfaceC15559f, InterfaceC15559f interfaceC15559f2, C15509j c15509j) {
        this(str, interfaceC15559f, interfaceC15559f2);
    }
}
