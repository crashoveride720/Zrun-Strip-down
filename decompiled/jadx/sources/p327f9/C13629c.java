package p327f9;

import android.graphics.drawable.Drawable;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: f9.c */
/* JADX INFO: loaded from: classes3.dex */
public class C13629c implements InterfaceC13633g<Drawable> {

    /* JADX INFO: renamed from: a */
    public final int f76180a;

    /* JADX INFO: renamed from: b */
    public final boolean f76181b;

    /* JADX INFO: renamed from: c */
    public C13630d f76182c;

    public C13629c(int i10, boolean z10) {
        this.f76180a = i10;
        this.f76181b = z10;
    }

    @Override // p327f9.InterfaceC13633g
    /* JADX INFO: renamed from: a */
    public InterfaceC13632f<Drawable> mo72698a(EnumC15919a enumC15919a, boolean z10) {
        return enumC15919a == EnumC15919a.MEMORY_CACHE ? C13631e.m72705b() : m72702b();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC13632f<Drawable> m72702b() {
        if (this.f76182c == null) {
            this.f76182c = new C13630d(this.f76180a, this.f76181b);
        }
        return this.f76182c;
    }

    /* JADX INFO: renamed from: f9.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f76183a;

        /* JADX INFO: renamed from: b */
        public boolean f76184b;

        public a() {
            this(300);
        }

        /* JADX INFO: renamed from: a */
        public C13629c m72703a() {
            return new C13629c(this.f76183a, this.f76184b);
        }

        public a(int i10) {
            this.f76183a = i10;
        }
    }
}
