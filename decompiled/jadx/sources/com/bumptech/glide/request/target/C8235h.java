package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.ComponentCallbacks2C8209k;
import p302e9.InterfaceC13314e;
import p327f9.InterfaceC13632f;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C8235h<Z> extends AbstractC8230c<Z> {

    /* JADX INFO: renamed from: e */
    public static final Handler f39891e = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: d */
    public final ComponentCallbacks2C8209k f39892d;

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.h$a */
    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((C8235h) message.obj).m43733a();
            return true;
        }
    }

    public C8235h(ComponentCallbacks2C8209k componentCallbacks2C8209k, int i10, int i11) {
        super(i10, i11);
        this.f39892d = componentCallbacks2C8209k;
    }

    /* JADX INFO: renamed from: b */
    public static <Z> C8235h<Z> m43732b(ComponentCallbacks2C8209k componentCallbacks2C8209k, int i10, int i11) {
        return new C8235h<>(componentCallbacks2C8209k, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m43733a() {
        this.f39892d.m43638g(this);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onResourceReady(Z z10, InterfaceC13632f<? super Z> interfaceC13632f) {
        InterfaceC13314e request = getRequest();
        if (request == null || !request.mo71651h()) {
            return;
        }
        f39891e.obtainMessage(1, this).sendToTarget();
    }
}
