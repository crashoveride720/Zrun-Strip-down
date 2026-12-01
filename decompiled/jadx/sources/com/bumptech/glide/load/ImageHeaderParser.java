package com.bumptech.glide.load;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p555p8.InterfaceC17417b;

/* JADX INFO: loaded from: classes3.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);


        /* JADX INFO: renamed from: a */
        public final boolean f39842a;

        ImageType(boolean z10) {
            this.f39842a = z10;
        }

        public boolean hasAlpha() {
            return this.f39842a;
        }

        public boolean isWebp() {
            int i10 = C8211a.f39843a[ordinal()];
            return i10 == 1 || i10 == 2 || i10 == 3;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.ImageHeaderParser$a */
    public static /* synthetic */ class C8211a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39843a;

        static {
            int[] iArr = new int[ImageType.values().length];
            f39843a = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39843a[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39843a[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    int mo43661a(InputStream inputStream, InterfaceC17417b interfaceC17417b) throws IOException;

    /* JADX INFO: renamed from: b */
    ImageType mo43662b(ByteBuffer byteBuffer) throws IOException;

    /* JADX INFO: renamed from: c */
    ImageType mo43663c(InputStream inputStream) throws IOException;

    /* JADX INFO: renamed from: d */
    int mo43664d(ByteBuffer byteBuffer, InterfaceC17417b interfaceC17417b) throws IOException;
}
