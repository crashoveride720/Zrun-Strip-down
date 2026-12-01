package cm;

import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: cm.x */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC2301x {
    RECTANGLE(108),
    CIRCLE(109);


    /* JADX INFO: renamed from: a */
    public final int f10367a;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC13781a f10366f = C13782b.m73170a(m9627a());

    /* JADX INFO: renamed from: b */
    public static final a f10362b = new a(null);

    EnumC2301x(int i10) {
        this.f10367a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC13781a<EnumC2301x> m9628b() {
        return f10366f;
    }

    /* JADX INFO: renamed from: c */
    public final int m9629c() {
        return this.f10367a;
    }

    /* JADX INFO: renamed from: cm.x$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC2301x m9630a(int i10) {
            EnumC2301x next;
            Iterator<EnumC2301x> it = EnumC2301x.m9628b().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.m9629c() == i10) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public a() {
        }
    }
}
