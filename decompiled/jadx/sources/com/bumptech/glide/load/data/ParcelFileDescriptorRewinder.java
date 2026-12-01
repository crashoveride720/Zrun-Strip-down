package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class ParcelFileDescriptorRewinder implements InterfaceC8218e<ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a */
    public final InternalRewinder f39854a;

    public static final class InternalRewinder {

        /* JADX INFO: renamed from: a */
        public final ParcelFileDescriptor f39855a;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f39855a = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() throws IOException {
            try {
                Os.lseek(this.f39855a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f39855a;
            } catch (ErrnoException e10) {
                throw new IOException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    public static final class C8213a implements InterfaceC8218e.a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.InterfaceC8218e.a
        /* JADX INFO: renamed from: a */
        public Class<ParcelFileDescriptor> mo43680a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8218e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8218e<ParcelFileDescriptor> mo43681b(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f39854a = new InternalRewinder(parcelFileDescriptor);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m43676c() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8218e
    /* JADX INFO: renamed from: b */
    public void mo43678b() {
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8218e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo43677a() throws IOException {
        return this.f39854a.rewind();
    }
}
