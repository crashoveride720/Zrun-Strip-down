package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.AssetsLoadUtil;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.y */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnTouchListenerC4106y extends LinearLayout implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    private ImageView f20525a;

    /* JADX INFO: renamed from: b */
    private ImageView f20526b;

    /* JADX INFO: renamed from: c */
    private Context f20527c;

    /* JADX INFO: renamed from: d */
    private Bitmap f20528d;

    /* JADX INFO: renamed from: e */
    private Bitmap f20529e;

    /* JADX INFO: renamed from: f */
    private Bitmap f20530f;

    /* JADX INFO: renamed from: g */
    private Bitmap f20531g;

    /* JADX INFO: renamed from: h */
    private Bitmap f20532h;

    /* JADX INFO: renamed from: i */
    private Bitmap f20533i;

    /* JADX INFO: renamed from: j */
    private Bitmap f20534j;

    /* JADX INFO: renamed from: k */
    private Bitmap f20535k;

    /* JADX INFO: renamed from: l */
    private int f20536l;

    /* JADX INFO: renamed from: m */
    private boolean f20537m;

    /* JADX INFO: renamed from: n */
    private boolean f20538n;

    public ViewOnTouchListenerC4106y(Context context, boolean z10) {
        super(context);
        this.f20538n = false;
        this.f20527c = context;
        this.f20537m = z10;
        this.f20525a = new ImageView(this.f20527c);
        this.f20526b = new ImageView(this.f20527c);
        if (z10) {
            m17791b();
            if (this.f20532h == null || this.f20533i == null || this.f20534j == null || this.f20535k == null) {
                return;
            }
            this.f20525a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f20526b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f20525a.setImageBitmap(this.f20532h);
            this.f20526b.setImageBitmap(this.f20534j);
            setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            setOrientation(0);
        } else {
            m17789a();
            Bitmap bitmap = this.f20528d;
            if (bitmap == null || this.f20529e == null || this.f20530f == null || this.f20531g == null) {
                return;
            }
            this.f20525a.setImageBitmap(bitmap);
            this.f20526b.setImageBitmap(this.f20530f);
            this.f20536l = m17787a(this.f20530f.getHeight() / 6);
            m17790a(this.f20525a, "main_topbtn_up.9.png");
            m17790a(this.f20526b, "main_bottombtn_up.9.png");
            setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            setOrientation(1);
        }
        this.f20525a.setId(0);
        this.f20526b.setId(1);
        this.f20525a.setClickable(true);
        this.f20526b.setClickable(true);
        this.f20525a.setOnTouchListener(this);
        this.f20526b.setOnTouchListener(this);
        addView(this.f20525a);
        addView(this.f20526b);
        this.f20538n = true;
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m17788a(String str) {
        Matrix matrix = new Matrix();
        int densityDpi = SysOSUtil.getDensityDpi();
        if (densityDpi > 480) {
            matrix.postScale(1.8f, 1.8f);
        } else if (densityDpi <= 320 || densityDpi > 480) {
            matrix.postScale(1.2f, 1.2f);
        } else {
            matrix.postScale(1.5f, 1.5f);
        }
        Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile(str, this.f20527c);
        if (bitmapLoadAssetsFile == null) {
            return null;
        }
        return Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix, true);
    }

    /* JADX INFO: renamed from: b */
    private void m17791b() {
        this.f20532h = m17788a("wear_zoom_in.png");
        this.f20533i = m17788a("wear_zoom_in_pressed.png");
        this.f20534j = m17788a("wear_zoon_out.png");
        this.f20535k = m17788a("wear_zoom_out_pressed.png");
    }

    /* JADX INFO: renamed from: c */
    public boolean m17792c() {
        return this.f20538n;
    }

    /* JADX INFO: renamed from: d */
    public void m17793d() {
        Bitmap bitmap = this.f20528d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f20528d.recycle();
            this.f20528d = null;
        }
        Bitmap bitmap2 = this.f20529e;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f20529e.recycle();
            this.f20529e = null;
        }
        Bitmap bitmap3 = this.f20530f;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.f20530f.recycle();
            this.f20530f = null;
        }
        Bitmap bitmap4 = this.f20531g;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            this.f20531g.recycle();
            this.f20531g = null;
        }
        Bitmap bitmap5 = this.f20532h;
        if (bitmap5 != null && !bitmap5.isRecycled()) {
            this.f20532h.recycle();
            this.f20532h = null;
        }
        Bitmap bitmap6 = this.f20533i;
        if (bitmap6 != null && !bitmap6.isRecycled()) {
            this.f20533i.recycle();
            this.f20533i = null;
        }
        Bitmap bitmap7 = this.f20534j;
        if (bitmap7 != null && !bitmap7.isRecycled()) {
            this.f20534j.recycle();
            this.f20534j = null;
        }
        Bitmap bitmap8 = this.f20535k;
        if (bitmap8 == null || bitmap8.isRecycled()) {
            return;
        }
        this.f20535k.recycle();
        this.f20535k = null;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!(view instanceof ImageView)) {
            return false;
        }
        int id2 = ((ImageView) view).getId();
        if (id2 == 0) {
            if (motionEvent.getAction() == 0) {
                boolean z10 = this.f20537m;
                ImageView imageView = this.f20525a;
                if (z10) {
                    imageView.setImageBitmap(this.f20533i);
                    return false;
                }
                m17790a(imageView, "main_topbtn_down.9.png");
                return false;
            }
            if (motionEvent.getAction() != 1) {
                return false;
            }
            boolean z11 = this.f20537m;
            ImageView imageView2 = this.f20525a;
            if (z11) {
                imageView2.setImageBitmap(this.f20532h);
                return false;
            }
            m17790a(imageView2, "main_topbtn_up.9.png");
            return false;
        }
        if (id2 != 1) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            boolean z12 = this.f20537m;
            ImageView imageView3 = this.f20526b;
            if (z12) {
                imageView3.setImageBitmap(this.f20535k);
                return false;
            }
            m17790a(imageView3, "main_bottombtn_down.9.png");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            return false;
        }
        boolean z13 = this.f20537m;
        ImageView imageView4 = this.f20526b;
        if (z13) {
            imageView4.setImageBitmap(this.f20534j);
            return false;
        }
        m17790a(imageView4, "main_bottombtn_up.9.png");
        return false;
    }

    public void setIsZoomInEnabled(boolean z10) {
        ImageView imageView = this.f20525a;
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(z10);
        ImageView imageView2 = this.f20525a;
        if (z10) {
            imageView2.setImageBitmap(this.f20528d);
        } else {
            imageView2.setImageBitmap(this.f20529e);
        }
    }

    public void setIsZoomOutEnabled(boolean z10) {
        ImageView imageView = this.f20526b;
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(z10);
        ImageView imageView2 = this.f20526b;
        if (z10) {
            imageView2.setImageBitmap(this.f20530f);
        } else {
            imageView2.setImageBitmap(this.f20531g);
        }
    }

    public void setOnZoomInClickListener(View.OnClickListener onClickListener) {
        this.f20525a.setOnClickListener(onClickListener);
    }

    public void setOnZoomOutClickListener(View.OnClickListener onClickListener) {
        this.f20526b.setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: a */
    private void m17790a(View view, String str) {
        Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile(str, this.f20527c);
        byte[] ninePatchChunk = bitmapLoadAssetsFile.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        view.setBackgroundDrawable(new NinePatchDrawable(bitmapLoadAssetsFile, ninePatchChunk, new Rect(), null));
        int i10 = this.f20536l;
        view.setPadding(i10, i10, i10, i10);
    }

    /* JADX INFO: renamed from: a */
    private void m17789a() {
        this.f20528d = m17788a("main_icon_zoomin.png");
        this.f20529e = m17788a("main_icon_zoomin_dis.png");
        this.f20530f = m17788a("main_icon_zoomout.png");
        this.f20531g = m17788a("main_icon_zoomout_dis.png");
    }

    /* JADX INFO: renamed from: a */
    private int m17787a(int i10) {
        return (int) ((this.f20527c.getResources().getDisplayMetrics().density * i10) + 0.5f);
    }

    @Deprecated
    public ViewOnTouchListenerC4106y(Context context) {
        super(context);
        this.f20537m = false;
        this.f20538n = false;
        this.f20527c = context;
        m17789a();
        if (this.f20528d == null || this.f20529e == null || this.f20530f == null || this.f20531g == null) {
            return;
        }
        this.f20525a = new ImageView(this.f20527c);
        this.f20526b = new ImageView(this.f20527c);
        this.f20525a.setImageBitmap(this.f20528d);
        this.f20526b.setImageBitmap(this.f20530f);
        this.f20536l = m17787a(this.f20530f.getHeight() / 6);
        m17790a(this.f20525a, "main_topbtn_up.9.png");
        m17790a(this.f20526b, "main_bottombtn_up.9.png");
        this.f20525a.setId(0);
        this.f20526b.setId(1);
        this.f20525a.setClickable(true);
        this.f20526b.setClickable(true);
        this.f20525a.setOnTouchListener(this);
        this.f20526b.setOnTouchListener(this);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        addView(this.f20525a);
        addView(this.f20526b);
        this.f20538n = true;
    }
}
