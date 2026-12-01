package com.github.gzuliyujiang.imagepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.b */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"StaticFieldLeak"})
public final class AsyncTaskC8512b extends AsyncTask<Void, Void, a> {

    /* JADX INFO: renamed from: a */
    public final WeakReference<CropImageView> f41478a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f41479b;

    /* JADX INFO: renamed from: c */
    public final Uri f41480c;

    /* JADX INFO: renamed from: d */
    public final float[] f41481d;

    /* JADX INFO: renamed from: e */
    public final int f41482e;

    /* JADX INFO: renamed from: f */
    public final int f41483f;

    /* JADX INFO: renamed from: g */
    public final int f41484g;

    /* JADX INFO: renamed from: h */
    public final boolean f41485h;

    /* JADX INFO: renamed from: i */
    public final int f41486i;

    /* JADX INFO: renamed from: j */
    public final int f41487j;

    /* JADX INFO: renamed from: k */
    public final int f41488k;

    /* JADX INFO: renamed from: l */
    public final int f41489l;

    /* JADX INFO: renamed from: m */
    public final CropImageView.EnumC8506g f41490m;

    /* JADX INFO: renamed from: n */
    public final Uri f41491n;

    /* JADX INFO: renamed from: o */
    public final Bitmap.CompressFormat f41492o;

    /* JADX INFO: renamed from: p */
    public final int f41493p;

    public AsyncTaskC8512b(CropImageView cropImageView, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, CropImageView.EnumC8506g enumC8506g, Uri uri2, Bitmap.CompressFormat compressFormat, int i17) {
        this.f41478a = new WeakReference<>(cropImageView);
        this.f41480c = uri;
        this.f41481d = fArr;
        this.f41482e = i10;
        this.f41485h = z10;
        this.f41486i = i13;
        this.f41487j = i14;
        this.f41483f = i11;
        this.f41484g = i12;
        this.f41488k = i15;
        this.f41489l = i16;
        this.f41490m = enumC8506g;
        this.f41491n = uri2;
        this.f41492o = compressFormat;
        this.f41493p = i17;
        this.f41479b = null;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a doInBackground(Void... voidArr) {
        C8514d.a aVarM44881g;
        try {
            if (isCancelled()) {
                return null;
            }
            Context context = this.f41478a.get().getContext();
            Uri uri = this.f41480c;
            if (uri != null) {
                aVarM44881g = C8514d.m44878d(context, uri, this.f41481d, this.f41482e, this.f41483f, this.f41484g, this.f41485h, this.f41486i, this.f41487j, this.f41488k, this.f41489l);
            } else {
                Bitmap bitmap = this.f41479b;
                if (bitmap == null) {
                    return new a((Bitmap) null, 1);
                }
                aVarM44881g = C8514d.m44881g(bitmap, this.f41481d, this.f41482e, this.f41485h, this.f41486i, this.f41487j);
            }
            Bitmap bitmapM44900z = C8514d.m44900z(aVarM44881g.f41515a, this.f41488k, this.f41489l, this.f41490m);
            Uri uri2 = this.f41491n;
            if (uri2 == null) {
                return new a(bitmapM44900z, aVarM44881g.f41516b);
            }
            C8514d.m44874D(context, bitmapM44900z, uri2, this.f41492o, this.f41493p);
            bitmapM44900z.recycle();
            return new a(this.f41491n, aVarM44881g.f41516b);
        } catch (Exception e10) {
            return new a(e10, this.f41491n != null);
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(a aVar) {
        CropImageView cropImageView;
        if (aVar != null) {
            if (!isCancelled() && (cropImageView = this.f41478a.get()) != null) {
                cropImageView.m44816i(aVar);
                return;
            }
            Bitmap bitmap = aVar.f41494a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Bitmap f41494a;

        /* JADX INFO: renamed from: b */
        public final Uri f41495b;

        /* JADX INFO: renamed from: c */
        public final Exception f41496c;

        /* JADX INFO: renamed from: d */
        public final boolean f41497d;

        /* JADX INFO: renamed from: e */
        public final int f41498e;

        public a(Bitmap bitmap, int i10) {
            this.f41494a = bitmap;
            this.f41495b = null;
            this.f41496c = null;
            this.f41497d = false;
            this.f41498e = i10;
        }

        public a(Uri uri, int i10) {
            this.f41494a = null;
            this.f41495b = uri;
            this.f41496c = null;
            this.f41497d = true;
            this.f41498e = i10;
        }

        public a(Exception exc, boolean z10) {
            this.f41494a = null;
            this.f41495b = null;
            this.f41496c = exc;
            this.f41497d = z10;
            this.f41498e = 1;
        }
    }

    public AsyncTaskC8512b(CropImageView cropImageView, Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, int i13, int i14, CropImageView.EnumC8506g enumC8506g, Uri uri, Bitmap.CompressFormat compressFormat, int i15) {
        this.f41478a = new WeakReference<>(cropImageView);
        this.f41479b = bitmap;
        this.f41481d = fArr;
        this.f41480c = null;
        this.f41482e = i10;
        this.f41485h = z10;
        this.f41486i = i11;
        this.f41487j = i12;
        this.f41488k = i13;
        this.f41489l = i14;
        this.f41490m = enumC8506g;
        this.f41491n = uri;
        this.f41492o = compressFormat;
        this.f41493p = i15;
        this.f41483f = 0;
        this.f41484g = 0;
    }
}
