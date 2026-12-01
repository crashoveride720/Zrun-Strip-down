package p394ig;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.consent_sdk.C10079r1;
import com.google.android.gms.internal.consent_sdk.C9735a2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ig.a */
/* JADX INFO: loaded from: classes4.dex */
public class C14618a {

    /* JADX INFO: renamed from: a */
    public final boolean f80052a;

    /* JADX INFO: renamed from: b */
    public final int f80053b;

    /* JADX INFO: renamed from: ig.a$a */
    public static class a {

        /* JADX INFO: renamed from: b */
        public final Context f80055b;

        /* JADX INFO: renamed from: d */
        public boolean f80057d;

        /* JADX INFO: renamed from: a */
        public final List f80054a = new ArrayList();

        /* JADX INFO: renamed from: c */
        public int f80056c = 0;

        public a(@RecentlyNonNull Context context) {
            this.f80055b = context.getApplicationContext();
        }

        @RecentlyNonNull
        /* JADX INFO: renamed from: a */
        public C14618a m76135a() {
            boolean z10 = true;
            if (!C9735a2.m58860a(true) && !this.f80054a.contains(C10079r1.m59309a(this.f80055b)) && !this.f80057d) {
                z10 = false;
            }
            return new C14618a(z10, this, null);
        }
    }

    public /* synthetic */ C14618a(boolean z10, a aVar, C14624g c14624g) {
        this.f80052a = z10;
        this.f80053b = aVar.f80056c;
    }

    /* JADX INFO: renamed from: a */
    public int m76132a() {
        return this.f80053b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m76133b() {
        return this.f80052a;
    }
}
