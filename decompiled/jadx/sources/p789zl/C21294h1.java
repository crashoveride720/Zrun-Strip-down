package p789zl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15506h0;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p467lq.C15836a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: zl.h1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21294h1 {

    /* JADX INFO: renamed from: a */
    public static final C21294h1 f103123a = new C21294h1();

    /* JADX INFO: renamed from: a */
    public static void m99206a(final Bitmap bitmap, final InterfaceC16567l interfaceC16567l, View view, int i10) {
        if (i10 == 0) {
            f103123a.m99211f(view, bitmap, new InterfaceC16556a() { // from class: zl.f1
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C21294h1.m99207b(interfaceC16567l, bitmap);
                }
            });
            return;
        }
        C15836a.f84054a.m80962q("WindowSnapshot").mo80959n("PixelCopy(window) 失败：%d", Integer.valueOf(i10));
        bitmap.recycle();
        interfaceC16567l.invoke(null);
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m99207b(InterfaceC16567l interfaceC16567l, Bitmap bitmap) {
        interfaceC16567l.invoke(bitmap);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static void m99208c(SurfaceView surfaceView, Canvas canvas, Bitmap bitmap, C15506h0 c15506h0, InterfaceC16556a interfaceC16556a, int i10) {
        if (i10 == 0) {
            int[] iArr = new int[2];
            surfaceView.getLocationInWindow(iArr);
            canvas.drawBitmap(bitmap, iArr[0], iArr[1], (Paint) null);
        } else {
            C15836a.f84054a.m80962q("WindowSnapshot").mo80959n("PixelCopy(surface) 失败：%d", Integer.valueOf(i10));
        }
        bitmap.recycle();
        int i11 = c15506h0.f83332a - 1;
        c15506h0.f83332a = i11;
        if (i11 == 0) {
            interfaceC16556a.invoke();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m99209d(Window window, final InterfaceC16567l<? super Bitmap, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        final View decorView = window != null ? window.getDecorView() : null;
        int width = decorView != null ? decorView.getWidth() : 0;
        int height = decorView != null ? decorView.getHeight() : 0;
        if (window == null || width <= 0 || height <= 0) {
            interfaceC16567l.invoke(null);
            return;
        }
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        PixelCopy.request(window, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: zl.e1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i10) {
                C21294h1.m99206a(bitmapCreateBitmap, interfaceC16567l, decorView, i10);
            }
        }, new Handler(Looper.getMainLooper()));
    }

    /* JADX INFO: renamed from: e */
    public final void m99210e(View view, List<SurfaceView> list) {
        if (view instanceof SurfaceView) {
            list.add(view);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                m99210e(viewGroup.getChildAt(i10), list);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m99211f(View view, Bitmap bitmap, InterfaceC16556a<C20221e0> interfaceC16556a) {
        SurfaceHolder holder;
        Surface surface;
        ArrayList arrayList = new ArrayList();
        m99210e(view, arrayList);
        ArrayList<SurfaceView> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            SurfaceView surfaceView = (SurfaceView) obj;
            if (surfaceView.isShown() && surfaceView.getWidth() > 0 && surfaceView.getHeight() > 0 && (holder = surfaceView.getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid()) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            interfaceC16556a.invoke();
            return;
        }
        final Canvas canvas = new Canvas(bitmap);
        final C15506h0 c15506h0 = new C15506h0();
        c15506h0.f83332a = arrayList2.size();
        for (final SurfaceView surfaceView2 : arrayList2) {
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceView2.getWidth(), surfaceView2.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            final InterfaceC16556a<C20221e0> interfaceC16556a2 = interfaceC16556a;
            PixelCopy.request(surfaceView2, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: zl.g1
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i10) {
                    C21294h1.m99208c(surfaceView2, canvas, bitmapCreateBitmap, c15506h0, interfaceC16556a2, i10);
                }
            }, new Handler(Looper.getMainLooper()));
            interfaceC16556a = interfaceC16556a2;
        }
    }
}
