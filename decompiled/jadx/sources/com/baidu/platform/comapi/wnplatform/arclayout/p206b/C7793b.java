package com.baidu.platform.comapi.wnplatform.arclayout.p206b;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.arclayout.b.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7793b implements InterfaceC7792a {

    /* JADX INFO: renamed from: a */
    protected final Path f37999a = new Path();

    /* JADX INFO: renamed from: b */
    private final Paint f38000b;

    /* JADX INFO: renamed from: c */
    private a f38001c;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.arclayout.b.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        Path mo41907a(int i10, int i11);

        /* JADX INFO: renamed from: a */
        boolean mo41908a();
    }

    public C7793b() {
        Paint paint = new Paint(1);
        this.f38000b = paint;
        this.f38001c = null;
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(1.0f);
    }

    @Override // com.baidu.platform.comapi.wnplatform.arclayout.p206b.InterfaceC7792a
    /* JADX INFO: renamed from: a */
    public boolean mo41910a() {
        a aVar = this.f38001c;
        return aVar != null && aVar.mo41908a();
    }

    @Override // com.baidu.platform.comapi.wnplatform.arclayout.p206b.InterfaceC7792a
    /* JADX INFO: renamed from: b */
    public void mo41912b(int i10, int i11) {
        this.f37999a.reset();
        Path pathM41915c = m41915c(i10, i11);
        if (pathM41915c != null) {
            this.f37999a.set(pathM41915c);
        }
    }

    /* JADX INFO: renamed from: c */
    public Path m41915c(int i10, int i11) {
        a aVar = this.f38001c;
        if (aVar != null) {
            return aVar.mo41907a(i10, i11);
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.wnplatform.arclayout.p206b.InterfaceC7792a
    /* JADX INFO: renamed from: c */
    public Path mo41913c() {
        return this.f37999a;
    }

    /* JADX INFO: renamed from: a */
    public void m41914a(a aVar) {
        this.f38001c = aVar;
    }

    @Override // com.baidu.platform.comapi.wnplatform.arclayout.p206b.InterfaceC7792a
    /* JADX INFO: renamed from: a */
    public Path mo41909a(int i10, int i11) {
        return this.f37999a;
    }

    @Override // com.baidu.platform.comapi.wnplatform.arclayout.p206b.InterfaceC7792a
    /* JADX INFO: renamed from: b */
    public Paint mo41911b() {
        return this.f38000b;
    }
}
