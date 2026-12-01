package p279d9;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: d9.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13043b {

    /* JADX INFO: renamed from: a */
    public final List<ImageHeaderParser> f73514a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public synchronized void m70217a(ImageHeaderParser imageHeaderParser) {
        this.f73514a.add(imageHeaderParser);
    }

    /* JADX INFO: renamed from: b */
    public synchronized List<ImageHeaderParser> m70218b() {
        return this.f73514a;
    }
}
