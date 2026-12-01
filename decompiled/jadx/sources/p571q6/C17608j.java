package p571q6;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import bo.InterfaceC2014e;
import p029b7.C1530k;
import p029b7.C1536q;
import p045c7.EnumC2138c;
import p348g7.C13884g0;
import p348g7.C13885h;
import p490n6.C16427u;
import p490n6.InterfaceC16424r;
import p508o6.EnumC16662f;

/* JADX INFO: renamed from: q6.j */
/* JADX INFO: loaded from: classes.dex */
public final class C17608j implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final Drawable f90006a;

    /* JADX INFO: renamed from: b */
    public final C1536q f90007b;

    /* JADX INFO: renamed from: q6.j$a */
    public static final class a implements InterfaceC17610l.a<Drawable> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(Drawable drawable, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            return new C17608j(drawable, c1536q);
        }
    }

    public C17608j(Drawable drawable, C1536q c1536q) {
        this.f90006a = drawable;
        this.f90007b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        Drawable bitmapDrawable;
        boolean zM73658j = C13884g0.m73658j(this.f90006a);
        if (zM73658j) {
            bitmapDrawable = new BitmapDrawable(this.f90007b.m8121c().getResources(), C13885h.f77197a.m73660a(this.f90006a, C1530k.m8106j(this.f90007b), this.f90007b.m8129k(), this.f90007b.m8128j(), this.f90007b.m8127i() == EnumC2138c.INEXACT));
        } else {
            bitmapDrawable = this.f90006a;
        }
        return new C17612n(C16427u.m82656c(bitmapDrawable), zM73658j, EnumC16662f.MEMORY);
    }
}
