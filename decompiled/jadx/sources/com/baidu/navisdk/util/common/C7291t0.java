package com.baidu.navisdk.util.common;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.t0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7291t0 {

    /* JADX INFO: renamed from: a */
    private Handler f34839a;

    /* JADX INFO: renamed from: b */
    private b f34840b;

    /* JADX INFO: renamed from: c */
    private int f34841c;

    /* JADX INFO: renamed from: d */
    private long f34842d;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.t0$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (C7291t0.m38297b(C7291t0.this) > 0 && C7291t0.this.f34840b != null) {
                C7291t0.this.f34840b.onTick(C7291t0.this.f34841c);
            }
            if (C7291t0.this.f34841c == 0 || C7291t0.this.f34839a.hasMessages(0)) {
                return;
            }
            C7291t0.this.f34839a.sendEmptyMessageDelayed(0, C7291t0.this.f34842d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.t0$b */
    public interface b {
        void onTick(int i10);
    }

    public C7291t0(String str) {
        this.f34842d = 1000L;
        this.f34839a = new a(TextUtils.isEmpty(str) ? "UT" : str);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m38297b(C7291t0 c7291t0) {
        int i10 = c7291t0.f34841c;
        c7291t0.f34841c = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public void m38302a(int i10) {
        m38301a();
        this.f34841c = i10;
        Handler handler = this.f34839a;
        if (handler == null) {
            LogUtil.m37974e("TimerUtil", "handler is null");
        } else {
            if (handler.hasMessages(0)) {
                return;
            }
            this.f34839a.sendEmptyMessageDelayed(0, this.f34842d);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38305b() {
        this.f34840b = null;
    }

    public C7291t0() {
        this("UT");
    }

    /* JADX INFO: renamed from: a */
    public void m38304a(b bVar) {
        this.f34840b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m38303a(long j10) {
        this.f34842d = Math.max(1000L, j10);
    }

    /* JADX INFO: renamed from: a */
    public void m38301a() {
        this.f34839a.removeMessages(0);
        this.f34839a.removeCallbacks(null);
    }
}
