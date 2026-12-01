package p590r;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import com.google.gson.C10591b;
import java.util.Objects;
import p022b0.C1396n0;
import p022b0.InterfaceC1368g0;
import p742y.AbstractC20348v;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.q2 */
/* JADX INFO: loaded from: classes.dex */
public class C17905q2 {

    /* JADX INFO: renamed from: a */
    public final C1396n0 f92007a;

    /* JADX INFO: renamed from: b */
    public final C1014a0<AbstractC20348v> f92008b;

    /* JADX INFO: renamed from: r.q2$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f92009a;

        static {
            int[] iArr = new int[InterfaceC1368g0.a.values().length];
            f92009a = iArr;
            try {
                iArr[InterfaceC1368g0.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92009a[InterfaceC1368g0.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92009a[InterfaceC1368g0.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92009a[InterfaceC1368g0.a.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f92009a[InterfaceC1368g0.a.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f92009a[InterfaceC1368g0.a.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f92009a[InterfaceC1368g0.a.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f92009a[InterfaceC1368g0.a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public C17905q2(C1396n0 c1396n0) {
        this.f92007a = c1396n0;
        C1014a0<AbstractC20348v> c1014a0 = new C1014a0<>();
        this.f92008b = c1014a0;
        c1014a0.postValue(AbstractC20348v.m95985a(AbstractC20348v.b.CLOSED));
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1063x<AbstractC20348v> m87423a() {
        return this.f92008b;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC20348v m87424b() {
        return this.f92007a.m7415c() ? AbstractC20348v.m95985a(AbstractC20348v.b.OPENING) : AbstractC20348v.m95985a(AbstractC20348v.b.PENDING_OPEN);
    }

    /* JADX INFO: renamed from: c */
    public void m87425c(InterfaceC1368g0.a aVar, AbstractC20348v.a aVar2) {
        AbstractC20348v abstractC20348vM87424b;
        switch (a.f92009a[aVar.ordinal()]) {
            case 1:
                abstractC20348vM87424b = m87424b();
                break;
            case 2:
                abstractC20348vM87424b = AbstractC20348v.m95986b(AbstractC20348v.b.OPENING, aVar2);
                break;
            case 3:
            case 4:
                abstractC20348vM87424b = AbstractC20348v.m95986b(AbstractC20348v.b.OPEN, aVar2);
                break;
            case 5:
            case 6:
                abstractC20348vM87424b = AbstractC20348v.m95986b(AbstractC20348v.b.CLOSING, aVar2);
                break;
            case 7:
            case 8:
                abstractC20348vM87424b = AbstractC20348v.m95986b(AbstractC20348v.b.CLOSED, aVar2);
                break;
            default:
                C10591b.m61653a("Unknown internal camera state: ", aVar);
                return;
        }
        C20303h1.m95784a("CameraStateMachine", "New public camera state " + abstractC20348vM87424b + " from " + aVar + " and " + aVar2);
        if (Objects.equals(this.f92008b.getValue(), abstractC20348vM87424b)) {
            return;
        }
        C20303h1.m95784a("CameraStateMachine", "Publishing new public camera state " + abstractC20348vM87424b);
        this.f92008b.postValue(abstractC20348vM87424b);
    }
}
