package com.baidu.navisdk.widget.naviimageloader;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7445c {

    /* JADX INFO: renamed from: g */
    private static volatile C7445c f35651g;

    /* JADX INFO: renamed from: h */
    public static HashMap<String, Bitmap> f35652h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    private static final String f35653i = C7285q0.m38240j().m38245b() + "/ImageCache/ugcurliview";

    /* JADX INFO: renamed from: a */
    private C7444b f35654a;

    /* JADX INFO: renamed from: b */
    private C7446d f35655b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7443a f35656c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7447e f35657d;

    /* JADX INFO: renamed from: e */
    public C7451i f35658e;

    /* JADX INFO: renamed from: f */
    private final Handler f35659f = new b(this, "IL");

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.c$b */
    public class b extends HandlerC7426a {
        public b(C7445c c7445c, String str) {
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
    private C7444b m39190c() {
        C7444b c7444b = this.f35654a;
        if (c7444b != null) {
            return c7444b;
        }
        C7444b c7444bM39187a = new C7444b.b().m39187a();
        this.f35654a = c7444bM39187a;
        return c7444bM39187a;
    }

    /* JADX INFO: renamed from: d */
    public static C7445c m39191d() {
        if (f35651g == null) {
            synchronized (C7445c.class) {
                try {
                    if (f35651g == null) {
                        f35651g = new C7445c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35651g;
    }

    /* JADX INFO: renamed from: e */
    private boolean m39192e() {
        return (this.f35655b == null || this.f35658e == null || f35652h == null) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    private void m39193f() {
        if (this.f35658e == null) {
            this.f35658e = new C7451i(f35653i, 50);
        }
        if (f35652h == null) {
            f35652h = new HashMap<>();
        }
        if (this.f35655b == null) {
            this.f35655b = new C7446d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39196a(String str, ImageView imageView, C7444b c7444b, InterfaceC7447e interfaceC7447e) {
        if (imageView == null) {
            return;
        }
        if (c7444b == null) {
            c7444b = m39190c();
        }
        C7444b c7444b2 = c7444b;
        if (interfaceC7447e == null) {
            interfaceC7447e = m39197b();
        }
        InterfaceC7447e interfaceC7447e2 = interfaceC7447e;
        if (!m39192e()) {
            m39193f();
        }
        if (TextUtils.isEmpty(str)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "displayImage uri is null, show failed icon");
            }
            if (interfaceC7447e2 != null) {
                interfaceC7447e2.mo29459a(str, imageView);
            }
            c7444b2.m39171a().mo39170a((String) null, c7444b2.m39172b(), imageView);
            if (interfaceC7447e2 != null) {
                interfaceC7447e2.mo29460a(str, imageView, null, 4);
                return;
            }
            return;
        }
        String strM39220b = this.f35658e.m39220b(str);
        Bitmap bitmapM39188a = m39188a(strM39220b);
        if (interfaceC7447e2 != null) {
            interfaceC7447e2.mo29459a(str, imageView);
        }
        if (bitmapM39188a != null && !bitmapM39188a.isRecycled()) {
            c7444b2.m39171a().mo39169a(str, bitmapM39188a, imageView);
            if (interfaceC7447e2 != null) {
                interfaceC7447e2.mo29460a(str, imageView, bitmapM39188a, 0);
                return;
            }
            return;
        }
        c7444b2.m39171a().mo39170a(str, c7444b2.m39173c(), imageView);
        C7446d.c cVar = new C7446d.c(strM39220b, this.f35658e.m39217a(str), str, imageView, c7444b2, interfaceC7447e2, this.f35658e);
        if (c7444b2.m39177g()) {
            cVar.f35675i = 3;
            cVar.run();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "displayImage 走同步逻辑");
                return;
            }
            return;
        }
        if (!this.f35655b.m39206a(str, cVar)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "displayImage 如果是正在下载的图片，那么并入等待队列并返回: ");
            }
            cVar.f35675i = 2;
        } else {
            cVar.f35675i = 3;
            this.f35655b.m39204a(cVar);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "displayImage engine.submit(displayTask)");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC7447e m39197b() {
        if (this.f35657d == null) {
            this.f35657d = new c(this);
        }
        return this.f35657d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.c$c */
    public class c implements InterfaceC7447e {
        public c(C7445c c7445c) {
        }

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e
        /* JADX INFO: renamed from: a */
        public void mo29460a(String str, View view, Bitmap bitmap, int i10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "onLoadingComplete imageUri: " + str + ",from: " + i10);
            }
        }

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e
        /* JADX INFO: renamed from: a */
        public void mo29459a(String str, View view) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNImageLoader", "onLoadingStarted: " + str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.c$a */
    public class a implements InterfaceC7443a {
        public a() {
        }

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7443a
        /* JADX INFO: renamed from: a */
        public void mo39169a(String str, Bitmap bitmap, ImageView imageView) {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                if (C7445c.this.f35659f != null) {
                    Message messageObtainMessage = C7445c.this.f35659f.obtainMessage();
                    HashMap map = new HashMap(5);
                    map.put("key.url", str);
                    map.put("key.imageview", imageView);
                    map.put("key.res", bitmap);
                    messageObtainMessage.obj = map;
                    C7445c.this.f35659f.sendMessage(messageObtainMessage);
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

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7443a
        /* JADX INFO: renamed from: a */
        public void mo39170a(String str, Drawable drawable, ImageView imageView) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                if (imageView == null || drawable == null) {
                    return;
                }
                imageView.setImageDrawable(drawable);
                return;
            }
            if (C7445c.this.f35659f != null) {
                Message messageObtainMessage = C7445c.this.f35659f.obtainMessage();
                HashMap map = new HashMap(5);
                map.put("key.url", str);
                map.put("key.imageview", imageView);
                map.put("key.res", drawable);
                messageObtainMessage.obj = map;
                C7445c.this.f35659f.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39195a(String str, ImageView imageView) {
        m39196a(str, imageView, null, null);
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m39188a(String str) {
        Bitmap bitmap = this.f35658e.get((Object) str);
        Bitmap bitmap2 = null;
        if (bitmap != null && bitmap.isRecycled()) {
            this.f35658e.remove(str);
            bitmap = null;
        }
        Bitmap bitmap3 = f35652h.get(str);
        if (bitmap3 == null || bitmap == null || !bitmap.isRecycled()) {
            bitmap2 = bitmap3;
        } else {
            f35652h.remove(str);
        }
        return bitmap == null ? bitmap2 : bitmap;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7443a m39194a() {
        if (this.f35656c == null) {
            this.f35656c = new a();
        }
        return this.f35656c;
    }
}
