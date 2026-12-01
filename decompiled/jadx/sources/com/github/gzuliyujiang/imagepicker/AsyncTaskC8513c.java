package com.github.gzuliyujiang.imagepicker;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.DisplayMetrics;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.c */
/* JADX INFO: loaded from: classes3.dex */
public final class AsyncTaskC8513c extends AsyncTask<Void, Void, a> {

    /* JADX INFO: renamed from: a */
    public final WeakReference<CropImageView> f41499a;

    /* JADX INFO: renamed from: b */
    public final Uri f41500b;

    /* JADX INFO: renamed from: c */
    public final int f41501c;

    /* JADX INFO: renamed from: d */
    public final int f41502d;

    public AsyncTaskC8513c(CropImageView cropImageView, Uri uri) {
        this.f41500b = uri;
        this.f41499a = new WeakReference<>(cropImageView);
        DisplayMetrics displayMetrics = cropImageView.getResources().getDisplayMetrics();
        float f10 = displayMetrics.density;
        double d10 = f10 > 1.0f ? 1.0f / f10 : 1.0d;
        this.f41501c = (int) (((double) displayMetrics.widthPixels) * d10);
        this.f41502d = (int) (((double) displayMetrics.heightPixels) * d10);
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a doInBackground(Void... voidArr) throws Throwable {
        try {
            Context context = this.f41499a.get().getContext();
            if (isCancelled()) {
                return null;
            }
            C8514d.a aVarM44886l = C8514d.m44886l(context, this.f41500b, this.f41501c, this.f41502d);
            if (isCancelled()) {
                return null;
            }
            C8514d.b bVarM44871A = C8514d.m44871A(aVarM44886l.f41515a, context, this.f41500b);
            return new a(this.f41500b, bVarM44871A.f41517a, aVarM44886l.f41516b, bVarM44871A.f41518b);
        } catch (Exception e10) {
            return new a(this.f41500b, e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public Uri m44869b() {
        return this.f41500b;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(a aVar) {
        CropImageView cropImageView;
        if (aVar != null) {
            if (!isCancelled() && (cropImageView = this.f41499a.get()) != null) {
                cropImageView.m44817j(aVar);
                return;
            }
            Bitmap bitmap = aVar.f41504b;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Uri f41503a;

        /* JADX INFO: renamed from: b */
        public final Bitmap f41504b;

        /* JADX INFO: renamed from: c */
        public final int f41505c;

        /* JADX INFO: renamed from: d */
        public final int f41506d;

        /* JADX INFO: renamed from: e */
        public final Exception f41507e;

        public a(Uri uri, Exception exc) {
            this.f41503a = uri;
            this.f41504b = null;
            this.f41505c = 0;
            this.f41506d = 0;
            this.f41507e = exc;
        }

        public a(Uri uri, Bitmap bitmap, int i10, int i11) {
            this.f41503a = uri;
            this.f41504b = bitmap;
            this.f41505c = i10;
            this.f41506d = i11;
            this.f41507e = null;
        }
    }
}
