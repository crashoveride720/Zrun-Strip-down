package com.baidu.navisdk.debug;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.drivertool.C7318e;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.IntBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.debug.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4658d {

    /* JADX INFO: renamed from: l */
    private static volatile C4658d f22218l = null;

    /* JADX INFO: renamed from: m */
    private static boolean f22219m = false;

    /* JADX INFO: renamed from: n */
    private static boolean f22220n = false;

    /* JADX INFO: renamed from: o */
    private static final Object f22221o = new Object();

    /* JADX INFO: renamed from: p */
    private static final Object f22222p = new Object();

    /* JADX INFO: renamed from: q */
    private static final Object f22223q = new Object();

    /* JADX INFO: renamed from: h */
    private AbstractC7421f<h, String> f22231h;

    /* JADX INFO: renamed from: i */
    private h f22232i;

    /* JADX INFO: renamed from: a */
    public int f22224a = 0;

    /* JADX INFO: renamed from: b */
    public Bitmap f22225b = null;

    /* JADX INFO: renamed from: c */
    public Bitmap f22226c = null;

    /* JADX INFO: renamed from: d */
    public Bitmap f22227d = null;

    /* JADX INFO: renamed from: e */
    private boolean f22228e = false;

    /* JADX INFO: renamed from: f */
    public String f22229f = C7285q0.m38240j().m38245b() + "/ImageCache/naving/capture.png";

    /* JADX INFO: renamed from: g */
    public String f22230g = C7285q0.m38240j().m38245b() + "/ImageCache/naving/capture_result.png";

    /* JADX INFO: renamed from: j */
    public Handler f22233j = new d(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    private final AbstractHandlerC7427b f22234k = new e("UgcHttpsU");

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.d$a */
    public class a extends AbstractC7421f<h, String> {
        public a(String str, h hVar) {
            super(str, hVar);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() throws Throwable {
            C4658d.this.f22231h = null;
            C4658d.this.m20925f(getInData());
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.d$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ h f22236a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Bitmap f22237b;

        public b(h hVar, Bitmap bitmap) {
            this.f22236a = hVar;
            this.f22237b = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = this.f22236a.f22242a;
            if (gVar != null) {
                gVar.mo20933a(C4658d.this.f22230g, this.f22237b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.d$c */
    public class c extends AbstractC7421f<h, String> {
        public c(String str, h hVar) {
            super(str, hVar);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() throws Throwable {
            C4658d.this.f22231h = null;
            C4658d.this.m20927g(getInData());
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.d$d */
    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNScreentShotUtils", "handleMessage type:" + message.what);
            }
            if (message.what == 261) {
                Object obj = message.obj;
                C4658d c4658d = C4658d.this;
                if (obj == null) {
                    c4658d.f22225b = null;
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "大屏截图失败");
                } else {
                    c4658d.f22225b = (Bitmap) obj;
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "大屏截图成功");
                }
                synchronized (C4658d.f22221o) {
                    C4658d.f22221o.notifyAll();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.d$e */
    public class e extends AbstractHandlerC7427b {
        public e(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4616);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNScreentShotUtils", "mMsgHandler:" + message.what);
            }
            if (message.what == 4616) {
                try {
                    Bundle bundle = new Bundle();
                    BNMapController.getInstance().getScreenShotImage(bundle);
                    int i10 = bundle.getInt("unImageWidth");
                    int i11 = bundle.getInt("unImageHeight");
                    C4658d.this.f22225b = Bitmap.createBitmap(bundle.getIntArray("pbtImageData"), i10, i11, Bitmap.Config.ARGB_8888);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                synchronized (C4658d.f22221o) {
                    try {
                        C4658d.f22221o.notifyAll();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.d$f */
    public interface f {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.d$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        void mo20933a(String str, Bitmap bitmap);
    }

    private C4658d() {
    }

    /* JADX INFO: renamed from: b */
    private void m20913b(h hVar) {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a == null) {
            return;
        }
        boolean z10 = false;
        hVar.f22245d = contextM20959a.getResources().getConfiguration().orientation == 2;
        InterfaceC4733n interfaceC4733nM38000n = C7255b0.m38000n();
        if (interfaceC4733nM38000n != null && interfaceC4733nM38000n.mo21349e()) {
            z10 = true;
        }
        hVar.f22249h = z10;
    }

    /* JADX INFO: renamed from: c */
    private Bitmap m20917c(h hVar) {
        Bitmap bitmapCreateBitmap;
        Canvas canvas;
        ArrayList<Rect> arrayList;
        int size;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNScreentShotUtils", "mergeBitmap state is " + this.f22224a + "isCross is " + hVar.f22245d);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (this.f22225b == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNScreentShotUtils", "mergeBitmap mMapRenderBitmap is null");
            }
            this.f22225b = BitmapFactory.decodeFile(this.f22229f);
        }
        arrayList2.add(new BitmapDrawable(this.f22225b));
        arrayList3.add(new Rect(0, 0, 0, 0));
        ArrayList<Bitmap> arrayList4 = hVar.f22243b;
        if (arrayList4 != null && !arrayList4.isEmpty() && (arrayList = hVar.f22244c) != null && !arrayList.isEmpty() && (size = hVar.f22243b.size()) == hVar.f22244c.size()) {
            for (int i10 = 0; i10 < size; i10++) {
                Bitmap bitmap = hVar.f22243b.get(i10);
                if (bitmap != null && !bitmap.isRecycled()) {
                    arrayList2.add(new BitmapDrawable(bitmap));
                    arrayList3.add(hVar.f22244c.get(i10));
                }
            }
        }
        if (this.f22226c != null) {
            arrayList2.add(new BitmapDrawable(this.f22226c));
            arrayList3.add(new Rect(0, 0, m20912b(hVar.f22245d), m20904a(hVar.f22245d)));
        } else if (this.f22227d != null) {
            arrayList2.add(new BitmapDrawable(this.f22227d));
            arrayList3.add(new Rect(m20916c(hVar.f22245d), m20905a(hVar.f22249h, hVar.f22245d), ScreenUtil.getInstance().dip2px(8), m20919d(hVar.f22249h)));
        }
        if (arrayList2.isEmpty() || arrayList3.isEmpty()) {
            return null;
        }
        int size2 = arrayList2.size();
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) arrayList2.toArray(new Drawable[size2]));
        for (int i11 = 0; i11 < size2; i11++) {
            Rect rect = (Rect) arrayList3.get(i11);
            layerDrawable.setLayerInset(i11, rect.left, rect.top, rect.right, rect.bottom);
        }
        if (hVar.f22245d) {
            bitmapCreateBitmap = Bitmap.createBitmap(ScreenUtil.getInstance().getHeightPixels(), ScreenUtil.getInstance().getWidthPixels(), Bitmap.Config.ARGB_8888);
            canvas = new Canvas(bitmapCreateBitmap);
            layerDrawable.setBounds(0, 0, ScreenUtil.getInstance().getHeightPixels(), ScreenUtil.getInstance().getWidthPixels());
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels(), Bitmap.Config.ARGB_8888);
            canvas = new Canvas(bitmapCreateBitmap);
            layerDrawable.setBounds(0, 0, ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels());
        }
        layerDrawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: d */
    private Bitmap m20921d(h hVar) {
        Bitmap bitmapCreateBitmap;
        Canvas canvas;
        ArrayList<Rect> arrayList;
        int size;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNScreentShotUtils", "mergeBitmap state is " + this.f22224a + "isCross is " + hVar.f22245d);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (this.f22225b == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNScreentShotUtils", "mergeBitmap mMapRenderBitmap is null");
            }
            this.f22225b = BitmapFactory.decodeFile(this.f22229f);
        }
        arrayList2.add(new BitmapDrawable(this.f22225b));
        arrayList3.add(new Rect(0, 0, 0, 0));
        if (this.f22226c != null) {
            arrayList2.add(new BitmapDrawable(this.f22226c));
            arrayList3.add(new Rect(0, 0, m20912b(hVar.f22245d), m20904a(hVar.f22245d)));
        } else if (this.f22227d != null) {
            arrayList2.add(new BitmapDrawable(this.f22227d));
            arrayList3.add(new Rect(m20916c(hVar.f22245d), m20905a(hVar.f22249h, hVar.f22245d), ScreenUtil.getInstance().dip2px(8), m20919d(hVar.f22249h)));
        }
        ArrayList<Bitmap> arrayList4 = hVar.f22243b;
        if (arrayList4 != null && !arrayList4.isEmpty() && (arrayList = hVar.f22244c) != null && !arrayList.isEmpty() && (size = hVar.f22243b.size()) == hVar.f22244c.size()) {
            for (int i10 = 0; i10 < size; i10++) {
                Bitmap bitmap = hVar.f22243b.get(i10);
                if (bitmap != null && !bitmap.isRecycled()) {
                    arrayList2.add(new BitmapDrawable(bitmap));
                    arrayList3.add(hVar.f22244c.get(i10));
                }
            }
        }
        if (arrayList2.isEmpty() || arrayList3.isEmpty()) {
            return null;
        }
        int size2 = arrayList2.size();
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) arrayList2.toArray(new Drawable[size2]));
        for (int i11 = 0; i11 < size2; i11++) {
            Rect rect = (Rect) arrayList3.get(i11);
            layerDrawable.setLayerInset(i11, rect.left, rect.top, rect.right, rect.bottom);
        }
        if (hVar.f22245d) {
            bitmapCreateBitmap = Bitmap.createBitmap(ScreenUtil.getInstance().getHeightPixels(), ScreenUtil.getInstance().getWidthPixels(), Bitmap.Config.ARGB_8888);
            canvas = new Canvas(bitmapCreateBitmap);
            layerDrawable.setBounds(0, 0, ScreenUtil.getInstance().getHeightPixels(), ScreenUtil.getInstance().getWidthPixels());
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels(), Bitmap.Config.ARGB_8888);
            canvas = new Canvas(bitmapCreateBitmap);
            layerDrawable.setBounds(0, 0, ScreenUtil.getInstance().getWidthPixels(), ScreenUtil.getInstance().getHeightPixels());
        }
        layerDrawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: e */
    private void m20922e() {
        LogUtil.m37974e("BNScreentShotUtils", "start captureSwitchMapSurfaceView");
        f22220n = true;
        if (!m20918c()) {
            f22220n = false;
            LogUtil.m37974e("BNScreentShotUtils", "start captureSwitchMapSurfaceView return");
            return;
        }
        Object obj = f22222p;
        synchronized (obj) {
            try {
                obj.wait(1000L);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        f22220n = false;
        StringBuilder sb2 = new StringBuilder("mSwitchBitmap is null:");
        sb2.append(this.f22227d == null);
        LogUtil.m37974e("BNScreentShotUtils", sb2.toString());
    }

    /* JADX INFO: renamed from: f */
    private void m20924f() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNScreentShotUtils", "start catpureCommonSurfaceView");
        }
        f22219m = true;
        if (!m20915b()) {
            f22219m = false;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNScreentShotUtils", "start catpureCommonSurfaceView return");
                return;
            }
            return;
        }
        Object obj = f22223q;
        synchronized (obj) {
            try {
                obj.wait(1000L);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        f22219m = false;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("mCommonBitmap is null:");
            sb2.append(this.f22226c == null);
            LogUtil.m37974e("BNScreentShotUtils", sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m20927g(h hVar) throws Throwable {
        Activity activityM20961b;
        int i10 = hVar.f22246e;
        if (i10 == 0) {
            activityM20961b = C4665a.m20958c().m20961b();
        } else if (i10 != 1) {
            activityM20961b = null;
        } else {
            if (hVar.f22248g) {
                m20922e();
            }
            if (hVar.f22247f) {
                m20924f();
            }
            activityM20961b = C7255b0.m37996j();
        }
        m20909a(activityM20961b, hVar.f22245d);
        if (this.f22228e) {
            return;
        }
        m20911a(C7318e.m38487k(), m20921d(hVar));
        m20923e(hVar);
    }

    /* JADX INFO: renamed from: a */
    public void m20932a(ArrayList<View> arrayList, int i10, g gVar) {
        int widthPixels;
        int heightPixels;
        Bitmap bitmapM20906a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNScreentShotUtils", "screenShot: " + arrayList);
        }
        m20931a(this.f22232i);
        h hVar = new h();
        this.f22232i = hVar;
        this.f22228e = false;
        hVar.f22242a = gVar;
        hVar.f22246e = i10;
        m20913b(hVar);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            if (hVar.f22245d) {
                widthPixels = ScreenUtil.getInstance().getHeightPixels();
                heightPixels = ScreenUtil.getInstance().getWidthPixels();
            } else {
                widthPixels = ScreenUtil.getInstance().getWidthPixels();
                heightPixels = ScreenUtil.getInstance().getHeightPixels();
            }
            hVar.f22243b = new ArrayList<>(size);
            hVar.f22244c = new ArrayList<>(size);
            for (int i11 = 0; i11 < size; i11++) {
                View view = arrayList.get(i11);
                if (view != null && (bitmapM20906a = m20906a(view)) != null && !bitmapM20906a.isRecycled()) {
                    hVar.f22243b.add(bitmapM20906a);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int i12 = iArr[0];
                    hVar.f22244c.add(new Rect(i12, iArr[1], (widthPixels - i12) - bitmapM20906a.getWidth(), (heightPixels - iArr[1]) - bitmapM20906a.getHeight()));
                }
            }
        }
        this.f22231h = new a("mergeTask", hVar);
        C7418c.m39119a().mo39126c(this.f22231h, new C7420e(200, 0));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.d$h */
    public static class h {

        /* JADX INFO: renamed from: a */
        public g f22242a = null;

        /* JADX INFO: renamed from: b */
        public ArrayList<Bitmap> f22243b = null;

        /* JADX INFO: renamed from: c */
        public ArrayList<Rect> f22244c = null;

        /* JADX INFO: renamed from: d */
        public boolean f22245d = false;

        /* JADX INFO: renamed from: e */
        public int f22246e = -1;

        /* JADX INFO: renamed from: f */
        public boolean f22247f = false;

        /* JADX INFO: renamed from: g */
        public boolean f22248g = false;

        /* JADX INFO: renamed from: h */
        private boolean f22249h = false;

        /* JADX INFO: renamed from: a */
        public void m20936a() {
            ArrayList<Bitmap> arrayList = this.f22243b;
            if (arrayList == null || arrayList.isEmpty() || !C4823k.f22765a) {
                return;
            }
            for (Bitmap bitmap : this.f22243b) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20915b() {
        InterfaceC4733n interfaceC4733nM38000n;
        return f22219m && (interfaceC4733nM38000n = C7255b0.m38000n()) != null && interfaceC4733nM38000n.mo21347c();
    }

    /* JADX INFO: renamed from: b */
    private int m20912b(boolean z10) {
        if (z10) {
            return ScreenUtil.getInstance().getHeightPixels() / 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public static C4658d m20926g() {
        if (f22218l == null) {
            synchronized (C4658d.class) {
                f22218l = new C4658d();
            }
        }
        return f22218l;
    }

    /* JADX INFO: renamed from: e */
    private void m20923e(h hVar) {
        Bitmap bitmap = this.f22225b;
        if (bitmap != null && !bitmap.isRecycled() && C4823k.f22765a) {
            this.f22225b.recycle();
        }
        this.f22225b = null;
        Bitmap bitmap2 = this.f22226c;
        if (bitmap2 != null && !bitmap2.isRecycled() && C4823k.f22765a) {
            this.f22226c.recycle();
        }
        this.f22226c = null;
        Bitmap bitmap3 = this.f22227d;
        if (bitmap3 != null && !bitmap3.isRecycled() && C4823k.f22765a) {
            this.f22227d.recycle();
        }
        this.f22227d = null;
        if (hVar != null) {
            hVar.m20936a();
        }
        this.f22232i = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m20925f(h hVar) throws Throwable {
        Activity activityM20961b;
        int i10 = hVar.f22246e;
        if (i10 == 0) {
            activityM20961b = C4665a.m20958c().m20961b();
        } else if (i10 != 1) {
            activityM20961b = null;
        } else {
            if (hVar.f22248g) {
                m20922e();
            }
            if (hVar.f22247f) {
                m20924f();
            }
            activityM20961b = C7255b0.m37996j();
        }
        m20909a(activityM20961b, hVar.f22245d);
        if (this.f22228e) {
            return;
        }
        Bitmap bitmapM20917c = m20917c(hVar);
        m20911a(this.f22230g, bitmapM20917c);
        this.f22233j.post(new b(hVar, bitmapM20917c));
        m20923e(hVar);
    }

    /* JADX INFO: renamed from: a */
    public void m20930a(f fVar) {
    }

    /* JADX INFO: renamed from: a */
    public void m20929a(int i10, g gVar) {
        m20931a(this.f22232i);
        h hVar = new h();
        hVar.f22247f = true;
        hVar.f22248g = true;
        this.f22232i = hVar;
        this.f22228e = false;
        hVar.f22246e = i10;
        hVar.f22242a = gVar;
        m20913b(hVar);
        hVar.f22243b = new ArrayList<>(1);
        hVar.f22244c = new ArrayList<>(1);
        Bitmap bitmapM20920d = m20920d();
        if (bitmapM20920d == null) {
            if (gVar != null) {
                gVar.mo20933a(null, null);
            }
        } else {
            hVar.f22243b.add(bitmapM20920d);
            hVar.f22244c.add(new Rect(0, 0, 0, 0));
            this.f22231h = new c("mergeTask", hVar);
            C7418c.m39119a().mo39126c(this.f22231h, new C7420e(200, 0));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20909a(Activity activity, boolean z10) {
        int widthPixels;
        int heightPixels;
        int statusBarHeight;
        LogUtil.m37974e("BNScreentShotUtils", "captureMapSurface start");
        C7439b.m39156a(this.f22234k);
        ScreenUtil screenUtil = ScreenUtil.getInstance();
        if (z10) {
            widthPixels = screenUtil.getHeightPixels();
            heightPixels = screenUtil.getWidthPixels();
            statusBarHeight = screenUtil.getStatusBarHeight(activity);
        } else {
            widthPixels = screenUtil.getWidthPixels();
            heightPixels = screenUtil.getHeightPixels();
            statusBarHeight = screenUtil.getStatusBarHeight(activity);
        }
        if (BNMapController.getInstance().setScreenShotParam(4, widthPixels, heightPixels - statusBarHeight, 0L, 0L, 0)) {
            Object obj = f22221o;
            synchronized (obj) {
                try {
                    obj.wait(2000L);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        C7439b.m39159b(this.f22234k);
        LogUtil.m37974e("BNScreentShotUtils", "captureMapSurface end");
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m20906a(View view) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNScreentShotUtils", "captureClientView: " + view);
        }
        if (view == null) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            return null;
        }
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache(), 0, 0, width, height);
        view.destroyDrawingCache();
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a */
    public void m20928a(int i10, int i11, int i12) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNScreentShotUtils", "onCaptureSurfaceView");
        }
        if (i12 == 1) {
            f22219m = false;
        } else if (i12 == 2) {
            f22220n = false;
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
        if (i12 == 1) {
            this.f22226c = bitmapCreateBitmap;
            Object obj = f22223q;
            synchronized (obj) {
                try {
                    obj.notifyAll();
                } catch (Exception unused) {
                }
            }
        } else if (i12 == 2) {
            this.f22227d = bitmapCreateBitmap;
            Object obj2 = f22222p;
            synchronized (obj2) {
                try {
                    obj2.notifyAll();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        LogUtil.m37974e("BNScreentShotUtils", "onCaptureSurfaceView end");
    }

    /* JADX INFO: renamed from: a */
    private int m20904a(boolean z10) {
        if (z10) {
            return 0;
        }
        return ScreenUtil.getInstance().getHeightPixels() / 2;
    }

    /* JADX INFO: renamed from: a */
    private int m20905a(boolean z10, boolean z11) {
        int heightPixels;
        int iDip2px;
        int i10 = z10 ? UMErrorCode.E_UM_BE_NOT_MAINPROCESS : 75;
        if (z11) {
            heightPixels = ScreenUtil.getInstance().getWidthPixels();
            iDip2px = ScreenUtil.getInstance().dip2px(i10 + 96);
        } else {
            heightPixels = ScreenUtil.getInstance().getHeightPixels();
            iDip2px = ScreenUtil.getInstance().dip2px(i10 + 96);
        }
        return heightPixels - iDip2px;
    }

    /* JADX INFO: renamed from: a */
    public void m20931a(h hVar) {
        if (hVar == null) {
            return;
        }
        this.f22228e = true;
        hVar.f22242a = null;
        if (this.f22231h != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f22231h, true);
            this.f22231h = null;
        }
        Object obj = f22221o;
        synchronized (obj) {
            try {
                obj.notifyAll();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        Object obj2 = f22223q;
        synchronized (obj2) {
            try {
                obj2.notifyAll();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        Object obj3 = f22222p;
        synchronized (obj3) {
            try {
                obj3.notifyAll();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        AbstractHandlerC7427b abstractHandlerC7427b = this.f22234k;
        if (abstractHandlerC7427b != null) {
            abstractHandlerC7427b.removeCallbacksAndMessages(null);
            C7439b.m39159b(this.f22234k);
        }
        Handler handler = this.f22233j;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        m20923e(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private void m20911a(String str, Bitmap bitmap) throws Throwable {
        Exception e10;
        Throwable th2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNScreentShotUtils", "savePicture : " + str);
        }
        if (bitmap == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream2);
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } catch (Exception e12) {
                e10 = e12;
                fileOutputStream = fileOutputStream2;
                try {
                    e10.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    th = th2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            throw th;
                        } catch (Exception e14) {
                            e14.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th2 = th4;
                fileOutputStream = fileOutputStream2;
                th = th2;
                if (fileOutputStream != null) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    throw th;
                }
                throw th;
            }
        } catch (Exception e15) {
            e10 = e15;
        } catch (Throwable th5) {
            th = th5;
            if (fileOutputStream != null) {
                fileOutputStream.flush();
                fileOutputStream.close();
                throw th;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m20918c() {
        InterfaceC4733n interfaceC4733nM38000n;
        return f22220n && (interfaceC4733nM38000n = C7255b0.m38000n()) != null && interfaceC4733nM38000n.mo21344a();
    }

    /* JADX INFO: renamed from: d */
    private Bitmap m20920d() {
        int width;
        int height;
        int i10;
        Activity activityM20961b = C4665a.m20958c().m20961b();
        Bitmap bitmapCreateBitmap = null;
        if (activityM20961b == null) {
            return null;
        }
        View decorView = activityM20961b.getWindow().getDecorView();
        int color = ((ColorDrawable) decorView.getBackground()).getColor();
        LogUtil.m37974e("BNScreentShotUtils", "colorid is, alph " + color);
        decorView.setBackgroundColor(0);
        decorView.setDrawingCacheEnabled(true);
        decorView.buildDrawingCache();
        Bitmap drawingCache = decorView.getDrawingCache();
        if (drawingCache != null) {
            width = drawingCache.getWidth();
            height = drawingCache.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNScreentShotUtils", "captrueClientView: " + width + SystemInfoUtil.COLON + height);
        }
        if (width != 0 && height != 0) {
            Rect rect = new Rect();
            decorView.getWindowVisibleDisplayFrame(rect);
            int i11 = rect.top;
            int width2 = activityM20961b.getWindowManager().getDefaultDisplay().getWidth();
            int height2 = activityM20961b.getWindowManager().getDefaultDisplay().getHeight();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNScreentShotUtils", "captrueClientView getDefaultDisplay: " + width2 + ",height: " + height2 + ",statusHeight: " + i11);
            }
            int iMin = Math.min(height, height2);
            int iMin2 = Math.min(width, width2);
            if (iMin2 > 0 && (i10 = iMin - i11) > 0) {
                bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, 0, i11, iMin2, i10);
            } else if (enumC7268i.m38117c()) {
                enumC7268i.m38115c("captrueClientView width or height < 0");
            }
            decorView.setBackgroundColor(color);
            decorView.destroyDrawingCache();
            decorView.setDrawingCacheEnabled(false);
            return bitmapCreateBitmap;
        }
        decorView.setBackgroundColor(color);
        decorView.destroyDrawingCache();
        decorView.setDrawingCacheEnabled(false);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38108a("bitmapWidth: " + width + ",bitmapHeight: " + height, new Throwable());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private int m20916c(boolean z10) {
        int widthPixels;
        int iDip2px;
        if (z10) {
            widthPixels = ScreenUtil.getInstance().getHeightPixels();
            iDip2px = ScreenUtil.getInstance().dip2px(96);
        } else {
            widthPixels = ScreenUtil.getInstance().getWidthPixels();
            iDip2px = ScreenUtil.getInstance().dip2px(96);
        }
        return (widthPixels - iDip2px) - ScreenUtil.getInstance().dip2px(8);
    }

    /* JADX INFO: renamed from: d */
    private int m20919d(boolean z10) {
        if (z10) {
            return ScreenUtil.getInstance().dip2px(UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
        }
        return ScreenUtil.getInstance().dip2px(75);
    }
}
