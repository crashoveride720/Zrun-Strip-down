package p386i5;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import p474m5.InterfaceC15908d;

/* JADX INFO: renamed from: i5.m */
/* JADX INFO: loaded from: classes.dex */
public final class C14491m implements InterfaceC15908d.c {

    /* JADX INFO: renamed from: a */
    public final String f79635a;

    /* JADX INFO: renamed from: b */
    public final File f79636b;

    /* JADX INFO: renamed from: c */
    public final Callable<InputStream> f79637c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC15908d.c f79638d;

    public C14491m(String str, File file, Callable<InputStream> callable, InterfaceC15908d.c cVar) {
        cVar.getClass();
        this.f79635a = str;
        this.f79636b = file;
        this.f79637c = callable;
        this.f79638d = cVar;
    }

    @Override // p474m5.InterfaceC15908d.c
    /* JADX INFO: renamed from: a */
    public InterfaceC15908d mo6859a(InterfaceC15908d.b bVar) {
        bVar.getClass();
        return new C14490l(bVar.f84391a, this.f79635a, this.f79636b, this.f79637c, bVar.f84393c.f84389a, this.f79638d.mo6859a(bVar));
    }
}
