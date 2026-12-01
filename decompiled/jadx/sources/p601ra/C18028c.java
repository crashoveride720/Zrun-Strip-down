package p601ra;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: ra.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C18028c {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20227i f92613a = C20228j.m95603a(a.f92614f);

    /* JADX INFO: renamed from: ra.c$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<Handler> {

        /* JADX INFO: renamed from: f */
        public static final a f92614f = new a();

        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m87898a(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        interfaceC16556a.invoke();
    }

    /* JADX INFO: renamed from: b */
    public static final Handler m87899b() {
        return (Handler) f92613a.getValue();
    }

    /* JADX INFO: renamed from: c */
    public static final void m87900c(final InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16556a.getClass();
        if (C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper())) {
            interfaceC16556a.invoke();
        } else {
            m87899b().post(new Runnable() { // from class: ra.b
                @Override // java.lang.Runnable
                public final void run() {
                    C18028c.m87898a(interfaceC16556a);
                }
            });
        }
    }
}
