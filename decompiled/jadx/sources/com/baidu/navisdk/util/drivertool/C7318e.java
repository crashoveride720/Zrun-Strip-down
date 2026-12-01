package com.baidu.navisdk.util.drivertool;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.drivertool.view.DialogC7322a;
import com.baidu.navisdk.util.drivertool.view.DialogC7323b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.IntBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7318e {

    /* JADX INFO: renamed from: o */
    private static C7318e f34953o = null;

    /* JADX INFO: renamed from: p */
    public static boolean f34954p = false;

    /* JADX INFO: renamed from: q */
    public static int f34955q;

    /* JADX INFO: renamed from: j */
    private g f34965j;

    /* JADX INFO: renamed from: a */
    private Bitmap f34956a = null;

    /* JADX INFO: renamed from: b */
    public boolean f34957b = false;

    /* JADX INFO: renamed from: c */
    public int f34958c = 0;

    /* JADX INFO: renamed from: d */
    private View f34959d = null;

    /* JADX INFO: renamed from: e */
    private boolean f34960e = false;

    /* JADX INFO: renamed from: f */
    public Bitmap f34961f = null;

    /* JADX INFO: renamed from: g */
    public Bitmap f34962g = null;

    /* JADX INFO: renamed from: h */
    public Bitmap f34963h = null;

    /* JADX INFO: renamed from: i */
    public String f34964i = C7285q0.m38240j().m38245b() + "/ImageCache/naving/capture.png";

    /* JADX INFO: renamed from: k */
    public Handler f34966k = new a();

    /* JADX INFO: renamed from: l */
    private AbstractC7421f f34967l = new b("mergeTask", null);

    /* JADX INFO: renamed from: m */
    private DialogC7322a f34968m = null;

    /* JADX INFO: renamed from: n */
    public boolean f34969n = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.e$a */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 256) {
                if (C7317d.f34951f == C7317d.m38472b()) {
                    C7317d.m38470a(false);
                    C7418c.m39119a().mo18732a(C7318e.this.f34967l, new C7420e(99, 0));
                    C7317d.f34951f = 0;
                    return;
                }
                return;
            }
            if (i10 == 261) {
                C7317d.f34948c = false;
                Object obj = message.obj;
                C7318e c7318e = C7318e.this;
                if (obj == null) {
                    c7318e.f34961f = null;
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "大屏截图失败");
                } else {
                    c7318e.f34961f = (Bitmap) obj;
                    C7317d.f34951f++;
                }
                if (C7317d.f34951f == C7317d.m38472b()) {
                    C7317d.m38470a(false);
                    C7418c.m39119a().mo18732a(C7318e.this.f34967l, new C7420e(99, 0));
                    C7317d.f34951f = 0;
                    return;
                }
                return;
            }
            if (i10 == 258) {
                if (C7318e.this.f34968m != null) {
                    C7318e.this.f34968m.m38511a(C7318e.this.f34956a);
                    C7318e.this.f34966k.sendEmptyMessageDelayed(BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER, 1500L);
                    return;
                }
                return;
            }
            if (i10 == 257) {
                if (C7318e.this.f34968m != null) {
                    C7318e.this.f34968m.m38511a(C7318e.this.f34956a);
                    C7318e.this.f34966k.sendEmptyMessageDelayed(BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN, 1500L);
                    return;
                }
                return;
            }
            if (i10 == 260) {
                if (C7318e.this.f34968m != null) {
                    C7318e.this.f34968m.dismiss();
                }
            } else {
                if (i10 != 259 || C7318e.this.f34968m == null) {
                    return;
                }
                C7318e.this.f34968m.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.e$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C7318e.this.m38493q();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.e$c */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            C7318e.this.m38503e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.e$d */
    public class d implements DialogInterface.OnCancelListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C7318e c7318e = C7318e.this;
            if (!c7318e.f34969n) {
                c7318e.m38501c();
            }
            C7318e.this.f34969n = false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.e$e */
    public class e implements C4658d.g {
        public e(C7318e c7318e) {
        }

        @Override // com.baidu.navisdk.debug.C4658d.g
        /* JADX INFO: renamed from: a */
        public void mo20933a(String str, Bitmap bitmap) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.e$f */
    public class f extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f34974a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C7318e c7318e, String str, String str2, Bitmap bitmap) {
            super(str, str2);
            this.f34974a = bitmap;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(C7318e.m38487k()));
                this.f34974a.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return null;
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.e$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        void m38507a(String str, Handler handler, int i10);
    }

    private C7318e() {
    }

    /* JADX INFO: renamed from: i */
    private int m38485i() {
        if (this.f34957b) {
            return 0;
        }
        return ScreenUtil.getInstance().getHeightPixels() / 2;
    }

    /* JADX INFO: renamed from: j */
    private int m38486j() {
        if (this.f34957b) {
            return ScreenUtil.getInstance().getHeightPixels() / 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public static String m38487k() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C7285q0.m38240j().m38247c());
        String str = File.separator;
        sb2.append(str);
        sb2.append("EnlargeDir");
        File file = new File(sb2.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + str + new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date()) + ".png";
    }

    /* JADX INFO: renamed from: l */
    public static C7318e m38488l() {
        if (f34953o == null) {
            f34953o = new C7318e();
        }
        return f34953o;
    }

    /* JADX INFO: renamed from: m */
    private String m38489m() {
        return C7317d.m38473b(3);
    }

    /* JADX INFO: renamed from: n */
    private int m38490n() {
        int widthPixels;
        int iDip2px;
        if (this.f34957b) {
            widthPixels = ScreenUtil.getInstance().getHeightPixels();
            iDip2px = ScreenUtil.getInstance().dip2px(136);
        } else {
            widthPixels = ScreenUtil.getInstance().getWidthPixels();
            iDip2px = ScreenUtil.getInstance().dip2px(136);
        }
        return widthPixels - iDip2px;
    }

    /* JADX INFO: renamed from: o */
    private int m38491o() {
        int heightPixels;
        int iDip2px;
        int i10 = this.f34960e ? 112 : 0;
        if (this.f34957b) {
            heightPixels = ScreenUtil.getInstance().getWidthPixels();
            iDip2px = ScreenUtil.getInstance().dip2px(i10 + 136);
        } else {
            heightPixels = ScreenUtil.getInstance().getHeightPixels();
            iDip2px = ScreenUtil.getInstance().dip2px(i10 + 136);
        }
        return heightPixels - iDip2px;
    }

    /* JADX INFO: renamed from: p */
    private int m38492p() {
        return this.f34960e ? ScreenUtil.getInstance().dip2px(UMErrorCode.E_UM_BE_NOT_MAINPROCESS) : ScreenUtil.getInstance().dip2px(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m38493q() {
        LayerDrawable layerDrawable;
        LayerDrawable layerDrawable2;
        Canvas canvas;
        LogUtil.m37974e("drivingTool", "mergeBitmap state is " + this.f34958c + "isCross is " + this.f34957b);
        Bitmap bitmapM38495s = m38488l().m38495s();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BitmapDrawable(this.f34961f));
        arrayList.add(new BitmapDrawable(bitmapM38495s));
        int i10 = this.f34958c;
        if (i10 == 0) {
            layerDrawable2 = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[arrayList.size()]));
            layerDrawable2.setLayerInset(0, 0, 0, 0, 0);
            layerDrawable2.setLayerInset(1, 0, 0, 0, 0);
        } else if (i10 == 1) {
            arrayList.add(new BitmapDrawable(this.f34962g));
            layerDrawable2 = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[arrayList.size()]));
            layerDrawable2.setLayerInset(0, 0, 0, 0, 0);
            layerDrawable2.setLayerInset(1, 0, 0, 0, 0);
            layerDrawable2.setLayerInset(2, 0, 0, m38486j(), m38485i());
        } else {
            if (i10 == 2) {
                arrayList.add(new BitmapDrawable(this.f34963h));
                layerDrawable = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[arrayList.size()]));
                layerDrawable.setLayerInset(0, 0, 0, 0, 0);
                layerDrawable.setLayerInset(1, 0, 0, 0, 0);
                layerDrawable.setLayerInset(2, m38490n(), m38491o(), ScreenUtil.getInstance().dip2px(8), m38492p());
            } else {
                layerDrawable = null;
                if (i10 == 3) {
                    InterfaceC4724i interfaceC4724iM37995i = C7255b0.m37995i();
                    Bitmap bitmapMo21291d = interfaceC4724iM37995i != null ? interfaceC4724iM37995i.mo21291d() : null;
                    if (bitmapMo21291d != null) {
                        LogUtil.m37974e("drivingTool", "dingbin merge enlarge map");
                        arrayList.add(new BitmapDrawable(bitmapMo21291d));
                        LayerDrawable layerDrawable3 = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[arrayList.size()]));
                        layerDrawable3.setLayerInset(0, 0, 0, 0, 0);
                        layerDrawable3.setLayerInset(1, 0, 0, 0, 0);
                        layerDrawable3.setLayerInset(2, m38490n(), m38491o(), ScreenUtil.getInstance().dip2px(8), m38492p());
                        layerDrawable2 = layerDrawable3;
                    } else {
                        LayerDrawable layerDrawable4 = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[arrayList.size()]));
                        layerDrawable4.setLayerInset(0, 0, 0, 0, 0);
                        layerDrawable4.setLayerInset(1, 0, 0, 0, 0);
                        layerDrawable2 = layerDrawable4;
                    }
                }
            }
            layerDrawable2 = layerDrawable;
        }
        if (this.f34957b) {
            this.f34956a = Bitmap.createBitmap(ScreenUtil.getInstance().getHeightPixels(), ScreenUtil.getInstance().getWidthPixels(), Bitmap.Config.ARGB_8888);
            canvas = new Canvas(this.f34956a);
            layerDrawable2.setBounds(0, 0, ScreenUtil.getInstance().getHeightPixels(), ScreenUtil.getInstance().getWidthPixels());
        } else {
            this.f34956a = Bitmap.createBitmap(ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels(), Bitmap.Config.ARGB_8888);
            canvas = new Canvas(this.f34956a);
            layerDrawable2.setBounds(0, 0, ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels());
        }
        layerDrawable2.draw(canvas);
        m38497a(0);
    }

    /* JADX INFO: renamed from: r */
    private void m38494r() {
        Bitmap bitmap;
        if (C4823k.f22765a && (bitmap = this.f34961f) != null && !bitmap.isRecycled() && C4823k.f22765a) {
            this.f34961f.recycle();
        }
        this.f34961f = null;
        Bitmap bitmap2 = this.f34962g;
        if (bitmap2 != null && !bitmap2.isRecycled() && C4823k.f22765a) {
            this.f34962g.recycle();
        }
        this.f34962g = null;
        Bitmap bitmap3 = this.f34963h;
        if (bitmap3 != null && !bitmap3.isRecycled() && C4823k.f22765a) {
            this.f34963h.recycle();
        }
        this.f34963h = null;
    }

    /* JADX INFO: renamed from: s */
    private Bitmap m38495s() {
        Activity activityM20961b = C4665a.m20958c().m20961b();
        if (activityM20961b == null) {
            return null;
        }
        View decorView = activityM20961b.getWindow().getDecorView();
        this.f34959d = decorView;
        int color = ((ColorDrawable) decorView.getBackground()).getColor();
        LogUtil.m37974e("drivingTool", "colorid is, alph " + color);
        this.f34959d.setBackgroundColor(0);
        this.f34959d.setDrawingCacheEnabled(true);
        this.f34959d.buildDrawingCache();
        Bitmap drawingCache = this.f34959d.getDrawingCache();
        Rect rect = new Rect();
        this.f34959d.getWindowVisibleDisplayFrame(rect);
        int i10 = rect.top;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, 0, i10, activityM20961b.getWindowManager().getDefaultDisplay().getWidth(), activityM20961b.getWindowManager().getDefaultDisplay().getHeight() - i10);
        this.f34959d.setBackgroundColor(color);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a */
    public void m38498a(int i10, int i11, int i12) {
        if (i12 == 1) {
            if (m38500b() != null) {
                m38500b().m38507a(this.f34964i, this.f34966k, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_LAYER);
                return;
            }
            return;
        }
        if (i12 == 2) {
            C7317d.f34949d = false;
        } else if (i12 == 3) {
            C7317d.f34950e = false;
        }
        int i13 = i10 * i11;
        int[] iArr = new int[i13];
        int[] iArr2 = new int[i13];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        GLES20.glReadPixels(0, 0, i10, i11, 6408, 5121, intBufferWrap);
        for (int i14 = 0; i14 < i11; i14++) {
            for (int i15 = 0; i15 < i10; i15++) {
                int i16 = iArr[(i14 * i10) + i15];
                iArr2[(((i11 - i14) - 1) * i10) + i15] = (i16 & (-16711936)) | ((i16 << 16) & 16711680) | ((i16 >> 16) & 255);
            }
        }
        Bitmap.Config config = Bitmap.Config.RGB_565;
        Bitmap.createBitmap(i10, i11, config).copyPixelsFromBuffer(intBufferWrap);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, i10, i11, config);
        if (i12 == 2) {
            this.f34962g = bitmapCreateBitmap;
        } else if (i12 == 3) {
            this.f34963h = bitmapCreateBitmap;
        }
        C7317d.f34951f++;
        this.f34966k.sendEmptyMessage(256);
    }

    /* JADX INFO: renamed from: c */
    public void m38501c() {
        m38506h();
        m38494r();
    }

    /* JADX INFO: renamed from: d */
    public void m38502d() throws Throwable {
        this.f34956a = C7317d.m38464a(this.f34956a, C7317d.m38478e(), C7317d.m38475c(), null);
        m38481a(m38489m());
        LogUtil.m37974e("drivingTool", "finish time is " + System.currentTimeMillis());
        this.f34969n = true;
        m38501c();
    }

    /* JADX INFO: renamed from: e */
    public boolean m38503e() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a == null) {
            return true;
        }
        C7315b.m38433n().m38441a(contextM20959a);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public void m38504f() {
        if (this.f34956a == null) {
            BNSettingManager.setRootScreenshotState(false);
            m38494r();
            C7315b.m38433n().m38443a(true);
        } else {
            C7317d.f34952g = System.currentTimeMillis();
            DialogC7323b dialogC7323bM38439a = C7315b.m38433n().m38439a(3);
            dialogC7323bM38439a.show();
            this.f34969n = false;
            dialogC7323bM38439a.setOnCancelListener(new d());
        }
    }

    /* JADX INFO: renamed from: g */
    public void m38505g() {
        if (f34955q == 1) {
            C4658d.m20926g().m20929a(1, new e(this));
        }
        int i10 = f34955q + 1;
        f34955q = i10;
        if (i10 == 4) {
            f34955q = 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m38506h() {
        View view = this.f34959d;
        if (view != null) {
            view.destroyDrawingCache();
            this.f34959d.setDrawingCacheEnabled(false);
        }
    }

    /* JADX INFO: renamed from: b */
    public g m38500b() {
        return this.f34965j;
    }

    /* JADX INFO: renamed from: a */
    public void m38497a(int i10) {
        DialogC7322a dialogC7322a = new DialogC7322a(C4665a.m20958c().m20961b());
        this.f34968m = dialogC7322a;
        dialogC7322a.show();
        this.f34968m.setOnDismissListener(new c());
        if (i10 == 0) {
            this.f34966k.sendEmptyMessage(BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED);
        } else if (i10 == 1) {
            this.f34966k.sendEmptyMessage(BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38481a(String str) throws Throwable {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(str);
            try {
                this.f34956a.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (Exception unused) {
                }
                Bitmap bitmap = this.f34956a;
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
            } catch (Exception unused2) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                Bitmap bitmap2 = this.f34956a;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                Bitmap bitmap3 = this.f34956a;
                if (bitmap3 != null && !bitmap3.isRecycled()) {
                    this.f34956a.recycle();
                    this.f34956a = null;
                    throw th;
                }
                throw th;
            }
        } catch (Exception unused5) {
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        this.f34956a.recycle();
        this.f34956a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m38496a() {
        f34955q = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m38499a(Bitmap bitmap) {
        if (BNSettingManager.isShowJavaLog()) {
            C7418c.m39119a().mo39126c(new f(this, "RGEnlargeRoadMapModel-savImg", null, bitmap), new C7420e(99, 0));
        }
    }
}
