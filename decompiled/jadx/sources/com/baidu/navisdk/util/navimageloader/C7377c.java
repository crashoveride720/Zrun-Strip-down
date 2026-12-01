package com.baidu.navisdk.util.navimageloader;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.baidu.navisdk.util.cache.C7250a;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7377c {

    /* JADX INFO: renamed from: g */
    private static volatile C7377c f35223g;

    /* JADX INFO: renamed from: h */
    public static HashMap<String, Bitmap> f35224h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    private static final String f35225i = C7285q0.m38240j().m38245b() + "/ImageCache/ugcurliview";

    /* JADX INFO: renamed from: a */
    private C7376b f35226a;

    /* JADX INFO: renamed from: b */
    private C7378d f35227b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7375a f35228c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7379e f35229d;

    /* JADX INFO: renamed from: e */
    public C7250a f35230e;

    /* JADX INFO: renamed from: f */
    private final Handler f35231f = new b(this, "IL");

    /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.c$b */
    public class b extends HandlerC7426a {
        public b(C7377c c7377c, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message == null) {
                return;
            }
            try {
                Map map = (Map) message.obj;
                String str = (String) map.get("key.url");
                ImageView imageView = (ImageView) map.get("key.imageview");
                Object obj = map.get("key.res");
                if (!(obj instanceof Bitmap)) {
                    if (obj instanceof Drawable) {
                        Drawable drawable = (Drawable) obj;
                        if (imageView != null) {
                            imageView.setImageDrawable(drawable);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Bitmap bitmap = (Bitmap) obj;
                if (imageView != null) {
                    if (imageView.getTag() == null) {
                        imageView.setImageDrawable(new BitmapDrawable(JarUtils.getResources(), bitmap));
                    } else if (imageView.getTag().equals(str)) {
                        imageView.setImageDrawable(new BitmapDrawable(JarUtils.getResources(), bitmap));
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private C7376b m38835c() {
        C7376b c7376b = this.f35226a;
        if (c7376b != null) {
            return c7376b;
        }
        C7376b c7376bM38831a = new C7376b.b().m38831a();
        this.f35226a = c7376bM38831a;
        return c7376bM38831a;
    }

    /* JADX INFO: renamed from: d */
    public static C7377c m38836d() {
        if (f35223g == null) {
            synchronized (C7377c.class) {
                try {
                    if (f35223g == null) {
                        f35223g = new C7377c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35223g;
    }

    /* JADX INFO: renamed from: e */
    private boolean m38837e() {
        return (this.f35227b == null || this.f35230e == null || f35224h == null) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    private void m38838f() {
        if (this.f35230e == null) {
            this.f35230e = new C7250a(f35225i, 50);
        }
        if (f35224h == null) {
            f35224h = new HashMap<>();
        }
        if (this.f35227b == null) {
            this.f35227b = new C7378d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38841a(String str, ImageView imageView, C7376b c7376b, InterfaceC7379e interfaceC7379e) {
        if (imageView == null) {
            return;
        }
        if (c7376b == null) {
            c7376b = m38835c();
        }
        C7376b c7376b2 = c7376b;
        if (interfaceC7379e == null) {
            interfaceC7379e = m38842b();
        }
        InterfaceC7379e interfaceC7379e2 = interfaceC7379e;
        if (!m38837e()) {
            m38838f();
        }
        if (TextUtils.isEmpty(str)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "displayImage uri is null, show failed icon");
            }
            if (interfaceC7379e2 != null) {
                interfaceC7379e2.mo34948a(str, imageView);
            }
            c7376b2.m38815a().mo38814a((String) null, c7376b2.m38816b(), imageView);
            if (interfaceC7379e2 != null) {
                interfaceC7379e2.mo34949a(str, imageView, null, 4);
                return;
            }
            return;
        }
        String strM37968b = this.f35230e.m37968b(str);
        Bitmap bitmapM38833a = m38833a(strM37968b);
        if (interfaceC7379e2 != null) {
            interfaceC7379e2.mo34948a(str, imageView);
        }
        if (bitmapM38833a != null && !bitmapM38833a.isRecycled()) {
            c7376b2.m38815a().mo38813a(str, bitmapM38833a, imageView);
            if (interfaceC7379e2 != null) {
                interfaceC7379e2.mo34949a(str, imageView, bitmapM38833a, 0);
                return;
            }
            return;
        }
        c7376b2.m38815a().mo38814a(str, c7376b2.m38817c(), imageView);
        C7378d.c cVar = new C7378d.c(strM37968b, this.f35230e.m37965a(str), str, imageView, c7376b2, interfaceC7379e2, this.f35230e);
        if (c7376b2.m38821g()) {
            cVar.f35247i = 3;
            cVar.run();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "displayImage 走同步逻辑");
                return;
            }
            return;
        }
        if (!this.f35227b.m38851a(str, cVar)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "displayImage 如果是正在下载的图片，那么并入等待队列并返回: ");
            }
            cVar.f35247i = 2;
        } else {
            cVar.f35247i = 3;
            this.f35227b.m38849a(cVar);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "displayImage engine.submit(displayTask)");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC7379e m38842b() {
        if (this.f35229d == null) {
            this.f35229d = new c(this);
        }
        return this.f35229d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.c$c */
    public class c implements InterfaceC7379e {
        public c(C7377c c7377c) {
        }

        @Override // com.baidu.navisdk.util.navimageloader.InterfaceC7379e
        /* JADX INFO: renamed from: a */
        public void mo34949a(String str, View view, Bitmap bitmap, int i10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "onLoadingComplete imageUri: " + str + ",from: " + i10);
            }
        }

        @Override // com.baidu.navisdk.util.navimageloader.InterfaceC7379e
        /* JADX INFO: renamed from: a */
        public void mo34948a(String str, View view) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "onLoadingStarted: " + str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.c$a */
    public class a implements InterfaceC7375a {
        public a() {
        }

        @Override // com.baidu.navisdk.util.navimageloader.InterfaceC7375a
        /* JADX INFO: renamed from: a */
        public void mo38813a(String str, Bitmap bitmap, ImageView imageView) {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                if (C7377c.this.f35231f != null) {
                    Message messageObtainMessage = C7377c.this.f35231f.obtainMessage();
                    HashMap map = new HashMap(5);
                    map.put("key.url", str);
                    map.put("key.imageview", imageView);
                    map.put("key.res", bitmap);
                    messageObtainMessage.obj = map;
                    C7377c.this.f35231f.sendMessage(messageObtainMessage);
                    return;
                }
                return;
            }
            if (bitmap == null || imageView == null) {
                return;
            }
            if (imageView.getTag() == null) {
                imageView.setImageDrawable(new BitmapDrawable(JarUtils.getResources(), bitmap));
            } else if (imageView.getTag().equals(str)) {
                imageView.setImageDrawable(new BitmapDrawable(JarUtils.getResources(), bitmap));
            }
        }

        @Override // com.baidu.navisdk.util.navimageloader.InterfaceC7375a
        /* JADX INFO: renamed from: a */
        public void mo38814a(String str, Drawable drawable, ImageView imageView) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                if (imageView == null || drawable == null) {
                    return;
                }
                imageView.setImageDrawable(drawable);
                return;
            }
            if (C7377c.this.f35231f != null) {
                Message messageObtainMessage = C7377c.this.f35231f.obtainMessage();
                HashMap map = new HashMap(5);
                map.put("key.url", str);
                map.put("key.imageview", imageView);
                map.put("key.res", drawable);
                messageObtainMessage.obj = map;
                C7377c.this.f35231f.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38840a(String str, ImageView imageView, C7376b c7376b) {
        m38841a(str, imageView, c7376b, null);
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m38833a(String str) {
        Bitmap bitmap = this.f35230e.get((Object) str);
        Bitmap bitmap2 = null;
        if (bitmap != null && bitmap.isRecycled()) {
            this.f35230e.remove(str);
            bitmap = null;
        }
        Bitmap bitmap3 = f35224h.get(str);
        if (bitmap3 == null || !bitmap.isRecycled()) {
            bitmap2 = bitmap3;
        } else {
            f35224h.remove(str);
        }
        return bitmap == null ? bitmap2 : bitmap;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7375a m38839a() {
        if (this.f35228c == null) {
            this.f35228c = new a();
        }
        return this.f35228c;
    }
}
