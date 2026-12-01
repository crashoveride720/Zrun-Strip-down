package p275d5;

import android.annotation.SuppressLint;
import android.content.Context;
import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15509j;
import p747y4.C20532b;

/* JADX INFO: renamed from: d5.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12999d {

    /* JADX INFO: renamed from: a */
    public static final a f73476a = new a(null);

    /* JADX INFO: renamed from: a */
    public abstract Object mo70135a(C12996a c12996a, InterfaceC2014e<? super C12997b> interfaceC2014e);

    /* JADX INFO: renamed from: d5.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        /* JADX INFO: renamed from: a */
        public final AbstractC12999d m70136a(Context context) {
            context.getClass();
            C20532b c20532b = C20532b.f101145a;
            if (c20532b.m96903a() >= 5) {
                return new C13007l(context);
            }
            if (c20532b.m96903a() == 4) {
                return new C13002g(context);
            }
            return null;
        }

        public a() {
        }
    }
}
