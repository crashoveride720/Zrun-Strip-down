package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: renamed from: androidx.fragment.app.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1006w0 extends Writer {

    /* JADX INFO: renamed from: a */
    public final String f4422a;

    /* JADX INFO: renamed from: b */
    public StringBuilder f4423b = new StringBuilder(128);

    public C1006w0(String str) {
        this.f4422a = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m5172g();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m5172g();
    }

    /* JADX INFO: renamed from: g */
    public final void m5172g() {
        if (this.f4423b.length() > 0) {
            Log.d(this.f4422a, this.f4423b.toString());
            StringBuilder sb2 = this.f4423b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                m5172g();
            } else {
                this.f4423b.append(c10);
            }
        }
    }
}
