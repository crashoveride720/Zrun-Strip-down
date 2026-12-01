package p001a0;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.camera.core.ImageCapture;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;
import p038c0.C2072f;
import p381i0.C14431c;
import p425k0.AbstractC15126b0;
import p425k0.InterfaceC15124a0;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C0008b0 implements InterfaceC15124a0<a, ImageCapture.C0660f> {

    /* JADX INFO: renamed from: a0.b0$a */
    public static abstract class a {
        /* JADX INFO: renamed from: c */
        public static a m36c(AbstractC15126b0<byte[]> abstractC15126b0, ImageCapture.OutputFileOptions outputFileOptions) {
            return new C0013d(abstractC15126b0, outputFileOptions);
        }

        /* JADX INFO: renamed from: a */
        public abstract ImageCapture.OutputFileOptions mo37a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC15126b0<byte[]> mo38b();
    }

    /* JADX INFO: renamed from: b */
    public static Uri m21b(File file, File file2) throws C20355x0 {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new C20355x0(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    /* JADX INFO: renamed from: c */
    public static Uri m22c(File file, ImageCapture.OutputFileOptions outputFileOptions) throws Throwable {
        ContentResolver contentResolverM3041a = outputFileOptions.m3041a();
        Objects.requireNonNull(contentResolverM3041a);
        ContentValues contentValues = outputFileOptions.m3042b() != null ? new ContentValues(outputFileOptions.m3042b()) : new ContentValues();
        m31l(contentValues, 1);
        Uri uri = null;
        try {
            try {
                Uri uriInsert = contentResolverM3041a.insert(outputFileOptions.m3046f(), contentValues);
                try {
                    if (uriInsert == null) {
                        throw new C20355x0(1, "Failed to insert a MediaStore URI.", null);
                    }
                    m24e(file, uriInsert, contentResolverM3041a);
                    m33n(uriInsert, contentResolverM3041a, 0);
                    return uriInsert;
                } catch (IOException e10) {
                    e = e10;
                    uri = uriInsert;
                    throw new C20355x0(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (SecurityException e11) {
                    e = e11;
                    uri = uriInsert;
                    throw new C20355x0(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (Throwable th2) {
                    th = th2;
                    uri = uriInsert;
                    if (uri != null) {
                        m33n(uri, contentResolverM3041a, 0);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (SecurityException e13) {
            e = e13;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m23d(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m24e(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                m23d(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th2) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static File m25f(ImageCapture.OutputFileOptions outputFileOptions) throws C20355x0 {
        try {
            File fileM3043c = outputFileOptions.m3043c();
            if (fileM3043c == null) {
                return File.createTempFile("CameraX", ".tmp");
            }
            return new File(fileM3043c.getParent(), "CameraX" + UUID.randomUUID().toString() + m26g(fileM3043c));
        } catch (IOException e10) {
            throw new C20355x0(1, "Failed to create temp file.", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m26g(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : "";
    }

    /* JADX INFO: renamed from: h */
    public static boolean m27h(ImageCapture.OutputFileOptions outputFileOptions) {
        return outputFileOptions.m3043c() != null;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m28i(ImageCapture.OutputFileOptions outputFileOptions) {
        return (outputFileOptions.m3046f() == null || outputFileOptions.m3041a() == null || outputFileOptions.m3042b() == null) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m29j(ImageCapture.OutputFileOptions outputFileOptions) {
        return outputFileOptions.m3045e() != null;
    }

    /* JADX INFO: renamed from: k */
    public static Uri m30k(File file, ImageCapture.OutputFileOptions outputFileOptions) throws C20355x0 {
        Uri uriM21b = null;
        try {
            try {
                if (m28i(outputFileOptions)) {
                    uriM21b = m22c(file, outputFileOptions);
                } else if (m29j(outputFileOptions)) {
                    OutputStream outputStreamM3045e = outputFileOptions.m3045e();
                    Objects.requireNonNull(outputStreamM3045e);
                    m23d(file, outputStreamM3045e);
                } else if (m27h(outputFileOptions)) {
                    File fileM3043c = outputFileOptions.m3043c();
                    Objects.requireNonNull(fileM3043c);
                    uriM21b = m21b(file, fileM3043c);
                }
                file.delete();
                return uriM21b;
            } catch (IOException unused) {
                throw new C20355x0(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th2) {
            file.delete();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m31l(ContentValues contentValues, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m32m(File file, C2072f c2072f, ImageCapture.OutputFileOptions outputFileOptions, int i10) throws Throwable {
        try {
            C2072f c2072fM8859h = C2072f.m8859h(file);
            c2072f.m8867g(c2072fM8859h);
            if (c2072fM8859h.m8874s() == 0 && i10 != 0) {
                c2072fM8859h.m8881z(i10);
            }
            ImageCapture.C0658d c0658dM3044d = outputFileOptions.m3044d();
            if (c0658dM3044d.m3065b()) {
                c2072fM8859h.m8868l();
            }
            if (c0658dM3044d.m3066c()) {
                c2072fM8859h.m8869m();
            }
            if (c0658dM3044d.m3064a() != null) {
                c2072fM8859h.m8866b(c0658dM3044d.m3064a());
            }
            c2072fM8859h.m8864A();
        } catch (IOException e10) {
            throw new C20355x0(1, "Failed to update Exif data", e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m33n(Uri uri, ContentResolver contentResolver, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            m31l(contentValues, i10);
            contentResolver.update(uri, contentValues, null, null);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m34o(File file, byte[] bArr) throws C20355x0 {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new C14431c().m75367b(bArr));
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            throw new C20355x0(1, "Failed to write to temp file", e10);
        }
    }

    @Override // p425k0.InterfaceC15124a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ImageCapture.C0660f apply(a aVar) throws Throwable {
        AbstractC15126b0<byte[]> abstractC15126b0Mo38b = aVar.mo38b();
        ImageCapture.OutputFileOptions outputFileOptionsMo37a = aVar.mo37a();
        File fileM25f = m25f(outputFileOptionsMo37a);
        m34o(fileM25f, abstractC15126b0Mo38b.mo78203c());
        C2072f c2072fMo78204d = abstractC15126b0Mo38b.mo78204d();
        Objects.requireNonNull(c2072fMo78204d);
        m32m(fileM25f, c2072fMo78204d, outputFileOptionsMo37a, abstractC15126b0Mo38b.mo78206f());
        return new ImageCapture.C0660f(m30k(fileM25f, outputFileOptionsMo37a));
    }
}
