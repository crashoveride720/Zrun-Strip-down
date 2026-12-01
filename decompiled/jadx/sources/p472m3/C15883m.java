package p472m3;

import android.net.Uri;
import androidx.media3.common.C1072a;
import com.baidu.p055ar.C3119f0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kg.AbstractC15407z;
import p297e4.C13268e;
import p322f4.C13567f;
import p345g4.C13834h;
import p345g4.C13840n;
import p360h4.C14147d;
import p385i4.C14478a;
import p405j4.C14742h;
import p405j4.InterfaceC14753s;
import p487n3.C16381b;
import p505o3.C16641b;
import p550p3.C17382a;
import p567q2.C17576o;
import p568q3.C17594a;
import p594r3.C17993d;
import p619s3.C18350c;
import p631t2.C18627o0;
import p632t3.C18648a;
import p633t4.C18651b;
import p633t4.C18654c0;
import p633t4.C18657e;
import p633t4.C18663h;
import p633t4.C18667j;
import p633t4.C18670k0;
import p648u3.C18953a;
import p649u4.C18960b;
import p673v4.C19206a;

/* JADX INFO: renamed from: m3.m */
/* JADX INFO: loaded from: classes.dex */
public final class C15883m implements InterfaceC15898u {

    /* JADX INFO: renamed from: s */
    public static final int[] f84277s = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: t */
    public static final a f84278t = new a(new a.InterfaceC21741a() { // from class: m3.k
        @Override // p472m3.C15883m.a.InterfaceC21741a
        /* JADX INFO: renamed from: a */
        public final Constructor mo81234a() {
            return C15883m.m81239l();
        }
    });

    /* JADX INFO: renamed from: u */
    public static final a f84279u = new a(new a.InterfaceC21741a() { // from class: m3.l
        @Override // p472m3.C15883m.a.InterfaceC21741a
        /* JADX INFO: renamed from: a */
        public final Constructor mo81234a() {
            return C15883m.m81240m();
        }
    });

    /* JADX INFO: renamed from: b */
    public boolean f84280b;

    /* JADX INFO: renamed from: c */
    public boolean f84281c;

    /* JADX INFO: renamed from: d */
    public int f84282d;

    /* JADX INFO: renamed from: e */
    public int f84283e;

    /* JADX INFO: renamed from: f */
    public int f84284f;

    /* JADX INFO: renamed from: g */
    public int f84285g;

    /* JADX INFO: renamed from: h */
    public int f84286h;

    /* JADX INFO: renamed from: i */
    public int f84287i;

    /* JADX INFO: renamed from: j */
    public int f84288j;

    /* JADX INFO: renamed from: l */
    public int f84290l;

    /* JADX INFO: renamed from: m */
    public AbstractC15407z<C1072a> f84291m;

    /* JADX INFO: renamed from: q */
    public int f84295q;

    /* JADX INFO: renamed from: r */
    public int f84296r;

    /* JADX INFO: renamed from: k */
    public int f84289k = 1;

    /* JADX INFO: renamed from: n */
    public int f84292n = 112800;

    /* JADX INFO: renamed from: p */
    public InterfaceC14753s.a f84294p = new C14742h();

    /* JADX INFO: renamed from: o */
    public boolean f84293o = true;

    /* JADX INFO: renamed from: m3.m$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC21741a f84297a;

        /* JADX INFO: renamed from: b */
        public final AtomicBoolean f84298b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c */
        public Constructor<? extends InterfaceC15889p> f84299c;

        /* JADX INFO: renamed from: m3.m$a$a, reason: collision with other inner class name */
        public interface InterfaceC21741a {
            /* JADX INFO: renamed from: a */
            Constructor<? extends InterfaceC15889p> mo81234a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC21741a interfaceC21741a) {
            this.f84297a = interfaceC21741a;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC15889p m81251a(Object... objArr) {
            Constructor<? extends InterfaceC15889p> constructorM81252b = m81252b();
            if (constructorM81252b == null) {
                return null;
            }
            try {
                return constructorM81252b.newInstance(objArr);
            } catch (Exception e10) {
                C3119f0.m13693a("Unexpected error creating extractor", e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final Constructor<? extends InterfaceC15889p> m81252b() {
            synchronized (this.f84298b) {
                if (this.f84298b.get()) {
                    return this.f84299c;
                }
                try {
                    return this.f84297a.mo81234a();
                } catch (ClassNotFoundException unused) {
                    this.f84298b.set(true);
                    return this.f84299c;
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static Constructor<? extends InterfaceC15889p> m81239l() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC15889p.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static Constructor<? extends InterfaceC15889p> m81240m() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC15889p.class).getConstructor(null);
    }

    @Override // p472m3.InterfaceC15898u
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC15889p[] mo81241a(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            int[] iArr = f84277s;
            arrayList = new ArrayList(iArr.length);
            int iM85820b = C17576o.m85820b(map);
            if (iM85820b != -1) {
                m81245i(iM85820b, arrayList);
            }
            int iM85821c = C17576o.m85821c(uri);
            if (iM85821c != -1 && iM85821c != iM85820b) {
                m81245i(iM85821c, arrayList);
            }
            for (int i10 : iArr) {
                if (i10 != iM85820b && i10 != iM85821c) {
                    m81245i(i10, arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (InterfaceC15889p[]) arrayList.toArray(new InterfaceC15889p[0]);
    }

    @Override // p472m3.InterfaceC15898u
    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC15889p[] mo71418b() {
        return mo81241a(Uri.EMPTY, new HashMap());
    }

    /* JADX INFO: renamed from: i */
    public final void m81245i(int i10, List<InterfaceC15889p> list) {
        switch (i10) {
            case 0:
                list.add(new C18651b());
                break;
            case 1:
                list.add(new C18657e());
                break;
            case 2:
                list.add(new C18663h((this.f84281c ? 2 : 0) | ((this.f84282d | (this.f84280b ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new C16381b((this.f84281c ? 2 : 0) | this.f84283e | (this.f84280b ? 1 : 0)));
                break;
            case 4:
                InterfaceC15889p interfaceC15889pM81251a = f84278t.m81251a(Integer.valueOf(this.f84284f));
                if (interfaceC15889pM81251a == null) {
                    list.add(new C17993d(this.f84284f));
                } else {
                    list.add(interfaceC15889pM81251a);
                }
                break;
            case 5:
                list.add(new C18350c());
                break;
            case 6:
                list.add(new C13268e(this.f84294p, (this.f84293o ? 0 : 2) | this.f84285g));
                break;
            case 7:
                list.add(new C13567f((this.f84281c ? 2 : 0) | this.f84288j | (this.f84280b ? 1 : 0)));
                break;
            case 8:
                list.add(new C13834h(this.f84294p, this.f84287i | C13834h.m73434f(this.f84295q) | (this.f84293o ? 0 : 32)));
                list.add(new C13840n(this.f84294p, (this.f84293o ? 0 : 16) | this.f84286h | C13840n.m73491s(this.f84295q)));
                break;
            case 9:
                list.add(new C14147d());
                break;
            case 10:
                list.add(new C18654c0());
                break;
            case 11:
                if (this.f84291m == null) {
                    this.f84291m = AbstractC15407z.m79719C();
                }
                list.add(new C18670k0(this.f84289k, !this.f84293o ? 1 : 0, this.f84294p, new C18627o0(0L), new C18667j(this.f84290l, this.f84291m), this.f84292n));
                break;
            case 12:
                list.add(new C18960b());
                break;
            case 14:
                list.add(new C18953a(this.f84296r));
                break;
            case 15:
                InterfaceC15889p interfaceC15889pM81251a2 = f84279u.m81251a(new Object[0]);
                if (interfaceC15889pM81251a2 != null) {
                    list.add(interfaceC15889pM81251a2);
                }
                break;
            case 16:
                list.add(new C16641b(!this.f84293o ? 1 : 0, this.f84294p));
                break;
            case 17:
                list.add(new C14478a());
                break;
            case 18:
                list.add(new C19206a());
                break;
            case 19:
                list.add(new C17594a());
                break;
            case 20:
                int i11 = this.f84286h;
                if ((i11 & 2) == 0 && (i11 & 4) == 0) {
                    list.add(new C18648a());
                    break;
                }
                break;
            case 21:
                list.add(new C17382a());
                break;
        }
    }

    @Override // p472m3.InterfaceC15898u
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public synchronized C15883m mo81243d(int i10) {
        this.f84295q = i10;
        return this;
    }

    @Override // p472m3.InterfaceC15898u
    @Deprecated
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public synchronized C15883m mo81244e(boolean z10) {
        this.f84293o = z10;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public synchronized C15883m m81248n(int i10) {
        this.f84296r = i10;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public synchronized C15883m m81249o(int i10) {
        this.f84286h = i10;
        return this;
    }

    @Override // p472m3.InterfaceC15898u
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public synchronized C15883m mo81242c(InterfaceC14753s.a aVar) {
        this.f84294p = aVar;
        return this;
    }
}
