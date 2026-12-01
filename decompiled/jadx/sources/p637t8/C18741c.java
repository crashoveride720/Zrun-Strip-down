package p637t8;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import p350g9.C13927d;
import p477m8.C15927i;
import p492n8.C16436b;
import p492n8.C16437c;
import p624s8.C18435s;
import p624s8.InterfaceC18431o;
import p624s8.InterfaceC18432p;
import p677v8.C19249e0;

/* JADX INFO: renamed from: t8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C18741c implements InterfaceC18431o<Uri, InputStream> {

    /* JADX INFO: renamed from: a */
    public final Context f95159a;

    /* JADX INFO: renamed from: t8.c$a */
    public static class a implements InterfaceC18432p<Uri, InputStream> {

        /* JADX INFO: renamed from: a */
        public final Context f95160a;

        public a(Context context) {
            this.f95160a = context;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, InputStream> mo89371d(C18435s c18435s) {
            return new C18741c(this.f95160a);
        }
    }

    public C18741c(Context context) {
        this.f95159a = context.getApplicationContext();
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<InputStream> mo89367b(Uri uri, int i10, int i11, C15927i c15927i) {
        if (C16436b.m82696e(i10, i11) && m90877e(c15927i)) {
            return new InterfaceC18431o.a<>(new C13927d(uri), C16437c.m82700g(this.f95159a, uri));
        }
        return null;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Uri uri) {
        return C16436b.m82695d(uri);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m90877e(C15927i c15927i) {
        Long l10 = (Long) c15927i.m81374a(C19249e0.f97236d);
        return l10 != null && l10.longValue() == -1;
    }
}
