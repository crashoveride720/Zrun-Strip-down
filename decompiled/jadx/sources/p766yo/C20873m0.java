package p766yo;

import bo.AbstractC2010a;
import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: yo.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20873m0 extends AbstractC2010a {

    /* JADX INFO: renamed from: c */
    public static final a f102098c = new a(null);

    /* JADX INFO: renamed from: b */
    public final String f102099b;

    public C20873m0(String str) {
        super(f102098c);
        this.f102099b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20873m0) && C15526s.m79938b(this.f102099b, ((C20873m0) obj).f102099b);
    }

    public int hashCode() {
        return this.f102099b.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f102099b + ')';
    }

    /* JADX INFO: renamed from: yo.m0$a */
    public static final class a implements InterfaceC2018i.c<C20873m0> {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
