package am;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.request.target.AbstractC8233f;
import com.bumptech.glide.request.target.C8229b;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import dj.C13122h;
import fj.C13727e;
import fj.C13728f;
import p302e9.C13318i;
import p470m1.AbstractC15848c;
import p470m1.C15849d;
import p608ri.InterfaceC18148b;
import p677v8.C19241a0;
import p677v8.C19255k;
import vi.InterfaceC19520e;

/* JADX INFO: renamed from: am.a */
/* JADX INFO: loaded from: classes5.dex */
public class C0345a implements InterfaceC18148b {

    /* JADX INFO: renamed from: a */
    public static C0345a f1151a;

    /* JADX INFO: renamed from: am.a$a */
    public class a extends AbstractC8233f<Bitmap> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19520e f1152c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SubsamplingScaleImageView f1153d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f1154e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ImageView imageView, InterfaceC19520e interfaceC19520e, SubsamplingScaleImageView subsamplingScaleImageView, ImageView imageView2) {
            super(imageView);
            this.f1152c = interfaceC19520e;
            this.f1153d = subsamplingScaleImageView;
            this.f1154e = imageView2;
        }

        @Override // com.bumptech.glide.request.target.AbstractC8233f, com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
        public void onLoadFailed(Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f1152c.mo63335b();
        }

        @Override // com.bumptech.glide.request.target.AbstractC8233f, com.bumptech.glide.request.target.AbstractC8238k, com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
        public void onLoadStarted(Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f1152c.mo63334a();
        }

        @Override // com.bumptech.glide.request.target.AbstractC8233f
        public void setResource(Bitmap bitmap) {
            this.f1152c.mo63335b();
            if (bitmap != null) {
                boolean zM70523r = C13122h.m70523r(bitmap.getWidth(), bitmap.getHeight());
                this.f1153d.setVisibility(zM70523r ? 0 : 8);
                this.f1154e.setVisibility(zM70523r ? 0 : 8);
                if (!zM70523r) {
                    this.f1154e.setImageBitmap(bitmap);
                    return;
                }
                this.f1153d.setQuickScaleEnabled(true);
                this.f1153d.setZoomEnabled(true);
                this.f1153d.setPanEnabled(true);
                this.f1153d.setDoubleTapZoomDuration(100);
                this.f1153d.setMinimumScaleType(2);
                this.f1153d.setDoubleTapZoomDpi(2);
                this.f1153d.m63567D0(C13727e.m73109b(bitmap), new C13728f(LlmConfig.TEMPERATURE_MIN, new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN), 0));
            }
        }
    }

    /* JADX INFO: renamed from: am.a$b */
    public class b extends C8229b {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f1156c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ImageView f1157d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ImageView imageView, Context context, ImageView imageView2) {
            super(imageView);
            this.f1156c = context;
            this.f1157d = imageView2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.request.target.C8229b, com.bumptech.glide.request.target.AbstractC8233f
        public void setResource(Bitmap bitmap) {
            AbstractC15848c abstractC15848cM81081a = C15849d.m81081a(this.f1156c.getResources(), bitmap);
            abstractC15848cM81081a.m81078e(8.0f);
            this.f1157d.setImageDrawable(abstractC15848cM81081a);
        }
    }

    /* JADX INFO: renamed from: f */
    public static C0345a m1258f() {
        if (f1151a == null) {
            synchronized (C0345a.class) {
                try {
                    if (f1151a == null) {
                        f1151a = new C0345a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f1151a;
    }

    @Override // p608ri.InterfaceC18148b
    /* JADX INFO: renamed from: a */
    public void mo1259a(Context context, String str, ImageView imageView, SubsamplingScaleImageView subsamplingScaleImageView, InterfaceC19520e interfaceC19520e) {
        ComponentCallbacks2C8200b.m43549u(context).m43633b().m43612K0(str).m43603A0(new a(imageView, interfaceC19520e, subsamplingScaleImageView, imageView));
    }

    @Override // p608ri.InterfaceC18148b
    /* JADX INFO: renamed from: b */
    public void mo1260b(Context context, String str, ImageView imageView) {
        ComponentCallbacks2C8200b.m43549u(context).m43633b().m43612K0(str).m71602Y(180, 180).m71607c().m71618i0(0.5f).mo43621a(new C13318i().m71603Z(R.drawable.picture_image_placeholder)).m43603A0(new b(imageView, context, imageView));
    }

    @Override // p608ri.InterfaceC18148b
    /* JADX INFO: renamed from: c */
    public void mo1261c(Context context, String str, ImageView imageView) {
        ComponentCallbacks2C8200b.m43549u(context).m43646o(str).m43606D0(imageView);
    }

    @Override // p608ri.InterfaceC18148b
    /* JADX INFO: renamed from: d */
    public void mo1262d(Context context, String str, ImageView imageView) {
        ComponentCallbacks2C8200b.m43549u(context).m43646o(str).m71602Y(200, 200).m71607c().m43606D0(imageView);
    }

    @Override // p608ri.InterfaceC18148b
    /* JADX INFO: renamed from: e */
    public void mo1263e(Context context, String str, ImageView imageView) {
        ComponentCallbacks2C8200b.m43549u(context).m43633b().m43612K0(str).m71602Y(180, 180).m71618i0(0.5f).m71632p0(new C19255k(), new C19241a0(8)).m43606D0(imageView);
    }
}
