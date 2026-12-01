package p677v8;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import p365h9.C14189d;
import p365h9.C14194i;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17417b;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.b0 */
/* JADX INFO: loaded from: classes3.dex */
public class C19243b0 implements InterfaceC15929k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C19259o f97221a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17417b f97222b;

    /* JADX INFO: renamed from: v8.b0$a */
    public static class a implements C19259o.b {

        /* JADX INFO: renamed from: a */
        public final C19269y f97223a;

        /* JADX INFO: renamed from: b */
        public final C14189d f97224b;

        public a(C19269y c19269y, C14189d c14189d) {
            this.f97223a = c19269y;
            this.f97224b = c14189d;
        }

        @Override // p677v8.C19259o.b
        /* JADX INFO: renamed from: a */
        public void mo92889a() {
            this.f97223a.m93020g();
        }

        @Override // p677v8.C19259o.b
        /* JADX INFO: renamed from: b */
        public void mo92890b(InterfaceC17419d interfaceC17419d, Bitmap bitmap) throws IOException {
            IOException iOExceptionM74633g = this.f97224b.m74633g();
            if (iOExceptionM74633g != null) {
                if (bitmap == null) {
                    throw iOExceptionM74633g;
                }
                interfaceC17419d.mo85182c(bitmap);
                throw iOExceptionM74633g;
            }
        }
    }

    public C19243b0(C19259o c19259o, InterfaceC17417b interfaceC17417b) {
        this.f97221a = c19259o;
        this.f97222b = interfaceC17417b;
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC16723v<Bitmap> mo81379a(InputStream inputStream, int i10, int i11, C15927i c15927i) throws IOException {
        boolean z10;
        C19269y c19269y;
        if (inputStream instanceof C19269y) {
            c19269y = (C19269y) inputStream;
            z10 = false;
        } else {
            z10 = true;
            c19269y = new C19269y(inputStream, this.f97222b);
        }
        C14189d c14189dM74632j = C14189d.m74632j(c19269y);
        try {
            return this.f97221a.m92986e(new C14194i(c14189dM74632j), i10, i11, c15927i, new a(c19269y, c14189dM74632j));
        } finally {
            c14189dM74632j.m74634k();
            if (z10) {
                c19269y.m93021j();
            }
        }
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(InputStream inputStream, C15927i c15927i) {
        return this.f97221a.m92991p(inputStream);
    }
}
