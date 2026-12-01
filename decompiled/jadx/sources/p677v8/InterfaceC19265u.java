package p677v8;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C8212a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C8224k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p365h9.C14186a;
import p365h9.C14196k;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: v8.u */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC19265u {

    /* JADX INFO: renamed from: v8.u$a */
    public static final class a implements InterfaceC19265u {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f97296a;

        /* JADX INFO: renamed from: b */
        public final List<ImageHeaderParser> f97297b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC17417b f97298c;

        public a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, InterfaceC17417b interfaceC17417b) {
            this.f97296a = byteBuffer;
            this.f97297b = list;
            this.f97298c = interfaceC17417b;
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: a */
        public Bitmap mo93006a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(m93010e(), null, options);
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: b */
        public void mo93007b() {
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: c */
        public int mo93008c() throws IOException {
            return C8212a.m43668c(this.f97297b, C14186a.m74623d(this.f97296a), this.f97298c);
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: d */
        public ImageHeaderParser.ImageType mo93009d() throws IOException {
            return C8212a.m43672g(this.f97297b, C14186a.m74623d(this.f97296a));
        }

        /* JADX INFO: renamed from: e */
        public final InputStream m93010e() {
            return C14186a.m74626g(C14186a.m74623d(this.f97296a));
        }
    }

    /* JADX INFO: renamed from: v8.u$b */
    public static final class b implements InterfaceC19265u {

        /* JADX INFO: renamed from: a */
        public final C8224k f97299a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC17417b f97300b;

        /* JADX INFO: renamed from: c */
        public final List<ImageHeaderParser> f97301c;

        public b(InputStream inputStream, List<ImageHeaderParser> list, InterfaceC17417b interfaceC17417b) {
            this.f97300b = (InterfaceC17417b) C14196k.m74656d(interfaceC17417b);
            this.f97301c = (List) C14196k.m74656d(list);
            this.f97299a = new C8224k(inputStream, interfaceC17417b);
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: a */
        public Bitmap mo93006a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f97299a.mo43677a(), null, options);
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: b */
        public void mo93007b() {
            this.f97299a.m43711c();
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: c */
        public int mo93008c() throws IOException {
            return C8212a.m43667b(this.f97301c, this.f97299a.mo43677a(), this.f97300b);
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: d */
        public ImageHeaderParser.ImageType mo93009d() throws IOException {
            return C8212a.m43671f(this.f97301c, this.f97299a.mo43677a(), this.f97300b);
        }
    }

    /* JADX INFO: renamed from: v8.u$c */
    public static final class c implements InterfaceC19265u {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17417b f97302a;

        /* JADX INFO: renamed from: b */
        public final List<ImageHeaderParser> f97303b;

        /* JADX INFO: renamed from: c */
        public final ParcelFileDescriptorRewinder f97304c;

        public c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, InterfaceC17417b interfaceC17417b) {
            this.f97302a = (InterfaceC17417b) C14196k.m74656d(interfaceC17417b);
            this.f97303b = (List) C14196k.m74656d(list);
            this.f97304c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: a */
        public Bitmap mo93006a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f97304c.mo43677a().getFileDescriptor(), null, options);
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: b */
        public void mo93007b() {
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: c */
        public int mo93008c() throws IOException {
            return C8212a.m43666a(this.f97303b, this.f97304c, this.f97302a);
        }

        @Override // p677v8.InterfaceC19265u
        /* JADX INFO: renamed from: d */
        public ImageHeaderParser.ImageType mo93009d() throws IOException {
            return C8212a.m43670e(this.f97303b, this.f97304c, this.f97302a);
        }
    }

    /* JADX INFO: renamed from: a */
    Bitmap mo93006a(BitmapFactory.Options options) throws IOException;

    /* JADX INFO: renamed from: b */
    void mo93007b();

    /* JADX INFO: renamed from: c */
    int mo93008c() throws IOException;

    /* JADX INFO: renamed from: d */
    ImageHeaderParser.ImageType mo93009d() throws IOException;
}
