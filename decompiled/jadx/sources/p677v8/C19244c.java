package p677v8;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.data.C8216c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p365h9.C14192g;
import p365h9.C14197l;
import p390i9.C14574b;
import p477m8.C15926h;
import p477m8.C15927i;
import p477m8.EnumC15921c;
import p477m8.InterfaceC15930l;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: v8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C19244c implements InterfaceC15930l<Bitmap> {

    /* JADX INFO: renamed from: b */
    public static final C15926h<Integer> f97225b = C15926h.m81368f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c */
    public static final C15926h<Bitmap.CompressFormat> f97226c = C15926h.m81367e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a */
    public final InterfaceC17417b f97227a;

    public C19244c(InterfaceC17417b interfaceC17417b) {
        this.f97227a = interfaceC17417b;
    }

    @Override // p477m8.InterfaceC15930l
    /* JADX INFO: renamed from: b */
    public EnumC15921c mo81381b(C15927i c15927i) {
        return EnumC15921c.TRANSFORMED;
    }

    @Override // p477m8.InterfaceC15922d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo81364a(InterfaceC16723v<Bitmap> interfaceC16723v, File file, C15927i c15927i) {
        boolean z10;
        Bitmap bitmap = interfaceC16723v.get();
        Bitmap.CompressFormat compressFormatM92892d = m92892d(bitmap, c15927i);
        C14574b.m75884d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatM92892d);
        try {
            long jM74640b = C14192g.m74640b();
            int iIntValue = ((Integer) c15927i.m81374a(f97225b)).intValue();
            OutputStream c8216c = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        c8216c = this.f97227a != null ? new C8216c(fileOutputStream, this.f97227a) : fileOutputStream;
                        bitmap.compress(compressFormatM92892d, iIntValue, c8216c);
                        c8216c.close();
                        try {
                            c8216c.close();
                        } catch (IOException unused) {
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        e = e10;
                        c8216c = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (c8216c != null) {
                            try {
                                c8216c.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z10 = false;
                    } catch (Throwable th2) {
                        th = th2;
                        c8216c = fileOutputStream;
                        if (c8216c != null) {
                            try {
                                c8216c.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e11) {
                e = e11;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatM92892d + " of size " + C14197l.m74666i(bitmap) + " in " + C14192g.m74639a(jM74640b) + ", options format: " + c15927i.m81374a(f97226c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            C14574b.m75885e();
            return z10;
        } catch (Throwable th4) {
            C14574b.m75885e();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Bitmap.CompressFormat m92892d(Bitmap bitmap, C15927i c15927i) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c15927i.m81374a(f97226c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }
}
