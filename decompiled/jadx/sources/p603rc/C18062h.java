package p603rc;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p416jg.InterfaceC14897t;
import p438kd.C15325v;
import p438kd.InterfaceC15317n;
import p754yb.InterfaceC20594m;

/* JADX INFO: renamed from: rc.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C18062h implements InterfaceC18082r.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15317n.a f92844a;

    /* JADX INFO: renamed from: b */
    public final a f92845b;

    /* JADX INFO: renamed from: c */
    public long f92846c;

    /* JADX INFO: renamed from: d */
    public long f92847d;

    /* JADX INFO: renamed from: e */
    public long f92848e;

    /* JADX INFO: renamed from: f */
    public float f92849f;

    /* JADX INFO: renamed from: g */
    public float f92850g;

    /* JADX INFO: renamed from: rc.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15317n.a f92851a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC20594m f92852b;

        /* JADX INFO: renamed from: c */
        public final Map<Integer, InterfaceC14897t<InterfaceC18082r.a>> f92853c = new HashMap();

        /* JADX INFO: renamed from: d */
        public final Set<Integer> f92854d = new HashSet();

        /* JADX INFO: renamed from: e */
        public final Map<Integer, InterfaceC18082r.a> f92855e = new HashMap();

        public a(InterfaceC15317n.a aVar, InterfaceC20594m interfaceC20594m) {
            this.f92851a = aVar;
            this.f92852b = interfaceC20594m;
        }
    }

    public C18062h(InterfaceC15317n.a aVar, InterfaceC20594m interfaceC20594m) {
        this.f92844a = aVar;
        this.f92845b = new a(aVar, interfaceC20594m);
        this.f92846c = -9223372036854775807L;
        this.f92847d = -9223372036854775807L;
        this.f92848e = -9223372036854775807L;
        this.f92849f = -3.4028235E38f;
        this.f92850g = -3.4028235E38f;
    }

    public C18062h(Context context, InterfaceC20594m interfaceC20594m) {
        this(new C15325v.a(context), interfaceC20594m);
    }
}
