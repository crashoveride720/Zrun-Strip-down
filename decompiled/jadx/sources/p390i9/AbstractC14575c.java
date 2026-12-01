package p390i9;

import p614rp.C18248r0;

/* JADX INFO: renamed from: i9.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14575c {

    /* JADX INFO: renamed from: i9.c$b */
    public static class b extends AbstractC14575c {

        /* JADX INFO: renamed from: a */
        public volatile boolean f79777a;

        public b() {
            super();
        }

        @Override // p390i9.AbstractC14575c
        /* JADX INFO: renamed from: b */
        public void mo75888b(boolean z10) {
            this.f79777a = z10;
        }

        @Override // p390i9.AbstractC14575c
        /* JADX INFO: renamed from: c */
        public void mo75889c() {
            if (this.f79777a) {
                C18248r0.m88772a("Already released");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC14575c m75887a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo75888b(boolean z10);

    /* JADX INFO: renamed from: c */
    public abstract void mo75889c();

    public AbstractC14575c() {
    }
}
