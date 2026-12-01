package p555p8;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p365h9.C14197l;

/* JADX INFO: renamed from: p8.m */
/* JADX INFO: loaded from: classes3.dex */
public class C17428m implements InterfaceC17426k {

    /* JADX INFO: renamed from: d */
    public static final Bitmap.Config[] f88974d;

    /* JADX INFO: renamed from: e */
    public static final Bitmap.Config[] f88975e;

    /* JADX INFO: renamed from: f */
    public static final Bitmap.Config[] f88976f;

    /* JADX INFO: renamed from: g */
    public static final Bitmap.Config[] f88977g;

    /* JADX INFO: renamed from: h */
    public static final Bitmap.Config[] f88978h;

    /* JADX INFO: renamed from: a */
    public final c f88979a = new c();

    /* JADX INFO: renamed from: b */
    public final C17422g<b, Bitmap> f88980b = new C17422g<>();

    /* JADX INFO: renamed from: c */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f88981c = new HashMap();

    /* JADX INFO: renamed from: p8.m$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f88982a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f88982a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88982a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f88982a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f88982a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: p8.m$b */
    public static final class b implements InterfaceC17427l {

        /* JADX INFO: renamed from: a */
        public final c f88983a;

        /* JADX INFO: renamed from: b */
        public int f88984b;

        /* JADX INFO: renamed from: c */
        public Bitmap.Config f88985c;

        public b(c cVar) {
            this.f88983a = cVar;
        }

        @Override // p555p8.InterfaceC17427l
        /* JADX INFO: renamed from: a */
        public void mo85210a() {
            this.f88983a.m85179c(this);
        }

        /* JADX INFO: renamed from: b */
        public void m85238b(int i10, Bitmap.Config config) {
            this.f88984b = i10;
            this.f88985c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f88984b == bVar.f88984b && C14197l.m74662e(this.f88985c, bVar.f88985c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f88984b * 31;
            Bitmap.Config config = this.f88985c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C17428m.m85233h(this.f88984b, this.f88985c);
        }
    }

    /* JADX INFO: renamed from: p8.m$c */
    public static class c extends AbstractC17418c<b> {
        @Override // p555p8.AbstractC17418c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo85177a() {
            return new b(this);
        }

        /* JADX INFO: renamed from: e */
        public b m85240e(int i10, Bitmap.Config config) {
            b bVarM85178b = m85178b();
            bVarM85178b.m85238b(i10, config);
            return bVarM85178b;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f88974d = configArr;
        f88975e = configArr;
        f88976f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f88977g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f88978h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* JADX INFO: renamed from: h */
    public static String m85233h(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    /* JADX INFO: renamed from: i */
    public static Bitmap.Config[] m85234i(Bitmap.Config config) {
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            return f88975e;
        }
        int i10 = a.f88982a[config.ordinal()];
        if (i10 == 1) {
            return f88974d;
        }
        if (i10 == 2) {
            return f88976f;
        }
        if (i10 != 3) {
            return i10 != 4 ? new Bitmap.Config[]{config} : f88978h;
        }
        return f88977g;
    }

    @Override // p555p8.InterfaceC17426k
    /* JADX INFO: renamed from: a */
    public String mo85228a(Bitmap bitmap) {
        return m85233h(C14197l.m74666i(bitmap), bitmap.getConfig());
    }

    @Override // p555p8.InterfaceC17426k
    /* JADX INFO: renamed from: b */
    public String mo85229b(int i10, int i11, Bitmap.Config config) {
        return m85233h(C14197l.m74665h(i10, i11, config), config);
    }

    @Override // p555p8.InterfaceC17426k
    /* JADX INFO: renamed from: c */
    public void mo85230c(Bitmap bitmap) {
        b bVarM85240e = this.f88979a.m85240e(C14197l.m74666i(bitmap), bitmap.getConfig());
        this.f88980b.m85192d(bVarM85240e, bitmap);
        NavigableMap<Integer, Integer> navigableMapM85237j = m85237j(bitmap.getConfig());
        Integer num = navigableMapM85237j.get(Integer.valueOf(bVarM85240e.f88984b));
        navigableMapM85237j.put(Integer.valueOf(bVarM85240e.f88984b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // p555p8.InterfaceC17426k
    /* JADX INFO: renamed from: d */
    public Bitmap mo85231d(int i10, int i11, Bitmap.Config config) {
        b bVarM85236g = m85236g(C14197l.m74665h(i10, i11, config), config);
        Bitmap bitmapM85189a = this.f88980b.m85189a(bVarM85236g);
        if (bitmapM85189a != null) {
            m85235f(Integer.valueOf(bVarM85236g.f88984b), bitmapM85189a);
            bitmapM85189a.reconfigure(i10, i11, config);
        }
        return bitmapM85189a;
    }

    @Override // p555p8.InterfaceC17426k
    /* JADX INFO: renamed from: e */
    public int mo85232e(Bitmap bitmap) {
        return C14197l.m74666i(bitmap);
    }

    /* JADX INFO: renamed from: f */
    public final void m85235f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapM85237j = m85237j(bitmap.getConfig());
        Integer num2 = navigableMapM85237j.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM85237j.remove(num);
                return;
            } else {
                navigableMapM85237j.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder("Tried to decrement empty size, size: ");
        sb2.append(num);
        String strMo85228a = mo85228a(bitmap);
        sb2.append(", removed: ");
        sb2.append(strMo85228a);
        sb2.append(", this: ");
        sb2.append(this);
        throw new NullPointerException(sb2.toString());
    }

    /* JADX INFO: renamed from: g */
    public final b m85236g(int i10, Bitmap.Config config) {
        b bVarM85240e = this.f88979a.m85240e(i10, config);
        for (Bitmap.Config config2 : m85234i(config)) {
            Integer numCeilingKey = m85237j(config2).ceilingKey(Integer.valueOf(i10));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i10 * 8) {
                if (numCeilingKey.intValue() == i10 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.f88979a.m85179c(bVarM85240e);
                return this.f88979a.m85240e(numCeilingKey.intValue(), config2);
            }
        }
        return bVarM85240e;
    }

    /* JADX INFO: renamed from: j */
    public final NavigableMap<Integer, Integer> m85237j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f88981c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f88981c.put(config, treeMap);
        return treeMap;
    }

    @Override // p555p8.InterfaceC17426k
    public Bitmap removeLast() {
        Bitmap bitmapM85193f = this.f88980b.m85193f();
        if (bitmapM85193f != null) {
            m85235f(Integer.valueOf(C14197l.m74666i(bitmapM85193f)), bitmapM85193f);
        }
        return bitmapM85193f;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f88980b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f88981c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f88981c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
