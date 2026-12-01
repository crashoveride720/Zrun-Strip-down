package p490n6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15526s;
import p348g7.C13873b;

/* JADX INFO: renamed from: n6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C16397a implements InterfaceC16420n {

    /* JADX INFO: renamed from: a */
    public final Bitmap f85733a;

    /* JADX INFO: renamed from: b */
    public final boolean f85734b;

    public C16397a(Bitmap bitmap, boolean z10) {
        this.f85733a = bitmap;
        this.f85734b = z10;
    }

    @Override // p490n6.InterfaceC16420n
    /* JADX INFO: renamed from: a */
    public boolean mo82557a() {
        return this.f85734b;
    }

    @Override // p490n6.InterfaceC16420n
    /* JADX INFO: renamed from: b */
    public void mo82558b(Canvas canvas) {
        canvas.drawBitmap(this.f85733a, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (Paint) null);
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m82559c() {
        return this.f85733a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16397a)) {
            return false;
        }
        C16397a c16397a = (C16397a) obj;
        return C15526s.m79938b(this.f85733a, c16397a.f85733a) && this.f85734b == c16397a.f85734b;
    }

    @Override // p490n6.InterfaceC16420n
    public int getHeight() {
        return this.f85733a.getHeight();
    }

    @Override // p490n6.InterfaceC16420n
    public long getSize() {
        return C13873b.m73613a(this.f85733a);
    }

    @Override // p490n6.InterfaceC16420n
    public int getWidth() {
        return this.f85733a.getWidth();
    }

    public int hashCode() {
        return (this.f85733a.hashCode() * 31) + Boolean.hashCode(this.f85734b);
    }

    public String toString() {
        return "BitmapImage(bitmap=" + this.f85733a + ", shareable=" + this.f85734b + ')';
    }
}
