package p571q6;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15526s;
import p029b7.C1530k;
import p029b7.C1536q;
import p045c7.EnumC2138c;
import p348g7.C13879e;
import p348g7.C13884g0;
import p348g7.C13885h;
import p348g7.C13899v;
import p490n6.C16410g0;
import p490n6.C16414i0;
import p490n6.C16427u;
import p490n6.InterfaceC16424r;
import p508o6.C16687u;
import p508o6.C16688v;
import p508o6.EnumC16662f;
import p614rp.C18219e0;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p765yn.C20771a0;

/* JADX INFO: renamed from: q6.p */
/* JADX INFO: loaded from: classes.dex */
public final class C17614p implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final C16410g0 f90015a;

    /* JADX INFO: renamed from: b */
    public final C1536q f90016b;

    /* JADX INFO: renamed from: q6.p$a */
    public static final class a implements InterfaceC17610l.a<C16410g0> {
        /* JADX INFO: renamed from: c */
        private final boolean m86021c(C16410g0 c16410g0) {
            return C15526s.m79938b(c16410g0.m82573c(), "android.resource");
        }

        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(C16410g0 c16410g0, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (m86021c(c16410g0)) {
                return new C17614p(c16410g0, c1536q);
            }
            return null;
        }
    }

    public C17614p(C16410g0 c16410g0, C1536q c1536q) {
        this.f90015a = c16410g0;
        this.f90016b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        Integer numM93802v;
        String strM82571a = this.f90015a.m82571a();
        if (strM82571a != null) {
            if (C19614g0.m93923o0(strM82571a)) {
                strM82571a = null;
            }
            if (strM82571a != null) {
                String str = (String) C20771a0.m97545k0(C16414i0.m82607f(this.f90015a));
                if (str == null || (numM93802v = C19604b0.m93802v(str)) == null) {
                    m86020b(this.f90015a);
                    C19620j0.m93943a();
                    return null;
                }
                int iIntValue = numM93802v.intValue();
                Context contextM8121c = this.f90016b.m8121c();
                Resources resources = C15526s.m79938b(strM82571a, contextM8121c.getPackageName()) ? contextM8121c.getResources() : contextM8121c.getPackageManager().getResourcesForApplication(strM82571a);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                String strM73696b = C13899v.f77221a.m73696b(typedValue.string.toString());
                if (!C15526s.m79938b(strM73696b, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new C17615q(C16687u.m83534a(C18219e0.m88561d(C18219e0.m88570m(resources.openRawResource(iIntValue, typedValue2))), this.f90016b.m8125g(), new C16688v(strM82571a, iIntValue, typedValue2.density)), strM73696b, EnumC16662f.DISK);
                }
                Drawable drawableM73626c = C15526s.m79938b(strM82571a, contextM8121c.getPackageName()) ? C13879e.m73626c(contextM8121c, iIntValue) : C13879e.m73629f(contextM8121c, resources, iIntValue);
                boolean zM73658j = C13884g0.m73658j(drawableM73626c);
                if (zM73658j) {
                    drawableM73626c = new BitmapDrawable(contextM8121c.getResources(), C13885h.f77197a.m73660a(drawableM73626c, C1530k.m8106j(this.f90016b), this.f90016b.m8129k(), this.f90016b.m8128j(), this.f90016b.m8127i() == EnumC2138c.INEXACT));
                }
                return new C17612n(C16427u.m82656c(drawableM73626c), zM73658j, EnumC16662f.DISK);
            }
        }
        m86020b(this.f90015a);
        C19620j0.m93943a();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final Void m86020b(C16410g0 c16410g0) {
        throw new IllegalStateException("Invalid android.resource URI: " + c16410g0);
    }
}
