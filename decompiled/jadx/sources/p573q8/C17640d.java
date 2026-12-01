package p573q8;

import java.io.File;

/* JADX INFO: renamed from: q8.d */
/* JADX INFO: loaded from: classes3.dex */
public class C17640d implements InterfaceC17637a.a {

    /* JADX INFO: renamed from: a */
    public final long f90169a;

    /* JADX INFO: renamed from: b */
    public final a f90170b;

    /* JADX INFO: renamed from: q8.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        File mo86144a();
    }

    public C17640d(a aVar, long j10) {
        this.f90169a = j10;
        this.f90170b = aVar;
    }

    @Override // p573q8.InterfaceC17637a.a
    public InterfaceC17637a build() {
        File fileMo86144a = this.f90170b.mo86144a();
        if (fileMo86144a == null) {
            return null;
        }
        if (fileMo86144a.isDirectory() || fileMo86144a.mkdirs()) {
            return C17641e.m86145c(fileMo86144a, this.f90169a);
        }
        return null;
    }
}
