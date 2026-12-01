package p038c0;

import android.location.Location;
import androidx.camera.core.InterfaceC0667d;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p383i2.C14461a;
import p742y.C20303h1;

/* JADX INFO: renamed from: c0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2072f {

    /* JADX INFO: renamed from: c */
    public static final String f9499c = "f";

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<SimpleDateFormat> f9500d = new a();

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<SimpleDateFormat> f9501e = new b();

    /* JADX INFO: renamed from: f */
    public static final ThreadLocal<SimpleDateFormat> f9502f = new c();

    /* JADX INFO: renamed from: g */
    public static final List<String> f9503g = m8863n();

    /* JADX INFO: renamed from: h */
    public static final List<String> f9504h = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: renamed from: a */
    public final C14461a f9505a;

    /* JADX INFO: renamed from: b */
    public boolean f9506b = false;

    /* JADX INFO: renamed from: c0.f$a */
    public class a extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: renamed from: c0.f$b */
    public class b extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: renamed from: c0.f$c */
    public class c extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: renamed from: c0.f$d */
    public static final class d {

        /* JADX INFO: renamed from: c0.f$d$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final double f9507a;

            public a(double d10) {
                this.f9507a = d10;
            }

            /* JADX INFO: renamed from: a */
            public double m8888a() {
                return this.f9507a / 2.23694d;
            }
        }

        /* JADX INFO: renamed from: a */
        public static a m8885a(double d10) {
            return new a(d10 * 0.621371d);
        }

        /* JADX INFO: renamed from: b */
        public static a m8886b(double d10) {
            return new a(d10 * 1.15078d);
        }

        /* JADX INFO: renamed from: c */
        public static a m8887c(double d10) {
            return new a(d10);
        }
    }

    public C2072f(C14461a c14461a) {
        this.f9505a = c14461a;
    }

    /* JADX INFO: renamed from: c */
    public static Date m8855c(String str) throws ParseException {
        return f9500d.get().parse(str);
    }

    /* JADX INFO: renamed from: d */
    public static Date m8856d(String str) throws ParseException {
        return f9502f.get().parse(str);
    }

    /* JADX INFO: renamed from: e */
    public static Date m8857e(String str) throws ParseException {
        return f9501e.get().parse(str);
    }

    /* JADX INFO: renamed from: f */
    public static String m8858f(long j10) {
        return f9502f.get().format(new Date(j10));
    }

    /* JADX INFO: renamed from: h */
    public static C2072f m8859h(File file) throws IOException {
        return m8860i(file.toString());
    }

    /* JADX INFO: renamed from: i */
    public static C2072f m8860i(String str) throws IOException {
        return new C2072f(new C14461a(str));
    }

    /* JADX INFO: renamed from: j */
    public static C2072f m8861j(InterfaceC0667d interfaceC0667d) throws IOException {
        ByteBuffer byteBufferMo163q = interfaceC0667d.mo162z0()[0].mo163q();
        byteBufferMo163q.rewind();
        byte[] bArr = new byte[byteBufferMo163q.capacity()];
        byteBufferMo163q.get(bArr);
        return m8862k(new ByteArrayInputStream(bArr));
    }

    /* JADX INFO: renamed from: k */
    public static C2072f m8862k(InputStream inputStream) throws IOException {
        return new C2072f(new C14461a(inputStream));
    }

    /* JADX INFO: renamed from: n */
    public static List<String> m8863n() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    /* JADX INFO: renamed from: A */
    public void m8864A() throws Throwable {
        if (!this.f9506b) {
            m8865a();
        }
        this.f9505a.m75624c0();
    }

    /* JADX INFO: renamed from: a */
    public final void m8865a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM8858f = m8858f(jCurrentTimeMillis);
        this.f9505a.m75632h0("DateTime", strM8858f);
        try {
            this.f9505a.m75632h0("SubSecTime", Long.toString(jCurrentTimeMillis - m8856d(strM8858f).getTime()));
        } catch (ParseException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8866b(Location location) {
        this.f9505a.m75634i0(location);
    }

    /* JADX INFO: renamed from: g */
    public void m8867g(C2072f c2072f) {
        ArrayList<String> arrayList = new ArrayList(f9503g);
        arrayList.removeAll(f9504h);
        for (String str : arrayList) {
            String strM75637k = this.f9505a.m75637k(str);
            String strM75637k2 = c2072f.f9505a.m75637k(str);
            if (strM75637k != null && !strM75637k.equals(strM75637k2)) {
                c2072f.f9505a.m75632h0(str, strM75637k);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m8868l() {
        int i10;
        switch (m8873r()) {
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 5;
                break;
            case 7:
                i10 = 8;
                break;
            case 8:
                i10 = 7;
                break;
            default:
                i10 = 2;
                break;
        }
        this.f9505a.m75632h0("Orientation", String.valueOf(i10));
    }

    /* JADX INFO: renamed from: m */
    public void m8869m() {
        int i10;
        switch (m8873r()) {
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 1;
                break;
            case 5:
                i10 = 8;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 6;
                break;
            case 8:
                i10 = 5;
                break;
            default:
                i10 = 4;
                break;
        }
        this.f9505a.m75632h0("Orientation", String.valueOf(i10));
    }

    /* JADX INFO: renamed from: o */
    public String m8870o() {
        return this.f9505a.m75637k("ImageDescription");
    }

    /* JADX INFO: renamed from: p */
    public int m8871p() {
        return this.f9505a.m75640m("ImageLength", 0);
    }

    /* JADX INFO: renamed from: q */
    public Location m8872q() {
        double dM8888a;
        String strM75637k = this.f9505a.m75637k("GPSProcessingMethod");
        double[] dArrM75647q = this.f9505a.m75647q();
        double dM75635j = this.f9505a.m75635j(0.0d);
        double dM75639l = this.f9505a.m75639l("GPSSpeed", 0.0d);
        String strM75637k2 = this.f9505a.m75637k("GPSSpeedRef");
        if (strM75637k2 == null) {
            strM75637k2 = "K";
        }
        long jM8880y = m8880y(this.f9505a.m75637k("GPSDateStamp"), this.f9505a.m75637k("GPSTimeStamp"));
        if (dArrM75647q == null) {
            return null;
        }
        if (strM75637k == null) {
            strM75637k = f9499c;
        }
        Location location = new Location(strM75637k);
        location.setLatitude(dArrM75647q[0]);
        location.setLongitude(dArrM75647q[1]);
        if (dM75635j != 0.0d) {
            location.setAltitude(dM75635j);
        }
        if (dM75639l != 0.0d) {
            int iHashCode = strM75637k2.hashCode();
            if (iHashCode != 75) {
                if (iHashCode != 77) {
                    if (iHashCode == 78 && strM75637k2.equals("N")) {
                        dM8888a = d.m8886b(dM75639l).m8888a();
                    }
                } else if (strM75637k2.equals("M")) {
                    dM8888a = d.m8887c(dM75639l).m8888a();
                }
                location.setSpeed((float) dM8888a);
            } else {
                strM75637k2.equals("K");
            }
            dM8888a = d.m8885a(dM75639l).m8888a();
            location.setSpeed((float) dM8888a);
        }
        if (jM8880y != -1) {
            location.setTime(jM8880y);
        }
        return location;
    }

    /* JADX INFO: renamed from: r */
    public int m8873r() {
        return this.f9505a.m75640m("Orientation", 0);
    }

    /* JADX INFO: renamed from: s */
    public int m8874s() {
        switch (m8873r()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public long m8875t() {
        long jM8879x = m8879x(this.f9505a.m75637k("DateTimeOriginal"));
        if (jM8879x == -1) {
            return -1L;
        }
        String strM75637k = this.f9505a.m75637k("SubSecTimeOriginal");
        if (strM75637k == null) {
            return jM8879x;
        }
        try {
            long j10 = Long.parseLong(strM75637k);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jM8879x + j10;
        } catch (NumberFormatException unused) {
            return jM8879x;
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(m8876u()), Integer.valueOf(m8871p()), Integer.valueOf(m8874s()), Boolean.valueOf(m8878w()), Boolean.valueOf(m8877v()), m8872q(), Long.valueOf(m8875t()), m8870o());
    }

    /* JADX INFO: renamed from: u */
    public int m8876u() {
        return this.f9505a.m75640m("ImageWidth", 0);
    }

    /* JADX INFO: renamed from: v */
    public boolean m8877v() {
        return m8873r() == 2;
    }

    /* JADX INFO: renamed from: w */
    public boolean m8878w() {
        int iM8873r = m8873r();
        return iM8873r == 4 || iM8873r == 5 || iM8873r == 7;
    }

    /* JADX INFO: renamed from: x */
    public final long m8879x(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return m8856d(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: y */
    public final long m8880y(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return m8855c(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return m8857e(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return m8879x(str + " " + str2);
    }

    /* JADX INFO: renamed from: z */
    public void m8881z(int i10) {
        if (i10 % 90 != 0) {
            C20303h1.m95795l(f9499c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i10)));
            this.f9505a.m75632h0("Orientation", String.valueOf(0));
            return;
        }
        int i11 = i10 % 360;
        int iM8873r = m8873r();
        while (i11 < 0) {
            i11 += 90;
            switch (iM8873r) {
                case 2:
                    iM8873r = 5;
                    break;
                case 3:
                case 8:
                    iM8873r = 6;
                    break;
                case 4:
                    iM8873r = 7;
                    break;
                case 5:
                    iM8873r = 4;
                    break;
                case 6:
                    iM8873r = 1;
                    break;
                case 7:
                    iM8873r = 2;
                    break;
                default:
                    iM8873r = 8;
                    break;
            }
        }
        while (i11 > 0) {
            i11 -= 90;
            switch (iM8873r) {
                case 2:
                    iM8873r = 7;
                    break;
                case 3:
                    iM8873r = 8;
                    break;
                case 4:
                    iM8873r = 5;
                    break;
                case 5:
                    iM8873r = 2;
                    break;
                case 6:
                    iM8873r = 3;
                    break;
                case 7:
                    iM8873r = 4;
                    break;
                case 8:
                    iM8873r = 1;
                    break;
                default:
                    iM8873r = 6;
                    break;
            }
        }
        this.f9505a.m75632h0("Orientation", String.valueOf(iM8873r));
    }
}
