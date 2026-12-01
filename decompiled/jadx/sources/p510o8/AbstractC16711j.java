package p510o8;

import p477m8.EnumC15919a;
import p477m8.EnumC15921c;

/* JADX INFO: renamed from: o8.j */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC16711j {

    /* JADX INFO: renamed from: a */
    public static final AbstractC16711j f86783a = new a();

    /* JADX INFO: renamed from: b */
    public static final AbstractC16711j f86784b = new b();

    /* JADX INFO: renamed from: c */
    public static final AbstractC16711j f86785c = new c();

    /* JADX INFO: renamed from: d */
    public static final AbstractC16711j f86786d = new d();

    /* JADX INFO: renamed from: e */
    public static final AbstractC16711j f86787e = new e();

    /* JADX INFO: renamed from: o8.j$a */
    public class a extends AbstractC16711j {
        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: a */
        public boolean mo83658a() {
            return true;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: b */
        public boolean mo83659b() {
            return true;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: c */
        public boolean mo83660c(EnumC15919a enumC15919a) {
            return enumC15919a == EnumC15919a.REMOTE;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: d */
        public boolean mo83661d(boolean z10, EnumC15919a enumC15919a, EnumC15921c enumC15921c) {
            return (enumC15919a == EnumC15919a.RESOURCE_DISK_CACHE || enumC15919a == EnumC15919a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: o8.j$b */
    public class b extends AbstractC16711j {
        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: a */
        public boolean mo83658a() {
            return false;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: b */
        public boolean mo83659b() {
            return false;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: c */
        public boolean mo83660c(EnumC15919a enumC15919a) {
            return false;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: d */
        public boolean mo83661d(boolean z10, EnumC15919a enumC15919a, EnumC15921c enumC15921c) {
            return false;
        }
    }

    /* JADX INFO: renamed from: o8.j$c */
    public class c extends AbstractC16711j {
        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: a */
        public boolean mo83658a() {
            return true;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: b */
        public boolean mo83659b() {
            return false;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: c */
        public boolean mo83660c(EnumC15919a enumC15919a) {
            return (enumC15919a == EnumC15919a.DATA_DISK_CACHE || enumC15919a == EnumC15919a.MEMORY_CACHE) ? false : true;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: d */
        public boolean mo83661d(boolean z10, EnumC15919a enumC15919a, EnumC15921c enumC15921c) {
            return false;
        }
    }

    /* JADX INFO: renamed from: o8.j$d */
    public class d extends AbstractC16711j {
        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: a */
        public boolean mo83658a() {
            return false;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: b */
        public boolean mo83659b() {
            return true;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: c */
        public boolean mo83660c(EnumC15919a enumC15919a) {
            return false;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: d */
        public boolean mo83661d(boolean z10, EnumC15919a enumC15919a, EnumC15921c enumC15921c) {
            return (enumC15919a == EnumC15919a.RESOURCE_DISK_CACHE || enumC15919a == EnumC15919a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: o8.j$e */
    public class e extends AbstractC16711j {
        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: a */
        public boolean mo83658a() {
            return true;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: b */
        public boolean mo83659b() {
            return true;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: c */
        public boolean mo83660c(EnumC15919a enumC15919a) {
            return enumC15919a == EnumC15919a.REMOTE;
        }

        @Override // p510o8.AbstractC16711j
        /* JADX INFO: renamed from: d */
        public boolean mo83661d(boolean z10, EnumC15919a enumC15919a, EnumC15921c enumC15921c) {
            return ((z10 && enumC15919a == EnumC15919a.DATA_DISK_CACHE) || enumC15919a == EnumC15919a.LOCAL) && enumC15921c == EnumC15921c.TRANSFORMED;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo83658a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo83659b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo83660c(EnumC15919a enumC15919a);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo83661d(boolean z10, EnumC15919a enumC15919a, EnumC15921c enumC15921c);
}
