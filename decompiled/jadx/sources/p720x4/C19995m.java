package p720x4;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Looper;
import java.util.concurrent.Executors;
import p321f3.InterfaceC13505c0;
import p359h3.AbstractC14121e0;
import p518og.C16853q;
import p567q2.C17590w;
import p631t2.C18598a;
import p631t2.InterfaceC18610g;
import p631t2.InterfaceC18614i;
import p671v2.C19185i;
import p671v2.C19190n;

/* JADX INFO: renamed from: x4.m */
/* JADX INFO: loaded from: classes.dex */
public final class C19995m implements InterfaceC19937a.b {

    /* JADX INFO: renamed from: a */
    public final Context f99216a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19977i.a f99217b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18614i f99218c;

    /* JADX INFO: renamed from: e */
    public final InterfaceC18610g f99220e;

    /* JADX INFO: renamed from: g */
    public final LogSessionId f99222g;

    /* JADX INFO: renamed from: h */
    public InterfaceC19937a.b f99223h;

    /* JADX INFO: renamed from: i */
    public InterfaceC19937a.b f99224i;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13505c0.a f99219d = null;

    /* JADX INFO: renamed from: f */
    public final AbstractC14121e0.a f99221f = null;

    public C19995m(Context context, InterfaceC19977i.a aVar, InterfaceC18614i interfaceC18614i, LogSessionId logSessionId) {
        this.f99216a = context.getApplicationContext();
        this.f99217b = aVar;
        this.f99218c = interfaceC18614i;
        this.f99222g = logSessionId;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        this.f99220e = new C19185i(C16853q.m84206b(Executors.newSingleThreadExecutor()), new C19190n.a(context), options, 4096);
    }

    @Override // p720x4.InterfaceC19937a.b
    /* JADX INFO: renamed from: a */
    public InterfaceC19937a mo94570a(C20047z c20047z, Looper looper, InterfaceC19937a.c cVar, InterfaceC19937a.a aVar) {
        C17590w c17590w = c20047z.f99522a;
        if (!C19961e3.m94738i(this.f99216a, c17590w) || ((C17590w.h) C18598a.m90016e(c17590w.f89736b)).f89839i == -9223372036854775807L) {
            if (this.f99224i == null) {
                this.f99224i = new C20005o1.b(this.f99216a, this.f99217b, this.f99218c, this.f99219d, this.f99221f, this.f99222g);
            }
            return this.f99224i.mo94570a(c20047z, looper, cVar, aVar);
        }
        if (this.f99223h == null) {
            this.f99223h = new C19940a2.b(this.f99216a, this.f99220e);
        }
        return this.f99223h.mo94570a(c20047z, looper, cVar, aVar);
    }
}
