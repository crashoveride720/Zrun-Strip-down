package p384i3;

import java.io.IOException;
import p321f3.C13499a0;
import p321f3.C13556x;

/* JADX INFO: renamed from: i3.j */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC14472j {

    /* JADX INFO: renamed from: i3.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C13556x f79550a;

        /* JADX INFO: renamed from: b */
        public final C13499a0 f79551b;

        /* JADX INFO: renamed from: c */
        public final IOException f79552c;

        /* JADX INFO: renamed from: d */
        public final int f79553d;

        public a(C13556x c13556x, C13499a0 c13499a0, IOException iOException, int i10) {
            this.f79550a = c13556x;
            this.f79551b = c13499a0;
            this.f79552c = iOException;
            this.f79553d = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    int mo75733a(int i10);

    /* JADX INFO: renamed from: b */
    default void m75735b(long j10) {
    }

    /* JADX INFO: renamed from: c */
    long mo75734c(a aVar);
}
