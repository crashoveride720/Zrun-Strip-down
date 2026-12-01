package cn;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.uitls.StringUtils;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.C20238t;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: cn.g6 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2368g6 extends FrameLayout {

    /* JADX INFO: renamed from: n */
    public static final a f10756n = new a(null);

    /* JADX INFO: renamed from: a */
    public final List<C2381i2> f10757a;

    /* JADX INFO: renamed from: b */
    public C2381i2 f10758b;

    /* JADX INFO: renamed from: c */
    public float f10759c;

    /* JADX INFO: renamed from: d */
    public float f10760d;

    /* JADX INFO: renamed from: e */
    public float f10761e;

    /* JADX INFO: renamed from: f */
    public View f10762f;

    /* JADX INFO: renamed from: g */
    public float f10763g;

    /* JADX INFO: renamed from: h */
    public float f10764h;

    /* JADX INFO: renamed from: i */
    public float f10765i;

    /* JADX INFO: renamed from: j */
    public float f10766j;

    /* JADX INFO: renamed from: k */
    public float f10767k;

    /* JADX INFO: renamed from: l */
    public InterfaceC16556a<C20221e0> f10768l;

    /* JADX INFO: renamed from: m */
    public final List<Runnable> f10769m;

    /* JADX INFO: renamed from: cn.g6$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.StickerOverlayContainer$composeFinalImage$2", m71961f = "StickerOverlayContainer.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10770h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Bitmap f10771i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2368g6 f10772j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, C2368g6 c2368g6, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10771i = bitmap;
            this.f10772j = c2368g6;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f10771i, this.f10772j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Bitmap> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Canvas canvas;
            C2524c.m10689f();
            if (this.f10770h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f10771i.getWidth(), this.f10771i.getHeight(), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(1);
                Bitmap bitmap = this.f10771i;
                float f10 = LlmConfig.TEMPERATURE_MIN;
                canvas2.drawBitmap(bitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, paint);
                float f11 = this.f10772j.f10765i;
                C2368g6 c2368g6 = this.f10772j;
                float width = f11 > LlmConfig.TEMPERATURE_MIN ? c2368g6.f10765i : c2368g6.getWidth();
                float f12 = this.f10772j.f10766j;
                C2368g6 c2368g7 = this.f10772j;
                float height = f12 > LlmConfig.TEMPERATURE_MIN ? c2368g7.f10766j : c2368g7.getHeight();
                float f13 = this.f10772j.f10765i > LlmConfig.TEMPERATURE_MIN ? this.f10772j.f10763g : 0.0f;
                if (this.f10772j.f10766j > LlmConfig.TEMPERATURE_MIN) {
                    f10 = this.f10772j.f10764h;
                }
                float width2 = this.f10771i.getWidth() / width;
                float height2 = this.f10771i.getHeight() / height;
                Canvas canvas3 = canvas2;
                C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("合成图片: bg=" + this.f10771i.getWidth() + "x" + this.f10771i.getHeight() + ", base=" + width + "x" + height + ", offset=(" + f13 + ", " + f10 + "), scale=(" + width2 + ", " + height2 + ")", new Object[0]);
                Iterator it = this.f10772j.f10757a.iterator();
                while (it.hasNext()) {
                    C2381i2 c2381i2 = (C2381i2) it.next();
                    Drawable drawable = c2381i2.getDrawable();
                    if (drawable != null) {
                        C2381i2.c stickerTransform = c2381i2.getStickerTransform();
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap2.getClass();
                        Canvas canvas4 = new Canvas(bitmapCreateBitmap2);
                        drawable.setBounds(0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight());
                        drawable.draw(canvas4);
                        float fM10068c = stickerTransform.m10068c();
                        float fM10069d = stickerTransform.m10069d();
                        float f14 = (fM10068c - f13) * width2;
                        float f15 = (fM10069d - f10) * height2;
                        float width3 = c2381i2.getWidth() * stickerTransform.m10066a() * width2;
                        float height3 = c2381i2.getHeight() * stickerTransform.m10067b() * height2;
                        C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("贴纸合成: 容器位置=(" + fM10068c + ", " + fM10069d + "), 最终位置=(" + f14 + ", " + f15 + "), 最终尺寸=" + width3 + "x" + height3, new Object[0]);
                        Matrix matrix = new Matrix();
                        matrix.postScale(width3 / ((float) bitmapCreateBitmap2.getWidth()), height3 / ((float) bitmapCreateBitmap2.getHeight()));
                        matrix.postTranslate(f14, f15);
                        canvas = canvas3;
                        canvas.drawBitmap(bitmapCreateBitmap2, matrix, paint);
                        bitmapCreateBitmap2.recycle();
                    } else {
                        canvas = canvas3;
                    }
                    canvas3 = canvas;
                    it = it;
                    f10 = f10;
                    f13 = f13;
                    width2 = width2;
                }
                C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("图片合成完成，贴纸数量: " + this.f10772j.f10757a.size(), new Object[0]);
                return bitmapCreateBitmap;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("StickerOverlayContainer").mo80955c(e10, "图片合成失败", new Object[0]);
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2368g6(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f10757a = new ArrayList();
        this.f10769m = new ArrayList();
        setClickable(true);
        setLongClickable(true);
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m9948a(C2368g6 c2368g6, C2381i2 c2381i2) {
        C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("长按1.5秒删除贴纸，剩余数量: " + (c2368g6.f10757a.size() - 1), new Object[0]);
        c2368g6.removeView(c2381i2);
        c2368g6.f10757a.remove(c2381i2);
        if (C15526s.m79938b(c2368g6.f10758b, c2381i2)) {
            c2368g6.f10758b = null;
        }
        InterfaceC16556a<C20221e0> interfaceC16556a = c2368g6.f10768l;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
        Context context = c2381i2.getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new Runnable() { // from class: cn.f6
                @Override // java.lang.Runnable
                public final void run() {
                    C2368g6.m9954g();
                }
            });
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static void m9949b(C2381i2 c2381i2) {
        c2381i2.m10063o();
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m9950c(C2368g6 c2368g6) {
        InterfaceC16556a<C20221e0> interfaceC16556a = c2368g6.f10768l;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static void m9951d(C2368g6 c2368g6, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        c2368g6.m9969v();
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m9952e(C2368g6 c2368g6, C2381i2 c2381i2) {
        c2368g6.m9968u(c2381i2);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f */
    public static void m9953f(C2368g6 c2368g6) {
        c2368g6.m9969v();
    }

    /* JADX INFO: renamed from: g */
    public static void m9954g() {
        PopTip.show(StringUtils.getString(R.string.badge_success_sticker_deleted)).iconSuccess();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m9955h(C2368g6 c2368g6, C2381i2 c2381i2, float f10, float f11) {
        return c2368g6.m9963p(c2381i2, f10, f11);
    }

    public final InterfaceC16556a<C20221e0> getOnStickersChanged() {
        return this.f10768l;
    }

    public final int getStickerCount() {
        return this.f10757a.size();
    }

    /* JADX INFO: renamed from: n */
    public final void m9961n(int i10) {
        try {
            Context context = getContext();
            context.getClass();
            final C2381i2 c2381i2 = new C2381i2(context, null, 0, 6, null);
            c2381i2.setImageResource(i10);
            c2381i2.setBoundaryChecker(new InterfaceC16571p() { // from class: cn.a6
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(C2368g6.m9955h(this.f10390a, c2381i2, ((Float) obj).floatValue(), ((Float) obj2).floatValue()));
                }
            });
            c2381i2.setOnStickerSelected(new InterfaceC16556a() { // from class: cn.b6
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2368g6.m9952e(this.f10580a, c2381i2);
                }
            });
            c2381i2.setOnStickerMoved(new InterfaceC16556a() { // from class: cn.c6
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2368g6.m9950c(this.f10712a);
                }
            });
            c2381i2.setOnLongPressDelete(new InterfaceC16556a() { // from class: cn.d6
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2368g6.m9948a(this.f10722a, c2381i2);
                }
            });
            int i11 = (int) (60 * getContext().getResources().getDisplayMetrics().density);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, i11);
            layoutParams.leftMargin = (int) (this.f10760d - (i11 / 2));
            layoutParams.topMargin = (int) (this.f10761e - (i11 / 2));
            addView(c2381i2, layoutParams);
            this.f10757a.add(c2381i2);
            Runnable runnable = new Runnable() { // from class: cn.e6
                @Override // java.lang.Runnable
                public final void run() {
                    C2368g6.m9949b(c2381i2);
                }
            };
            this.f10769m.add(runnable);
            c2381i2.post(runnable);
            m9968u(c2381i2);
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f10768l;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
            C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("添加贴纸成功: resourceId=" + i10 + ", 总数=" + this.f10757a.size(), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("StickerOverlayContainer").mo80955c(e10, "添加贴纸失败: resourceId=" + i10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m9962o(View view, float f10) {
        view.getClass();
        this.f10762f = view;
        this.f10767k = f10;
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: cn.y5
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                C2368g6.m9951d(this.f11869a, view2, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        Runnable runnable = new Runnable() { // from class: cn.z5
            @Override // java.lang.Runnable
            public final void run() {
                C2368g6.m9953f(this.f11878a);
            }
        };
        this.f10769m.add(runnable);
        post(runnable);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (m9969v()) {
            return;
        }
        m9970w(i10, i11);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m9963p(C2381i2 c2381i2, float f10, float f11) {
        if (this.f10759c <= LlmConfig.TEMPERATURE_MIN) {
            C15836a.f84054a.m80962q("StickerOverlayContainer").mo80959n("圆形半径未设置，允许所有位置", new Object[0]);
            return true;
        }
        C2381i2.c stickerTransform = c2381i2.getStickerTransform();
        float width = c2381i2.getWidth() * stickerTransform.m10066a();
        float height = c2381i2.getHeight() * stickerTransform.m10067b();
        float f12 = width / 2.0f;
        float f13 = height / 2.0f;
        float f14 = f10 - f12;
        float f15 = f10 + f12;
        float f16 = f11 - f13;
        float f17 = f11 + f13;
        C20238t.m95628a(Float.valueOf(f14), Float.valueOf(f16));
        C20238t.m95628a(Float.valueOf(f15), Float.valueOf(f16));
        C20238t.m95628a(Float.valueOf(f14), Float.valueOf(f17));
        C20238t.m95628a(Float.valueOf(f15), Float.valueOf(f17));
        float f18 = f10 - this.f10760d;
        float f19 = f11 - this.f10761e;
        float fSqrt = (float) Math.sqrt((f18 * f18) + (f19 * f19));
        float fSqrt2 = (float) Math.sqrt((f12 * f12) + (f13 * f13));
        boolean z10 = fSqrt + fSqrt2 <= this.f10759c + (getResources().getDisplayMetrics().density * 0.75f);
        C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("边界检测: center=(" + f10 + ", " + f11 + "), size=" + width + "x" + height + ", centerDist=" + fSqrt + ", rectCorner=" + fSqrt2 + ", radius=" + this.f10759c + ", result=" + z10, new Object[0]);
        return z10;
    }

    /* JADX INFO: renamed from: q */
    public final void m9964q() {
        Iterator<T> it = this.f10757a.iterator();
        while (it.hasNext()) {
            removeView((C2381i2) it.next());
        }
        this.f10757a.clear();
        this.f10758b = null;
        InterfaceC16556a<C20221e0> interfaceC16556a = this.f10768l;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
        C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("清除所有贴纸", new Object[0]);
    }

    /* JADX INFO: renamed from: r */
    public final void m9965r() {
        Iterator<T> it = this.f10769m.iterator();
        while (it.hasNext()) {
            removeCallbacks((Runnable) it.next());
        }
        this.f10769m.clear();
        if (this.f10762f != null) {
            this.f10762f = null;
        }
        C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("清除所有pending回调", new Object[0]);
    }

    /* JADX INFO: renamed from: s */
    public final Object m9966s(Bitmap bitmap, InterfaceC2014e<? super Bitmap> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97803a(), new b(bitmap, this, null), interfaceC2014e);
    }

    public final void setOnStickersChanged(InterfaceC16556a<C20221e0> interfaceC16556a) {
        this.f10768l = interfaceC16556a;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m9967t() {
        return !this.f10757a.isEmpty();
    }

    /* JADX INFO: renamed from: u */
    public final void m9968u(C2381i2 c2381i2) {
        C2381i2 c2381i3 = this.f10758b;
        if (c2381i3 != null) {
            c2381i3.setStickerSelected(false);
        }
        this.f10758b = c2381i2;
        c2381i2.setStickerSelected(true);
        C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("选中贴纸: " + this.f10757a.indexOf(c2381i2), new Object[0]);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m9969v() {
        View view = this.f10762f;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return false;
        }
        this.f10763g = view.getX();
        this.f10764h = view.getY();
        this.f10765i = view.getWidth();
        float height = view.getHeight();
        this.f10766j = height;
        float f10 = this.f10763g;
        float f11 = this.f10765i;
        this.f10760d = f10 + (f11 / 2.0f);
        this.f10761e = this.f10764h + (height / 2.0f);
        this.f10759c = (Math.min(f11, height) / 2.0f) + this.f10767k;
        C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("根据锚点更新圆形边界: center=(" + this.f10760d + ", " + this.f10761e + "), radius=" + this.f10759c + ", anchor=(" + this.f10763g + ", " + this.f10764h + ", " + this.f10765i + "x" + this.f10766j + ")", new Object[0]);
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m9970w(int i10, int i11) {
        this.f10760d = i10 / 2.0f;
        this.f10761e = i11 / 2.0f;
        this.f10759c = Math.min(i10, i11) / 2.0f;
        C15836a.f84054a.m80962q("StickerOverlayContainer").mo80953a("更新圆形边界: center=(" + this.f10760d + ", " + this.f10761e + "), radius=" + this.f10759c + ", 容器尺寸=" + i10 + "x" + i11, new Object[0]);
    }

    /* JADX INFO: renamed from: cn.g6$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ C2368g6(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
