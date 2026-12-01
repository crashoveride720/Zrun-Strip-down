package hk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.C2968b0;
import com.baidu.p057b.C3582i;
import com.baidu.tts.client.SpeechSynthesizer;
import com.hjq.permissions.Permission;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import p310ek.InterfaceC13393b;
import p353gk.C14033b;
import p398ik.C14634a;
import p398ik.C14638e;
import p398ik.C14640g;
import p398ik.C14644k;
import p402j1.C14715a;

/* JADX INFO: renamed from: hk.b */
/* JADX INFO: loaded from: classes5.dex */
public class AsyncTaskC14380b extends AsyncTask<Void, Void, a> {

    /* JADX INFO: renamed from: a */
    public WeakReference<Context> f79098a;

    /* JADX INFO: renamed from: b */
    public Uri f79099b;

    /* JADX INFO: renamed from: c */
    public Uri f79100c;

    /* JADX INFO: renamed from: d */
    public final int f79101d;

    /* JADX INFO: renamed from: e */
    public final int f79102e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC13393b f79103f;

    public AsyncTaskC14380b(Context context, Uri uri, Uri uri2, int i10, int i11, InterfaceC13393b interfaceC13393b) {
        this.f79098a = new WeakReference<>(context);
        this.f79099b = uri;
        this.f79100c = uri2;
        this.f79101d = i10;
        this.f79102e = i11;
        this.f79103f = interfaceC13393b;
    }

    /* JADX INFO: renamed from: a */
    public final void m75162a(Uri uri, Uri uri2) throws Throwable {
        InputStream inputStreamOpenInputStream;
        Log.d("BitmapWorkerTask", "copyFile");
        if (uri2 == null) {
            C3582i.m15514a("Output Uri is null - cannot copy image");
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamOpenInputStream = m75165d().getContentResolver().openInputStream(uri);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(uri2.getPath()));
                try {
                    if (inputStreamOpenInputStream == null) {
                        throw new NullPointerException("InputStream for given input Uri is null");
                    }
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = inputStreamOpenInputStream.read(bArr);
                        if (i10 <= 0) {
                            C14634a.m76183c(fileOutputStream2);
                            C14634a.m76183c(inputStreamOpenInputStream);
                            this.f79099b = this.f79100c;
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, i10);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    C14634a.m76183c(fileOutputStream);
                    C14634a.m76183c(inputStreamOpenInputStream);
                    this.f79099b = this.f79100c;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpenInputStream = null;
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a doInBackground(Void... voidArr) {
        if (this.f79099b == null) {
            return new a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            m75168g();
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = m75165d().getContentResolver().openFileDescriptor(this.f79099b, "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return new a(new NullPointerException("ParcelFileDescriptor was null for given Uri: [" + this.f79099b + "]"));
                }
                FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                if (options.outWidth == -1 || options.outHeight == -1) {
                    return new a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f79099b + "]"));
                }
                options.inSampleSize = C14634a.m76181a(options, this.f79101d, this.f79102e);
                boolean z10 = false;
                options.inJustDecodeBounds = false;
                Bitmap bitmapDecodeFileDescriptor = null;
                while (!z10) {
                    try {
                        bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                        z10 = true;
                    } catch (OutOfMemoryError e10) {
                        Log.e("BitmapWorkerTask", "doInBackground: BitmapFactory.decodeFileDescriptor: ", e10);
                        options.inSampleSize *= 2;
                    }
                }
                if (bitmapDecodeFileDescriptor == null) {
                    return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f79099b + "]"));
                }
                C14634a.m76183c(parcelFileDescriptorOpenFileDescriptor);
                int iM76187g = C14634a.m76187g(m75165d(), this.f79099b);
                int iM76185e = C14634a.m76185e(iM76187g);
                int iM76186f = C14634a.m76186f(iM76187g);
                C14033b c14033b = new C14033b(iM76187g, iM76185e, iM76186f);
                Matrix matrix = new Matrix();
                if (iM76185e != 0) {
                    matrix.preRotate(iM76185e);
                }
                if (iM76186f != 1) {
                    matrix.postScale(iM76186f, 1.0f);
                }
                return !matrix.isIdentity() ? new a(C14634a.m76188h(bitmapDecodeFileDescriptor, matrix), c14033b) : new a(bitmapDecodeFileDescriptor, c14033b);
            } catch (FileNotFoundException e11) {
                return new a(e11);
            }
        } catch (IOException | NullPointerException e12) {
            return new a(e12);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m75164c(Uri uri, Uri uri2) throws Throwable {
        OutputStream outputStreamOpenOutputStream;
        BufferedInputStream bufferedInputStream;
        Log.d("BitmapWorkerTask", "downloadFile");
        if (uri2 == null) {
            C3582i.m15514a("Output Uri is null - cannot download image");
            return;
        }
        BufferedOutputStream bufferedOutputStream = null;
        try {
            URL url = new URL(uri.toString());
            byte[] bArr = new byte[1024];
            bufferedInputStream = new BufferedInputStream(url.openStream());
            try {
                outputStreamOpenOutputStream = m75165d().getContentResolver().openOutputStream(uri2);
                if (outputStreamOpenOutputStream != null) {
                    try {
                        try {
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(outputStreamOpenOutputStream);
                            while (true) {
                                try {
                                    int i10 = bufferedInputStream.read(bArr);
                                    if (i10 <= -1) {
                                        break;
                                    } else {
                                        bufferedOutputStream2.write(bArr, 0, i10);
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    e.printStackTrace();
                                    this.f79099b = this.f79100c;
                                    C14634a.m76183c(bufferedOutputStream);
                                    C14634a.m76183c(bufferedInputStream);
                                    C14634a.m76183c(outputStreamOpenOutputStream);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    this.f79099b = this.f79100c;
                                    C14634a.m76183c(bufferedOutputStream);
                                    C14634a.m76183c(bufferedInputStream);
                                    C14634a.m76183c(outputStreamOpenOutputStream);
                                    throw th;
                                }
                            }
                            bufferedOutputStream2.flush();
                            bufferedOutputStream = bufferedOutputStream2;
                        } catch (Exception e11) {
                            e = e11;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                this.f79099b = this.f79100c;
                C14634a.m76183c(bufferedOutputStream);
                C14634a.m76183c(bufferedInputStream);
                C14634a.m76183c(outputStreamOpenOutputStream);
            } catch (Exception e12) {
                e = e12;
                outputStreamOpenOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                outputStreamOpenOutputStream = null;
            }
        } catch (Exception e13) {
            e = e13;
            outputStreamOpenOutputStream = null;
            bufferedInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStreamOpenOutputStream = null;
            bufferedInputStream = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Context m75165d() {
        return this.f79098a.get();
    }

    /* JADX INFO: renamed from: e */
    public final String m75166e() {
        if (C14715a.m76420a(m75165d(), Permission.READ_EXTERNAL_STORAGE) == 0) {
            return C14638e.m76200f(m75165d(), this.f79099b);
        }
        return null;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(a aVar) {
        Exception exc = aVar.f79106c;
        if (exc != null) {
            this.f79103f.mo66678a(exc);
            return;
        }
        String string = this.f79099b.toString();
        InterfaceC13393b interfaceC13393b = this.f79103f;
        Bitmap bitmap = aVar.f79104a;
        C14033b c14033b = aVar.f79105b;
        if (!C14640g.m76224d(string)) {
            string = this.f79099b.getPath();
        }
        Uri uri = this.f79100c;
        interfaceC13393b.mo66679b(bitmap, c14033b, string, uri == null ? null : uri.getPath());
    }

    /* JADX INFO: renamed from: g */
    public final void m75168g() throws IOException, NullPointerException {
        String scheme = this.f79099b.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + scheme);
        if (SpeechSynthesizer.REQUEST_PROTOCOL_HTTP.equals(scheme) || SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equals(scheme)) {
            try {
                m75164c(this.f79099b, this.f79100c);
                return;
            } catch (IOException | NullPointerException e10) {
                Log.e("BitmapWorkerTask", "Downloading failed", e10);
                throw e10;
            }
        }
        if (!"content".equals(scheme)) {
            if ("file".equals(scheme)) {
                return;
            }
            Log.e("BitmapWorkerTask", "Invalid Uri scheme " + scheme);
            C2968b0.m13077a("Invalid Uri scheme", scheme);
            return;
        }
        String strM75166e = m75166e();
        if (!TextUtils.isEmpty(strM75166e) && new File(strM75166e).exists()) {
            this.f79099b = C14644k.m76240a() ? this.f79099b : Uri.fromFile(new File(strM75166e));
            return;
        }
        try {
            m75162a(this.f79099b, this.f79100c);
        } catch (IOException | NullPointerException e11) {
            Log.e("BitmapWorkerTask", "Copying failed", e11);
            throw e11;
        }
    }

    /* JADX INFO: renamed from: hk.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Bitmap f79104a;

        /* JADX INFO: renamed from: b */
        public C14033b f79105b;

        /* JADX INFO: renamed from: c */
        public Exception f79106c;

        public a(Bitmap bitmap, C14033b c14033b) {
            this.f79104a = bitmap;
            this.f79105b = c14033b;
        }

        public a(Exception exc) {
            this.f79106c = exc;
        }
    }
}
