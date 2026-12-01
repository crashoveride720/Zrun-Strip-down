package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.C7292u;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7530d extends BNGLTextureView implements InterfaceC7544i {

    /* JADX INFO: renamed from: r */
    private String f36216r;

    /* JADX INFO: renamed from: s */
    public C7533g f36217s;

    /* JADX INFO: renamed from: t */
    private InterfaceC7544i.a f36218t;

    /* JADX INFO: renamed from: u */
    private final Handler f36219u;

    /* JADX INFO: renamed from: v */
    private boolean f36220v;

    /* JADX INFO: renamed from: w */
    private boolean f36221w;

    /* JADX INFO: renamed from: x */
    public final Runnable f36222x;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7530d.this.f36220v) {
                C7530d.this.m39826e();
                C7530d.this.f36219u.removeCallbacks(C7530d.this.f36222x);
                C7530d.this.f36219u.postDelayed(C7530d.this.f36222x, (long) (1000.0d / ((double) C5044f.m23195c().f24119c.f24306n0)));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.d$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7530d.this.f36219u.removeCallbacks(C7530d.this.f36222x);
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.d$c */
    public class c extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f36225a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f36226b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ float f36227c;

        public c(int i10, int i11, float f10) {
            this.f36225a = i10;
            this.f36226b = i11;
            this.f36227c = f10;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, this.f36225a, this.f36226b, this.f36227c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:16:0x0079 A[Catch: IllegalArgumentException -> 0x0076, TRY_LEAVE, TryCatch #1 {IllegalArgumentException -> 0x0076, blocks: (B:12:0x005d, B:14:0x0063, B:16:0x0079), top: B:30:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:18:0x008a  */
    /* JADX WARN: Code duplicated, block: B:20:0x009b A[Catch: IllegalArgumentException -> 0x00a1, TRY_LEAVE, TryCatch #0 {IllegalArgumentException -> 0x00a1, blocks: (B:9:0x0044, B:19:0x0097, B:20:0x009b), top: B:27:0x0044 }] */
    public C7530d(Context context) {
        super(context);
        C7530d c7530d = this;
        c7530d.f36216r = "CommonWindowLife-TextureView";
        c7530d.f36219u = C7531e.m39951d().m38199a();
        c7530d.f36221w = true;
        c7530d.f36222x = c7530d.new a();
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(c7530d.f36216r, "Constructor: --> ");
        }
        boolean z10 = C5044f.m23195c().f24145p.f24418e;
        c7530d.f36221w = z10;
        if (z10) {
            c7530d.setEGLContextFactory(new C7529c());
        }
        c7530d.setEGLContextClientVersion(2);
        try {
            if (C5044f.m23195c().f24147q.f24231g) {
                try {
                    if (C7292u.m38307a(8, 8, 8, 8, 24, 0, 1, 4)) {
                        c7530d.m39818a(8, 8, 8, 8, 24, 0, 1, 4);
                        c7530d = this;
                    } else if (C7292u.m38306a(8, 8, 8, 8, 24, 0)) {
                        c7530d = this;
                        c7530d.m39817a(8, 8, 8, 8, 24, 0);
                    } else {
                        c7530d = this;
                        c7530d.setEGLConfigChooser(true);
                    }
                } catch (IllegalArgumentException unused) {
                    c7530d = this;
                    c7530d.setEGLConfigChooser(true);
                }
            } else if (C7292u.m38306a(8, 8, 8, 8, 24, 0)) {
                c7530d = this;
                c7530d.m39817a(8, 8, 8, 8, 24, 0);
            } else {
                c7530d = this;
                c7530d.setEGLConfigChooser(true);
            }
        } catch (IllegalArgumentException unused2) {
        }
        c7530d.m39949k();
    }

    /* JADX INFO: renamed from: a */
    private void m39945a(ViewOutlineProvider viewOutlineProvider) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "showMapViewRoundCorner: ");
        }
        if (viewOutlineProvider == null) {
            m39948j();
        } else {
            setOutlineProvider(viewOutlineProvider);
            setClipToOutline(true);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m39948j() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "hideMapViewRoundCorner: ");
        }
        if (getOutlineProvider() != null) {
            setOutlineProvider(null);
            setClipToOutline(false);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m39949k() {
        C7533g c7533g = new C7533g();
        this.f36217s = c7533g;
        setRenderer(c7533g);
        this.f36220v = C5044f.m23195c().f24119c.f24304m0;
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "dirtyMode: --> " + this.f36220v);
        }
        if (this.f36220v) {
            setRenderMode(0);
        } else {
            setRenderMode(1);
        }
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public void awakeDrawWaitEvent() {
        C7533g c7533g = this.f36217s;
        if (c7533g != null) {
            c7533g.m39953a();
        }
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: b */
    public void mo39823b(SurfaceTexture surfaceTexture) {
        C7533g c7533g;
        super.mo39823b(surfaceTexture);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "surfaceDestroyed: --> ");
        }
        if (this.f36221w || (c7533g = this.f36217s) == null) {
            return;
        }
        c7533g.m39955b();
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: c */
    public void mo39824c() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "onResume: --> ");
        }
        awakeDrawWaitEvent();
        super.mo39824c();
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    public String getName() {
        return "Enlarge";
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public Bitmap getWindowBitmap() {
        return getBitmap();
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView, android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "onAttachedToWindow: --> ");
        }
        if (this.f36220v) {
            this.f36219u.removeCallbacks(this.f36222x);
            this.f36219u.post(this.f36222x);
        }
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView, android.view.View
    public void onDetachedFromWindow() {
        awakeDrawWaitEvent();
        super.onDetachedFromWindow();
        if (this.f36220v) {
            this.f36219u.post(new b());
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "onDetachedFromWindow: --> ");
        }
        InterfaceC7544i.a aVar = this.f36218t;
        if (aVar != null) {
            aVar.mo36049a(this);
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "onVisibilityChanged" + i10);
        }
        if (i10 == 0) {
            mo39824c();
        } else {
            mo39822b();
        }
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public void setDetachWindowListener(InterfaceC7544i.a aVar) {
        this.f36218t = aVar;
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: a */
    public void mo39820a(SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        awakeDrawWaitEvent();
        super.mo39820a(surfaceTexture, i10, i11, i12);
    }

    /* JADX INFO: renamed from: a */
    public void m39950a(float f10, int i10, int i11) {
        m39945a(new c(i10, i11, f10));
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: b */
    public void mo39822b() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f36216r, "onPause: --> ");
        }
        awakeDrawWaitEvent();
        super.mo39822b();
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: a */
    public boolean mo39821a() {
        return EnumC7268i.MAP.m38120d();
    }
}
