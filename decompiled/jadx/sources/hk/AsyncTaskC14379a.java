package hk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import p310ek.InterfaceC13392a;
import p353gk.C14032a;
import p353gk.C14034c;
import p383i2.C14461a;
import p398ik.C14634a;
import p398ik.C14638e;
import p398ik.C14639f;
import p398ik.C14640g;
import p398ik.C14644k;

/* JADX INFO: renamed from: hk.a */
/* JADX INFO: loaded from: classes5.dex */
public class AsyncTaskC14379a extends AsyncTask<Void, Void, Throwable> {

    /* JADX INFO: renamed from: a */
    public final WeakReference<Context> f79081a;

    /* JADX INFO: renamed from: b */
    public Bitmap f79082b;

    /* JADX INFO: renamed from: c */
    public final RectF f79083c;

    /* JADX INFO: renamed from: d */
    public final RectF f79084d;

    /* JADX INFO: renamed from: e */
    public float f79085e;

    /* JADX INFO: renamed from: f */
    public float f79086f;

    /* JADX INFO: renamed from: g */
    public final int f79087g;

    /* JADX INFO: renamed from: h */
    public final int f79088h;

    /* JADX INFO: renamed from: i */
    public final Bitmap.CompressFormat f79089i;

    /* JADX INFO: renamed from: j */
    public final int f79090j;

    /* JADX INFO: renamed from: k */
    public final String f79091k;

    /* JADX INFO: renamed from: l */
    public final String f79092l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC13392a f79093m;

    /* JADX INFO: renamed from: n */
    public int f79094n;

    /* JADX INFO: renamed from: o */
    public int f79095o;

    /* JADX INFO: renamed from: p */
    public int f79096p;

    /* JADX INFO: renamed from: q */
    public int f79097q;

    public AsyncTaskC14379a(Context context, Bitmap bitmap, C14034c c14034c, C14032a c14032a, InterfaceC13392a interfaceC13392a) {
        this.f79081a = new WeakReference<>(context);
        this.f79082b = bitmap;
        this.f79083c = c14034c.m74021a();
        this.f79084d = c14034c.m74023c();
        this.f79085e = c14034c.m74024d();
        this.f79086f = c14034c.m74022b();
        this.f79087g = c14032a.m74019e();
        this.f79088h = c14032a.m74020f();
        this.f79089i = c14032a.m74015a();
        this.f79090j = c14032a.m74016b();
        this.f79091k = c14032a.m74017c();
        this.f79092l = c14032a.m74018d();
        this.f79093m = interfaceC13392a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m75156a() throws Throwable {
        C14461a c14461a;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        if (this.f79087g > 0 && this.f79088h > 0) {
            float fWidth = this.f79083c.width() / this.f79085e;
            float fHeight = this.f79083c.height() / this.f79085e;
            int i10 = this.f79087g;
            if (fWidth > i10 || fHeight > this.f79088h) {
                float fMin = Math.min(i10 / fWidth, this.f79088h / fHeight);
                Bitmap bitmap = this.f79082b;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * fMin), Math.round(this.f79082b.getHeight() * fMin), false);
                Bitmap bitmap2 = this.f79082b;
                if (bitmap2 != bitmapCreateScaledBitmap) {
                    bitmap2.recycle();
                }
                this.f79082b = bitmapCreateScaledBitmap;
                this.f79085e /= fMin;
            }
        }
        if (this.f79086f != LlmConfig.TEMPERATURE_MIN) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f79086f, this.f79082b.getWidth() / 2, this.f79082b.getHeight() / 2);
            Bitmap bitmap3 = this.f79082b;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.f79082b.getHeight(), matrix, true);
            Bitmap bitmap4 = this.f79082b;
            if (bitmap4 != bitmapCreateBitmap) {
                bitmap4.recycle();
            }
            this.f79082b = bitmapCreateBitmap;
        }
        this.f79096p = Math.round((this.f79083c.left - this.f79084d.left) / this.f79085e);
        this.f79097q = Math.round((this.f79083c.top - this.f79084d.top) / this.f79085e);
        this.f79094n = Math.round(this.f79083c.width() / this.f79085e);
        int iRound = Math.round(this.f79083c.height() / this.f79085e);
        this.f79095o = iRound;
        boolean zM75161f = m75161f(this.f79094n, iRound);
        Log.i("BitmapCropTask", "Should crop: " + zM75161f);
        if (!zM75161f) {
            if (C14644k.m76240a() && C14640g.m76224d(this.f79091k)) {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = m75158c().getContentResolver().openFileDescriptor(Uri.parse(this.f79091k), "r");
                C14638e.m76196b(new FileInputStream(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor()), this.f79092l);
                C14634a.m76183c(parcelFileDescriptorOpenFileDescriptor2);
            } else {
                C14638e.m76195a(this.f79091k, this.f79092l);
            }
            return false;
        }
        if (C14644k.m76240a() && C14640g.m76224d(this.f79091k)) {
            parcelFileDescriptorOpenFileDescriptor = m75158c().getContentResolver().openFileDescriptor(Uri.parse(this.f79091k), "r");
            c14461a = new C14461a(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()));
        } else {
            c14461a = new C14461a(this.f79091k);
            parcelFileDescriptorOpenFileDescriptor = null;
        }
        m75160e(Bitmap.createBitmap(this.f79082b, this.f79096p, this.f79097q, this.f79094n, this.f79095o));
        if (this.f79089i.equals(Bitmap.CompressFormat.JPEG)) {
            C14639f.m76207b(c14461a, this.f79094n, this.f79095o, this.f79092l);
        }
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            return true;
        }
        C14634a.m76183c(parcelFileDescriptorOpenFileDescriptor);
        return true;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f79082b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f79084d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            m75156a();
            this.f79082b = null;
            return null;
        } catch (Throwable th2) {
            return th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Context m75158c() {
        return this.f79081a.get();
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Throwable th2) {
        InterfaceC13392a interfaceC13392a = this.f79093m;
        if (interfaceC13392a != null) {
            if (th2 != null) {
                interfaceC13392a.mo66673b(th2);
            } else {
                this.f79093m.mo66672a(Uri.fromFile(new File(this.f79092l)), this.f79096p, this.f79097q, this.f79094n, this.f79095o);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m75160e(Bitmap bitmap) throws FileNotFoundException {
        Context contextM75158c = m75158c();
        if (contextM75158c == null) {
            return;
        }
        OutputStream outputStreamOpenOutputStream = null;
        try {
            outputStreamOpenOutputStream = contextM75158c.getContentResolver().openOutputStream(Uri.fromFile(new File(this.f79092l)));
            bitmap.compress(this.f79089i, this.f79090j, outputStreamOpenOutputStream);
            bitmap.recycle();
        } finally {
            C14634a.m76183c(outputStreamOpenOutputStream);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m75161f(int i10, int i11) {
        int iRound = Math.round(Math.max(i10, i11) / 1000.0f) + 1;
        if (this.f79087g <= 0 || this.f79088h <= 0) {
            float f10 = iRound;
            if (Math.abs(this.f79083c.left - this.f79084d.left) <= f10 && Math.abs(this.f79083c.top - this.f79084d.top) <= f10 && Math.abs(this.f79083c.bottom - this.f79084d.bottom) <= f10 && Math.abs(this.f79083c.right - this.f79084d.right) <= f10 && this.f79086f == LlmConfig.TEMPERATURE_MIN) {
                return false;
            }
        }
        return true;
    }
}
