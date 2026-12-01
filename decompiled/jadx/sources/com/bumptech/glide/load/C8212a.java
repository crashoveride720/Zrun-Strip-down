package com.bumptech.glide.load;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p365h9.C14186a;
import p555p8.InterfaceC17417b;
import p677v8.C19269y;

/* JADX INFO: renamed from: com.bumptech.glide.load.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8212a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$a */
    public class a implements h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InputStream f39844a;

        public a(InputStream inputStream) {
            this.f39844a = inputStream;
        }

        @Override // com.bumptech.glide.load.C8212a.h
        /* JADX INFO: renamed from: a */
        public ImageHeaderParser.ImageType mo43674a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo43663c(this.f39844a);
            } finally {
                this.f39844a.reset();
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$b */
    public class b implements h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ByteBuffer f39845a;

        public b(ByteBuffer byteBuffer) {
            this.f39845a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.C8212a.h
        /* JADX INFO: renamed from: a */
        public ImageHeaderParser.ImageType mo43674a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo43662b(this.f39845a);
            } finally {
                C14186a.m74623d(this.f39845a);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$c */
    public class c implements h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f39846a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC17417b f39847b;

        public c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC17417b interfaceC17417b) {
            this.f39846a = parcelFileDescriptorRewinder;
            this.f39847b = interfaceC17417b;
        }

        @Override // com.bumptech.glide.load.C8212a.h
        /* JADX INFO: renamed from: a */
        public ImageHeaderParser.ImageType mo43674a(ImageHeaderParser imageHeaderParser) throws Throwable {
            C19269y c19269y = null;
            try {
                C19269y c19269y2 = new C19269y(new FileInputStream(this.f39846a.mo43677a().getFileDescriptor()), this.f39847b);
                try {
                    ImageHeaderParser.ImageType imageTypeMo43663c = imageHeaderParser.mo43663c(c19269y2);
                    c19269y2.m93021j();
                    this.f39846a.mo43677a();
                    return imageTypeMo43663c;
                } catch (Throwable th2) {
                    th = th2;
                    c19269y = c19269y2;
                    if (c19269y != null) {
                        c19269y.m93021j();
                    }
                    this.f39846a.mo43677a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$d */
    public class d implements g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ByteBuffer f39848a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC17417b f39849b;

        public d(ByteBuffer byteBuffer, InterfaceC17417b interfaceC17417b) {
            this.f39848a = byteBuffer;
            this.f39849b = interfaceC17417b;
        }

        @Override // com.bumptech.glide.load.C8212a.g
        /* JADX INFO: renamed from: a */
        public int mo43675a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo43664d(this.f39848a, this.f39849b);
            } finally {
                C14186a.m74623d(this.f39848a);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$e */
    public class e implements g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InputStream f39850a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC17417b f39851b;

        public e(InputStream inputStream, InterfaceC17417b interfaceC17417b) {
            this.f39850a = inputStream;
            this.f39851b = interfaceC17417b;
        }

        @Override // com.bumptech.glide.load.C8212a.g
        /* JADX INFO: renamed from: a */
        public int mo43675a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo43661a(this.f39850a, this.f39851b);
            } finally {
                this.f39850a.reset();
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$f */
    public class f implements g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f39852a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC17417b f39853b;

        public f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC17417b interfaceC17417b) {
            this.f39852a = parcelFileDescriptorRewinder;
            this.f39853b = interfaceC17417b;
        }

        @Override // com.bumptech.glide.load.C8212a.g
        /* JADX INFO: renamed from: a */
        public int mo43675a(ImageHeaderParser imageHeaderParser) throws Throwable {
            C19269y c19269y = null;
            try {
                C19269y c19269y2 = new C19269y(new FileInputStream(this.f39852a.mo43677a().getFileDescriptor()), this.f39853b);
                try {
                    int iMo43661a = imageHeaderParser.mo43661a(c19269y2, this.f39853b);
                    c19269y2.m93021j();
                    this.f39852a.mo43677a();
                    return iMo43661a;
                } catch (Throwable th2) {
                    th = th2;
                    c19269y = c19269y2;
                    if (c19269y != null) {
                        c19269y.m93021j();
                    }
                    this.f39852a.mo43677a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        int mo43675a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        ImageHeaderParser.ImageType mo43674a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* JADX INFO: renamed from: a */
    public static int m43666a(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC17417b interfaceC17417b) throws IOException {
        return m43669d(list, new f(parcelFileDescriptorRewinder, interfaceC17417b));
    }

    /* JADX INFO: renamed from: b */
    public static int m43667b(List<ImageHeaderParser> list, InputStream inputStream, InterfaceC17417b interfaceC17417b) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C19269y(inputStream, interfaceC17417b);
        }
        inputStream.mark(BmLocated.ALIGN_LEFT_TOP);
        return m43669d(list, new e(inputStream, interfaceC17417b));
    }

    /* JADX INFO: renamed from: c */
    public static int m43668c(List<ImageHeaderParser> list, ByteBuffer byteBuffer, InterfaceC17417b interfaceC17417b) throws IOException {
        if (byteBuffer == null) {
            return -1;
        }
        return m43669d(list, new d(byteBuffer, interfaceC17417b));
    }

    /* JADX INFO: renamed from: d */
    public static int m43669d(List<ImageHeaderParser> list, g gVar) throws IOException {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iMo43675a = gVar.mo43675a(list.get(i10));
            if (iMo43675a != -1) {
                return iMo43675a;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static ImageHeaderParser.ImageType m43670e(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC17417b interfaceC17417b) throws IOException {
        return m43673h(list, new c(parcelFileDescriptorRewinder, interfaceC17417b));
    }

    /* JADX INFO: renamed from: f */
    public static ImageHeaderParser.ImageType m43671f(List<ImageHeaderParser> list, InputStream inputStream, InterfaceC17417b interfaceC17417b) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C19269y(inputStream, interfaceC17417b);
        }
        inputStream.mark(BmLocated.ALIGN_LEFT_TOP);
        return m43673h(list, new a(inputStream));
    }

    /* JADX INFO: renamed from: g */
    public static ImageHeaderParser.ImageType m43672g(List<ImageHeaderParser> list, ByteBuffer byteBuffer) throws IOException {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m43673h(list, new b(byteBuffer));
    }

    /* JADX INFO: renamed from: h */
    public static ImageHeaderParser.ImageType m43673h(List<ImageHeaderParser> list, h hVar) throws IOException {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ImageHeaderParser.ImageType imageTypeMo43674a = hVar.mo43674a(list.get(i10));
            if (imageTypeMo43674a != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeMo43674a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
