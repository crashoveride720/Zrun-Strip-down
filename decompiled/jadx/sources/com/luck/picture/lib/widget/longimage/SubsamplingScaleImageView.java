package com.luck.picture.lib.widget.longimage;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.baidu.p055ar.C3091e0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.C3582i;
import com.google.gson.C10590a;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.luck.picture.lib.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import fj.C13723a;
import fj.C13727e;
import fj.C13728f;
import fj.C13729g;
import fj.C13730h;
import fj.InterfaceC13724b;
import fj.InterfaceC13725c;
import fj.InterfaceC13726d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class SubsamplingScaleImageView extends View {

    /* JADX INFO: renamed from: r0 */
    public static final String f66066r0 = "SubsamplingScaleImageView";

    /* JADX INFO: renamed from: s0 */
    public static final List<Integer> f66067s0 = Arrays.asList(0, 90, 180, 270, -1);

    /* JADX INFO: renamed from: t0 */
    public static final List<Integer> f66068t0 = Arrays.asList(1, 2, 3);

    /* JADX INFO: renamed from: u0 */
    public static final List<Integer> f66069u0 = Arrays.asList(2, 1);

    /* JADX INFO: renamed from: v0 */
    public static final List<Integer> f66070v0 = Arrays.asList(1, 2, 3);

    /* JADX INFO: renamed from: w0 */
    public static final List<Integer> f66071w0 = Arrays.asList(2, 1, 3);

    /* JADX INFO: renamed from: x0 */
    public static int f66072x0 = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: A */
    public PointF f66073A;

    /* JADX INFO: renamed from: B */
    public Float f66074B;

    /* JADX INFO: renamed from: C */
    public PointF f66075C;

    /* JADX INFO: renamed from: D */
    public PointF f66076D;

    /* JADX INFO: renamed from: E */
    public int f66077E;

    /* JADX INFO: renamed from: F */
    public int f66078F;

    /* JADX INFO: renamed from: G */
    public int f66079G;

    /* JADX INFO: renamed from: H */
    public Rect f66080H;

    /* JADX INFO: renamed from: I */
    public Rect f66081I;

    /* JADX INFO: renamed from: J */
    public boolean f66082J;

    /* JADX INFO: renamed from: K */
    public boolean f66083K;

    /* JADX INFO: renamed from: L */
    public boolean f66084L;

    /* JADX INFO: renamed from: M */
    public int f66085M;

    /* JADX INFO: renamed from: N */
    public GestureDetector f66086N;

    /* JADX INFO: renamed from: O */
    public InterfaceC13726d f66087O;

    /* JADX INFO: renamed from: P */
    public final Object f66088P;

    /* JADX INFO: renamed from: Q */
    public InterfaceC13724b<? extends InterfaceC13725c> f66089Q;

    /* JADX INFO: renamed from: R */
    public InterfaceC13724b<? extends InterfaceC13726d> f66090R;

    /* JADX INFO: renamed from: S */
    public PointF f66091S;

    /* JADX INFO: renamed from: T */
    public float f66092T;

    /* JADX INFO: renamed from: U */
    public final float f66093U;

    /* JADX INFO: renamed from: V */
    public float f66094V;

    /* JADX INFO: renamed from: W */
    public boolean f66095W;

    /* JADX INFO: renamed from: a */
    public Bitmap f66096a;

    /* JADX INFO: renamed from: a0 */
    public PointF f66097a0;

    /* JADX INFO: renamed from: b */
    public boolean f66098b;

    /* JADX INFO: renamed from: b0 */
    public PointF f66099b0;

    /* JADX INFO: renamed from: c */
    public boolean f66100c;

    /* JADX INFO: renamed from: c0 */
    public PointF f66101c0;

    /* JADX INFO: renamed from: d */
    public Uri f66102d;

    /* JADX INFO: renamed from: d0 */
    public C11605c f66103d0;

    /* JADX INFO: renamed from: e */
    public int f66104e;

    /* JADX INFO: renamed from: e0 */
    public boolean f66105e0;

    /* JADX INFO: renamed from: f */
    public Map<Integer, List<C11612j>> f66106f;

    /* JADX INFO: renamed from: f0 */
    public boolean f66107f0;

    /* JADX INFO: renamed from: g */
    public boolean f66108g;

    /* JADX INFO: renamed from: g0 */
    public View.OnLongClickListener f66109g0;

    /* JADX INFO: renamed from: h */
    public int f66110h;

    /* JADX INFO: renamed from: h0 */
    public Handler f66111h0;

    /* JADX INFO: renamed from: i */
    public float f66112i;

    /* JADX INFO: renamed from: i0 */
    public Paint f66113i0;

    /* JADX INFO: renamed from: j */
    public float f66114j;

    /* JADX INFO: renamed from: j0 */
    public Paint f66115j0;

    /* JADX INFO: renamed from: k */
    public int f66116k;

    /* JADX INFO: renamed from: k0 */
    public Paint f66117k0;

    /* JADX INFO: renamed from: l */
    public int f66118l;

    /* JADX INFO: renamed from: l0 */
    public C11611i f66119l0;

    /* JADX INFO: renamed from: m */
    public int f66120m;

    /* JADX INFO: renamed from: m0 */
    public Matrix f66121m0;

    /* JADX INFO: renamed from: n */
    public int f66122n;

    /* JADX INFO: renamed from: n0 */
    public RectF f66123n0;

    /* JADX INFO: renamed from: o */
    public int f66124o;

    /* JADX INFO: renamed from: o0 */
    public float[] f66125o0;

    /* JADX INFO: renamed from: p */
    public boolean f66126p;

    /* JADX INFO: renamed from: p0 */
    public float[] f66127p0;

    /* JADX INFO: renamed from: q */
    public boolean f66128q;

    /* JADX INFO: renamed from: q0 */
    public float f66129q0;

    /* JADX INFO: renamed from: r */
    public boolean f66130r;

    /* JADX INFO: renamed from: s */
    public boolean f66131s;

    /* JADX INFO: renamed from: t */
    public float f66132t;

    /* JADX INFO: renamed from: u */
    public int f66133u;

    /* JADX INFO: renamed from: v */
    public int f66134v;

    /* JADX INFO: renamed from: w */
    public float f66135w;

    /* JADX INFO: renamed from: x */
    public float f66136x;

    /* JADX INFO: renamed from: y */
    public PointF f66137y;

    /* JADX INFO: renamed from: z */
    public PointF f66138z;

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$a */
    public class C11603a implements Handler.Callback {
        public C11603a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1 && SubsamplingScaleImageView.this.f66109g0 != null) {
                SubsamplingScaleImageView.this.f66085M = 0;
                SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
                SubsamplingScaleImageView.super.setOnLongClickListener(subsamplingScaleImageView.f66109g0);
                SubsamplingScaleImageView.this.performLongClick();
                SubsamplingScaleImageView.super.setOnLongClickListener(null);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$b */
    public class C11604b extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f66140a;

        public C11604b(Context context) {
            this.f66140a = context;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (!SubsamplingScaleImageView.this.f66130r || !SubsamplingScaleImageView.this.f66105e0 || SubsamplingScaleImageView.this.f66137y == null) {
                return super.onDoubleTapEvent(motionEvent);
            }
            SubsamplingScaleImageView.this.setGestureDetector(this.f66140a);
            boolean z10 = SubsamplingScaleImageView.this.f66131s;
            SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
            if (!z10) {
                subsamplingScaleImageView.m63588W(subsamplingScaleImageView.m63579P0(new PointF(motionEvent.getX(), motionEvent.getY())), new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
            subsamplingScaleImageView.f66091S = new PointF(motionEvent.getX(), motionEvent.getY());
            SubsamplingScaleImageView.this.f66138z = new PointF(SubsamplingScaleImageView.this.f66137y.x, SubsamplingScaleImageView.this.f66137y.y);
            SubsamplingScaleImageView subsamplingScaleImageView2 = SubsamplingScaleImageView.this;
            subsamplingScaleImageView2.f66136x = subsamplingScaleImageView2.f66135w;
            SubsamplingScaleImageView.this.f66084L = true;
            SubsamplingScaleImageView.this.f66082J = true;
            SubsamplingScaleImageView.this.f66094V = -1.0f;
            SubsamplingScaleImageView subsamplingScaleImageView3 = SubsamplingScaleImageView.this;
            subsamplingScaleImageView3.f66099b0 = subsamplingScaleImageView3.m63579P0(subsamplingScaleImageView3.f66091S);
            SubsamplingScaleImageView.this.f66101c0 = new PointF(motionEvent.getX(), motionEvent.getY());
            SubsamplingScaleImageView.this.f66097a0 = new PointF(SubsamplingScaleImageView.this.f66099b0.x, SubsamplingScaleImageView.this.f66099b0.y);
            SubsamplingScaleImageView.this.f66095W = false;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (!SubsamplingScaleImageView.this.f66128q || !SubsamplingScaleImageView.this.f66105e0 || SubsamplingScaleImageView.this.f66137y == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f10) <= 500.0f && Math.abs(f11) <= 500.0f) || SubsamplingScaleImageView.this.f66082J))) {
                return super.onFling(motionEvent, motionEvent2, f10, f11);
            }
            PointF pointF = new PointF(SubsamplingScaleImageView.this.f66137y.x + (f10 * 0.25f), SubsamplingScaleImageView.this.f66137y.y + (f11 * 0.25f));
            new C11606d(new PointF(((SubsamplingScaleImageView.this.getWidth() / 2) - pointF.x) / SubsamplingScaleImageView.this.f66135w, ((SubsamplingScaleImageView.this.getHeight() / 2) - pointF.y) / SubsamplingScaleImageView.this.f66135w)).m63648e(1).m63651h(false).m63650g(3).m63646c();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            SubsamplingScaleImageView.this.performClick();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$c */
    public static class C11605c {

        /* JADX INFO: renamed from: a */
        public float f66142a;

        /* JADX INFO: renamed from: b */
        public float f66143b;

        /* JADX INFO: renamed from: c */
        public PointF f66144c;

        /* JADX INFO: renamed from: d */
        public PointF f66145d;

        /* JADX INFO: renamed from: e */
        public PointF f66146e;

        /* JADX INFO: renamed from: f */
        public PointF f66147f;

        /* JADX INFO: renamed from: g */
        public PointF f66148g;

        /* JADX INFO: renamed from: h */
        public long f66149h;

        /* JADX INFO: renamed from: i */
        public boolean f66150i;

        /* JADX INFO: renamed from: j */
        public int f66151j;

        /* JADX INFO: renamed from: k */
        public int f66152k;

        /* JADX INFO: renamed from: l */
        public long f66153l;

        public C11605c() {
            this.f66149h = 500L;
            this.f66150i = true;
            this.f66151j = 2;
            this.f66152k = 1;
            this.f66153l = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: d */
        public static /* bridge */ /* synthetic */ InterfaceC11608f m63621d(C11605c c11605c) {
            c11605c.getClass();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$e */
    public static class AsyncTaskC11607e extends AsyncTask<Void, Void, Integer> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<SubsamplingScaleImageView> f66163a;

        /* JADX INFO: renamed from: b */
        public final WeakReference<Context> f66164b;

        /* JADX INFO: renamed from: c */
        public final WeakReference<InterfaceC13724b<? extends InterfaceC13725c>> f66165c;

        /* JADX INFO: renamed from: d */
        public final Uri f66166d;

        /* JADX INFO: renamed from: e */
        public final boolean f66167e;

        /* JADX INFO: renamed from: f */
        public Bitmap f66168f;

        /* JADX INFO: renamed from: g */
        public Exception f66169g;

        public AsyncTaskC11607e(SubsamplingScaleImageView subsamplingScaleImageView, Context context, InterfaceC13724b<? extends InterfaceC13725c> interfaceC13724b, Uri uri, boolean z10) {
            this.f66163a = new WeakReference<>(subsamplingScaleImageView);
            this.f66164b = new WeakReference<>(context);
            this.f66165c = new WeakReference<>(interfaceC13724b);
            this.f66166d = uri;
            this.f66167e = z10;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(Void... voidArr) {
            try {
                String string = this.f66166d.toString();
                Context context = this.f66164b.get();
                InterfaceC13724b<? extends InterfaceC13725c> interfaceC13724b = this.f66165c.get();
                SubsamplingScaleImageView subsamplingScaleImageView = this.f66163a.get();
                if (context == null || interfaceC13724b == null || subsamplingScaleImageView == null) {
                    return null;
                }
                subsamplingScaleImageView.m63586U("BitmapLoadTask.doInBackground", new Object[0]);
                this.f66168f = interfaceC13724b.mo73102a().mo73103a(context, this.f66166d);
                return Integer.valueOf(subsamplingScaleImageView.m63596e0(context, string));
            } catch (Exception e10) {
                Log.e(SubsamplingScaleImageView.f66066r0, "Failed to load bitmap", e10);
                this.f66169g = e10;
                return null;
            } catch (OutOfMemoryError e11) {
                Log.e(SubsamplingScaleImageView.f66066r0, "Failed to load bitmap - OutOfMemoryError", e11);
                this.f66169g = new RuntimeException(e11);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            SubsamplingScaleImageView subsamplingScaleImageView = this.f66163a.get();
            if (subsamplingScaleImageView != null) {
                Bitmap bitmap = this.f66168f;
                if (bitmap == null || num == null) {
                    if (this.f66169g != null) {
                        SubsamplingScaleImageView.m63541d(subsamplingScaleImageView);
                    }
                } else if (this.f66167e) {
                    subsamplingScaleImageView.m63607p0(bitmap);
                } else {
                    subsamplingScaleImageView.m63606o0(bitmap, num.intValue(), false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$f */
    public interface InterfaceC11608f {
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$g */
    public interface InterfaceC11609g {
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$h */
    public interface InterfaceC11610h {
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$i */
    public static class C11611i {

        /* JADX INFO: renamed from: a */
        public float f66170a;

        /* JADX INFO: renamed from: b */
        public PointF f66171b;

        public C11611i(float f10, PointF pointF) {
            this.f66170a = f10;
            this.f66171b = pointF;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$k */
    public static class AsyncTaskC11613k extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<SubsamplingScaleImageView> f66179a;

        /* JADX INFO: renamed from: b */
        public final WeakReference<InterfaceC13726d> f66180b;

        /* JADX INFO: renamed from: c */
        public final WeakReference<C11612j> f66181c;

        /* JADX INFO: renamed from: d */
        public Exception f66182d;

        public AsyncTaskC11613k(SubsamplingScaleImageView subsamplingScaleImageView, InterfaceC13726d interfaceC13726d, C11612j c11612j) {
            this.f66179a = new WeakReference<>(subsamplingScaleImageView);
            this.f66180b = new WeakReference<>(interfaceC13726d);
            this.f66181c = new WeakReference<>(c11612j);
            c11612j.f66175d = true;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            Bitmap bitmapMo73107d;
            try {
                SubsamplingScaleImageView subsamplingScaleImageView = this.f66179a.get();
                InterfaceC13726d interfaceC13726d = this.f66180b.get();
                C11612j c11612j = this.f66181c.get();
                if (interfaceC13726d == null || c11612j == null || subsamplingScaleImageView == null || !interfaceC13726d.mo73106c() || !c11612j.f66176e) {
                    if (c11612j == null) {
                        return null;
                    }
                    c11612j.f66175d = false;
                    return null;
                }
                subsamplingScaleImageView.m63586U("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", c11612j.f66172a, Integer.valueOf(c11612j.f66173b));
                synchronized (subsamplingScaleImageView.f66088P) {
                    try {
                        subsamplingScaleImageView.m63593b0(c11612j.f66172a, c11612j.f66178g);
                        if (subsamplingScaleImageView.f66080H != null) {
                            c11612j.f66178g.offset(subsamplingScaleImageView.f66080H.left, subsamplingScaleImageView.f66080H.top);
                        }
                        bitmapMo73107d = interfaceC13726d.mo73107d(c11612j.f66178g, c11612j.f66173b);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return bitmapMo73107d;
            } catch (Exception e10) {
                Log.e(SubsamplingScaleImageView.f66066r0, "Failed to decode tile", e10);
                this.f66182d = e10;
                return null;
            } catch (OutOfMemoryError e11) {
                Log.e(SubsamplingScaleImageView.f66066r0, "Failed to decode tile - OutOfMemoryError", e11);
                this.f66182d = new RuntimeException(e11);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            SubsamplingScaleImageView subsamplingScaleImageView = this.f66179a.get();
            C11612j c11612j = this.f66181c.get();
            if (subsamplingScaleImageView == null || c11612j == null) {
                return;
            }
            if (bitmap != null) {
                c11612j.f66174c = bitmap;
                c11612j.f66175d = false;
                subsamplingScaleImageView.m63609r0();
            } else if (this.f66182d != null) {
                SubsamplingScaleImageView.m63541d(subsamplingScaleImageView);
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$l */
    public static class AsyncTaskC11614l extends AsyncTask<Void, Void, int[]> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<SubsamplingScaleImageView> f66183a;

        /* JADX INFO: renamed from: b */
        public final WeakReference<Context> f66184b;

        /* JADX INFO: renamed from: c */
        public final WeakReference<InterfaceC13724b<? extends InterfaceC13726d>> f66185c;

        /* JADX INFO: renamed from: d */
        public final Uri f66186d;

        /* JADX INFO: renamed from: e */
        public InterfaceC13726d f66187e;

        /* JADX INFO: renamed from: f */
        public Exception f66188f;

        public AsyncTaskC11614l(SubsamplingScaleImageView subsamplingScaleImageView, Context context, InterfaceC13724b<? extends InterfaceC13726d> interfaceC13724b, Uri uri) {
            this.f66183a = new WeakReference<>(subsamplingScaleImageView);
            this.f66184b = new WeakReference<>(context);
            this.f66185c = new WeakReference<>(interfaceC13724b);
            this.f66186d = uri;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int[] doInBackground(Void... voidArr) {
            try {
                String string = this.f66186d.toString();
                Context context = this.f66184b.get();
                InterfaceC13724b<? extends InterfaceC13726d> interfaceC13724b = this.f66185c.get();
                SubsamplingScaleImageView subsamplingScaleImageView = this.f66183a.get();
                if (context == null || interfaceC13724b == null || subsamplingScaleImageView == null) {
                    return null;
                }
                subsamplingScaleImageView.m63586U("TilesInitTask.doInBackground", new Object[0]);
                InterfaceC13726d interfaceC13726dMo73102a = interfaceC13724b.mo73102a();
                this.f66187e = interfaceC13726dMo73102a;
                Point pointMo73105b = interfaceC13726dMo73102a.mo73105b(context, this.f66186d);
                int iWidth = pointMo73105b.x;
                int iHeight = pointMo73105b.y;
                int iM63596e0 = subsamplingScaleImageView.m63596e0(context, string);
                if (subsamplingScaleImageView.f66080H != null) {
                    iWidth = subsamplingScaleImageView.f66080H.width();
                    iHeight = subsamplingScaleImageView.f66080H.height();
                }
                return new int[]{iWidth, iHeight, iM63596e0};
            } catch (Exception e10) {
                Log.e(SubsamplingScaleImageView.f66066r0, "Failed to initialise bitmap decoder", e10);
                this.f66188f = e10;
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(int[] iArr) {
            SubsamplingScaleImageView subsamplingScaleImageView = this.f66183a.get();
            if (subsamplingScaleImageView != null) {
                InterfaceC13726d interfaceC13726d = this.f66187e;
                if (interfaceC13726d != null && iArr != null && iArr.length == 3) {
                    subsamplingScaleImageView.m63610s0(interfaceC13726d, iArr[0], iArr[1], iArr[2]);
                } else if (this.f66188f != null) {
                    SubsamplingScaleImageView.m63541d(subsamplingScaleImageView);
                }
            }
        }
    }

    public SubsamplingScaleImageView(Context context, AttributeSet attributeSet) {
        int resourceId;
        String string;
        super(context, attributeSet);
        this.f66110h = 0;
        this.f66112i = 2.0f;
        this.f66114j = m63604m0();
        this.f66116k = -1;
        this.f66118l = 1;
        this.f66120m = 1;
        int i10 = f66072x0;
        this.f66122n = i10;
        this.f66124o = i10;
        this.f66128q = true;
        this.f66130r = true;
        this.f66131s = true;
        this.f66132t = 1.0f;
        this.f66133u = 1;
        this.f66134v = 500;
        this.f66088P = new Object();
        this.f66089Q = new C13723a(C13729g.class);
        this.f66090R = new C13723a(C13730h.class);
        this.f66125o0 = new float[8];
        this.f66127p0 = new float[8];
        this.f66129q0 = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setGestureDetector(context);
        this.f66111h0 = new Handler(new C11603a());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.PictureLongScaleImageView);
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.PictureLongScaleImageView_assetName) && (string = typedArrayObtainStyledAttributes.getString(R$styleable.PictureLongScaleImageView_assetName)) != null && string.length() > 0) {
                setImage(C13727e.m73108a(string).m73122m());
            }
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.PictureLongScaleImageView_src) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PictureLongScaleImageView_src, 0)) > 0) {
                setImage(C13727e.m73110k(resourceId).m73122m());
            }
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.PictureLongScaleImageView_panEnabled)) {
                setPanEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.PictureLongScaleImageView_panEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.PictureLongScaleImageView_zoomEnabled)) {
                setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.PictureLongScaleImageView_zoomEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.PictureLongScaleImageView_quickScaleEnabled)) {
                setQuickScaleEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.PictureLongScaleImageView_quickScaleEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.PictureLongScaleImageView_tileBackgroundColor)) {
                setTileBackgroundColor(typedArrayObtainStyledAttributes.getColor(R$styleable.PictureLongScaleImageView_tileBackgroundColor, Color.argb(0, 0, 0, 0)));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f66093U = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: d */
    public static /* bridge */ /* synthetic */ InterfaceC11609g m63541d(SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.getClass();
        return null;
    }

    private int getRequiredRotation() {
        int i10 = this.f66110h;
        return i10 == -1 ? this.f66079G : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(Context context) {
        this.f66086N = new GestureDetector(context, new C11604b(context));
    }

    /* JADX INFO: renamed from: A0 */
    public final int m63564A0() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.f66078F : this.f66077E;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m63565B0(float f10, PointF pointF, int i10) {
    }

    /* JADX INFO: renamed from: C0 */
    public final void m63566C0(C13727e c13727e, C13727e c13727e2, C13728f c13728f) {
        if (c13727e == null) {
            C3582i.m15514a("imageSource must not be null");
            return;
        }
        m63615x0(true);
        if (c13728f != null) {
            m63616y0(c13728f);
        }
        if (c13727e2 != null) {
            if (c13727e.m73113c() != null) {
                C16412h0.m82600a("Preview image cannot be used when a bitmap is provided for the main image");
                return;
            }
            if (c13727e.m73117g() <= 0 || c13727e.m73115e() <= 0) {
                C16412h0.m82600a("Preview image cannot be used unless dimensions are provided for the main image");
                return;
            }
            this.f66077E = c13727e.m73117g();
            this.f66078F = c13727e.m73115e();
            this.f66081I = c13727e2.m73116f();
            if (c13727e2.m73113c() != null) {
                this.f66100c = c13727e2.m73120j();
                m63607p0(c13727e2.m73113c());
            } else {
                Uri uriM73119i = c13727e2.m73119i();
                if (uriM73119i == null && c13727e2.m73114d() != null) {
                    uriM73119i = Uri.parse("android.resource://" + getContext().getPackageName() + WatchConstant.FAT_FS_ROOT + c13727e2.m73114d());
                }
                m63592a0(new AsyncTaskC11607e(this, getContext(), this.f66089Q, uriM73119i, true));
            }
        }
        if (c13727e.m73113c() != null && c13727e.m73116f() != null) {
            m63606o0(Bitmap.createBitmap(c13727e.m73113c(), c13727e.m73116f().left, c13727e.m73116f().top, c13727e.m73116f().width(), c13727e.m73116f().height()), 0, false);
            return;
        }
        if (c13727e.m73113c() != null) {
            m63606o0(c13727e.m73113c(), 0, c13727e.m73120j());
            return;
        }
        this.f66080H = c13727e.m73116f();
        Uri uriM73119i2 = c13727e.m73119i();
        this.f66102d = uriM73119i2;
        if (uriM73119i2 == null && c13727e.m73114d() != null) {
            this.f66102d = Uri.parse("android.resource://" + getContext().getPackageName() + WatchConstant.FAT_FS_ROOT + c13727e.m73114d());
        }
        if (c13727e.m73118h() || this.f66080H != null) {
            m63592a0(new AsyncTaskC11614l(this, getContext(), this.f66090R, this.f66102d));
        } else {
            m63592a0(new AsyncTaskC11607e(this, getContext(), this.f66089Q, this.f66102d, false));
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m63567D0(C13727e c13727e, C13728f c13728f) {
        m63566C0(c13727e, null, c13728f);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m63568E0(float[] fArr, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
        fArr[4] = f14;
        fArr[5] = f15;
        fArr[6] = f16;
        fArr[7] = f17;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m63569F0(float f10, PointF pointF) {
        this.f66103d0 = null;
        this.f66074B = Float.valueOf(f10);
        this.f66075C = pointF;
        this.f66076D = pointF;
        invalidate();
    }

    /* JADX INFO: renamed from: G0 */
    public final PointF m63570G0(float f10, float f11, PointF pointF) {
        if (this.f66137y == null) {
            return null;
        }
        pointF.set(m63573J0(f10), m63574K0(f11));
        return pointF;
    }

    /* JADX INFO: renamed from: H0 */
    public final PointF m63571H0(PointF pointF) {
        return m63570G0(pointF.x, pointF.y, new PointF());
    }

    /* JADX INFO: renamed from: I0 */
    public final Rect m63572I0(Rect rect, Rect rect2) {
        rect2.set((int) m63573J0(rect.left), (int) m63574K0(rect.top), (int) m63573J0(rect.right), (int) m63574K0(rect.bottom));
        return rect2;
    }

    /* JADX INFO: renamed from: J0 */
    public final float m63573J0(float f10) {
        PointF pointF = this.f66137y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f10 * this.f66135w) + pointF.x;
    }

    /* JADX INFO: renamed from: K0 */
    public final float m63574K0(float f10) {
        PointF pointF = this.f66137y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f10 * this.f66135w) + pointF.y;
    }

    /* JADX INFO: renamed from: L0 */
    public final boolean m63575L0(C11612j c11612j) {
        return m63581Q0(LlmConfig.TEMPERATURE_MIN) <= ((float) c11612j.f66172a.right) && ((float) c11612j.f66172a.left) <= m63581Q0((float) getWidth()) && m63583R0(LlmConfig.TEMPERATURE_MIN) <= ((float) c11612j.f66172a.bottom) && ((float) c11612j.f66172a.top) <= m63583R0((float) getHeight());
    }

    /* JADX INFO: renamed from: M0 */
    public final PointF m63576M0(float f10, float f11, float f12) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.f66119l0 == null) {
            this.f66119l0 = new C11611i(LlmConfig.TEMPERATURE_MIN, new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
        }
        this.f66119l0.f66170a = f12;
        this.f66119l0.f66171b.set(paddingLeft - (f10 * f12), paddingTop - (f11 * f12));
        m63595d0(true, this.f66119l0);
        return this.f66119l0.f66171b;
    }

    /* JADX INFO: renamed from: N0 */
    public final PointF m63577N0(float f10, float f11) {
        return m63578O0(f10, f11, new PointF());
    }

    /* JADX INFO: renamed from: O0 */
    public final PointF m63578O0(float f10, float f11, PointF pointF) {
        if (this.f66137y == null) {
            return null;
        }
        pointF.set(m63581Q0(f10), m63583R0(f11));
        return pointF;
    }

    /* JADX INFO: renamed from: P0 */
    public final PointF m63579P0(PointF pointF) {
        return m63578O0(pointF.x, pointF.y, new PointF());
    }

    /* JADX INFO: renamed from: Q */
    public final int m63580Q(float f10) {
        int iRound;
        if (this.f66116k > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f10 *= this.f66116k / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int iM63564A0 = (int) (m63564A0() * f10);
        int iM63617z0 = (int) (m63617z0() * f10);
        if (iM63564A0 == 0 || iM63617z0 == 0) {
            return 32;
        }
        int i10 = 1;
        if (m63617z0() > iM63617z0 || m63564A0() > iM63564A0) {
            iRound = Math.round(m63617z0() / iM63617z0);
            int iRound2 = Math.round(m63564A0() / iM63564A0);
            if (iRound >= iRound2) {
                iRound = iRound2;
            }
        } else {
            iRound = 1;
        }
        while (true) {
            int i11 = i10 * 2;
            if (i11 >= iRound) {
                return i10;
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final float m63581Q0(float f10) {
        PointF pointF = this.f66137y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f10 - pointF.x) / this.f66135w;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m63582R() {
        boolean zM63600i0 = m63600i0();
        if (!this.f66107f0 && zM63600i0) {
            m63612u0();
            this.f66107f0 = true;
            m63605n0();
        }
        return zM63600i0;
    }

    /* JADX INFO: renamed from: R0 */
    public final float m63583R0(float f10) {
        PointF pointF = this.f66137y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f10 - pointF.y) / this.f66135w;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m63584S() {
        boolean z10 = getWidth() > 0 && getHeight() > 0 && this.f66077E > 0 && this.f66078F > 0 && (this.f66096a != null || m63600i0());
        if (!this.f66105e0 && z10) {
            m63612u0();
            this.f66105e0 = true;
            m63608q0();
        }
        return z10;
    }

    /* JADX INFO: renamed from: T */
    public final void m63585T() {
        if (this.f66113i0 == null) {
            Paint paint = new Paint();
            this.f66113i0 = paint;
            paint.setAntiAlias(true);
            this.f66113i0.setFilterBitmap(true);
            this.f66113i0.setDither(true);
        }
        if (this.f66115j0 == null && this.f66108g) {
            Paint paint2 = new Paint();
            this.f66115j0 = paint2;
            paint2.setTextSize(18.0f);
            this.f66115j0.setColor(-65281);
            this.f66115j0.setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m63586U(String str, Object... objArr) {
        if (this.f66108g) {
            Log.d(f66066r0, String.format(str, objArr));
        }
    }

    /* JADX INFO: renamed from: V */
    public final float m63587V(float f10, float f11, float f12, float f13) {
        float f14 = f10 - f11;
        float f15 = f12 - f13;
        return (float) Math.sqrt((f14 * f14) + (f15 * f15));
    }

    /* JADX INFO: renamed from: W */
    public final void m63588W(PointF pointF, PointF pointF2) {
        if (!this.f66128q) {
            PointF pointF3 = this.f66076D;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = pointF3.y;
            } else {
                pointF.x = m63564A0() / 2;
                pointF.y = m63617z0() / 2;
            }
        }
        float fMin = Math.min(this.f66112i, this.f66132t);
        boolean z10 = ((double) this.f66135w) <= ((double) fMin) * 0.9d;
        if (!z10) {
            fMin = m63604m0();
        }
        float f10 = fMin;
        int i10 = this.f66133u;
        if (i10 != 3) {
            if (i10 == 2 || !z10 || !this.f66128q) {
                new C11606d(f10, pointF).m63649f(false).m63647d(this.f66134v).m63650g(4).m63646c();
            } else if (i10 == 1) {
                new C11606d(f10, pointF, pointF2).m63649f(false).m63647d(this.f66134v).m63650g(4).m63646c();
            }
            invalidate();
        }
        m63569F0(f10, pointF);
        invalidate();
    }

    /* JADX INFO: renamed from: X */
    public final float m63589X(int i10, long j10, float f10, float f11, long j11) {
        if (i10 == 1) {
            return m63591Z(j10, f10, f11, j11);
        }
        if (i10 == 2) {
            return m63590Y(j10, f10, f11, j11);
        }
        C10590a.m61652a("Unexpected easing type: ", i10);
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: Y */
    public final float m63590Y(long j10, float f10, float f11, long j11) {
        float f12;
        float f13 = j10 / (j11 / 2.0f);
        if (f13 < 1.0f) {
            f12 = (f11 / 2.0f) * f13;
        } else {
            float f14 = f13 - 1.0f;
            f12 = (-f11) / 2.0f;
            f13 = (f14 * (f14 - 2.0f)) - 1.0f;
        }
        return (f12 * f13) + f10;
    }

    /* JADX INFO: renamed from: Z */
    public final float m63591Z(long j10, float f10, float f11, long j11) {
        float f12 = j10 / j11;
        return ((-f11) * f12 * (f12 - 2.0f)) + f10;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m63592a0(AsyncTask<Void, Void, ?> asyncTask) {
        if (this.f66126p) {
            try {
                AsyncTask.class.getMethod("executeOnExecutor", Executor.class, Object[].class).invoke(asyncTask, (Executor) AsyncTask.class.getField("THREAD_POOL_EXECUTOR").get(null), null);
                return;
            } catch (Exception e10) {
                Log.i(f66066r0, "Failed to execute AsyncTask on thread pool executor, falling back to single threaded executor", e10);
            }
        }
        asyncTask.execute(new Void[0]);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m63593b0(Rect rect, Rect rect2) {
        if (getRequiredRotation() == 0) {
            rect2.set(rect);
            return;
        }
        if (getRequiredRotation() == 90) {
            int i10 = rect.top;
            int i11 = this.f66078F;
            rect2.set(i10, i11 - rect.right, rect.bottom, i11 - rect.left);
            return;
        }
        int requiredRotation = getRequiredRotation();
        int i12 = this.f66077E;
        if (requiredRotation != 180) {
            rect2.set(i12 - rect.bottom, rect.left, i12 - rect.top, rect.right);
            return;
        }
        int i13 = i12 - rect.right;
        int i14 = this.f66078F;
        rect2.set(i13, i14 - rect.bottom, i12 - rect.left, i14 - rect.top);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m63594c0(boolean z10) {
        boolean z11;
        PointF pointF = this.f66137y;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        if (pointF == null) {
            this.f66137y = new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f66119l0 == null) {
            this.f66119l0 = new C11611i(f10, new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
        }
        this.f66119l0.f66170a = this.f66135w;
        this.f66119l0.f66171b.set(this.f66137y);
        m63595d0(z10, this.f66119l0);
        this.f66135w = this.f66119l0.f66170a;
        this.f66137y.set(this.f66119l0.f66171b);
        if (z11) {
            this.f66137y.set(m63576M0(m63564A0() / 2, m63617z0() / 2, this.f66135w));
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m63595d0(boolean z10, C11611i c11611i) {
        float fMax;
        int iMax;
        float fMax2;
        if (this.f66118l == 2 && m63601j0()) {
            z10 = false;
        }
        PointF pointF = c11611i.f66171b;
        float fM63603l0 = m63603l0(c11611i.f66170a);
        float fM63564A0 = m63564A0() * fM63603l0;
        float fM63617z0 = m63617z0() * fM63603l0;
        if (this.f66118l == 3 && m63601j0()) {
            pointF.x = Math.max(pointF.x, (getWidth() / 2) - fM63564A0);
            pointF.y = Math.max(pointF.y, (getHeight() / 2) - fM63617z0);
        } else if (z10) {
            pointF.x = Math.max(pointF.x, getWidth() - fM63564A0);
            pointF.y = Math.max(pointF.y, getHeight() - fM63617z0);
        } else {
            pointF.x = Math.max(pointF.x, -fM63564A0);
            pointF.y = Math.max(pointF.y, -fM63617z0);
        }
        float paddingLeft = (getPaddingLeft() > 0 || getPaddingRight() > 0) ? getPaddingLeft() / (getPaddingLeft() + getPaddingRight()) : 0.5f;
        float paddingTop = (getPaddingTop() > 0 || getPaddingBottom() > 0) ? getPaddingTop() / (getPaddingTop() + getPaddingBottom()) : 0.5f;
        if (this.f66118l != 3 || !m63601j0()) {
            if (z10) {
                fMax = Math.max(LlmConfig.TEMPERATURE_MIN, (getWidth() - fM63564A0) * paddingLeft);
                fMax2 = Math.max(LlmConfig.TEMPERATURE_MIN, (getHeight() - fM63617z0) * paddingTop);
            } else {
                fMax = Math.max(0, getWidth());
                iMax = Math.max(0, getHeight());
            }
            pointF.x = Math.min(pointF.x, fMax);
            pointF.y = Math.min(pointF.y, fMax2);
            c11611i.f66170a = fM63603l0;
        }
        fMax = Math.max(0, getWidth() / 2);
        iMax = Math.max(0, getHeight() / 2);
        fMax2 = iMax;
        pointF.x = Math.min(pointF.x, fMax);
        pointF.y = Math.min(pointF.y, fMax2);
        c11611i.f66170a = fM63603l0;
    }

    /* JADX INFO: renamed from: e0 */
    public final int m63596e0(Context context, String str) {
        int i10 = 0;
        if (str.startsWith("content")) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{"orientation"}, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        int i11 = cursorQuery.getInt(0);
                        if (!f66067s0.contains(Integer.valueOf(i11)) || i11 == -1) {
                            Log.w(f66066r0, "Unsupported orientation: " + i11);
                        } else {
                            i10 = i11;
                        }
                    }
                } catch (Exception unused) {
                    Log.w(f66066r0, "Could not get orientation of image from media store");
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } else if (str.startsWith("file:///") && !str.startsWith("file:///android_asset/")) {
            try {
                int attributeInt = new ExifInterface(str.substring(7)).getAttributeInt("Orientation", 1);
                if (attributeInt != 1 && attributeInt != 0) {
                    if (attributeInt == 6) {
                        return 90;
                    }
                    if (attributeInt == 3) {
                        return 180;
                    }
                    if (attributeInt == 8) {
                        return 270;
                    }
                    Log.w(f66066r0, "Unsupported EXIF orientation: " + attributeInt);
                }
                return 0;
            } catch (Exception unused2) {
                Log.w(f66066r0, "Could not get EXIF orientation of image");
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: f0 */
    public final Point m63597f0(Canvas canvas) {
        int iIntValue;
        int iIntValue2 = 2048;
        try {
            iIntValue = ((Integer) Canvas.class.getMethod("getMaximumBitmapWidth", null).invoke(canvas, null)).intValue();
            try {
                iIntValue2 = ((Integer) Canvas.class.getMethod("getMaximumBitmapHeight", null).invoke(canvas, null)).intValue();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            iIntValue = 2048;
        }
        return new Point(Math.min(iIntValue, this.f66122n), Math.min(iIntValue2, this.f66124o));
    }

    /* JADX INFO: renamed from: g0 */
    public final synchronized void m63598g0(Point point) throws Throwable {
        Throwable th2;
        try {
            try {
                m63586U("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
                C11611i c11611i = new C11611i(LlmConfig.TEMPERATURE_MIN, new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
                this.f66119l0 = c11611i;
                m63595d0(true, c11611i);
                int iM63580Q = m63580Q(this.f66119l0.f66170a);
                this.f66104e = iM63580Q;
                if (iM63580Q > 1) {
                    try {
                        this.f66104e = iM63580Q / 2;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                if (this.f66104e != 1 || this.f66080H != null || m63564A0() >= point.x || m63617z0() >= point.y) {
                    m63599h0(point);
                    Iterator<C11612j> it = this.f66106f.get(Integer.valueOf(this.f66104e)).iterator();
                    while (it.hasNext()) {
                        m63592a0(new AsyncTaskC11613k(this, this.f66087O, it.next()));
                    }
                    m63613v0(true);
                } else {
                    this.f66087O.mo73104a();
                    this.f66087O = null;
                    m63592a0(new AsyncTaskC11607e(this, getContext(), this.f66089Q, this.f66102d, false));
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    public final PointF getCenter() {
        return m63577N0(getWidth() / 2, getHeight() / 2);
    }

    public float getMaxScale() {
        return this.f66112i;
    }

    public final float getMinScale() {
        return m63604m0();
    }

    public final int getOrientation() {
        return this.f66110h;
    }

    public final int getSHeight() {
        return this.f66078F;
    }

    public final int getSWidth() {
        return this.f66077E;
    }

    public final float getScale() {
        return this.f66135w;
    }

    public final C13728f getState() {
        if (this.f66137y == null || this.f66077E <= 0 || this.f66078F <= 0) {
            return null;
        }
        return new C13728f(getScale(), getCenter(), getOrientation());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h0 */
    public final void m63599h0(Point point) {
        m63586U("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f66106f = new LinkedHashMap();
        int i10 = this.f66104e;
        int i11 = 1;
        int i12 = 1;
        int i13 = 1;
        while (true) {
            int iM63564A0 = m63564A0() / i12;
            int iM63617z0 = m63617z0() / i13;
            int i14 = iM63564A0 / i10;
            int i15 = iM63617z0 / i10;
            while (true) {
                if (i14 + i12 + i11 <= point.x && (i14 <= ((double) getWidth()) * 1.25d || i10 >= this.f66104e)) {
                    break;
                }
                i12++;
                iM63564A0 = m63564A0() / i12;
                i14 = iM63564A0 / i10;
            }
            while (true) {
                if (i15 + i13 + i11 <= point.y && (i15 <= ((double) getHeight()) * 1.25d || i10 >= this.f66104e)) {
                    break;
                }
                i13++;
                iM63617z0 = m63617z0() / i13;
                i15 = iM63617z0 / i10;
            }
            ArrayList arrayList = new ArrayList(i12 * i13);
            int i16 = 0;
            while (i16 < i12) {
                int i17 = 0;
                while (i17 < i13) {
                    C11612j c11612j = new C11612j();
                    c11612j.f66173b = i10;
                    c11612j.f66176e = i10 == this.f66104e ? i11 : 0;
                    c11612j.f66172a = new Rect(i16 * iM63564A0, i17 * iM63617z0, i16 == i12 + (-1) ? m63564A0() : (i16 + 1) * iM63564A0, i17 == i13 + (-1) ? m63617z0() : (i17 + 1) * iM63617z0);
                    c11612j.f66177f = new Rect(0, 0, 0, 0);
                    c11612j.f66178g = new Rect(c11612j.f66172a);
                    arrayList.add(c11612j);
                    i17++;
                    i11 = 1;
                }
                i16++;
                i11 = 1;
            }
            this.f66106f.put(Integer.valueOf(i10), arrayList);
            i11 = 1;
            if (i10 == 1) {
                return;
            } else {
                i10 /= 2;
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m63600i0() {
        boolean z10 = true;
        if (this.f66096a != null && !this.f66098b) {
            return true;
        }
        Map<Integer, List<C11612j>> map = this.f66106f;
        if (map == null) {
            return false;
        }
        for (Map.Entry<Integer, List<C11612j>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == this.f66104e) {
                for (C11612j c11612j : entry.getValue()) {
                    if (c11612j.f66175d || c11612j.f66174c == null) {
                        z10 = false;
                    }
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m63601j0() {
        return this.f66105e0;
    }

    /* JADX INFO: renamed from: k0 */
    public final PointF m63602k0(float f10, float f11, float f12, PointF pointF) {
        PointF pointFM63576M0 = m63576M0(f10, f11, f12);
        pointF.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - pointFM63576M0.x) / f12, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - pointFM63576M0.y) / f12);
        return pointF;
    }

    /* JADX INFO: renamed from: l0 */
    public final float m63603l0(float f10) {
        return Math.min(this.f66112i, Math.max(m63604m0(), f10));
    }

    /* JADX INFO: renamed from: m0 */
    public final float m63604m0() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i10 = this.f66120m;
        if (i10 == 2) {
            return Math.max((getWidth() - paddingLeft) / m63564A0(), (getHeight() - paddingBottom) / m63617z0());
        }
        if (i10 == 3) {
            float f10 = this.f66114j;
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                return f10;
            }
        }
        return Math.min((getWidth() - paddingLeft) / m63564A0(), (getHeight() - paddingBottom) / m63617z0());
    }

    /* JADX INFO: renamed from: n0 */
    public void m63605n0() {
    }

    /* JADX INFO: renamed from: o0 */
    public final synchronized void m63606o0(Bitmap bitmap, int i10, boolean z10) {
        try {
            m63586U("onImageLoaded", new Object[0]);
            int i11 = this.f66077E;
            if (i11 > 0 && this.f66078F > 0 && (i11 != bitmap.getWidth() || this.f66078F != bitmap.getHeight())) {
                m63615x0(false);
            }
            Bitmap bitmap2 = this.f66096a;
            if (bitmap2 != null && !this.f66100c) {
                bitmap2.recycle();
            }
            this.f66098b = false;
            this.f66100c = z10;
            this.f66096a = bitmap;
            this.f66077E = bitmap.getWidth();
            this.f66078F = bitmap.getHeight();
            this.f66079G = i10;
            boolean zM63584S = m63584S();
            boolean zM63582R = m63582R();
            if (zM63584S || zM63582R) {
                invalidate();
                requestLayout();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Throwable {
        float height;
        super.onDraw(canvas);
        m63585T();
        if (this.f66077E == 0 || this.f66078F == 0 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.f66106f == null && this.f66087O != null) {
            m63598g0(m63597f0(canvas));
        }
        if (m63584S()) {
            m63612u0();
            if (this.f66103d0 != null) {
                float f10 = this.f66135w;
                if (this.f66073A == null) {
                    this.f66073A = new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                }
                this.f66073A.set(this.f66137y);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f66103d0.f66153l;
                boolean z10 = jCurrentTimeMillis > this.f66103d0.f66149h;
                long jMin = Math.min(jCurrentTimeMillis, this.f66103d0.f66149h);
                this.f66135w = m63589X(this.f66103d0.f66151j, jMin, this.f66103d0.f66142a, this.f66103d0.f66143b - this.f66103d0.f66142a, this.f66103d0.f66149h);
                float fM63589X = m63589X(this.f66103d0.f66151j, jMin, this.f66103d0.f66147f.x, this.f66103d0.f66148g.x - this.f66103d0.f66147f.x, this.f66103d0.f66149h);
                float fM63589X2 = m63589X(this.f66103d0.f66151j, jMin, this.f66103d0.f66147f.y, this.f66103d0.f66148g.y - this.f66103d0.f66147f.y, this.f66103d0.f66149h);
                this.f66137y.x -= m63573J0(this.f66103d0.f66145d.x) - fM63589X;
                this.f66137y.y -= m63574K0(this.f66103d0.f66145d.y) - fM63589X2;
                m63594c0(z10 || this.f66103d0.f66142a == this.f66103d0.f66143b);
                m63565B0(f10, this.f66073A, this.f66103d0.f66152k);
                m63613v0(z10);
                if (z10) {
                    C11605c.m63621d(this.f66103d0);
                    this.f66103d0 = null;
                }
                invalidate();
            }
            if (this.f66106f == null || !m63600i0()) {
                Bitmap bitmap = this.f66096a;
                if (bitmap != null) {
                    float width = this.f66135w;
                    if (this.f66098b) {
                        width *= this.f66077E / bitmap.getWidth();
                        height = this.f66135w * (this.f66078F / this.f66096a.getHeight());
                    } else {
                        height = width;
                    }
                    if (this.f66121m0 == null) {
                        this.f66121m0 = new Matrix();
                    }
                    this.f66121m0.reset();
                    this.f66121m0.postScale(width, height);
                    this.f66121m0.postRotate(getRequiredRotation());
                    Matrix matrix = this.f66121m0;
                    PointF pointF = this.f66137y;
                    matrix.postTranslate(pointF.x, pointF.y);
                    if (getRequiredRotation() == 180) {
                        Matrix matrix2 = this.f66121m0;
                        float f11 = this.f66135w;
                        matrix2.postTranslate(this.f66077E * f11, f11 * this.f66078F);
                    } else if (getRequiredRotation() == 90) {
                        this.f66121m0.postTranslate(this.f66135w * this.f66078F, LlmConfig.TEMPERATURE_MIN);
                    } else if (getRequiredRotation() == 270) {
                        this.f66121m0.postTranslate(LlmConfig.TEMPERATURE_MIN, this.f66135w * this.f66077E);
                    }
                    if (this.f66117k0 != null) {
                        if (this.f66123n0 == null) {
                            this.f66123n0 = new RectF();
                        }
                        this.f66123n0.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f66098b ? this.f66096a.getWidth() : this.f66077E, this.f66098b ? this.f66096a.getHeight() : this.f66078F);
                        this.f66121m0.mapRect(this.f66123n0);
                        canvas.drawRect(this.f66123n0, this.f66117k0);
                    }
                    canvas.drawBitmap(this.f66096a, this.f66121m0, this.f66113i0);
                }
            } else {
                int iMin = Math.min(this.f66104e, m63580Q(this.f66135w));
                boolean z11 = false;
                for (Map.Entry<Integer, List<C11612j>> entry : this.f66106f.entrySet()) {
                    if (entry.getKey().intValue() == iMin) {
                        for (C11612j c11612j : entry.getValue()) {
                            if (c11612j.f66176e && (c11612j.f66175d || c11612j.f66174c == null)) {
                                z11 = true;
                            }
                        }
                    }
                }
                for (Map.Entry<Integer, List<C11612j>> entry2 : this.f66106f.entrySet()) {
                    if (entry2.getKey().intValue() == iMin || z11) {
                        for (C11612j c11612j2 : entry2.getValue()) {
                            m63572I0(c11612j2.f66172a, c11612j2.f66177f);
                            if (!c11612j2.f66175d && c11612j2.f66174c != null) {
                                if (this.f66117k0 != null) {
                                    canvas.drawRect(c11612j2.f66177f, this.f66117k0);
                                }
                                if (this.f66121m0 == null) {
                                    this.f66121m0 = new Matrix();
                                }
                                this.f66121m0.reset();
                                m63568E0(this.f66125o0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, c11612j2.f66174c.getWidth(), LlmConfig.TEMPERATURE_MIN, c11612j2.f66174c.getWidth(), c11612j2.f66174c.getHeight(), LlmConfig.TEMPERATURE_MIN, c11612j2.f66174c.getHeight());
                                if (getRequiredRotation() == 0) {
                                    m63568E0(this.f66127p0, c11612j2.f66177f.left, c11612j2.f66177f.top, c11612j2.f66177f.right, c11612j2.f66177f.top, c11612j2.f66177f.right, c11612j2.f66177f.bottom, c11612j2.f66177f.left, c11612j2.f66177f.bottom);
                                } else if (getRequiredRotation() == 90) {
                                    m63568E0(this.f66127p0, c11612j2.f66177f.right, c11612j2.f66177f.top, c11612j2.f66177f.right, c11612j2.f66177f.bottom, c11612j2.f66177f.left, c11612j2.f66177f.bottom, c11612j2.f66177f.left, c11612j2.f66177f.top);
                                } else if (getRequiredRotation() == 180) {
                                    m63568E0(this.f66127p0, c11612j2.f66177f.right, c11612j2.f66177f.bottom, c11612j2.f66177f.left, c11612j2.f66177f.bottom, c11612j2.f66177f.left, c11612j2.f66177f.top, c11612j2.f66177f.right, c11612j2.f66177f.top);
                                } else if (getRequiredRotation() == 270) {
                                    m63568E0(this.f66127p0, c11612j2.f66177f.left, c11612j2.f66177f.bottom, c11612j2.f66177f.left, c11612j2.f66177f.top, c11612j2.f66177f.right, c11612j2.f66177f.top, c11612j2.f66177f.right, c11612j2.f66177f.bottom);
                                }
                                this.f66121m0.setPolyToPoly(this.f66125o0, 0, this.f66127p0, 0, 4);
                                canvas.drawBitmap(c11612j2.f66174c, this.f66121m0, this.f66113i0);
                                if (this.f66108g) {
                                    canvas.drawRect(c11612j2.f66177f, this.f66115j0);
                                }
                            } else if (c11612j2.f66175d && this.f66108g) {
                                canvas.drawText("LOADING", c11612j2.f66177f.left + 5, c11612j2.f66177f.top + 35, this.f66115j0);
                            }
                            if (c11612j2.f66176e && this.f66108g) {
                                canvas.drawText("ISS " + c11612j2.f66173b + " RECT " + c11612j2.f66172a.top + SystemInfoUtil.COMMA + c11612j2.f66172a.left + SystemInfoUtil.COMMA + c11612j2.f66172a.bottom + SystemInfoUtil.COMMA + c11612j2.f66172a.right, c11612j2.f66177f.left + 5, c11612j2.f66177f.top + 15, this.f66115j0);
                            }
                        }
                    }
                }
            }
            if (this.f66108g) {
                Locale locale = Locale.ENGLISH;
                canvas.drawText("Scale: ".concat(String.format(locale, "%.2f", Float.valueOf(this.f66135w))), 5.0f, 15.0f, this.f66115j0);
                canvas.drawText("Translate: " + String.format(locale, "%.2f", Float.valueOf(this.f66137y.x)) + SystemInfoUtil.COLON + String.format(locale, "%.2f", Float.valueOf(this.f66137y.y)), 5.0f, 35.0f, this.f66115j0);
                PointF center = getCenter();
                canvas.drawText("Source center: " + String.format(locale, "%.2f", Float.valueOf(center.x)) + SystemInfoUtil.COLON + String.format(locale, "%.2f", Float.valueOf(center.y)), 5.0f, 55.0f, this.f66115j0);
                this.f66115j0.setStrokeWidth(2.0f);
                C11605c c11605c = this.f66103d0;
                if (c11605c != null) {
                    PointF pointFM63571H0 = m63571H0(c11605c.f66144c);
                    PointF pointFM63571H1 = m63571H0(this.f66103d0.f66146e);
                    PointF pointFM63571H2 = m63571H0(this.f66103d0.f66145d);
                    canvas.drawCircle(pointFM63571H0.x, pointFM63571H0.y, 10.0f, this.f66115j0);
                    this.f66115j0.setColor(-65536);
                    canvas.drawCircle(pointFM63571H1.x, pointFM63571H1.y, 20.0f, this.f66115j0);
                    this.f66115j0.setColor(-16776961);
                    canvas.drawCircle(pointFM63571H2.x, pointFM63571H2.y, 25.0f, this.f66115j0);
                    this.f66115j0.setColor(-16711681);
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, 30.0f, this.f66115j0);
                }
                if (this.f66091S != null) {
                    this.f66115j0.setColor(-65536);
                    PointF pointF2 = this.f66091S;
                    canvas.drawCircle(pointF2.x, pointF2.y, 20.0f, this.f66115j0);
                }
                if (this.f66099b0 != null) {
                    this.f66115j0.setColor(-16776961);
                    canvas.drawCircle(m63573J0(this.f66099b0.x), m63574K0(this.f66099b0.y), 35.0f, this.f66115j0);
                }
                if (this.f66101c0 != null) {
                    this.f66115j0.setColor(-16711681);
                    PointF pointF3 = this.f66101c0;
                    canvas.drawCircle(pointF3.x, pointF3.y, 30.0f, this.f66115j0);
                }
                this.f66115j0.setColor(-65281);
                this.f66115j0.setStrokeWidth(1.0f);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        boolean z10 = mode != 1073741824;
        boolean z11 = mode2 != 1073741824;
        if (this.f66077E > 0 && this.f66078F > 0) {
            if (z10 && z11) {
                size = m63564A0();
                size2 = m63617z0();
            } else if (z11) {
                size2 = (int) ((((double) m63617z0()) / ((double) m63564A0())) * ((double) size));
            } else if (z10) {
                size = (int) ((((double) m63564A0()) / ((double) m63617z0())) * ((double) size2));
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        m63586U("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i10), Integer.valueOf(i11));
        PointF center = getCenter();
        if (!this.f66105e0 || center == null) {
            return;
        }
        this.f66103d0 = null;
        this.f66074B = Float.valueOf(this.f66135w);
        this.f66075C = center;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        C11605c c11605c = this.f66103d0;
        if (c11605c != null && !c11605c.f66150i) {
            m63614w0(true);
            return true;
        }
        C11605c c11605c2 = this.f66103d0;
        if (c11605c2 != null) {
            C11605c.m63621d(c11605c2);
        }
        this.f66103d0 = null;
        if (this.f66137y == null) {
            return true;
        }
        if (!this.f66084L && ((gestureDetector = this.f66086N) == null || gestureDetector.onTouchEvent(motionEvent))) {
            this.f66082J = false;
            this.f66083K = false;
            this.f66085M = 0;
            return true;
        }
        if (this.f66138z == null) {
            this.f66138z = new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
        if (this.f66073A == null) {
            this.f66073A = new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
        if (this.f66091S == null) {
            this.f66091S = new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
        float f10 = this.f66135w;
        this.f66073A.set(this.f66137y);
        boolean zM63611t0 = m63611t0(motionEvent);
        m63565B0(f10, this.f66073A, 2);
        return zM63611t0 || super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p0 */
    public final synchronized void m63607p0(Bitmap bitmap) {
        try {
            m63586U("onPreviewLoaded", new Object[0]);
            if (this.f66096a == null && !this.f66107f0) {
                Rect rect = this.f66081I;
                if (rect != null) {
                    this.f66096a = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), this.f66081I.height());
                } else {
                    this.f66096a = bitmap;
                }
                this.f66098b = true;
                if (m63584S()) {
                    invalidate();
                    requestLayout();
                }
                return;
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public void m63608q0() {
    }

    /* JADX INFO: renamed from: r0 */
    public final synchronized void m63609r0() {
        Bitmap bitmap;
        try {
            m63586U("onTileLoaded", new Object[0]);
            m63584S();
            m63582R();
            if (m63600i0() && (bitmap = this.f66096a) != null) {
                if (!this.f66100c) {
                    bitmap.recycle();
                }
                this.f66096a = null;
                this.f66098b = false;
                this.f66100c = false;
            }
            invalidate();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final synchronized void m63610s0(InterfaceC13726d interfaceC13726d, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        try {
            m63586U("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(this.f66110h));
            int i17 = this.f66077E;
            if (i17 > 0 && (i16 = this.f66078F) > 0 && (i17 != i10 || i16 != i11)) {
                m63615x0(false);
                Bitmap bitmap = this.f66096a;
                if (bitmap != null) {
                    if (!this.f66100c) {
                        bitmap.recycle();
                    }
                    this.f66096a = null;
                    this.f66098b = false;
                    this.f66100c = false;
                }
            }
            this.f66087O = interfaceC13726d;
            this.f66077E = i10;
            this.f66078F = i11;
            this.f66079G = i12;
            m63584S();
            if (!m63582R() && (i13 = this.f66122n) > 0 && i13 != (i14 = f66072x0) && (i15 = this.f66124o) > 0 && i15 != i14 && getWidth() > 0 && getHeight() > 0) {
                m63598g0(new Point(this.f66122n, this.f66124o));
            }
            invalidate();
            requestLayout();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void setBitmapDecoderClass(Class<? extends InterfaceC13725c> cls) {
        if (cls != null) {
            this.f66089Q = new C13723a(cls);
        } else {
            C16412h0.m82600a("Decoder class cannot be set to null");
        }
    }

    public final void setBitmapDecoderFactory(InterfaceC13724b<? extends InterfaceC13725c> interfaceC13724b) {
        if (interfaceC13724b != null) {
            this.f66089Q = interfaceC13724b;
        } else {
            C16412h0.m82600a("Decoder factory cannot be set to null");
        }
    }

    public final void setDebug(boolean z10) {
        this.f66108g = z10;
    }

    public final void setDoubleTapZoomDpi(int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i10);
    }

    public final void setDoubleTapZoomDuration(int i10) {
        this.f66134v = Math.max(0, i10);
    }

    public final void setDoubleTapZoomScale(float f10) {
        this.f66132t = f10;
    }

    public final void setDoubleTapZoomStyle(int i10) {
        if (f66068t0.contains(Integer.valueOf(i10))) {
            this.f66133u = i10;
        } else {
            C3091e0.m13616a("Invalid zoom style: ", i10);
        }
    }

    public final void setImage(C13727e c13727e) {
        m63566C0(c13727e, null, null);
    }

    public final void setMaxScale(float f10) {
        this.f66112i = f10;
    }

    public void setMaxTileSize(int i10) {
        this.f66122n = i10;
        this.f66124o = i10;
    }

    public final void setMaximumDpi(int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i10);
    }

    public final void setMinScale(float f10) {
        this.f66114j = f10;
    }

    public final void setMinimumDpi(int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i10);
    }

    public final void setMinimumScaleType(int i10) {
        if (!f66071w0.contains(Integer.valueOf(i10))) {
            C3091e0.m13616a("Invalid scale type: ", i10);
            return;
        }
        this.f66120m = i10;
        if (m63601j0()) {
            m63594c0(true);
            invalidate();
        }
    }

    public void setMinimumTileDpi(int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f66116k = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i10);
        if (m63601j0()) {
            m63615x0(false);
            invalidate();
        }
    }

    public void setOnImageEventListener(InterfaceC11609g interfaceC11609g) {
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f66109g0 = onLongClickListener;
    }

    public void setOnStateChangedListener(InterfaceC11610h interfaceC11610h) {
    }

    public final void setOrientation(int i10) {
        if (!f66067s0.contains(Integer.valueOf(i10))) {
            C3091e0.m13616a("Invalid orientation: ", i10);
            return;
        }
        this.f66110h = i10;
        m63615x0(false);
        invalidate();
        requestLayout();
    }

    public final void setPanEnabled(boolean z10) {
        PointF pointF;
        this.f66128q = z10;
        if (z10 || (pointF = this.f66137y) == null) {
            return;
        }
        pointF.x = (getWidth() / 2) - (this.f66135w * (m63564A0() / 2));
        this.f66137y.y = (getHeight() / 2) - (this.f66135w * (m63617z0() / 2));
        if (m63601j0()) {
            m63613v0(true);
            invalidate();
        }
    }

    public final void setPanLimit(int i10) {
        if (!f66070v0.contains(Integer.valueOf(i10))) {
            C3091e0.m13616a("Invalid pan limit: ", i10);
            return;
        }
        this.f66118l = i10;
        if (m63601j0()) {
            m63594c0(true);
            invalidate();
        }
    }

    public void setParallelLoadingEnabled(boolean z10) {
        this.f66126p = z10;
    }

    public final void setQuickScaleEnabled(boolean z10) {
        this.f66131s = z10;
    }

    public final void setRegionDecoderClass(Class<? extends InterfaceC13726d> cls) {
        if (cls != null) {
            this.f66090R = new C13723a(cls);
        } else {
            C16412h0.m82600a("Decoder class cannot be set to null");
        }
    }

    public final void setRegionDecoderFactory(InterfaceC13724b<? extends InterfaceC13726d> interfaceC13724b) {
        if (interfaceC13724b != null) {
            this.f66090R = interfaceC13724b;
        } else {
            C16412h0.m82600a("Decoder factory cannot be set to null");
        }
    }

    public final void setTileBackgroundColor(int i10) {
        if (Color.alpha(i10) == 0) {
            this.f66117k0 = null;
        } else {
            Paint paint = new Paint();
            this.f66117k0 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.f66117k0.setColor(i10);
        }
        invalidate();
    }

    public final void setZoomEnabled(boolean z10) {
        this.f66130r = z10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (r1 != 262) goto L134;
     */
    /* JADX INFO: renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m63611t0(MotionEvent motionEvent) {
        boolean z10;
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 5) {
                        if (action != 6) {
                            if (action != 261) {
                            }
                        }
                    }
                } else if (this.f66085M > 0) {
                    if (pointerCount < 2) {
                        if (this.f66084L) {
                            float fAbs = (Math.abs(this.f66101c0.y - motionEvent.getY()) * 2.0f) + this.f66093U;
                            if (this.f66094V == -1.0f) {
                                this.f66094V = fAbs;
                            }
                            float y10 = motionEvent.getY();
                            PointF pointF = this.f66097a0;
                            boolean z11 = y10 > pointF.y;
                            pointF.set(LlmConfig.TEMPERATURE_MIN, motionEvent.getY());
                            float f10 = 1.0f;
                            float fAbs2 = Math.abs(1.0f - (fAbs / this.f66094V)) * 0.5f;
                            if (fAbs2 > 0.03f || this.f66095W) {
                                this.f66095W = true;
                                if (this.f66094V > LlmConfig.TEMPERATURE_MIN) {
                                    f10 = z11 ? fAbs2 + 1.0f : 1.0f - fAbs2;
                                }
                                double d10 = this.f66135w;
                                float fMax = Math.max(m63604m0(), Math.min(this.f66112i, this.f66135w * f10));
                                this.f66135w = fMax;
                                if (this.f66128q) {
                                    PointF pointF2 = this.f66091S;
                                    float f11 = pointF2.x;
                                    PointF pointF3 = this.f66138z;
                                    float f12 = f11 - pointF3.x;
                                    float f13 = pointF2.y;
                                    float f14 = f13 - pointF3.y;
                                    float f15 = this.f66136x;
                                    float f16 = f12 * (fMax / f15);
                                    float f17 = f14 * (fMax / f15);
                                    PointF pointF4 = this.f66137y;
                                    pointF4.x = f11 - f16;
                                    pointF4.y = f13 - f17;
                                    if ((((double) m63617z0()) * d10 < getHeight() && this.f66135w * m63617z0() >= getHeight()) || (d10 * ((double) m63564A0()) < getWidth() && this.f66135w * m63564A0() >= getWidth())) {
                                        m63594c0(true);
                                        this.f66091S.set(m63571H0(this.f66099b0));
                                        this.f66138z.set(this.f66137y);
                                        this.f66136x = this.f66135w;
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    PointF pointF5 = this.f66076D;
                                    PointF pointF6 = this.f66137y;
                                    if (pointF5 != null) {
                                        pointF6.x = (getWidth() / 2) - (this.f66135w * this.f66076D.x);
                                        this.f66137y.y = (getHeight() / 2) - (this.f66135w * this.f66076D.y);
                                    } else {
                                        pointF6.x = (getWidth() / 2) - (this.f66135w * (m63564A0() / 2));
                                        this.f66137y.y = (getHeight() / 2) - (this.f66135w * (m63617z0() / 2));
                                    }
                                }
                            }
                            this.f66094V = fAbs;
                            m63594c0(true);
                            m63613v0(false);
                        } else if (!this.f66082J) {
                            float fAbs3 = Math.abs(motionEvent.getX() - this.f66091S.x);
                            float fAbs4 = Math.abs(motionEvent.getY() - this.f66091S.y);
                            float f18 = this.f66129q0 * 5.0f;
                            if (fAbs3 > f18 || fAbs4 > f18 || this.f66083K) {
                                this.f66137y.x = this.f66138z.x + (motionEvent.getX() - this.f66091S.x);
                                this.f66137y.y = this.f66138z.y + (motionEvent.getY() - this.f66091S.y);
                                PointF pointF7 = this.f66137y;
                                float f19 = pointF7.x;
                                float f20 = pointF7.y;
                                m63594c0(true);
                                PointF pointF8 = this.f66137y;
                                boolean z12 = f19 != pointF8.x;
                                float f21 = pointF8.y;
                                boolean z13 = f20 != f21;
                                boolean z14 = z12 && fAbs3 > fAbs4 && !this.f66083K;
                                boolean z15 = z13 && fAbs4 > fAbs3 && !this.f66083K;
                                boolean z16 = f20 == f21 && fAbs4 > 3.0f * f18;
                                if (!z14 && !z15 && (!z12 || !z13 || z16 || this.f66083K)) {
                                    this.f66083K = true;
                                } else if (fAbs3 > f18 || fAbs4 > f18) {
                                    this.f66085M = 0;
                                    this.f66111h0.removeMessages(1);
                                    m63614w0(false);
                                }
                                if (!this.f66128q) {
                                    PointF pointF9 = this.f66137y;
                                    PointF pointF10 = this.f66138z;
                                    pointF9.x = pointF10.x;
                                    pointF9.y = pointF10.y;
                                    m63614w0(false);
                                }
                                m63613v0(false);
                            }
                        }
                        this.f66111h0.removeMessages(1);
                        invalidate();
                        return true;
                    }
                    float fM63587V = m63587V(motionEvent.getX(0), motionEvent.getX(1), motionEvent.getY(0), motionEvent.getY(1));
                    float x10 = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
                    float y11 = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
                    if (this.f66130r) {
                        PointF pointF11 = this.f66091S;
                        if (m63587V(pointF11.x, x10, pointF11.y, y11) > 5.0f || Math.abs(fM63587V - this.f66092T) > 5.0f || this.f66083K) {
                            this.f66082J = true;
                            this.f66083K = true;
                            double d11 = this.f66135w;
                            float fMin = Math.min(this.f66112i, (fM63587V / this.f66092T) * this.f66136x);
                            this.f66135w = fMin;
                            if (fMin <= m63604m0()) {
                                this.f66092T = fM63587V;
                                this.f66136x = m63604m0();
                                this.f66091S.set(x10, y11);
                                this.f66138z.set(this.f66137y);
                            } else if (this.f66128q) {
                                PointF pointF12 = this.f66091S;
                                float f22 = pointF12.x;
                                PointF pointF13 = this.f66138z;
                                float f23 = f22 - pointF13.x;
                                float f24 = pointF12.y - pointF13.y;
                                float f25 = this.f66135w;
                                float f26 = this.f66136x;
                                float f27 = f23 * (f25 / f26);
                                float f28 = f24 * (f25 / f26);
                                PointF pointF14 = this.f66137y;
                                pointF14.x = x10 - f27;
                                pointF14.y = y11 - f28;
                                if ((((double) m63617z0()) * d11 < getHeight() && this.f66135w * m63617z0() >= getHeight()) || (d11 * ((double) m63564A0()) < getWidth() && this.f66135w * m63564A0() >= getWidth())) {
                                    m63594c0(true);
                                    this.f66091S.set(x10, y11);
                                    this.f66138z.set(this.f66137y);
                                    this.f66136x = this.f66135w;
                                    this.f66092T = fM63587V;
                                }
                            } else {
                                PointF pointF15 = this.f66076D;
                                PointF pointF16 = this.f66137y;
                                if (pointF15 != null) {
                                    pointF16.x = (getWidth() / 2) - (this.f66135w * this.f66076D.x);
                                    this.f66137y.y = (getHeight() / 2) - (this.f66135w * this.f66076D.y);
                                } else {
                                    pointF16.x = (getWidth() / 2) - (this.f66135w * (m63564A0() / 2));
                                    this.f66137y.y = (getHeight() / 2) - (this.f66135w * (m63617z0() / 2));
                                }
                            }
                            m63594c0(true);
                            m63613v0(false);
                            this.f66111h0.removeMessages(1);
                            invalidate();
                            return true;
                        }
                    }
                }
                return false;
            }
            this.f66111h0.removeMessages(1);
            if (this.f66084L) {
                this.f66084L = false;
                if (!this.f66095W) {
                    m63588W(this.f66099b0, this.f66091S);
                }
            }
            if (this.f66085M <= 0 || !((z10 = this.f66082J) || this.f66083K)) {
                if (pointerCount == 1) {
                    this.f66082J = false;
                    this.f66083K = false;
                    this.f66085M = 0;
                }
                return true;
            }
            if (z10 && pointerCount == 2) {
                this.f66083K = true;
                PointF pointF17 = this.f66138z;
                PointF pointF18 = this.f66137y;
                pointF17.set(pointF18.x, pointF18.y);
                int actionIndex = motionEvent.getActionIndex();
                PointF pointF19 = this.f66091S;
                if (actionIndex == 1) {
                    pointF19.set(motionEvent.getX(0), motionEvent.getY(0));
                } else {
                    pointF19.set(motionEvent.getX(1), motionEvent.getY(1));
                }
            }
            if (pointerCount < 3) {
                this.f66082J = false;
            }
            if (pointerCount < 2) {
                this.f66083K = false;
                this.f66085M = 0;
            }
            m63613v0(true);
            return true;
        }
        this.f66103d0 = null;
        m63614w0(true);
        this.f66085M = Math.max(this.f66085M, pointerCount);
        if (pointerCount >= 2) {
            if (this.f66130r) {
                float fM63587V2 = m63587V(motionEvent.getX(0), motionEvent.getX(1), motionEvent.getY(0), motionEvent.getY(1));
                this.f66136x = this.f66135w;
                this.f66092T = fM63587V2;
                PointF pointF20 = this.f66138z;
                PointF pointF21 = this.f66137y;
                pointF20.set(pointF21.x, pointF21.y);
                this.f66091S.set((motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f, (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f);
            } else {
                this.f66085M = 0;
            }
            this.f66111h0.removeMessages(1);
        } else if (!this.f66084L) {
            PointF pointF22 = this.f66138z;
            PointF pointF23 = this.f66137y;
            pointF22.set(pointF23.x, pointF23.y);
            this.f66091S.set(motionEvent.getX(), motionEvent.getY());
            this.f66111h0.sendEmptyMessageDelayed(1, 600L);
        }
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m63612u0() {
        Float f10;
        if (getWidth() == 0 || getHeight() == 0 || this.f66077E <= 0 || this.f66078F <= 0) {
            return;
        }
        if (this.f66075C != null && (f10 = this.f66074B) != null) {
            this.f66135w = f10.floatValue();
            if (this.f66137y == null) {
                this.f66137y = new PointF();
            }
            this.f66137y.x = (getWidth() / 2) - (this.f66135w * this.f66075C.x);
            this.f66137y.y = (getHeight() / 2) - (this.f66135w * this.f66075C.y);
            this.f66075C = null;
            this.f66074B = null;
            m63594c0(true);
            m63613v0(true);
        }
        m63594c0(false);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m63613v0(boolean z10) {
        if (this.f66087O == null || this.f66106f == null) {
            return;
        }
        int iMin = Math.min(this.f66104e, m63580Q(this.f66135w));
        Iterator<Map.Entry<Integer, List<C11612j>>> it = this.f66106f.entrySet().iterator();
        while (it.hasNext()) {
            for (C11612j c11612j : it.next().getValue()) {
                if (c11612j.f66173b < iMin || (c11612j.f66173b > iMin && c11612j.f66173b != this.f66104e)) {
                    c11612j.f66176e = false;
                    if (c11612j.f66174c != null) {
                        c11612j.f66174c.recycle();
                        c11612j.f66174c = null;
                    }
                }
                if (c11612j.f66173b == iMin) {
                    if (m63575L0(c11612j)) {
                        c11612j.f66176e = true;
                        if (!c11612j.f66175d && c11612j.f66174c == null && z10) {
                            m63592a0(new AsyncTaskC11613k(this, this.f66087O, c11612j));
                        }
                    } else if (c11612j.f66173b != this.f66104e) {
                        c11612j.f66176e = false;
                        if (c11612j.f66174c != null) {
                            c11612j.f66174c.recycle();
                            c11612j.f66174c = null;
                        }
                    }
                } else if (c11612j.f66173b == this.f66104e) {
                    c11612j.f66176e = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m63614w0(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m63615x0(boolean z10) {
        m63586U("reset newImage=" + z10, new Object[0]);
        this.f66135w = LlmConfig.TEMPERATURE_MIN;
        this.f66136x = LlmConfig.TEMPERATURE_MIN;
        this.f66137y = null;
        this.f66138z = null;
        this.f66073A = null;
        this.f66074B = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        this.f66075C = null;
        this.f66076D = null;
        this.f66082J = false;
        this.f66083K = false;
        this.f66084L = false;
        this.f66085M = 0;
        this.f66104e = 0;
        this.f66091S = null;
        this.f66092T = LlmConfig.TEMPERATURE_MIN;
        this.f66094V = LlmConfig.TEMPERATURE_MIN;
        this.f66095W = false;
        this.f66099b0 = null;
        this.f66097a0 = null;
        this.f66101c0 = null;
        this.f66103d0 = null;
        this.f66119l0 = null;
        this.f66121m0 = null;
        this.f66123n0 = null;
        if (z10) {
            this.f66102d = null;
            if (this.f66087O != null) {
                synchronized (this.f66088P) {
                    this.f66087O.mo73104a();
                    this.f66087O = null;
                }
            }
            Bitmap bitmap = this.f66096a;
            if (bitmap != null && !this.f66100c) {
                bitmap.recycle();
            }
            this.f66077E = 0;
            this.f66078F = 0;
            this.f66079G = 0;
            this.f66080H = null;
            this.f66081I = null;
            this.f66105e0 = false;
            this.f66107f0 = false;
            this.f66096a = null;
            this.f66098b = false;
            this.f66100c = false;
        }
        Map<Integer, List<C11612j>> map = this.f66106f;
        if (map != null) {
            Iterator<Map.Entry<Integer, List<C11612j>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                for (C11612j c11612j : it.next().getValue()) {
                    c11612j.f66176e = false;
                    if (c11612j.f66174c != null) {
                        c11612j.f66174c.recycle();
                        c11612j.f66174c = null;
                    }
                }
            }
            this.f66106f = null;
        }
        setGestureDetector(getContext());
    }

    /* JADX INFO: renamed from: y0 */
    public final void m63616y0(C13728f c13728f) {
        if (c13728f == null || c13728f.m73123a() == null || !f66067s0.contains(Integer.valueOf(c13728f.m73124b()))) {
            return;
        }
        this.f66110h = c13728f.m73124b();
        this.f66074B = Float.valueOf(c13728f.m73125c());
        this.f66075C = c13728f.m73123a();
        invalidate();
    }

    /* JADX INFO: renamed from: z0 */
    public final int m63617z0() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.f66077E : this.f66078F;
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$j */
    public static class C11612j {

        /* JADX INFO: renamed from: a */
        public Rect f66172a;

        /* JADX INFO: renamed from: b */
        public int f66173b;

        /* JADX INFO: renamed from: c */
        public Bitmap f66174c;

        /* JADX INFO: renamed from: d */
        public boolean f66175d;

        /* JADX INFO: renamed from: e */
        public boolean f66176e;

        /* JADX INFO: renamed from: f */
        public Rect f66177f;

        /* JADX INFO: renamed from: g */
        public Rect f66178g;

        public C11612j() {
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView$d */
    public final class C11606d {

        /* JADX INFO: renamed from: a */
        public final float f66154a;

        /* JADX INFO: renamed from: b */
        public final PointF f66155b;

        /* JADX INFO: renamed from: c */
        public final PointF f66156c;

        /* JADX INFO: renamed from: d */
        public long f66157d;

        /* JADX INFO: renamed from: e */
        public int f66158e;

        /* JADX INFO: renamed from: f */
        public int f66159f;

        /* JADX INFO: renamed from: g */
        public boolean f66160g;

        /* JADX INFO: renamed from: h */
        public boolean f66161h;

        public C11606d(PointF pointF) {
            this.f66157d = 500L;
            this.f66158e = 2;
            this.f66159f = 1;
            this.f66160g = true;
            this.f66161h = true;
            this.f66154a = SubsamplingScaleImageView.this.f66135w;
            this.f66155b = pointF;
            this.f66156c = null;
        }

        /* JADX INFO: renamed from: c */
        public void m63646c() {
            PointF pointFM63602k0;
            if (SubsamplingScaleImageView.this.f66103d0 != null) {
                C11605c.m63621d(SubsamplingScaleImageView.this.f66103d0);
            }
            int paddingLeft = SubsamplingScaleImageView.this.getPaddingLeft() + (((SubsamplingScaleImageView.this.getWidth() - SubsamplingScaleImageView.this.getPaddingRight()) - SubsamplingScaleImageView.this.getPaddingLeft()) / 2);
            int paddingTop = SubsamplingScaleImageView.this.getPaddingTop() + (((SubsamplingScaleImageView.this.getHeight() - SubsamplingScaleImageView.this.getPaddingBottom()) - SubsamplingScaleImageView.this.getPaddingTop()) / 2);
            float fM63603l0 = SubsamplingScaleImageView.this.m63603l0(this.f66154a);
            if (this.f66161h) {
                SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
                PointF pointF = this.f66155b;
                pointFM63602k0 = subsamplingScaleImageView.m63602k0(pointF.x, pointF.y, fM63603l0, new PointF());
            } else {
                pointFM63602k0 = this.f66155b;
            }
            SubsamplingScaleImageView.this.f66103d0 = new C11605c();
            SubsamplingScaleImageView.this.f66103d0.f66142a = SubsamplingScaleImageView.this.f66135w;
            SubsamplingScaleImageView.this.f66103d0.f66143b = fM63603l0;
            SubsamplingScaleImageView.this.f66103d0.f66153l = System.currentTimeMillis();
            SubsamplingScaleImageView.this.f66103d0.f66146e = pointFM63602k0;
            SubsamplingScaleImageView.this.f66103d0.f66144c = SubsamplingScaleImageView.this.getCenter();
            SubsamplingScaleImageView.this.f66103d0.f66145d = pointFM63602k0;
            SubsamplingScaleImageView.this.f66103d0.f66147f = SubsamplingScaleImageView.this.m63571H0(pointFM63602k0);
            SubsamplingScaleImageView.this.f66103d0.f66148g = new PointF(paddingLeft, paddingTop);
            SubsamplingScaleImageView.this.f66103d0.f66149h = this.f66157d;
            SubsamplingScaleImageView.this.f66103d0.f66150i = this.f66160g;
            SubsamplingScaleImageView.this.f66103d0.f66151j = this.f66158e;
            SubsamplingScaleImageView.this.f66103d0.f66152k = this.f66159f;
            SubsamplingScaleImageView.this.f66103d0.f66153l = System.currentTimeMillis();
            SubsamplingScaleImageView.this.f66103d0.getClass();
            PointF pointF2 = this.f66156c;
            if (pointF2 != null) {
                float f10 = pointF2.x - (SubsamplingScaleImageView.this.f66103d0.f66144c.x * fM63603l0);
                float f11 = this.f66156c.y - (SubsamplingScaleImageView.this.f66103d0.f66144c.y * fM63603l0);
                C11611i c11611i = new C11611i(fM63603l0, new PointF(f10, f11));
                SubsamplingScaleImageView.this.m63595d0(true, c11611i);
                SubsamplingScaleImageView.this.f66103d0.f66148g = new PointF(this.f66156c.x + (c11611i.f66171b.x - f10), this.f66156c.y + (c11611i.f66171b.y - f11));
            }
            SubsamplingScaleImageView.this.invalidate();
        }

        /* JADX INFO: renamed from: d */
        public C11606d m63647d(long j10) {
            this.f66157d = j10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C11606d m63648e(int i10) {
            if (SubsamplingScaleImageView.f66069u0.contains(Integer.valueOf(i10))) {
                this.f66158e = i10;
                return this;
            }
            C3091e0.m13616a("Unknown easing type: ", i10);
            return null;
        }

        /* JADX INFO: renamed from: f */
        public C11606d m63649f(boolean z10) {
            this.f66160g = z10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C11606d m63650g(int i10) {
            this.f66159f = i10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final C11606d m63651h(boolean z10) {
            this.f66161h = z10;
            return this;
        }

        public C11606d(float f10, PointF pointF) {
            this.f66157d = 500L;
            this.f66158e = 2;
            this.f66159f = 1;
            this.f66160g = true;
            this.f66161h = true;
            this.f66154a = f10;
            this.f66155b = pointF;
            this.f66156c = null;
        }

        public C11606d(float f10, PointF pointF, PointF pointF2) {
            this.f66157d = 500L;
            this.f66158e = 2;
            this.f66159f = 1;
            this.f66160g = true;
            this.f66161h = true;
            this.f66154a = f10;
            this.f66155b = pointF;
            this.f66156c = pointF2;
        }
    }
}
