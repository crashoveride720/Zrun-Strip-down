package p278d8;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import jo.C15099c;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p601ra.C18026a;
import p614rp.C18219e0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18262y0;

/* JADX INFO: renamed from: d8.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13034k {

    /* JADX INFO: renamed from: d8.k$a */
    public static final class a extends RequestBody {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaType f73500a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ File f73501b;

        public a(MediaType mediaType, File file) {
            this.f73500a = mediaType;
            this.f73501b = file;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.f73501b.length();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f73500a;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(InterfaceC18233k interfaceC18233k) throws IllegalAccessException, IOException, InvocationTargetException {
            interfaceC18233k.getClass();
            InterfaceC18262y0 interfaceC18262y0M88569l = C18219e0.m88569l(this.f73501b);
            try {
                interfaceC18233k.mo88658r0(interfaceC18262y0M88569l);
                C15099c.m78093a(interfaceC18262y0M88569l, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(interfaceC18262y0M88569l, th2);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final RequestBody m70195a(File file, MediaType mediaType) {
        file.getClass();
        if (mediaType == null) {
            mediaType = C18026a.m87897b(file);
        }
        return new a(mediaType, file);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ RequestBody m70196b(File file, MediaType mediaType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mediaType = null;
        }
        return m70195a(file, mediaType);
    }
}
