package p421jl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileOutputStream;
import jo.C15099c;
import p467lq.C15836a;
import to.C18912h;

/* JADX INFO: renamed from: jl.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C14981j {

    /* JADX INFO: renamed from: a */
    public static final C14981j f81277a = new C14981j();

    /* JADX INFO: renamed from: b */
    public static final int[] f81278b = {80, 70, 60, 50, 40};

    /* JADX INFO: renamed from: a */
    public final int m77509a(int i10, int i11, int i12, int i13) {
        int i14 = 1;
        while (true) {
            i10 /= 2;
            if (i10 < i12 || (i11 = i11 / 2) < i13) {
                break;
            }
            i14 *= 2;
        }
        return i14;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77510b(String str, String str2) {
        int i10;
        Bitmap bitmap;
        File file;
        boolean z10;
        boolean z11;
        str.getClass();
        str2.getClass();
        int iM77413w = C14946d0.m77413w();
        if (iM77413w <= 0) {
            iM77413w = 240;
        }
        int iM77412v = C14946d0.m77412v();
        int i11 = iM77412v > 0 ? iM77412v : 240;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            boolean z12 = true;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i12 = options.outWidth;
            try {
                if (i12 <= 0 || (i10 = options.outHeight) <= 0) {
                    C15836a.f84054a.m80962q("ChatImageProcessor").mo80954b("processForDevice: 无法解码尺寸 " + str, new Object[0]);
                    return false;
                }
                int iM77509a = m77509a(i12, i10, iM77413w, i11);
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = iM77509a;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options2);
                if (bitmapDecodeFile == null) {
                    C15836a.f84054a.m80962q("ChatImageProcessor").mo80954b("processForDevice: 解码失败 " + str, new Object[0]);
                    return false;
                }
                float fMin = Math.min(iM77413w / bitmapDecodeFile.getWidth(), i11 / bitmapDecodeFile.getHeight());
                if (fMin < 1.0f) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, C18912h.m91892d((int) (bitmapDecodeFile.getWidth() * fMin), 1), C18912h.m91892d((int) (bitmapDecodeFile.getHeight() * fMin), 1), true);
                    bitmapDecodeFile.recycle();
                    bitmapDecodeFile = bitmapCreateScaledBitmap;
                }
                bitmapDecodeFile.getClass();
                File file2 = new File(str2);
                int[] iArr = f81278b;
                int length = iArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        bitmap = bitmapDecodeFile;
                        file = file2;
                        z10 = z12;
                        z11 = false;
                        break;
                    }
                    z10 = z12;
                    int i14 = iArr[i13];
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    file = file2;
                    try {
                        bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, i14, fileOutputStream);
                        C15099c.m78093a(fileOutputStream, null);
                        C15836a.b bVarM80962q = C15836a.f84054a.m80962q("ChatImageProcessor");
                        int[] iArr2 = iArr;
                        int i15 = length;
                        long length2 = file.length();
                        StringBuilder sb2 = new StringBuilder();
                        bitmap = bitmapDecodeFile;
                        sb2.append("processForDevice: quality=");
                        sb2.append(i14);
                        sb2.append(" -> ");
                        sb2.append(length2);
                        sb2.append("B");
                        bVarM80962q.mo80953a(sb2.toString(), new Object[0]);
                        if (file.length() <= 102400) {
                            z11 = z10;
                            break;
                        }
                        i13++;
                        z12 = z10;
                        file2 = file;
                        iArr = iArr2;
                        length = i15;
                        bitmapDecodeFile = bitmap;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                }
                bitmap.recycle();
                if (!z11) {
                    C15836a.f84054a.m80962q("ChatImageProcessor").mo80959n("processForDevice: 质量触底仍 " + file.length() + "B > 102400, 接受", new Object[0]);
                }
                C15836a.f84054a.m80962q("ChatImageProcessor").mo80956h("processForDevice: " + options.outWidth + "x" + options.outHeight + " -> " + iM77413w + "x" + i11 + " 内, " + str + " -> " + str2, new Object[0]);
                return z10;
            } catch (Exception e10) {
                e = e10;
                C15836a.f84054a.m80962q("ChatImageProcessor").mo80955c(e, "processForDevice error: " + str, new Object[0]);
                return false;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
