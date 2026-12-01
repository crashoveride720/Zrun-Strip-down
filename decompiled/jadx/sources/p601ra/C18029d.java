package p601ra;

import android.annotation.SuppressLint;
import android.widget.Toast;
import ca.C2159b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ra.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C18029d {

    /* JADX INFO: renamed from: a */
    public static final C18029d f92615a = new C18029d();

    /* JADX INFO: renamed from: b */
    public static Toast f92616b;

    /* JADX INFO: renamed from: ra.d$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f92617f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f92617f = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m87905b() {
            Toast toast = C18029d.f92616b;
            if (toast != null) {
                toast.cancel();
            }
            C18029d.f92616b = Toast.makeText(C2159b.f9801a.m9164a(), this.f92617f, 0);
            Toast toast2 = C18029d.f92616b;
            if (toast2 != null) {
                toast2.show();
            }
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m87905b();
            return C20221e0.f100007a;
        }
    }

    @SuppressLint({"ShowToast"})
    /* JADX INFO: renamed from: c */
    public static final void m87904c(String str) {
        if (str == null) {
            return;
        }
        C18028c.m87900c(new a(str));
    }
}
