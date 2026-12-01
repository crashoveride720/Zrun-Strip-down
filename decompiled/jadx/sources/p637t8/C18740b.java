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

/* JADX INFO: renamed from: t8.b */
/* JADX INFO: loaded from: classes3.dex */
public class C18740b implements InterfaceC18431o<Uri, InputStream> {

    /* JADX INFO: renamed from: a */
    public final Context f95157a;

    /* JADX INFO: renamed from: t8.b$a */
    public static class a implements InterfaceC18432p<Uri, InputStream> {

        /* JADX INFO: renamed from: a */
        public final Context f95158a;

        public a(Context context) {
            this.f95158a = context;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, InputStream> mo89371d(C18435s c18435s) {
            return new C18740b(this.f95158a);
        }
    }

    public C18740b(Context context) {
        this.f95157a = context.getApplicationContext();
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<InputStream> mo89367b(Uri uri, int i10, int i11, C15927i c15927i) {
        if (C16436b.m82696e(i10, i11)) {
            return new InterfaceC18431o.a<>(new C13927d(uri), C16437c.m82699f(this.f95157a, uri));
        }
        return null;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Uri uri) {
        return C16436b.m82693b(uri);
    }
}
