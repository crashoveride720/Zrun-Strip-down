package p624s8;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.IOException;
import java.io.InputStream;
import p350g9.C13927d;
import p477m8.C15927i;
import p477m8.EnumC15919a;
import p724x8.C20100f;
import p724x8.C20104j;

/* JADX INFO: renamed from: s8.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C18422f<DataT> implements InterfaceC18431o<Integer, DataT> {

    /* JADX INFO: renamed from: a */
    public final Context f93975a;

    /* JADX INFO: renamed from: b */
    public final e<DataT> f93976b;

    /* JADX INFO: renamed from: s8.f$a */
    public static final class a implements InterfaceC18432p<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final Context f93977a;

        public a(Context context) {
            this.f93977a = context;
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: a */
        public Class<AssetFileDescriptor> mo89391a() {
            return AssetFileDescriptor.class;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Integer, AssetFileDescriptor> mo89371d(C18435s c18435s) {
            return new C18422f(this.f93977a, this);
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo89392b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor mo89393c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }
    }

    /* JADX INFO: renamed from: s8.f$b */
    public static final class b implements InterfaceC18432p<Integer, Drawable>, e<Drawable> {

        /* JADX INFO: renamed from: a */
        public final Context f93978a;

        public b(Context context) {
            this.f93978a = context;
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: a */
        public Class<Drawable> mo89391a() {
            return Drawable.class;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Integer, Drawable> mo89371d(C18435s c18435s) {
            return new C18422f(this.f93978a, this);
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo89392b(Drawable drawable) throws IOException {
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable mo89393c(Resources.Theme theme, Resources resources, int i10) {
            return C20100f.m95303a(this.f93978a, i10, theme);
        }
    }

    /* JADX INFO: renamed from: s8.f$c */
    public static final class c implements InterfaceC18432p<Integer, InputStream>, e<InputStream> {

        /* JADX INFO: renamed from: a */
        public final Context f93979a;

        public c(Context context) {
            this.f93979a = context;
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: a */
        public Class<InputStream> mo89391a() {
            return InputStream.class;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Integer, InputStream> mo89371d(C18435s c18435s) {
            return new C18422f(this.f93979a, this);
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo89392b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // p624s8.C18422f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream mo89393c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }
    }

    /* JADX INFO: renamed from: s8.f$d */
    public static final class d<DataT> implements InterfaceC8217d<DataT> {

        /* JADX INFO: renamed from: a */
        public final Resources.Theme f93980a;

        /* JADX INFO: renamed from: b */
        public final Resources f93981b;

        /* JADX INFO: renamed from: c */
        public final e<DataT> f93982c;

        /* JADX INFO: renamed from: d */
        public final int f93983d;

        /* JADX INFO: renamed from: e */
        public DataT f93984e;

        public d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i10) {
            this.f93980a = theme;
            this.f93981b = resources;
            this.f93982c = eVar;
            this.f93983d = i10;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<DataT> mo43683a() {
            return this.f93982c.mo89391a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: b */
        public void mo43688b() {
            DataT datat = this.f93984e;
            if (datat != null) {
                try {
                    this.f93982c.mo89392b(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: d */
        public EnumC15919a mo43690d() {
            return EnumC15919a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [DataT, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: e */
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super DataT> aVar) {
            try {
                DataT datatMo89393c = this.f93982c.mo89393c(this.f93980a, this.f93981b, this.f93983d);
                this.f93984e = datatMo89393c;
                aVar.mo43697f(datatMo89393c);
            } catch (Resources.NotFoundException e10) {
                aVar.mo43696c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: s8.f$e */
    public interface e<DataT> {
        /* JADX INFO: renamed from: a */
        Class<DataT> mo89391a();

        /* JADX INFO: renamed from: b */
        void mo89392b(DataT datat) throws IOException;

        /* JADX INFO: renamed from: c */
        DataT mo89393c(Resources.Theme theme, Resources resources, int i10);
    }

    public C18422f(Context context, e<DataT> eVar) {
        this.f93975a = context.getApplicationContext();
        this.f93976b = eVar;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC18432p<Integer, AssetFileDescriptor> m89386c(Context context) {
        return new a(context);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC18432p<Integer, Drawable> m89387e(Context context) {
        return new b(context);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC18432p<Integer, InputStream> m89388g(Context context) {
        return new c(context);
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<DataT> mo89367b(Integer num, int i10, int i11, C15927i c15927i) {
        Resources.Theme theme = (Resources.Theme) c15927i.m81374a(C20104j.f99713b);
        return new InterfaceC18431o.a<>(new C13927d(num), new d(theme, theme != null ? theme.getResources() : this.f93975a.getResources(), this.f93976b, num.intValue()));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Integer num) {
        return true;
    }
}
