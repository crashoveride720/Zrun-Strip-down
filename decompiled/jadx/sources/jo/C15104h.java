package jo;

import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p508o6.C16666h;
import p666uo.InterfaceC19125i;
import p739xn.C20221e0;
import p765yn.AbstractC20774c;

/* JADX INFO: renamed from: jo.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15104h implements InterfaceC19125i<File> {

    /* JADX INFO: renamed from: a */
    public final File f81730a;

    /* JADX INFO: renamed from: b */
    public final EnumC15105i f81731b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16567l<File, Boolean> f81732c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16567l<File, C20221e0> f81733d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC16571p<File, IOException, C20221e0> f81734e;

    /* JADX INFO: renamed from: f */
    public final int f81735f;

    /* JADX INFO: renamed from: jo.h$a */
    public static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file) {
            super(file);
            file.getClass();
        }
    }

    /* JADX INFO: renamed from: jo.h$b */
    public final class b extends AbstractC20774c<File> {

        /* JADX INFO: renamed from: c */
        public final ArrayDeque<c> f81736c;

        /* JADX INFO: renamed from: jo.h$b$a */
        public final class a extends a {

            /* JADX INFO: renamed from: b */
            public boolean f81738b;

            /* JADX INFO: renamed from: c */
            public File[] f81739c;

            /* JADX INFO: renamed from: d */
            public int f81740d;

            /* JADX INFO: renamed from: e */
            public boolean f81741e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ b f81742f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File file) {
                super(file);
                file.getClass();
                this.f81742f = bVar;
            }

            @Override // jo.C15104h.c
            /* JADX INFO: renamed from: b */
            public File mo78106b() {
                if (!this.f81741e && this.f81739c == null) {
                    InterfaceC16567l interfaceC16567l = C15104h.this.f81732c;
                    if (interfaceC16567l != null && !((Boolean) interfaceC16567l.invoke(m78107a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = m78107a().listFiles();
                    this.f81739c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        InterfaceC16571p interfaceC16571p = C15104h.this.f81734e;
                        if (interfaceC16571p != null) {
                            interfaceC16571p.invoke(m78107a(), new C15097a(m78107a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f81741e = true;
                    }
                }
                File[] fileArr = this.f81739c;
                if (fileArr != null) {
                    int i10 = this.f81740d;
                    fileArr.getClass();
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f81739c;
                        fileArr2.getClass();
                        int i11 = this.f81740d;
                        this.f81740d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f81738b) {
                    this.f81738b = true;
                    return m78107a();
                }
                InterfaceC16567l interfaceC16567l2 = C15104h.this.f81733d;
                if (interfaceC16567l2 != null) {
                    interfaceC16567l2.invoke(m78107a());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: jo.h$b$b, reason: collision with other inner class name */
        public final class C21728b extends c {

            /* JADX INFO: renamed from: b */
            public boolean f81743b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ b f81744c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21728b(b bVar, File file) {
                super(file);
                file.getClass();
                this.f81744c = bVar;
            }

            @Override // jo.C15104h.c
            /* JADX INFO: renamed from: b */
            public File mo78106b() {
                if (this.f81743b) {
                    return null;
                }
                this.f81743b = true;
                return m78107a();
            }
        }

        /* JADX INFO: renamed from: jo.h$b$c */
        public final class c extends a {

            /* JADX INFO: renamed from: b */
            public boolean f81745b;

            /* JADX INFO: renamed from: c */
            public File[] f81746c;

            /* JADX INFO: renamed from: d */
            public int f81747d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ b f81748e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File file) {
                super(file);
                file.getClass();
                this.f81748e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // jo.C15104h.c
            /* JADX INFO: renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public File mo78106b() {
                InterfaceC16571p interfaceC16571p;
                if (!this.f81745b) {
                    InterfaceC16567l interfaceC16567l = C15104h.this.f81732c;
                    if (interfaceC16567l != null && !((Boolean) interfaceC16567l.invoke(m78107a())).booleanValue()) {
                        return null;
                    }
                    this.f81745b = true;
                    return m78107a();
                }
                File[] fileArr = this.f81746c;
                if (fileArr != null) {
                    int i10 = this.f81747d;
                    fileArr.getClass();
                    if (i10 >= fileArr.length) {
                        InterfaceC16567l interfaceC16567l2 = C15104h.this.f81733d;
                        if (interfaceC16567l2 != null) {
                            interfaceC16567l2.invoke(m78107a());
                        }
                        return null;
                    }
                }
                if (this.f81746c == null) {
                    File[] fileArrListFiles = m78107a().listFiles();
                    this.f81746c = fileArrListFiles;
                    if (fileArrListFiles == null && (interfaceC16571p = C15104h.this.f81734e) != null) {
                        interfaceC16571p.invoke(m78107a(), new C15097a(m78107a(), null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.f81746c;
                    if (fileArr2 != null) {
                        fileArr2.getClass();
                    }
                    InterfaceC16567l interfaceC16567l3 = C15104h.this.f81733d;
                    if (interfaceC16567l3 != null) {
                        interfaceC16567l3.invoke(m78107a());
                    }
                    return null;
                }
                File[] fileArr3 = this.f81746c;
                fileArr3.getClass();
                int i11 = this.f81747d;
                this.f81747d = i11 + 1;
                return fileArr3[i11];
            }
        }

        /* JADX INFO: renamed from: jo.h$b$d */
        public static final /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f81749a;

            static {
                int[] iArr = new int[EnumC15105i.values().length];
                try {
                    iArr[EnumC15105i.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC15105i.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f81749a = iArr;
            }
        }

        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.f81736c = arrayDeque;
            if (C15104h.this.f81730a.isDirectory()) {
                arrayDeque.push(m78104e(C15104h.this.f81730a));
            } else if (C15104h.this.f81730a.isFile()) {
                arrayDeque.push(new C21728b(this, C15104h.this.f81730a));
            } else {
                m97564b();
            }
        }

        @Override // p765yn.AbstractC20774c
        /* JADX INFO: renamed from: a */
        public void mo78103a() {
            File fileM78105f = m78105f();
            if (fileM78105f != null) {
                m97565c(fileM78105f);
            } else {
                m97564b();
            }
        }

        /* JADX INFO: renamed from: e */
        public final a m78104e(File file) {
            int i10 = d.f81749a[C15104h.this.f81731b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            C16666h.m83504a();
            return null;
        }

        /* JADX INFO: renamed from: f */
        public final File m78105f() {
            while (true) {
                c cVarPeek = this.f81736c.peek();
                if (cVarPeek == null) {
                    return null;
                }
                File fileMo78106b = cVarPeek.mo78106b();
                if (fileMo78106b == null) {
                    this.f81736c.pop();
                } else {
                    if (C15526s.m79938b(fileMo78106b, cVarPeek.m78107a()) || !fileMo78106b.isDirectory() || this.f81736c.size() >= C15104h.this.f81735f) {
                        return fileMo78106b;
                    }
                    this.f81736c.push(m78104e(fileMo78106b));
                }
            }
        }
    }

    /* JADX INFO: renamed from: jo.h$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        public final File f81750a;

        public c(File file) {
            file.getClass();
            this.f81750a = file;
        }

        /* JADX INFO: renamed from: a */
        public final File m78107a() {
            return this.f81750a;
        }

        /* JADX INFO: renamed from: b */
        public abstract File mo78106b();
    }

    public /* synthetic */ C15104h(File file, EnumC15105i enumC15105i, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16571p interfaceC16571p, int i10, int i11, C15509j c15509j) {
        this(file, (i11 & 2) != 0 ? EnumC15105i.TOP_DOWN : enumC15105i, interfaceC16567l, interfaceC16567l2, interfaceC16571p, (i11 & 32) != 0 ? Integer.MAX_VALUE : i10);
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<File> iterator() {
        return new b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C15104h(File file, EnumC15105i enumC15105i, InterfaceC16567l<? super File, Boolean> interfaceC16567l, InterfaceC16567l<? super File, C20221e0> interfaceC16567l2, InterfaceC16571p<? super File, ? super IOException, C20221e0> interfaceC16571p, int i10) {
        this.f81730a = file;
        this.f81731b = enumC15105i;
        this.f81732c = interfaceC16567l;
        this.f81733d = interfaceC16567l2;
        this.f81734e = interfaceC16571p;
        this.f81735f = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C15104h(File file, EnumC15105i enumC15105i) {
        this(file, enumC15105i, null, null, null, 0, 32, null);
        file.getClass();
        enumC15105i.getClass();
    }
}
