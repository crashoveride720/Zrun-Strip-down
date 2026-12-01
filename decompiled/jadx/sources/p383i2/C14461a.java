package p383i2;

import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.C2923a0;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.C3582i;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.qix.library.command.CommandCode;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p490n6.C16412h0;
import p614rp.C18221f;
import p614rp.C18237m;
import p627sp.C18539m;
import p627sp.C18540n;

/* JADX INFO: renamed from: i2.a */
/* JADX INFO: loaded from: classes.dex */
public class C14461a {

    /* JADX INFO: renamed from: V */
    public static final SimpleDateFormat f79428V;

    /* JADX INFO: renamed from: W */
    public static final SimpleDateFormat f79429W;

    /* JADX INFO: renamed from: a0 */
    public static final e[] f79433a0;

    /* JADX INFO: renamed from: b0 */
    public static final e[] f79434b0;

    /* JADX INFO: renamed from: c0 */
    public static final e[] f79435c0;

    /* JADX INFO: renamed from: d0 */
    public static final e[] f79436d0;

    /* JADX INFO: renamed from: e0 */
    public static final e[] f79437e0;

    /* JADX INFO: renamed from: f0 */
    public static final e f79438f0;

    /* JADX INFO: renamed from: g0 */
    public static final e[] f79439g0;

    /* JADX INFO: renamed from: h0 */
    public static final e[] f79440h0;

    /* JADX INFO: renamed from: i0 */
    public static final e[] f79441i0;

    /* JADX INFO: renamed from: j0 */
    public static final e[] f79442j0;

    /* JADX INFO: renamed from: k0 */
    public static final e[][] f79443k0;

    /* JADX INFO: renamed from: l0 */
    public static final e[] f79444l0;

    /* JADX INFO: renamed from: m0 */
    public static final HashMap<Integer, e>[] f79445m0;

    /* JADX INFO: renamed from: n0 */
    public static final HashMap<String, e>[] f79446n0;

    /* JADX INFO: renamed from: o0 */
    public static final Set<String> f79447o0;

    /* JADX INFO: renamed from: p0 */
    public static final HashMap<Integer, Integer> f79448p0;

    /* JADX INFO: renamed from: q0 */
    public static final Charset f79449q0;

    /* JADX INFO: renamed from: r0 */
    public static final byte[] f79450r0;

    /* JADX INFO: renamed from: s0 */
    public static final byte[] f79451s0;

    /* JADX INFO: renamed from: t0 */
    public static final Pattern f79452t0;

    /* JADX INFO: renamed from: u0 */
    public static final Pattern f79453u0;

    /* JADX INFO: renamed from: v0 */
    public static final Pattern f79454v0;

    /* JADX INFO: renamed from: w0 */
    public static final Pattern f79456w0;

    /* JADX INFO: renamed from: a */
    public String f79460a;

    /* JADX INFO: renamed from: b */
    public FileDescriptor f79461b;

    /* JADX INFO: renamed from: c */
    public AssetManager.AssetInputStream f79462c;

    /* JADX INFO: renamed from: d */
    public int f79463d;

    /* JADX INFO: renamed from: e */
    public boolean f79464e;

    /* JADX INFO: renamed from: f */
    public final HashMap<String, d>[] f79465f;

    /* JADX INFO: renamed from: g */
    public Set<Integer> f79466g;

    /* JADX INFO: renamed from: h */
    public ByteOrder f79467h;

    /* JADX INFO: renamed from: i */
    public boolean f79468i;

    /* JADX INFO: renamed from: j */
    public boolean f79469j;

    /* JADX INFO: renamed from: k */
    public boolean f79470k;

    /* JADX INFO: renamed from: l */
    public int f79471l;

    /* JADX INFO: renamed from: m */
    public int f79472m;

    /* JADX INFO: renamed from: n */
    public byte[] f79473n;

    /* JADX INFO: renamed from: o */
    public int f79474o;

    /* JADX INFO: renamed from: p */
    public int f79475p;

    /* JADX INFO: renamed from: q */
    public int f79476q;

    /* JADX INFO: renamed from: r */
    public int f79477r;

    /* JADX INFO: renamed from: s */
    public int f79478s;

    /* JADX INFO: renamed from: t */
    public boolean f79479t;

    /* JADX INFO: renamed from: u */
    public d f79480u;

    /* JADX INFO: renamed from: v */
    public boolean f79481v;

    /* JADX INFO: renamed from: w */
    public static final boolean f79455w = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: x */
    public static final List<Integer> f79457x = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: y */
    public static final List<Integer> f79458y = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: z */
    public static final int[] f79459z = {8, 8, 8};

    /* JADX INFO: renamed from: A */
    public static final int[] f79407A = {4};

    /* JADX INFO: renamed from: B */
    public static final int[] f79408B = {8};

    /* JADX INFO: renamed from: C */
    public static final byte[] f79409C = {-1, CommandCode.COMMAND_SET_GeoInfo, -1};

    /* JADX INFO: renamed from: D */
    public static final byte[] f79410D = {102, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 121, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO};

    /* JADX INFO: renamed from: E */
    public static final byte[] f79411E = {109, 105, 102, 49};

    /* JADX INFO: renamed from: F */
    public static final byte[] f79412F = {104, 101, 105, 99};

    /* JADX INFO: renamed from: G */
    public static final byte[] f79413G = {CommandCode.COMMAND_RET_BIND, 118, 105, 102};

    /* JADX INFO: renamed from: H */
    public static final byte[] f79414H = {CommandCode.COMMAND_RET_BIND, 118, 105, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO};

    /* JADX INFO: renamed from: I */
    public static final byte[] f79415I = {79, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 89, 77, CommandCode.COMMAND_SEND_CONTACTS, 0};

    /* JADX INFO: renamed from: J */
    public static final byte[] f79416J = {79, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 89, 77, CommandCode.COMMAND_SEND_CONTACTS, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SHAVE_SWITCH, 0, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO};

    /* JADX INFO: renamed from: K */
    public static final byte[] f79417K = {-119, CommandCode.COMMAND_SEND_CONTACTS, 78, CommandCode.COMMAND_QUERY_QR_CODE, 13, 10, 26, 10};

    /* JADX INFO: renamed from: L */
    public static final byte[] f79418L = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: M */
    public static final byte[] f79419M = {CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_SEND_NEWS_CONTENT};

    /* JADX INFO: renamed from: N */
    public static final byte[] f79420N = {87, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_SEND_CONTACTS};

    /* JADX INFO: renamed from: O */
    public static final byte[] f79421O = {CommandCode.COMMAND_SEND_STOCK_CONTENT, 88, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_SEND_NEWS_CONTENT};

    /* JADX INFO: renamed from: P */
    public static final byte[] f79422P = {-99, 1, CommandCode.COMMAND_SEND_HEALTH_DETECT};

    /* JADX INFO: renamed from: Q */
    public static final byte[] f79423Q = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R */
    public static final byte[] f79424R = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: S */
    public static final byte[] f79425S = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: T */
    public static final byte[] f79426T = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: U */
    public static final byte[] f79427U = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: X */
    public static final String[] f79430X = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: Y */
    public static final int[] f79431Y = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: Z */
    public static final byte[] f79432Z = {CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 0, 0, 0};

    /* JADX INFO: renamed from: i2.a$a */
    public class a extends MediaDataSource {

        /* JADX INFO: renamed from: a */
        public long f79482a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ g f79483b;

        public a(g gVar) {
            this.f79483b = gVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) throws IOException {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f79482a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f79483b.available())) {
                        return -1;
                    }
                    this.f79483b.m75691D(j10);
                    this.f79482a = j10;
                }
                if (i11 > this.f79483b.available()) {
                    i11 = this.f79483b.available();
                }
                int i12 = this.f79483b.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f79482a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f79482a = -1L;
            return -1;
        }
    }

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, 3, 4), new e("BitsPerSample", BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED, 3), new e("Compression", BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN, 3), new e("PhotometricInterpretation", BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", BNMapObserver.EventMapView.EVENT_MAP_ZOOM_UPDATE, 3), new e("SamplesPerPixel", BNMapObserver.EventMapView.EVENT_CLICKED_POI_LAYER, 3), new e("RowsPerStrip", BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", BNMapObserver.EventMapView.EVENT_CLICKED_DEST_NODE_BUBBLE, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        f79433a0 = eVarArr;
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f79434b0 = eVarArr2;
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        f79435c0 = eVarArr3;
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        f79436d0 = eVarArr4;
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, 3, 4), new e("BitsPerSample", BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED, 3), new e("Compression", BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN, 3), new e("PhotometricInterpretation", BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", BNMapObserver.EventMapView.EVENT_MAP_ZOOM_UPDATE, 3), new e("SamplesPerPixel", BNMapObserver.EventMapView.EVENT_CLICKED_POI_LAYER, 3), new e("RowsPerStrip", BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", BNMapObserver.EventMapView.EVENT_CLICKED_DEST_NODE_BUBBLE, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f79437e0 = eVarArr5;
        f79438f0 = new e("StripOffsets", 273, 3);
        e[] eVarArr6 = {new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f79439g0 = eVarArr6;
        e[] eVarArr7 = {new e("PreviewImageStart", BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, 4), new e("PreviewImageLength", BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED, 4)};
        f79440h0 = eVarArr7;
        e[] eVarArr8 = {new e("AspectFrame", 4371, 3)};
        f79441i0 = eVarArr8;
        e[] eVarArr9 = {new e("ColorSpace", 55, 3)};
        f79442j0 = eVarArr9;
        e[][] eVarArr10 = {eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, eVarArr6, eVarArr7, eVarArr8, eVarArr9};
        f79443k0 = eVarArr10;
        f79444l0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f79445m0 = new HashMap[eVarArr10.length];
        f79446n0 = new HashMap[eVarArr10.length];
        f79447o0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f79448p0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f79449q0 = charsetForName;
        f79450r0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f79451s0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f79428V = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f79429W = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            e[][] eVarArr11 = f79443k0;
            if (i10 >= eVarArr11.length) {
                HashMap<Integer, Integer> map = f79448p0;
                e[] eVarArr12 = f79444l0;
                map.put(Integer.valueOf(eVarArr12[0].f79496a), 5);
                map.put(Integer.valueOf(eVarArr12[1].f79496a), 1);
                map.put(Integer.valueOf(eVarArr12[2].f79496a), 2);
                map.put(Integer.valueOf(eVarArr12[3].f79496a), 3);
                map.put(Integer.valueOf(eVarArr12[4].f79496a), 7);
                map.put(Integer.valueOf(eVarArr12[5].f79496a), 8);
                f79452t0 = Pattern.compile(".*[1-9].*");
                f79453u0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f79454v0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f79456w0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f79445m0[i10] = new HashMap<>();
            f79446n0[i10] = new HashMap<>();
            for (e eVar : eVarArr11[i10]) {
                f79445m0[i10].put(Integer.valueOf(eVar.f79496a), eVar);
                f79446n0[i10].put(eVar.f79497b, eVar);
            }
            i10++;
        }
    }

    public C14461a(FileDescriptor fileDescriptor) throws Throwable {
        boolean z10;
        FileInputStream fileInputStream;
        Throwable th2;
        e[][] eVarArr = f79443k0;
        this.f79465f = new HashMap[eVarArr.length];
        this.f79466g = new HashSet(eVarArr.length);
        this.f79467h = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor == null) {
            C3582i.m15514a("fileDescriptor cannot be null");
            throw null;
        }
        this.f79462c = null;
        this.f79460a = null;
        if (m75592O(fileDescriptor)) {
            this.f79461b = fileDescriptor;
            try {
                fileDescriptor = Os.dup(fileDescriptor);
                z10 = true;
            } catch (Exception e10) {
                throw new IOException("Failed to duplicate file descriptor", e10);
            }
        } else {
            this.f79461b = null;
            z10 = false;
        }
        try {
            fileInputStream = new FileInputStream(fileDescriptor);
            try {
                m75615T(fileInputStream);
                C14462b.m75693b(fileInputStream);
                if (z10) {
                    C14462b.m75692a(fileDescriptor);
                }
            } catch (Throwable th3) {
                th2 = th3;
                C14462b.m75693b(fileInputStream);
                if (z10) {
                    C14462b.m75692a(fileDescriptor);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th2 = th4;
        }
    }

    /* JADX INFO: renamed from: C */
    public static int m75589C(int i10) {
        if (i10 != 4) {
            return (i10 == 9 || i10 == 15 || i10 == 12 || i10 == 13) ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: D */
    public static Pair<Integer, Integer> m75590D(String str) {
        if (str.contains(SystemInfoUtil.COMMA)) {
            String[] strArrSplit = str.split(SystemInfoUtil.COMMA, -1);
            Pair<Integer, Integer> pairM75590D = m75590D(strArrSplit[0]);
            if (((Integer) pairM75590D.first).intValue() == 2) {
                return pairM75590D;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair<Integer, Integer> pairM75590D2 = m75590D(strArrSplit[i10]);
                int iIntValue = (((Integer) pairM75590D2.first).equals(pairM75590D.first) || ((Integer) pairM75590D2.second).equals(pairM75590D.first)) ? ((Integer) pairM75590D.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairM75590D.second).intValue() == -1 || !(((Integer) pairM75590D2.first).equals(pairM75590D.second) || ((Integer) pairM75590D2.second).equals(pairM75590D.second))) ? -1 : ((Integer) pairM75590D.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairM75590D = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairM75590D = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairM75590D;
        }
        if (!str.contains(WatchConstant.FAT_FS_ROOT)) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    if (j10 < 0 || j10 > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                        return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split(WatchConstant.FAT_FS_ROOT, -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= 2147483647L && j12 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    /* JADX INFO: renamed from: J */
    public static boolean m75591J(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f79409C;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: O */
    public static boolean m75592O(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f79455w) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m75593Q(int i10) {
        return i10 == 4 || i10 == 13 || i10 == 14;
    }

    /* JADX INFO: renamed from: g */
    public static double m75598g(String str, String str2) {
        try {
            String[] strArrSplit = str.split(SystemInfoUtil.COMMA, -1);
            String[] strArrSplit2 = strArrSplit[0].split(WatchConstant.FAT_FS_ROOT, -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split(WatchConstant.FAT_FS_ROOT, -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split(WatchConstant.FAT_FS_ROOT, -1);
            double d12 = d10 + (d11 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m75599l0(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    /* JADX INFO: renamed from: n0 */
    public static void m75600n0(CRC32 crc32, int i10) {
        crc32.update(i10 >>> 24);
        crc32.update(i10 >>> 16);
        crc32.update(i10 >>> 8);
        crc32.update(i10);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX INFO: renamed from: A */
    public byte[] m75601A() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Exception e10;
        InputStream inputStream = null;
        if (!this.f79468i) {
            return null;
        }
        byte[] bArr = this.f79473n;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.f79462c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                        C14462b.m75693b(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception e11) {
                    e10 = e11;
                    fileDescriptor = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    C14462b.m75693b(fileInputStream);
                    if (fileDescriptor != null) {
                        C14462b.m75692a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileDescriptor = null;
                    inputStream = fileInputStream;
                    C14462b.m75693b(inputStream);
                    if (fileDescriptor != null) {
                        C14462b.m75692a(fileDescriptor);
                    }
                    throw th;
                }
            } else if (this.f79460a != null) {
                fileInputStream = new FileInputStream(this.f79460a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorDup = Os.dup(this.f79461b);
                try {
                    Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = new FileInputStream(fileDescriptorDup);
                } catch (Exception e12) {
                    e10 = e12;
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    C14462b.m75693b(fileInputStream);
                    if (fileDescriptor != null) {
                        C14462b.m75692a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    fileDescriptor = fileDescriptorDup;
                    C14462b.m75693b(inputStream);
                    if (fileDescriptor != null) {
                        C14462b.m75692a(fileDescriptor);
                    }
                    throw th;
                }
            }
            try {
                try {
                    b bVar = new b(fileInputStream);
                    bVar.m75665n(this.f79471l + this.f79475p);
                    byte[] bArr2 = new byte[this.f79472m];
                    bVar.readFully(bArr2);
                    this.f79473n = bArr2;
                    C14462b.m75693b(fileInputStream);
                    if (fileDescriptor != null) {
                        C14462b.m75692a(fileDescriptor);
                    }
                    return bArr2;
                } catch (Exception e13) {
                    e10 = e13;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    C14462b.m75693b(fileInputStream);
                    if (fileDescriptor != null) {
                        C14462b.m75692a(fileDescriptor);
                    }
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = fileInputStream;
                C14462b.m75693b(inputStream);
                if (fileDescriptor != null) {
                    C14462b.m75692a(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception e14) {
            fileInputStream = null;
            e10 = e14;
            fileDescriptor = null;
        } catch (Throwable th5) {
            th = th5;
            fileDescriptor = null;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m75602B(b bVar) throws Throwable {
        if (f79455w) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.m75664m(ByteOrder.LITTLE_ENDIAN);
        bVar.m75665n(f79419M.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = f79420N;
        bVar.m75665n(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f79421O, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i11];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f79450r0;
                    if (C14462b.m75697f(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i11);
                    }
                    this.f79475p = i12;
                    m75619X(bArrCopyOfRange, 0);
                    m75638k0(new b(bArrCopyOfRange));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.m75665n(i11);
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt WebP file.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m75603E(b bVar, HashMap<String, d> map) throws Throwable {
        d dVar = map.get("JPEGInterchangeFormat");
        d dVar2 = map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iM75684m = dVar.m75684m(this.f79467h);
        int iM75684m2 = dVar2.m75684m(this.f79467h);
        if (this.f79463d == 7) {
            iM75684m += this.f79476q;
        }
        if (iM75684m > 0 && iM75684m2 > 0) {
            this.f79468i = true;
            if (this.f79460a == null && this.f79462c == null && this.f79461b == null) {
                byte[] bArr = new byte[iM75684m2];
                bVar.m75665n(iM75684m);
                bVar.readFully(bArr);
                this.f79473n = bArr;
            }
            this.f79471l = iM75684m;
            this.f79472m = iM75684m2;
        }
        if (f79455w) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM75684m + ", length: " + iM75684m2);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m75604F(b bVar, HashMap<String, d> map) throws IOException {
        int i10;
        d dVar = map.get("StripOffsets");
        d dVar2 = map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrM75694c = C14462b.m75694c(dVar.m75686o(this.f79467h));
        long[] jArrM75694c2 = C14462b.m75694c(dVar2.m75686o(this.f79467h));
        if (jArrM75694c == null || jArrM75694c.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrM75694c2 == null || jArrM75694c2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrM75694c.length != jArrM75694c2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j10 = 0;
        for (long j11 : jArrM75694c2) {
            j10 += j11;
        }
        int i11 = (int) j10;
        byte[] bArr = new byte[i11];
        int i12 = 1;
        this.f79470k = true;
        this.f79469j = true;
        this.f79468i = true;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < jArrM75694c.length) {
            int i16 = (int) jArrM75694c[i13];
            int i17 = (int) jArrM75694c2[i13];
            if (i13 < jArrM75694c.length - i12) {
                i10 = i13;
                if (i16 + i17 != jArrM75694c[i10 + 1]) {
                    this.f79470k = false;
                }
            } else {
                i10 = i13;
            }
            int i18 = i16 - i14;
            if (i18 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.m75665n(i18);
                int i19 = i14 + i18;
                byte[] bArr2 = new byte[i17];
                try {
                    bVar.readFully(bArr2);
                    i14 = i19 + i17;
                    System.arraycopy(bArr2, 0, bArr, i15, i17);
                    i15 += i17;
                    i13 = i10 + 1;
                    i12 = 1;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i17 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i18 + " bytes.");
                return;
            }
        }
        this.f79473n = bArr;
        if (this.f79470k) {
            this.f79471l = (int) jArrM75694c[0];
            this.f79472m = i11;
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m75605G(String str) throws Throwable {
        if (str == null) {
            C3582i.m15514a("filename cannot be null");
            return;
        }
        FileInputStream fileInputStream = null;
        this.f79462c = null;
        this.f79460a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (m75592O(fileInputStream2.getFD())) {
                    this.f79461b = fileInputStream2.getFD();
                } else {
                    this.f79461b = null;
                }
                m75615T(fileInputStream2);
                C14462b.m75693b(fileInputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                C14462b.m75693b(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m75606H() {
        int iM75640m = m75640m("Orientation", 1);
        return iM75640m == 2 || iM75640m == 7 || iM75640m == 4 || iM75640m == 5;
    }

    /* JADX INFO: renamed from: I */
    public final int m75607I(byte[] bArr) throws Throwable {
        long j10;
        b bVar = null;
        try {
            try {
                b bVar2 = new b(bArr);
                try {
                    long length = bVar2.readInt();
                    byte[] bArr2 = new byte[4];
                    bVar2.readFully(bArr2);
                    if (!Arrays.equals(bArr2, f79410D)) {
                        bVar2.close();
                        return 0;
                    }
                    if (length == 1) {
                        length = bVar2.readLong();
                        j10 = 16;
                        if (length < 16) {
                            bVar2.close();
                            return 0;
                        }
                    } else {
                        j10 = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j11 = length - j10;
                    if (j11 < 8) {
                        bVar2.close();
                        return 0;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z10 = false;
                    boolean z11 = false;
                    boolean z12 = false;
                    for (long j12 = 0; j12 < j11 / 4; j12++) {
                        try {
                            bVar2.readFully(bArr3);
                            if (j12 != 1) {
                                if (Arrays.equals(bArr3, f79411E)) {
                                    z10 = true;
                                } else if (Arrays.equals(bArr3, f79412F)) {
                                    z11 = true;
                                } else if (Arrays.equals(bArr3, f79413G) || Arrays.equals(bArr3, f79414H)) {
                                    z12 = true;
                                }
                                if (!z10) {
                                    continue;
                                } else {
                                    if (z11) {
                                        bVar2.close();
                                        return 12;
                                    }
                                    if (z12) {
                                        bVar2.close();
                                        return 15;
                                    }
                                }
                            }
                        } catch (EOFException unused) {
                            bVar2.close();
                            return 0;
                        }
                    }
                    bVar2.close();
                } catch (Exception e10) {
                    e = e10;
                    bVar = bVar2;
                    if (f79455w) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar != null) {
                        bVar.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bVar = bVar2;
                    if (bVar != null) {
                        bVar.close();
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
            return 0;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: K */
    public final boolean m75608K(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderM75618W = m75618W(bVar2);
                this.f79467h = byteOrderM75618W;
                bVar2.m75664m(byteOrderM75618W);
                short s10 = bVar2.readShort();
                boolean z10 = s10 == 20306 || s10 == 21330;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m75609L(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f79417K;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: M */
    public final boolean m75610M(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m75611N(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderM75618W = m75618W(bVar2);
                this.f79467h = byteOrderM75618W;
                bVar2.m75664m(byteOrderM75618W);
                boolean z10 = bVar2.readShort() == 85;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m75612P(HashMap<String, d> map) {
        d dVar;
        int iM75684m;
        d dVar2 = map.get("BitsPerSample");
        if (dVar2 != null) {
            int[] iArr = (int[]) dVar2.m75686o(this.f79467h);
            int[] iArr2 = f79459z;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f79463d == 3 && (dVar = map.get("PhotometricInterpretation")) != null && (((iM75684m = dVar.m75684m(this.f79467h)) == 1 && Arrays.equals(iArr, f79408B)) || (iM75684m == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f79455w) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m75613R(HashMap<String, d> map) {
        d dVar = map.get("ImageLength");
        d dVar2 = map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.m75684m(this.f79467h) <= 512 && dVar2.m75684m(this.f79467h) <= 512;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m75614S(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f79419M;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = f79420N;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f79419M.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00af A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #2 {all -> 0x0013, blocks: (B:3:0x0002, B:5:0x0007, B:12:0x001c, B:14:0x0020, B:15:0x002e, B:17:0x0036, B:19:0x003f, B:38:0x0071, B:25:0x0050, B:32:0x005e, B:35:0x0066, B:36:0x006a, B:37:0x006e, B:39:0x007b, B:41:0x0085, B:44:0x008d, B:47:0x0095, B:50:0x009d, B:55:0x00ab, B:57:0x00af), top: B:66:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: T */
    public final void m75615T(InputStream inputStream) {
        boolean z10;
        for (int i10 = 0; i10 < f79443k0.length; i10++) {
            try {
                try {
                    this.f79465f[i10] = new HashMap<>();
                } catch (Throwable th2) {
                    m75626e();
                    if (f79455w) {
                        m75617V();
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                e = e10;
                z10 = f79455w;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m75626e();
                if (z10) {
                    m75617V();
                    return;
                }
                return;
            } catch (UnsupportedOperationException e11) {
                e = e11;
                z10 = f79455w;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m75626e();
                if (z10) {
                    m75617V();
                    return;
                }
                return;
            }
        }
        if (!this.f79464e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f79463d = m75649r(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (m75599l0(this.f79463d)) {
            g gVar = new g(inputStream);
            if (!this.f79464e) {
                int i11 = this.f79463d;
                if (i11 == 12 || i11 == 15) {
                    m75643o(gVar, i11);
                } else if (i11 == 7) {
                    m75651s(gVar);
                } else if (i11 == 10) {
                    m75657x(gVar);
                } else {
                    m75655v(gVar);
                }
            } else if (!m75658y(gVar)) {
                m75626e();
                if (f79455w) {
                    m75617V();
                    return;
                }
                return;
            }
            gVar.m75691D(this.f79475p);
            m75638k0(gVar);
        } else {
            b bVar = new b(inputStream);
            int i12 = this.f79463d;
            if (i12 == 4) {
                m75645p(bVar, 0, 0);
            } else if (i12 == 13) {
                m75653t(bVar);
            } else if (i12 == 9) {
                m75654u(bVar);
            } else if (i12 == 14) {
                m75602B(bVar);
            }
        }
        m75626e();
        if (f79455w) {
            m75617V();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m75616U(b bVar) throws IOException {
        ByteOrder byteOrderM75618W = m75618W(bVar);
        this.f79467h = byteOrderM75618W;
        bVar.m75664m(byteOrderM75618W);
        int unsignedShort = bVar.readUnsignedShort();
        int i10 = this.f79463d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            C18540n.m89903a("Invalid start code: ", Integer.toHexString(unsignedShort));
            return;
        }
        int i11 = bVar.readInt();
        if (i11 < 8) {
            C18539m.m89902a("Invalid first Ifd offset: ", i11);
            return;
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            bVar.m75665n(i12);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m75617V() {
        for (int i10 = 0; i10 < this.f79465f.length; i10++) {
            Log.d("ExifInterface", "The size of tag group[" + i10 + "]: " + this.f79465f[i10].size());
            for (Map.Entry<String, d> entry : this.f79465f[i10].entrySet()) {
                d value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m75685n(this.f79467h) + "'");
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final ByteOrder m75618W(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            if (f79455w) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 != 19789) {
            C18540n.m89903a("Invalid byte order: ", Integer.toHexString(s10));
            return null;
        }
        if (f79455w) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: X */
    public final void m75619X(byte[] bArr, int i10) throws IOException {
        g gVar = new g(bArr);
        m75616U(gVar);
        m75620Y(gVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0283  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:121:0x0318  */
    /* JADX WARN: Code duplicated, block: B:148:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0124  */
    /* JADX WARN: Code duplicated, block: B:47:0x0129  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x014b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0159  */
    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01af  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:84:0x0204  */
    /* JADX WARN: Code duplicated, block: B:86:0x020b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0225  */
    /* JADX WARN: Code duplicated, block: B:99:0x026d A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x026f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:102:0x0283, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0135, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01c3, please report this as an issue */
    /* JADX INFO: renamed from: Y */
    public final void m75620Y(g gVar, int i10) throws IOException {
        int i11;
        e eVar;
        long j10;
        boolean z10;
        boolean z11;
        e eVar2;
        Integer num;
        e eVar3;
        long j11;
        int unsignedShort;
        long jM75663l;
        String str;
        int i12;
        this.f79466g.add(Integer.valueOf(gVar.m75661j()));
        short s10 = gVar.readShort();
        if (f79455w) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s10));
        }
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (s11 < s10) {
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i13 = gVar.readInt();
            long jM75661j = ((long) gVar.m75661j()) + 4;
            e eVar4 = f79445m0[i10].get(Integer.valueOf(unsignedShort2));
            boolean z12 = f79455w;
            if (z12) {
                i11 = 4;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), eVar4 != null ? eVar4.f79497b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i13)));
            } else {
                i11 = 4;
            }
            if (eVar4 != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f79431Y;
                    if (unsignedShort3 < iArr.length) {
                        if (eVar4.m75688a(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = eVar4.f79498c;
                            }
                            eVar = eVar4;
                            j10 = ((long) i13) * ((long) iArr[unsignedShort3]);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z12) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i13);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z12) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f79430X[unsignedShort3] + ") is unexpected for tag: " + eVar4.f79497b);
                        }
                    }
                    if (z10) {
                        if (j10 > 4) {
                            i12 = gVar.readInt();
                            if (z12) {
                                Log.d("ExifInterface", "seek to data offset: " + i12);
                            }
                            if (this.f79463d == 7) {
                                z11 = z12;
                                eVar2 = eVar;
                                if ("MakerNote".equals(eVar2.f79497b)) {
                                    this.f79476q = i12;
                                } else if (i10 != 6 && "ThumbnailImage".equals(eVar2.f79497b)) {
                                    this.f79477r = i12;
                                    this.f79478s = i13;
                                    d dVarM75681j = d.m75681j(6, this.f79467h);
                                    d dVarM75677f = d.m75677f(this.f79477r, this.f79467h);
                                    d dVarM75677f2 = d.m75677f(this.f79478s, this.f79467h);
                                    this.f79465f[i11].put("Compression", dVarM75681j);
                                    this.f79465f[i11].put("JPEGInterchangeFormat", dVarM75677f);
                                    this.f79465f[i11].put("JPEGInterchangeFormatLength", dVarM75677f2);
                                }
                            } else {
                                z11 = z12;
                                eVar2 = eVar;
                            }
                            gVar.m75691D(i12);
                        } else {
                            z11 = z12;
                            jM75661j = jM75661j;
                            eVar2 = eVar;
                        }
                        num = f79448p0.get(Integer.valueOf(unsignedShort2));
                        if (z11) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == i11) {
                                    jM75663l = gVar.m75663l();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = gVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = gVar.readInt();
                                } else {
                                    jM75663l = -1;
                                }
                                if (z11) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM75663l), eVar2.f79497b));
                                }
                                if (jM75663l > 0 || (gVar.m75660g() != -1 && jM75663l >= gVar.m75660g())) {
                                    if (z11) {
                                        str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                                        if (gVar.m75660g() != -1) {
                                            str = str + " (total length: " + gVar.m75660g() + ")";
                                        }
                                        Log.d("ExifInterface", str);
                                    }
                                } else if (!this.f79466g.contains(Integer.valueOf((int) jM75663l))) {
                                    gVar.m75691D(jM75663l);
                                    m75620Y(gVar, num.intValue());
                                } else if (z11) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM75663l + ")");
                                }
                                gVar.m75691D(jM75661j);
                            } else {
                                unsignedShort = gVar.readUnsignedShort();
                            }
                            jM75663l = unsignedShort;
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM75663l), eVar2.f79497b));
                            }
                            if (jM75663l > 0) {
                                if (z11) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                                    if (gVar.m75660g() != -1) {
                                        str = str + " (total length: " + gVar.m75660g() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                                if (gVar.m75660g() != -1) {
                                    str = str + " (total length: " + gVar.m75660g() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            gVar.m75691D(jM75661j);
                        } else {
                            int iM75661j = gVar.m75661j() + this.f79475p;
                            byte[] bArr = new byte[(int) j10];
                            gVar.readFully(bArr);
                            long j12 = iM75661j;
                            eVar3 = eVar2;
                            j11 = jM75661j;
                            d dVar = new d(unsignedShort3, i13, j12, bArr);
                            this.f79465f[i10].put(eVar3.f79497b, dVar);
                            if ("DNGVersion".equals(eVar3.f79497b)) {
                                this.f79463d = 3;
                            }
                            if (((!"Make".equals(eVar3.f79497b) || "Model".equals(eVar3.f79497b)) && dVar.m75685n(this.f79467h).contains("PENTAX")) || ("Compression".equals(eVar3.f79497b) && dVar.m75684m(this.f79467h) == 65535)) {
                                this.f79463d = 8;
                            }
                            if (gVar.m75661j() != j11) {
                                gVar.m75691D(j11);
                            }
                        }
                    } else {
                        gVar.m75691D(jM75661j);
                    }
                    s11 = (short) (s11 + 1);
                    s10 = s10;
                }
                eVar = eVar4;
                if (z12) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j10 = 0;
                z10 = false;
                if (z10) {
                    gVar.m75691D(jM75661j);
                } else {
                    if (j10 > 4) {
                        i12 = gVar.readInt();
                        if (z12) {
                            Log.d("ExifInterface", "seek to data offset: " + i12);
                        }
                        if (this.f79463d == 7) {
                            z11 = z12;
                            eVar2 = eVar;
                            if ("MakerNote".equals(eVar2.f79497b)) {
                                this.f79476q = i12;
                            } else if (i10 != 6) {
                            }
                        } else {
                            z11 = z12;
                            eVar2 = eVar;
                        }
                        gVar.m75691D(i12);
                    } else {
                        z11 = z12;
                        jM75661j = jM75661j;
                        eVar2 = eVar;
                    }
                    num = f79448p0.get(Integer.valueOf(unsignedShort2));
                    if (z11) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == i11) {
                                jM75663l = gVar.m75663l();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = gVar.readInt();
                            } else {
                                unsignedShort = gVar.readShort();
                            }
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM75663l), eVar2.f79497b));
                            }
                            if (jM75663l > 0) {
                                if (z11) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                                    if (gVar.m75660g() != -1) {
                                        str = str + " (total length: " + gVar.m75660g() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                                if (gVar.m75660g() != -1) {
                                    str = str + " (total length: " + gVar.m75660g() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            gVar.m75691D(jM75661j);
                        } else {
                            unsignedShort = gVar.readUnsignedShort();
                        }
                        jM75663l = unsignedShort;
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM75663l), eVar2.f79497b));
                        }
                        if (jM75663l > 0) {
                            if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                                if (gVar.m75660g() != -1) {
                                    str = str + " (total length: " + gVar.m75660g() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                            if (gVar.m75660g() != -1) {
                                str = str + " (total length: " + gVar.m75660g() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        gVar.m75691D(jM75661j);
                    } else {
                        int iM75661j2 = gVar.m75661j() + this.f79475p;
                        byte[] bArr2 = new byte[(int) j10];
                        gVar.readFully(bArr2);
                        long j13 = iM75661j2;
                        eVar3 = eVar2;
                        j11 = jM75661j;
                        d dVar2 = new d(unsignedShort3, i13, j13, bArr2);
                        this.f79465f[i10].put(eVar3.f79497b, dVar2);
                        if ("DNGVersion".equals(eVar3.f79497b)) {
                            this.f79463d = 3;
                        }
                        if (!"Make".equals(eVar3.f79497b)) {
                        }
                        this.f79463d = 8;
                        if (gVar.m75661j() != j11) {
                            gVar.m75691D(j11);
                        }
                    }
                }
                s11 = (short) (s11 + 1);
                s10 = s10;
            } else if (z12) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            eVar = eVar4;
            j10 = 0;
            z10 = false;
            if (z10) {
                gVar.m75691D(jM75661j);
            } else {
                if (j10 > 4) {
                    i12 = gVar.readInt();
                    if (z12) {
                        Log.d("ExifInterface", "seek to data offset: " + i12);
                    }
                    if (this.f79463d == 7) {
                        z11 = z12;
                        eVar2 = eVar;
                        if ("MakerNote".equals(eVar2.f79497b)) {
                            this.f79476q = i12;
                        } else if (i10 != 6) {
                        }
                    } else {
                        z11 = z12;
                        eVar2 = eVar;
                    }
                    gVar.m75691D(i12);
                } else {
                    z11 = z12;
                    jM75661j = jM75661j;
                    eVar2 = eVar;
                }
                num = f79448p0.get(Integer.valueOf(unsignedShort2));
                if (z11) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i11) {
                            jM75663l = gVar.m75663l();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = gVar.readInt();
                        } else {
                            unsignedShort = gVar.readShort();
                        }
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM75663l), eVar2.f79497b));
                        }
                        if (jM75663l > 0) {
                            if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                                if (gVar.m75660g() != -1) {
                                    str = str + " (total length: " + gVar.m75660g() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                            if (gVar.m75660g() != -1) {
                                str = str + " (total length: " + gVar.m75660g() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        gVar.m75691D(jM75661j);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    jM75663l = unsignedShort;
                    if (z11) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM75663l), eVar2.f79497b));
                    }
                    if (jM75663l > 0) {
                        if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                            if (gVar.m75660g() != -1) {
                                str = str + " (total length: " + gVar.m75660g() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                    } else if (z11) {
                        str = "Skip jump into the IFD since its offset is invalid: " + jM75663l;
                        if (gVar.m75660g() != -1) {
                            str = str + " (total length: " + gVar.m75660g() + ")";
                        }
                        Log.d("ExifInterface", str);
                    }
                    gVar.m75691D(jM75661j);
                } else {
                    int iM75661j3 = gVar.m75661j() + this.f79475p;
                    byte[] bArr3 = new byte[(int) j10];
                    gVar.readFully(bArr3);
                    long j14 = iM75661j3;
                    eVar3 = eVar2;
                    j11 = jM75661j;
                    d dVar3 = new d(unsignedShort3, i13, j14, bArr3);
                    this.f79465f[i10].put(eVar3.f79497b, dVar3);
                    if ("DNGVersion".equals(eVar3.f79497b)) {
                        this.f79463d = 3;
                    }
                    if (!"Make".equals(eVar3.f79497b)) {
                    }
                    this.f79463d = 8;
                    if (gVar.m75661j() != j11) {
                        gVar.m75691D(j11);
                    }
                }
            }
            s11 = (short) (s11 + 1);
            s10 = s10;
        }
        int i14 = gVar.readInt();
        boolean z13 = f79455w;
        if (z13) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i14)));
        }
        long j15 = i14;
        if (j15 <= 0) {
            if (z13) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        if (this.f79466g.contains(Integer.valueOf(i14))) {
            if (z13) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        gVar.m75691D(j15);
        if (this.f79465f[4].isEmpty()) {
            m75620Y(gVar, 4);
        } else if (this.f79465f[5].isEmpty()) {
            m75620Y(gVar, 5);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m75621Z(String str) {
        for (int i10 = 0; i10 < f79443k0.length; i10++) {
            this.f79465f[i10].remove(str);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m75622a0(int i10, String str, String str2) {
        if (this.f79465f[i10].isEmpty() || this.f79465f[i10].get(str) == null) {
            return;
        }
        HashMap<String, d> map = this.f79465f[i10];
        map.put(str2, map.get(str));
        this.f79465f[i10].remove(str);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m75623b0(g gVar, int i10) throws Throwable {
        d dVar = this.f79465f[i10].get("ImageLength");
        d dVar2 = this.f79465f[i10].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f79465f[i10].get("JPEGInterchangeFormat");
            d dVar4 = this.f79465f[i10].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iM75684m = dVar3.m75684m(this.f79467h);
            int iM75684m2 = dVar3.m75684m(this.f79467h);
            gVar.m75691D(iM75684m);
            byte[] bArr = new byte[iM75684m2];
            gVar.readFully(bArr);
            m75645p(new b(bArr), iM75684m, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00ef A[Catch: all -> 0x00f8, Exception -> 0x00fc, TryCatch #18 {Exception -> 0x00fc, all -> 0x00f8, blocks: (B:68:0x00eb, B:70:0x00ef, B:78:0x010d, B:77:0x00fe), top: B:130:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00fe A[Catch: all -> 0x00f8, Exception -> 0x00fc, TryCatch #18 {Exception -> 0x00fc, all -> 0x00f8, blocks: (B:68:0x00eb, B:70:0x00ef, B:78:0x010d, B:77:0x00fe), top: B:130:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:95:0x014f  */
    /* JADX INFO: renamed from: c0 */
    public void m75624c0() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        Exception exc;
        OutputStream fileOutputStream2;
        InputStream fileInputStream2;
        Exception e10;
        FileOutputStream fileOutputStream3;
        if (!m75593Q(this.f79463d)) {
            C2923a0.m12816a("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
            return;
        }
        if (this.f79461b == null && this.f79460a == null) {
            C2923a0.m12816a("ExifInterface does not support saving attributes for the current input.");
            return;
        }
        if (this.f79468i && this.f79469j && !this.f79470k) {
            C2923a0.m12816a("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
            return;
        }
        boolean z10 = true;
        this.f79479t = true;
        this.f79473n = m75659z();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.f79460a != null) {
                fileInputStream = new FileInputStream(this.f79460a);
            } else {
                Os.lseek(this.f79461b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.f79461b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    C14462b.m75695d(fileInputStream, fileOutputStream);
                    C14462b.m75693b(fileInputStream);
                    C14462b.m75693b(fileOutputStream);
                    boolean z11 = false;
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.f79460a != null) {
                                        fileOutputStream2 = new FileOutputStream(this.f79460a);
                                    } else {
                                        Os.lseek(this.f79461b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(this.f79461b);
                                    }
                                    try {
                                        bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                            try {
                                                int i10 = this.f79463d;
                                                if (i10 == 4) {
                                                    m75625d0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 13) {
                                                    m75627e0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 14) {
                                                    m75629f0(bufferedInputStream, bufferedOutputStream);
                                                }
                                                C14462b.m75693b(bufferedInputStream);
                                                C14462b.m75693b(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.f79473n = null;
                                            } catch (Exception e11) {
                                                exc = e11;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.f79460a != null) {
                                                            fileOutputStream3 = new FileOutputStream(this.f79460a);
                                                        } else {
                                                            Os.lseek(this.f79461b, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream3 = new FileOutputStream(this.f79461b);
                                                        }
                                                        fileOutputStream2 = fileOutputStream3;
                                                        C14462b.m75695d(fileInputStream2, fileOutputStream2);
                                                        C14462b.m75693b(fileInputStream2);
                                                        C14462b.m75693b(fileOutputStream2);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e12) {
                                                        e10 = e12;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e10);
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            inputStream = fileInputStream2;
                                                            try {
                                                                C14462b.m75693b(inputStream);
                                                                C14462b.m75693b(fileOutputStream2);
                                                                throw th;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                z11 = z10;
                                                                inputStream = bufferedInputStream;
                                                                C14462b.m75693b(inputStream);
                                                                C14462b.m75693b(bufferedOutputStream);
                                                                if (!z11) {
                                                                    fileCreateTempFile.delete();
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        z10 = false;
                                                        inputStream = fileInputStream2;
                                                        C14462b.m75693b(inputStream);
                                                        C14462b.m75693b(fileOutputStream2);
                                                        throw th;
                                                    }
                                                } catch (Exception e13) {
                                                    fileInputStream2 = inputStream;
                                                    e10 = e13;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    z10 = false;
                                                    C14462b.m75693b(inputStream);
                                                    C14462b.m75693b(fileOutputStream2);
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e14) {
                                            bufferedOutputStream = null;
                                            inputStream = fileInputStream3;
                                            exc = e14;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            bufferedOutputStream = null;
                                            inputStream = bufferedInputStream;
                                            C14462b.m75693b(inputStream);
                                            C14462b.m75693b(bufferedOutputStream);
                                            if (!z11) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e15) {
                                        bufferedOutputStream = null;
                                        inputStream = fileInputStream3;
                                        exc = e15;
                                        bufferedInputStream = null;
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    bufferedInputStream = null;
                                    bufferedOutputStream = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream2 = bufferedOutputStream;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.f79460a != null) {
                                        fileOutputStream3 = new FileOutputStream(this.f79460a);
                                    } else {
                                        Os.lseek(this.f79461b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.f79461b);
                                    }
                                    fileOutputStream2 = fileOutputStream3;
                                    C14462b.m75695d(fileInputStream2, fileOutputStream2);
                                    C14462b.m75693b(fileInputStream2);
                                    C14462b.m75693b(fileOutputStream2);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                bufferedOutputStream = null;
                                C14462b.m75693b(inputStream);
                                C14462b.m75693b(bufferedOutputStream);
                                if (!z11) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e17) {
                            e = e17;
                            bufferedInputStream = null;
                            bufferedOutputStream = null;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Exception e18) {
                    e = e18;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th9) {
                        th = th9;
                        C14462b.m75693b(inputStream);
                        C14462b.m75693b(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    inputStream = fileInputStream;
                    C14462b.m75693b(inputStream);
                    C14462b.m75693b(fileOutputStream);
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                fileOutputStream = null;
            } catch (Throwable th11) {
                th = th11;
                fileOutputStream = null;
            }
        } catch (Exception e20) {
            e = e20;
            fileOutputStream = null;
        } catch (Throwable th12) {
            th = th12;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m75625d0(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr;
        if (f79455w) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            C2923a0.m12816a("Invalid marker");
            return;
        }
        cVar.m75667d(-1);
        if (bVar.readByte() != -40) {
            C2923a0.m12816a("Invalid marker");
            return;
        }
        cVar.m75667d(-40);
        cVar.m75667d(-1);
        cVar.m75667d(-31);
        this.f79475p = m75648q0(cVar);
        if (this.f79480u != null) {
            cVar.write(-1);
            cVar.m75667d(-31);
            byte[] bArr2 = f79451s0;
            cVar.m75671k(bArr2.length + 2 + this.f79480u.f79495d.length);
            cVar.write(bArr2);
            cVar.write(this.f79480u.f79495d);
            this.f79481v = true;
        }
        byte[] bArr3 = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b10 = bVar.readByte();
            if (b10 == -39 || b10 == -38) {
                cVar.m75667d(-1);
                cVar.m75667d(b10);
                C14462b.m75695d(bVar, cVar);
                return;
            }
            if (b10 != -31) {
                cVar.m75667d(-1);
                cVar.m75667d(b10);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.m75671k(unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    C2923a0.m12816a("Invalid length");
                    return;
                }
                while (i10 > 0) {
                    int i11 = bVar.read(bArr3, 0, Math.min(i10, 4096));
                    if (i11 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i11);
                    i10 -= i11;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    C2923a0.m12816a("Invalid length");
                    return;
                }
                byte[] bArr4 = f79451s0;
                if (length >= bArr4.length) {
                    bArr = new byte[bArr4.length];
                } else {
                    byte[] bArr5 = f79450r0;
                    bArr = length >= bArr5.length ? new byte[bArr5.length] : null;
                }
                if (bArr != null) {
                    bVar.readFully(bArr);
                    if (C14462b.m75697f(bArr, f79450r0) || C14462b.m75697f(bArr, bArr4)) {
                        bVar.m75665n(length - bArr.length);
                    }
                }
                cVar.m75667d(-1);
                cVar.m75667d(b10);
                cVar.m75671k(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    cVar.write(bArr);
                }
                while (length > 0) {
                    int i12 = bVar.read(bArr3, 0, Math.min(length, 4096));
                    if (i12 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i12);
                    length -= i12;
                }
            }
        }
        C2923a0.m12816a("Invalid marker");
    }

    /* JADX INFO: renamed from: e */
    public final void m75626e() {
        String strM75637k = m75637k("DateTimeOriginal");
        if (strM75637k != null && m75637k("DateTime") == null) {
            this.f79465f[0].put("DateTime", d.m75676e(strM75637k));
        }
        if (m75637k("ImageWidth") == null) {
            this.f79465f[0].put("ImageWidth", d.m75677f(0L, this.f79467h));
        }
        if (m75637k("ImageLength") == null) {
            this.f79465f[0].put("ImageLength", d.m75677f(0L, this.f79467h));
        }
        if (m75637k("Orientation") == null) {
            this.f79465f[0].put("Orientation", d.m75677f(0L, this.f79467h));
        }
        if (m75637k("LightSource") == null) {
            this.f79465f[1].put("LightSource", d.m75677f(0L, this.f79467h));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0088 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0041 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0075 -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0041
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: e0 */
    public final void m75627e0(java.io.InputStream r9, java.io.OutputStream r10) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = p383i2.C14461a.f79455w
            if (r0 == 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "savePngAttributes starting with (inputStream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = ", outputStream: "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExifInterface"
            android.util.Log.d(r1, r0)
        L24:
            i2.a$b r0 = new i2.a$b
            r0.<init>(r9)
            i2.a$c r9 = new i2.a$c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = p383i2.C14461a.f79417K
            int r10 = r10.length
            p383i2.C14462b.m75696e(r0, r9, r10)
            i2.a$d r10 = r8.f79480u
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L40
            boolean r10 = r8.f79481v
            if (r10 == 0) goto L75
        L40:
            r10 = r1
        L41:
            if (r1 != 0) goto L4a
            if (r10 == 0) goto L46
            goto L4a
        L46:
            p383i2.C14462b.m75695d(r0, r9)
            return
        L4a:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L77
            r9.m75668e(r3)
            r9.m75668e(r4)
            int r3 = r3 + 4
            p383i2.C14462b.m75696e(r0, r9, r3)
            int r3 = r8.f79475p
            if (r3 != 0) goto L6a
            r8.m75650r0(r9)
            r1 = r2
        L6a:
            i2.a$d r3 = r8.f79480u
            if (r3 == 0) goto L41
            boolean r3 = r8.f79481v
            if (r3 != 0) goto L41
            r8.m75652s0(r9)
        L75:
            r10 = r2
            goto L41
        L77:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L88
            if (r1 == 0) goto L88
            r8.m75650r0(r9)
            int r3 = r3 + 4
            r0.m75665n(r3)
            r1 = r2
            goto L41
        L88:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto Lba
            byte[] r5 = p383i2.C14461a.f79418L
            int r6 = r5.length
            if (r3 < r6) goto Lba
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto Lad
            i2.a$d r10 = r8.f79480u
            if (r10 == 0) goto La9
            r8.m75652s0(r9)
        La9:
            r0.m75665n(r6)
            goto L75
        Lad:
            r9.m75668e(r3)
            r9.m75668e(r4)
            r9.write(r7)
            p383i2.C14462b.m75696e(r0, r9, r6)
            goto L41
        Lba:
            r9.m75668e(r3)
            r9.m75668e(r4)
            int r3 = r3 + 4
            p383i2.C14462b.m75696e(r0, r9, r3)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: p383i2.C14461a.m75627e0(java.io.InputStream, java.io.OutputStream):void");
    }

    /* JADX INFO: renamed from: f */
    public final String m75628f(double d10) {
        long j10 = (long) d10;
        double d11 = d10 - j10;
        long j11 = (long) (d11 * 60.0d);
        return j10 + "/1," + j11 + "/1," + Math.round((d11 - (j11 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0210 A[Catch: all -> 0x007b, Exception -> 0x007f, TryCatch #5 {Exception -> 0x007f, all -> 0x007b, blocks: (B:7:0x004c, B:9:0x0058, B:11:0x006c, B:12:0x006e, B:80:0x01f4, B:82:0x0210, B:83:0x0219, B:19:0x0083, B:21:0x0092, B:23:0x009a, B:25:0x009e, B:28:0x00ae, B:30:0x00b9, B:31:0x00be, B:32:0x00c0, B:36:0x00ce, B:37:0x00d3, B:38:0x00d7, B:39:0x00e3, B:41:0x00eb, B:45:0x00f9, B:47:0x0101, B:50:0x0108, B:52:0x0117, B:54:0x0127, B:69:0x0183, B:71:0x018f, B:72:0x0196, B:74:0x01d0, B:79:0x01ed, B:76:0x01de, B:78:0x01e6, B:55:0x013b, B:56:0x0142, B:57:0x0143, B:59:0x014d, B:61:0x0153, B:65:0x016c, B:66:0x0174, B:67:0x017b), top: B:97:0x004c }] */
    /* JADX INFO: renamed from: f0 */
    public final void m75629f0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iM75648q0;
        boolean z10;
        if (f79455w) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = f79419M;
        C14462b.m75696e(bVar, cVar, bArr.length);
        int i15 = bVar.readInt();
        byte[] bArr2 = f79420N;
        bVar.m75665n(bArr2.length);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i16 = this.f79475p;
                    if (i16 == 0) {
                        byte[] bArr3 = new byte[4];
                        bVar.readFully(bArr3);
                        byte[] bArr4 = f79423Q;
                        boolean z11 = true;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i17 = bVar.readInt();
                            byte[] bArr5 = new byte[i17 % 2 == 1 ? i17 + 1 : i17];
                            bVar.readFully(bArr5);
                            byte b10 = (byte) (bArr5[0] | 8);
                            bArr5[0] = b10;
                            boolean z12 = ((b10 >> 1) & 1) == 1;
                            cVar2.write(bArr4);
                            cVar2.m75668e(i17);
                            cVar2.write(bArr5);
                            if (z12) {
                                m75631h(bVar, cVar2, f79426T, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    try {
                                        bVar.readFully(bArr6);
                                        z10 = !Arrays.equals(bArr6, f79427U);
                                    } catch (EOFException unused) {
                                        z10 = true;
                                    }
                                    if (z10) {
                                        break;
                                    } else {
                                        m75633i(bVar, cVar2, bArr6);
                                    }
                                }
                                iM75648q0 = m75648q0(cVar2);
                            } else {
                                m75631h(bVar, cVar2, f79425S, f79424R);
                                iM75648q0 = m75648q0(cVar2);
                            }
                        } else {
                            byte[] bArr7 = f79425S;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, f79424R)) {
                                int i18 = bVar.readInt();
                                int i19 = i18 % 2 == 1 ? i18 + 1 : i18;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    bVar.readFully(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    bVar.readFully(bArr9);
                                    if (!Arrays.equals(f79422P, bArr9)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    i13 = bVar.readInt();
                                    i10 = -1;
                                    i12 = (i13 >> 16) & 16383;
                                    i11 = i19 - 10;
                                    i14 = i13 & 16383;
                                    z11 = false;
                                } else {
                                    i10 = -1;
                                    if (!Arrays.equals(bArr3, f79424R)) {
                                        i11 = i19;
                                        i12 = 0;
                                        i13 = 0;
                                        z11 = false;
                                        i14 = 0;
                                    } else {
                                        if (bVar.readByte() != 47) {
                                            throw new IOException("Error checking VP8L signature");
                                        }
                                        i13 = bVar.readInt();
                                        int i20 = (i13 & 16383) + 1;
                                        int i21 = ((i13 & 268419072) >>> 14) + 1;
                                        if ((i13 & 268435456) == 0) {
                                            z11 = false;
                                        }
                                        i11 = i19 - 5;
                                        i14 = i20;
                                        i12 = i21;
                                    }
                                }
                                cVar2.write(bArr4);
                                cVar2.m75668e(10);
                                byte[] bArr10 = new byte[10];
                                if (z11) {
                                    bArr10[0] = (byte) (bArr10[0] | 16);
                                }
                                bArr10[0] = (byte) (bArr10[0] | 8);
                                int i22 = i14 - 1;
                                int i23 = i12 - 1;
                                bArr10[4] = (byte) i22;
                                bArr10[5] = (byte) (i22 >> 8);
                                bArr10[6] = (byte) (i22 >> 16);
                                bArr10[7] = (byte) i23;
                                bArr10[8] = (byte) (i23 >> 8);
                                bArr10[9] = (byte) (i23 >> 16);
                                cVar2.write(bArr10);
                                cVar2.write(bArr3);
                                cVar2.m75668e(i18);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(f79422P);
                                    cVar2.m75668e(i13);
                                } else if (Arrays.equals(bArr3, f79424R)) {
                                    cVar2.write(47);
                                    cVar2.m75668e(i13);
                                }
                                C14462b.m75696e(bVar, cVar2, i11);
                                iM75648q0 = m75648q0(cVar2);
                            } else {
                                iM75648q0 = -1;
                                i10 = -1;
                            }
                        }
                        C14462b.m75696e(bVar, cVar2, (i15 + 8) - bVar.m75661j());
                        int size = byteArrayOutputStream2.size();
                        byte[] bArr11 = f79420N;
                        cVar.m75668e(size + bArr11.length);
                        cVar.write(bArr11);
                        if (iM75648q0 != i10) {
                            this.f79475p = cVar.f79490a.size() + iM75648q0;
                        }
                        byteArrayOutputStream2.writeTo(cVar);
                        C14462b.m75695d(bVar, cVar);
                        C14462b.m75693b(byteArrayOutputStream2);
                    }
                    C14462b.m75696e(bVar, cVar2, (i16 - ((bArr.length + 4) + bArr2.length)) - 8);
                    bVar.m75665n(4);
                    int i24 = bVar.readInt();
                    if (i24 % 2 != 0) {
                        i24++;
                    }
                    bVar.m75665n(i24);
                    iM75648q0 = m75648q0(cVar2);
                    i10 = -1;
                    C14462b.m75696e(bVar, cVar2, (i15 + 8) - bVar.m75661j());
                    int size2 = byteArrayOutputStream2.size();
                    byte[] bArr12 = f79420N;
                    cVar.m75668e(size2 + bArr12.length);
                    cVar.write(bArr12);
                    if (iM75648q0 != i10) {
                        this.f79475p = cVar.f79490a.size() + iM75648q0;
                    }
                    byteArrayOutputStream2.writeTo(cVar);
                    C14462b.m75695d(bVar, cVar);
                    C14462b.m75693b(byteArrayOutputStream2);
                } catch (Exception e10) {
                    e = e10;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C14462b.m75693b(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m75630g0(double d10) {
        String str = d10 >= 0.0d ? "0" : "1";
        m75632h0("GPSAltitude", f.m75689b(Math.abs(d10)).toString());
        m75632h0("GPSAltitudeRef", str);
    }

    /* JADX INFO: renamed from: h */
    public final void m75631h(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            bVar.readFully(bArr3);
            m75633i(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m75632h0(String str, String str2) {
        e eVar;
        int i10;
        String str3;
        int i11;
        int i12;
        String str4 = str;
        String strReplaceAll = str2;
        if (str4 == null) {
            C3582i.m15514a("tag shouldn't be null");
            return;
        }
        if ("ISOSpeedRatings".equals(str4)) {
            if (f79455w) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        int i13 = 2;
        String str5 = WatchConstant.FAT_FS_ROOT;
        int i14 = 1;
        if (strReplaceAll != null) {
            if (f79447o0.contains(str4) && !strReplaceAll.contains(WatchConstant.FAT_FS_ROOT)) {
                try {
                    strReplaceAll = f.m75689b(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
            } else if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = f79453u0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) {
                boolean zFind = f79454v0.matcher(strReplaceAll).find();
                boolean zFind2 = f79456w0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", SystemInfoUtil.COLON);
                }
            }
        }
        int i15 = 0;
        if ("Xmp".equals(str4)) {
            boolean z10 = this.f79465f[0].containsKey("Xmp") || this.f79465f[5].containsKey("Xmp");
            int iM75589C = m75589C(this.f79463d);
            if ((iM75589C == 2 && (this.f79480u != null || !z10)) || (iM75589C == 3 && !z10)) {
                this.f79480u = strReplaceAll != null ? d.m75672a(strReplaceAll) : null;
                return;
            }
        }
        int i16 = 0;
        while (i16 < f79443k0.length) {
            if ((i16 != 4 || this.f79468i) && (eVar = f79446n0[i16].get(str4)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairM75590D = m75590D(strReplaceAll);
                    if (eVar.f79498c == ((Integer) pairM75590D.first).intValue() || eVar.f79498c == ((Integer) pairM75590D.second).intValue()) {
                        i10 = eVar.f79498c;
                    } else {
                        int i17 = eVar.f79499d;
                        if (i17 == -1 || !(i17 == ((Integer) pairM75590D.first).intValue() || eVar.f79499d == ((Integer) pairM75590D.second).intValue())) {
                            int i18 = eVar.f79498c;
                            if (i18 == i14 || i18 == 7 || i18 == i13) {
                                i10 = i18;
                            } else if (f79455w) {
                                StringBuilder sb2 = new StringBuilder("Given tag (");
                                sb2.append(str4);
                                sb2.append(") value didn't match with one of expected formats: ");
                                String[] strArr = f79430X;
                                sb2.append(strArr[eVar.f79498c]);
                                sb2.append(eVar.f79499d == -1 ? "" : ", " + strArr[eVar.f79499d]);
                                sb2.append(" (guess: ");
                                sb2.append(strArr[((Integer) pairM75590D.first).intValue()]);
                                sb2.append(((Integer) pairM75590D.second).intValue() != -1 ? ", " + strArr[((Integer) pairM75590D.second).intValue()] : "");
                                sb2.append(")");
                                Log.d("ExifInterface", sb2.toString());
                            }
                        } else {
                            i10 = eVar.f79499d;
                        }
                    }
                    switch (i10) {
                        case 1:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            this.f79465f[i16].put(str4, d.m75672a(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            this.f79465f[i16].put(str4, d.m75676e(strReplaceAll));
                            break;
                        case 3:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i19 = i12; i19 < strArrSplit.length; i19++) {
                                iArr[i19] = Integer.parseInt(strArrSplit[i19]);
                            }
                            this.f79465f[i16].put(str4, d.m75682k(iArr, this.f79467h));
                            break;
                        case 4:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit2 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i20 = i12; i20 < strArrSplit2.length; i20++) {
                                jArr[i20] = Long.parseLong(strArrSplit2[i20]);
                            }
                            this.f79465f[i16].put(str4, d.m75678g(jArr, this.f79467h));
                            break;
                        case 5:
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit3 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                            f[] fVarArr = new f[strArrSplit3.length];
                            int i21 = i12;
                            while (i21 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i21].split(str5, -1);
                                fVarArr[i21] = new f((long) Double.parseDouble(strArrSplit4[i12]), (long) Double.parseDouble(strArrSplit4[i11]), null);
                                i21++;
                                str5 = str5;
                            }
                            str3 = str5;
                            this.f79465f[i16].put(str4, d.m75680i(fVarArr, this.f79467h));
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            if (f79455w) {
                                Log.d("ExifInterface", "Data format isn't one of expected formats: " + i10);
                            }
                            break;
                        case 9:
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit5 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i22 = i12; i22 < strArrSplit5.length; i22++) {
                                iArr2[i22] = Integer.parseInt(strArrSplit5[i22]);
                            }
                            this.f79465f[i16].put(str4, d.m75674c(iArr2, this.f79467h));
                            str3 = str5;
                            break;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                            f[] fVarArr2 = new f[strArrSplit6.length];
                            int i23 = i15;
                            while (i23 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i23].split(str5, -1);
                                int i24 = i14;
                                int i25 = i23;
                                fVarArr2[i25] = new f((long) Double.parseDouble(strArrSplit7[i15]), (long) Double.parseDouble(strArrSplit7[i24]), null);
                                i23 = i25 + 1;
                                i14 = i24;
                                strArrSplit6 = strArrSplit6;
                                i15 = i15;
                            }
                            i11 = i14;
                            i12 = i15;
                            this.f79465f[i16].put(str4, d.m75675d(fVarArr2, this.f79467h));
                            str3 = str5;
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(SystemInfoUtil.COMMA, -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i26 = i15; i26 < strArrSplit8.length; i26++) {
                                dArr[i26] = Double.parseDouble(strArrSplit8[i26]);
                            }
                            this.f79465f[i16].put(str4, d.m75673b(dArr, this.f79467h));
                            break;
                    }
                } else {
                    this.f79465f[i16].remove(str4);
                }
                str3 = str5;
                i11 = i14;
                i12 = i15;
            } else {
                str3 = str5;
                i11 = i14;
                i12 = i15;
            }
            i16++;
            i14 = i11;
            i15 = i12;
            str5 = str3;
            i13 = 2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m75633i(b bVar, c cVar, byte[] bArr) throws IOException {
        int i10 = bVar.readInt();
        cVar.write(bArr);
        cVar.m75668e(i10);
        if (i10 % 2 == 1) {
            i10++;
        }
        C14462b.m75696e(bVar, cVar, i10);
    }

    /* JADX INFO: renamed from: i0 */
    public void m75634i0(Location location) {
        if (location == null) {
            return;
        }
        m75632h0("GPSProcessingMethod", location.getProvider());
        m75636j0(location.getLatitude(), location.getLongitude());
        m75630g0(location.getAltitude());
        m75632h0("GPSSpeedRef", "K");
        m75632h0("GPSSpeed", f.m75689b((location.getSpeed() * 3600) / 1000.0f).toString());
        String[] strArrSplit = f79428V.format(new Date(location.getTime())).split("\\s+", -1);
        m75632h0("GPSDateStamp", strArrSplit[0]);
        m75632h0("GPSTimeStamp", strArrSplit[1]);
    }

    /* JADX INFO: renamed from: j */
    public double m75635j(double d10) {
        double dM75639l = m75639l("GPSAltitude", -1.0d);
        int iM75640m = m75640m("GPSAltitudeRef", -1);
        if (dM75639l < 0.0d || iM75640m < 0) {
            return d10;
        }
        return dM75639l * ((double) (iM75640m != 1 ? 1 : -1));
    }

    /* JADX INFO: renamed from: j0 */
    public void m75636j0(double d10, double d11) {
        if (d10 < -90.0d || d10 > 90.0d || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Latitude value " + d10 + " is not valid.");
        }
        if (d11 < -180.0d || d11 > 180.0d || Double.isNaN(d11)) {
            throw new IllegalArgumentException("Longitude value " + d11 + " is not valid.");
        }
        m75632h0("GPSLatitudeRef", d10 >= 0.0d ? "N" : "S");
        m75632h0("GPSLatitude", m75628f(Math.abs(d10)));
        m75632h0("GPSLongitudeRef", d11 >= 0.0d ? "E" : "W");
        m75632h0("GPSLongitude", m75628f(Math.abs(d11)));
    }

    /* JADX INFO: renamed from: k */
    public String m75637k(String str) {
        if (str == null) {
            C3582i.m15514a("tag shouldn't be null");
            return null;
        }
        d dVarM75642n = m75642n(str);
        if (dVarM75642n == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            boolean zContains = f79447o0.contains(str);
            ByteOrder byteOrder = this.f79467h;
            if (!zContains) {
                return dVarM75642n.m75685n(byteOrder);
            }
            try {
                return Double.toString(dVarM75642n.m75683l(byteOrder));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i10 = dVarM75642n.f79492a;
        if (i10 != 5 && i10 != 10) {
            Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + dVarM75642n.f79492a);
            return null;
        }
        f[] fVarArr = (f[]) dVarM75642n.m75686o(this.f79467h);
        if (fVarArr == null || fVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
            return null;
        }
        f fVar = fVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (fVar.f79500a / fVar.f79501b));
        f fVar2 = fVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (fVar2.f79500a / fVar2.f79501b));
        f fVar3 = fVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f79500a / fVar3.f79501b)));
    }

    /* JADX INFO: renamed from: k0 */
    public final void m75638k0(b bVar) throws Throwable {
        HashMap<String, d> map = this.f79465f[4];
        d dVar = map.get("Compression");
        if (dVar == null) {
            this.f79474o = 6;
            m75603E(bVar, map);
            return;
        }
        int iM75684m = dVar.m75684m(this.f79467h);
        this.f79474o = iM75684m;
        if (iM75684m != 1) {
            if (iM75684m == 6) {
                m75603E(bVar, map);
                return;
            } else if (iM75684m != 7) {
                return;
            }
        }
        if (m75612P(map)) {
            m75604F(bVar, map);
        }
    }

    /* JADX INFO: renamed from: l */
    public double m75639l(String str, double d10) {
        if (str == null) {
            C3582i.m15514a("tag shouldn't be null");
            return 0.0d;
        }
        d dVarM75642n = m75642n(str);
        if (dVarM75642n != null) {
            try {
                return dVarM75642n.m75683l(this.f79467h);
            } catch (NumberFormatException unused) {
            }
        }
        return d10;
    }

    /* JADX INFO: renamed from: m */
    public int m75640m(String str, int i10) {
        if (str == null) {
            C3582i.m15514a("tag shouldn't be null");
            return 0;
        }
        d dVarM75642n = m75642n(str);
        if (dVarM75642n != null) {
            try {
                return dVarM75642n.m75684m(this.f79467h);
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m75641m0(int i10, int i11) throws Throwable {
        if (this.f79465f[i10].isEmpty() || this.f79465f[i11].isEmpty()) {
            if (f79455w) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = this.f79465f[i10].get("ImageLength");
        d dVar2 = this.f79465f[i10].get("ImageWidth");
        d dVar3 = this.f79465f[i11].get("ImageLength");
        d dVar4 = this.f79465f[i11].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (f79455w) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (f79455w) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM75684m = dVar.m75684m(this.f79467h);
        int iM75684m2 = dVar2.m75684m(this.f79467h);
        int iM75684m3 = dVar3.m75684m(this.f79467h);
        int iM75684m4 = dVar4.m75684m(this.f79467h);
        if (iM75684m >= iM75684m3 || iM75684m2 >= iM75684m4) {
            return;
        }
        HashMap<String, d>[] mapArr = this.f79465f;
        HashMap<String, d> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    /* JADX INFO: renamed from: n */
    public final d m75642n(String str) {
        d dVar;
        d dVar2;
        if (str == null) {
            C3582i.m15514a("tag shouldn't be null");
            return null;
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f79455w) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && m75589C(this.f79463d) == 2 && (dVar2 = this.f79480u) != null) {
            return dVar2;
        }
        for (int i10 = 0; i10 < f79443k0.length; i10++) {
            d dVar3 = this.f79465f[i10].get(str);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        if (!"Xmp".equals(str) || (dVar = this.f79480u) == null) {
            return null;
        }
        return dVar;
    }

    /* JADX INFO: renamed from: o */
    public final void m75643o(g gVar, int i10) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i11;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 28) {
            C18237m.m88688a("Reading EXIF from HEIC files is supported from SDK 28 and above");
            return;
        }
        if (i10 == 15 && i12 < 31) {
            C18237m.m88688a("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                C14462b.a.m75698a(mediaMetadataRetriever, new a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f79465f[0].put("ImageWidth", d.m75681j(Integer.parseInt(strExtractMetadata), this.f79467h));
                }
                if (strExtractMetadata3 != null) {
                    this.f79465f[0].put("ImageLength", d.m75681j(Integer.parseInt(strExtractMetadata3), this.f79467h));
                }
                if (strExtractMetadata2 != null) {
                    int i13 = Integer.parseInt(strExtractMetadata2);
                    if (i13 == 90) {
                        i11 = 6;
                    } else if (i13 != 180) {
                        i11 = i13 != 270 ? 1 : 8;
                    } else {
                        i11 = 3;
                    }
                    this.f79465f[0].put("Orientation", d.m75681j(i11, this.f79467h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata4);
                    int i15 = Integer.parseInt(strExtractMetadata5);
                    if (i15 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.m75691D(i14);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i16 = i14 + 6;
                    int i17 = i15 - 6;
                    if (!Arrays.equals(bArr, f79450r0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i17];
                    gVar.readFully(bArr2);
                    this.f79475p = i16;
                    m75619X(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i18 = Integer.parseInt(strExtractMetadata8);
                    int i19 = Integer.parseInt(strExtractMetadata9);
                    long j10 = i18;
                    gVar.m75691D(j10);
                    byte[] bArr3 = new byte[i19];
                    gVar.readFully(bArr3);
                    this.f79480u = new d(1, i19, j10, bArr3);
                    this.f79481v = true;
                }
                if (f79455w) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e10) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e10);
            }
        } catch (Throwable th2) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m75644o0(g gVar, int i10) throws Throwable {
        d dVarM75681j;
        d dVarM75681j2;
        d dVar = this.f79465f[i10].get("DefaultCropSize");
        d dVar2 = this.f79465f[i10].get("SensorTopBorder");
        d dVar3 = this.f79465f[i10].get("SensorLeftBorder");
        d dVar4 = this.f79465f[i10].get("SensorBottomBorder");
        d dVar5 = this.f79465f[i10].get("SensorRightBorder");
        if (dVar == null) {
            if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
                m75623b0(gVar, i10);
                return;
            }
            int iM75684m = dVar2.m75684m(this.f79467h);
            int iM75684m2 = dVar4.m75684m(this.f79467h);
            int iM75684m3 = dVar5.m75684m(this.f79467h);
            int iM75684m4 = dVar3.m75684m(this.f79467h);
            if (iM75684m2 <= iM75684m || iM75684m3 <= iM75684m4) {
                return;
            }
            d dVarM75681j3 = d.m75681j(iM75684m2 - iM75684m, this.f79467h);
            d dVarM75681j4 = d.m75681j(iM75684m3 - iM75684m4, this.f79467h);
            this.f79465f[i10].put("ImageLength", dVarM75681j3);
            this.f79465f[i10].put("ImageWidth", dVarM75681j4);
            return;
        }
        int i11 = dVar.f79492a;
        ByteOrder byteOrder = this.f79467h;
        if (i11 == 5) {
            f[] fVarArr = (f[]) dVar.m75686o(byteOrder);
            if (fVarArr == null || fVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                return;
            }
            dVarM75681j = d.m75679h(fVarArr[0], this.f79467h);
            dVarM75681j2 = d.m75679h(fVarArr[1], this.f79467h);
        } else {
            int[] iArr = (int[]) dVar.m75686o(byteOrder);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            dVarM75681j = d.m75681j(iArr[0], this.f79467h);
            dVarM75681j2 = d.m75681j(iArr[1], this.f79467h);
        }
        this.f79465f[i10].put("ImageWidth", dVarM75681j);
        this.f79465f[i10].put("ImageLength", dVarM75681j2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x0150 A[LOOP:0: B:10:0x0034->B:55:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a4. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: p */
    public final void m75645p(p383i2.C14461a.b r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p383i2.C14461a.m75645p(i2.a$b, int, int):void");
    }

    /* JADX INFO: renamed from: p0 */
    public final void m75646p0() throws Throwable {
        m75641m0(0, 5);
        m75641m0(0, 4);
        m75641m0(5, 4);
        d dVar = this.f79465f[1].get("PixelXDimension");
        d dVar2 = this.f79465f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f79465f[0].put("ImageWidth", dVar);
            this.f79465f[0].put("ImageLength", dVar2);
        }
        if (this.f79465f[4].isEmpty() && m75613R(this.f79465f[5])) {
            HashMap<String, d>[] mapArr = this.f79465f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!m75613R(this.f79465f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m75622a0(0, "ThumbnailOrientation", "Orientation");
        m75622a0(0, "ThumbnailImageLength", "ImageLength");
        m75622a0(0, "ThumbnailImageWidth", "ImageWidth");
        m75622a0(5, "ThumbnailOrientation", "Orientation");
        m75622a0(5, "ThumbnailImageLength", "ImageLength");
        m75622a0(5, "ThumbnailImageWidth", "ImageWidth");
        m75622a0(4, "Orientation", "ThumbnailOrientation");
        m75622a0(4, "ImageLength", "ThumbnailImageLength");
        m75622a0(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX INFO: renamed from: q */
    public double[] m75647q() {
        String strM75637k = m75637k("GPSLatitude");
        String strM75637k2 = m75637k("GPSLatitudeRef");
        String strM75637k3 = m75637k("GPSLongitude");
        String strM75637k4 = m75637k("GPSLongitudeRef");
        if (strM75637k == null || strM75637k2 == null || strM75637k3 == null || strM75637k4 == null) {
            return null;
        }
        try {
            return new double[]{m75598g(strM75637k, strM75637k2), m75598g(strM75637k3, strM75637k4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat(String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strM75637k, strM75637k2, strM75637k3, strM75637k4)));
            return null;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final int m75648q0(c cVar) throws IOException {
        HashMap<String, d>[] mapArr;
        int i10;
        int i11;
        e[][] eVarArr = f79443k0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f79444l0) {
            m75621Z(eVar.f79497b);
        }
        if (this.f79468i) {
            if (this.f79469j) {
                m75621Z("StripOffsets");
                m75621Z("StripByteCounts");
            } else {
                m75621Z("JPEGInterchangeFormat");
                m75621Z("JPEGInterchangeFormatLength");
            }
        }
        int i12 = 0;
        while (true) {
            int length = f79443k0.length;
            mapArr = this.f79465f;
            if (i12 >= length) {
                break;
            }
            Iterator<Map.Entry<String, d>> it = mapArr[i12].entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() == null) {
                    it.remove();
                }
            }
            i12++;
        }
        if (!mapArr[1].isEmpty()) {
            this.f79465f[0].put(f79444l0[1].f79497b, d.m75677f(0L, this.f79467h));
        }
        if (!this.f79465f[2].isEmpty()) {
            this.f79465f[0].put(f79444l0[2].f79497b, d.m75677f(0L, this.f79467h));
        }
        if (!this.f79465f[3].isEmpty()) {
            this.f79465f[1].put(f79444l0[3].f79497b, d.m75677f(0L, this.f79467h));
        }
        if (this.f79468i) {
            boolean z10 = this.f79469j;
            HashMap<String, d>[] mapArr2 = this.f79465f;
            if (z10) {
                mapArr2[4].put("StripOffsets", d.m75681j(0, this.f79467h));
                this.f79465f[4].put("StripByteCounts", d.m75681j(this.f79472m, this.f79467h));
            } else {
                mapArr2[4].put("JPEGInterchangeFormat", d.m75677f(0L, this.f79467h));
                this.f79465f[4].put("JPEGInterchangeFormatLength", d.m75677f(this.f79472m, this.f79467h));
            }
        }
        for (int i13 = 0; i13 < f79443k0.length; i13++) {
            Iterator<Map.Entry<String, d>> it2 = this.f79465f[i13].entrySet().iterator();
            int i14 = 0;
            while (it2.hasNext()) {
                int iM75687p = it2.next().getValue().m75687p();
                if (iM75687p > 4) {
                    i14 += iM75687p;
                }
            }
            iArr2[i13] = iArr2[i13] + i14;
        }
        int size = 8;
        for (int i15 = 0; i15 < f79443k0.length; i15++) {
            if (!this.f79465f[i15].isEmpty()) {
                iArr[i15] = size;
                size += (this.f79465f[i15].size() * 12) + 6 + iArr2[i15];
            }
        }
        if (this.f79468i) {
            boolean z11 = this.f79469j;
            HashMap<String, d>[] mapArr3 = this.f79465f;
            if (z11) {
                mapArr3[4].put("StripOffsets", d.m75681j(size, this.f79467h));
            } else {
                mapArr3[4].put("JPEGInterchangeFormat", d.m75677f(size, this.f79467h));
            }
            this.f79471l = size;
            size += this.f79472m;
        }
        if (this.f79463d == 4) {
            size += 8;
        }
        if (f79455w) {
            for (int i16 = 0; i16 < f79443k0.length; i16++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i16), Integer.valueOf(iArr[i16]), Integer.valueOf(this.f79465f[i16].size()), Integer.valueOf(iArr2[i16]), Integer.valueOf(size)));
            }
        }
        if (!this.f79465f[1].isEmpty()) {
            this.f79465f[0].put(f79444l0[1].f79497b, d.m75677f(iArr[1], this.f79467h));
        }
        if (!this.f79465f[r13].isEmpty()) {
            this.f79465f[0].put(f79444l0[r13].f79497b, d.m75677f(iArr[2], this.f79467h));
        }
        if (!this.f79465f[r14].isEmpty()) {
            this.f79465f[1].put(f79444l0[r14].f79497b, d.m75677f(iArr[3], this.f79467h));
        }
        int i17 = this.f79463d;
        if (i17 == 4) {
            if (size > 65535) {
                throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
            }
            cVar.m75671k(size);
            cVar.write(f79450r0);
        } else if (i17 == 13) {
            cVar.m75668e(size);
            cVar.m75668e(1700284774);
        } else if (i17 == 14) {
            cVar.write(f79421O);
            cVar.m75668e(size);
        }
        int size2 = cVar.f79490a.size();
        cVar.m75669g(this.f79467h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.m75666c(this.f79467h);
        cVar.m75671k(42);
        cVar.m75670j(8L);
        int i18 = 0;
        while (i18 < f79443k0.length) {
            if (this.f79465f[i18].isEmpty()) {
                i10 = i18;
            } else {
                cVar.m75671k(this.f79465f[i18].size());
                int size3 = iArr[i18] + 2 + (this.f79465f[i18].size() * 12) + 4;
                for (Map.Entry<String, d> entry : this.f79465f[i18].entrySet()) {
                    int i19 = f79446n0[i18].get(entry.getKey()).f79496a;
                    d value = entry.getValue();
                    int iM75687p2 = value.m75687p();
                    cVar.m75671k(i19);
                    cVar.m75671k(value.f79492a);
                    cVar.m75668e(value.f79493b);
                    if (iM75687p2 > 4) {
                        i11 = i18;
                        cVar.m75670j(size3);
                        size3 += iM75687p2;
                    } else {
                        i11 = i18;
                        cVar.write(value.f79495d);
                        if (iM75687p2 < 4) {
                            while (iM75687p2 < 4) {
                                cVar.m75667d(0);
                                iM75687p2++;
                            }
                        }
                    }
                    i18 = i11;
                }
                i10 = i18;
                if (i10 != 0 || this.f79465f[4].isEmpty()) {
                    cVar.m75670j(0L);
                } else {
                    cVar.m75670j(iArr[4]);
                }
                Iterator<Map.Entry<String, d>> it3 = this.f79465f[i10].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = it3.next().getValue().f79495d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
            i18 = i10 + 1;
        }
        if (this.f79468i) {
            cVar.write(m75601A());
        }
        if (this.f79463d == 14 && size % 2 == 1) {
            cVar.m75667d(0);
        }
        cVar.m75666c(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    /* JADX INFO: renamed from: r */
    public final int m75649r(BufferedInputStream bufferedInputStream) throws Throwable {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m75591J(bArr)) {
            return 4;
        }
        if (m75610M(bArr)) {
            return 9;
        }
        int iM75607I = m75607I(bArr);
        if (iM75607I != 0) {
            return iM75607I;
        }
        if (m75608K(bArr)) {
            return 7;
        }
        if (m75611N(bArr)) {
            return 10;
        }
        if (m75609L(bArr)) {
            return 13;
        }
        return m75614S(bArr) ? 14 : 0;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m75650r0(c cVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f79475p = cVar.f79490a.size() + m75648q0(new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.m75668e((int) crc32.getValue());
    }

    /* JADX INFO: renamed from: s */
    public final void m75651s(g gVar) throws Throwable {
        int i10;
        int i11;
        m75655v(gVar);
        d dVar = this.f79465f[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f79495d);
            gVar2.m75664m(this.f79467h);
            byte[] bArr = f79415I;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.m75691D(0L);
            byte[] bArr3 = f79416J;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.m75691D(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.m75691D(12L);
            }
            m75620Y(gVar2, 6);
            d dVar2 = this.f79465f[7].get("PreviewImageStart");
            d dVar3 = this.f79465f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f79465f[5].put("JPEGInterchangeFormat", dVar2);
                this.f79465f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = this.f79465f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.m75686o(this.f79467h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                d dVarM75681j = d.m75681j(i14, this.f79467h);
                d dVarM75681j2 = d.m75681j(i15, this.f79467h);
                this.f79465f[0].put("ImageWidth", dVarM75681j);
                this.f79465f[0].put("ImageLength", dVarM75681j2);
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m75652s0(c cVar) throws IOException {
        cVar.m75668e(this.f79480u.f79495d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.m75668e(1767135348);
        m75600n0(crc32, 1767135348);
        byte[] bArr = f79418L;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.f79480u.f79495d);
        crc32.update(this.f79480u.f79495d);
        cVar.m75668e((int) crc32.getValue());
        this.f79481v = true;
    }

    /* JADX INFO: renamed from: t */
    public final void m75653t(b bVar) throws Throwable {
        if (f79455w) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.m75664m(ByteOrder.BIG_ENDIAN);
        int iM75661j = bVar.m75661j();
        bVar.m75665n(f79417K.length);
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            if (z10 && z11) {
                break;
            }
            try {
                int i10 = bVar.readInt();
                int i11 = bVar.readInt();
                int iM75661j2 = bVar.m75661j() + i10 + 4;
                if (bVar.m75661j() - iM75661j == 16 && i11 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i11 == 1229278788) {
                    break;
                }
                if (i11 == 1700284774 && !z10) {
                    this.f79475p = bVar.m75661j() - iM75661j;
                    byte[] bArr = new byte[i10];
                    bVar.readFully(bArr);
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    m75600n0(crc32, i11);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i12) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                    }
                    m75619X(bArr, 0);
                    m75646p0();
                    m75638k0(new b(bArr));
                    z10 = true;
                } else if (i11 == 1767135348 && !z11) {
                    byte[] bArr2 = f79418L;
                    if (i10 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int iM75661j3 = bVar.m75661j() - iM75661j;
                            int i13 = i10 - length;
                            byte[] bArr4 = new byte[i13];
                            bVar.readFully(bArr4);
                            this.f79480u = new d(1, i13, iM75661j3, bArr4);
                            z11 = true;
                        }
                    }
                }
                bVar.m75665n(iM75661j2 - bVar.m75661j());
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt PNG file.", e10);
            }
        }
        this.f79481v = z11;
    }

    /* JADX INFO: renamed from: u */
    public final void m75654u(b bVar) throws Throwable {
        boolean z10 = f79455w;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.m75665n(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.m75665n(i10 - bVar.m75661j());
        bVar.readFully(bArr4);
        m75645p(new b(bArr4), i10, 5);
        bVar.m75665n(i12 - bVar.m75661j());
        bVar.m75664m(ByteOrder.BIG_ENDIAN);
        int i13 = bVar.readInt();
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i13);
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f79438f0.f79496a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                d dVarM75681j = d.m75681j(s10, this.f79467h);
                d dVarM75681j2 = d.m75681j(s11, this.f79467h);
                this.f79465f[0].put("ImageLength", dVarM75681j);
                this.f79465f[0].put("ImageWidth", dVarM75681j2);
                if (f79455w) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s10) + ", width: " + ((int) s11));
                    return;
                }
                return;
            }
            bVar.m75665n(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m75655v(g gVar) throws Throwable {
        d dVar;
        m75616U(gVar);
        m75620Y(gVar, 0);
        m75644o0(gVar, 0);
        m75644o0(gVar, 5);
        m75644o0(gVar, 4);
        m75646p0();
        if (this.f79463d != 8 || (dVar = this.f79465f[1].get("MakerNote")) == null) {
            return;
        }
        g gVar2 = new g(dVar.f79495d);
        gVar2.m75664m(this.f79467h);
        gVar2.m75665n(6);
        m75620Y(gVar2, 9);
        d dVar2 = this.f79465f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f79465f[1].put("ColorSpace", dVar2);
        }
    }

    /* JADX INFO: renamed from: w */
    public int m75656w() {
        switch (m75640m("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m75657x(g gVar) throws Throwable {
        if (f79455w) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        m75655v(gVar);
        d dVar = this.f79465f[0].get("JpgFromRaw");
        if (dVar != null) {
            m75645p(new b(dVar.f79495d), (int) dVar.f79494c, 5);
        }
        d dVar2 = this.f79465f[0].get("ISO");
        d dVar3 = this.f79465f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f79465f[1].put("PhotographicSensitivity", dVar2);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m75658y(g gVar) throws IOException {
        byte[] bArr = f79450r0;
        byte[] bArr2 = new byte[bArr.length];
        gVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrM75662k = gVar.m75662k();
        this.f79475p = bArr.length;
        m75619X(bArrM75662k, 0);
        return true;
    }

    /* JADX INFO: renamed from: z */
    public byte[] m75659z() {
        int i10 = this.f79474o;
        if (i10 == 6 || i10 == 7) {
            return m75601A();
        }
        return null;
    }

    /* JADX INFO: renamed from: i2.a$c */
    public static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a */
        public final DataOutputStream f79490a;

        /* JADX INFO: renamed from: b */
        public ByteOrder f79491b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f79490a = new DataOutputStream(outputStream);
            this.f79491b = byteOrder;
        }

        /* JADX INFO: renamed from: c */
        public void m75666c(ByteOrder byteOrder) {
            this.f79491b = byteOrder;
        }

        /* JADX INFO: renamed from: d */
        public void m75667d(int i10) throws IOException {
            this.f79490a.write(i10);
        }

        /* JADX INFO: renamed from: e */
        public void m75668e(int i10) throws IOException {
            ByteOrder byteOrder = this.f79491b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f79490a.write(i10 & 255);
                this.f79490a.write((i10 >>> 8) & 255);
                this.f79490a.write((i10 >>> 16) & 255);
                this.f79490a.write((i10 >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f79490a.write((i10 >>> 24) & 255);
                this.f79490a.write((i10 >>> 16) & 255);
                this.f79490a.write((i10 >>> 8) & 255);
                this.f79490a.write(i10 & 255);
            }
        }

        /* JADX INFO: renamed from: g */
        public void m75669g(short s10) throws IOException {
            ByteOrder byteOrder = this.f79491b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f79490a.write(s10 & 255);
                this.f79490a.write((s10 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f79490a.write((s10 >>> 8) & 255);
                this.f79490a.write(s10 & 255);
            }
        }

        /* JADX INFO: renamed from: j */
        public void m75670j(long j10) throws IOException {
            if (j10 <= 4294967295L) {
                m75668e((int) j10);
            } else {
                C16412h0.m82600a("val is larger than the maximum value of a 32-bit unsigned integer");
            }
        }

        /* JADX INFO: renamed from: k */
        public void m75671k(int i10) throws IOException {
            if (i10 <= 65535) {
                m75669g((short) i10);
            } else {
                C16412h0.m82600a("val is larger than the maximum value of a 16-bit unsigned integer");
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f79490a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f79490a.write(bArr, i10, i11);
        }
    }

    /* JADX INFO: renamed from: i2.a$b */
    public static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a */
        public final DataInputStream f79485a;

        /* JADX INFO: renamed from: b */
        public int f79486b;

        /* JADX INFO: renamed from: c */
        public ByteOrder f79487c;

        /* JADX INFO: renamed from: d */
        public byte[] f79488d;

        /* JADX INFO: renamed from: e */
        public int f79489e;

        public b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f79485a = dataInputStream;
            dataInputStream.mark(0);
            this.f79486b = 0;
            this.f79487c = byteOrder;
            this.f79489e = inputStream instanceof b ? ((b) inputStream).m75660g() : -1;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f79485a.available();
        }

        /* JADX INFO: renamed from: g */
        public int m75660g() {
            return this.f79489e;
        }

        /* JADX INFO: renamed from: j */
        public int m75661j() {
            return this.f79486b;
        }

        /* JADX INFO: renamed from: k */
        public byte[] m75662k() throws IOException {
            byte[] bArrCopyOf = new byte[1024];
            int i10 = 0;
            while (true) {
                if (i10 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i11 = this.f79485a.read(bArrCopyOf, i10, bArrCopyOf.length - i10);
                if (i11 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i10);
                }
                i10 += i11;
                this.f79486b += i11;
            }
        }

        /* JADX INFO: renamed from: l */
        public long m75663l() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        /* JADX INFO: renamed from: m */
        public void m75664m(ByteOrder byteOrder) {
            this.f79487c = byteOrder;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        /* JADX INFO: renamed from: n */
        public void m75665n(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.f79485a.skip(i12);
                if (iSkip <= 0) {
                    if (this.f79488d == null) {
                        this.f79488d = new byte[8192];
                    }
                    iSkip = this.f79485a.read(this.f79488d, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += iSkip;
            }
            this.f79486b += i11;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f79486b++;
            return this.f79485a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f79486b++;
            return this.f79485a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f79486b++;
            int i10 = this.f79485a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            C18221f.m88573a();
            return (byte) 0;
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f79486b += 2;
            return this.f79485a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f79486b += bArr.length;
            this.f79485a.readFully(bArr);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f79486b += 4;
            int i10 = this.f79485a.read();
            int i11 = this.f79485a.read();
            int i12 = this.f79485a.read();
            int i13 = this.f79485a.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                C18221f.m88573a();
                return 0;
            }
            ByteOrder byteOrder = this.f79487c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            C18540n.m89903a("Invalid byte order: ", this.f79487c);
            return 0;
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f79486b += 8;
            int i10 = this.f79485a.read();
            int i11 = this.f79485a.read();
            int i12 = this.f79485a.read();
            int i13 = this.f79485a.read();
            int i14 = this.f79485a.read();
            int i15 = this.f79485a.read();
            int i16 = this.f79485a.read();
            int i17 = this.f79485a.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                C18221f.m88573a();
                return 0L;
            }
            ByteOrder byteOrder = this.f79487c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            C18540n.m89903a("Invalid byte order: ", this.f79487c);
            return 0L;
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f79486b += 2;
            int i10 = this.f79485a.read();
            int i11 = this.f79485a.read();
            if ((i10 | i11) < 0) {
                C18221f.m88573a();
                return (short) 0;
            }
            ByteOrder byteOrder = this.f79487c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i10 << 8) + i11);
            }
            C18540n.m89903a("Invalid byte order: ", this.f79487c);
            return (short) 0;
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f79486b += 2;
            return this.f79485a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f79486b++;
            return this.f79485a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f79486b += 2;
            int i10 = this.f79485a.read();
            int i11 = this.f79485a.read();
            if ((i10 | i11) < 0) {
                C18221f.m88573a();
                return 0;
            }
            ByteOrder byteOrder = this.f79487c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            C18540n.m89903a("Invalid byte order: ", this.f79487c);
            return 0;
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f79486b += i11;
            this.f79485a.readFully(bArr, i10, i11);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f79485a.read(bArr, i10, i11);
            this.f79486b += i12;
            return i12;
        }

        public b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f79489e = bArr.length;
        }
    }

    /* JADX INFO: renamed from: i2.a$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final int f79492a;

        /* JADX INFO: renamed from: b */
        public final int f79493b;

        /* JADX INFO: renamed from: c */
        public final long f79494c;

        /* JADX INFO: renamed from: d */
        public final byte[] f79495d;

        public d(int i10, int i11, long j10, byte[] bArr) {
            this.f79492a = i10;
            this.f79493b = i11;
            this.f79494c = j10;
            this.f79495d = bArr;
        }

        /* JADX INFO: renamed from: a */
        public static d m75672a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(C14461a.f79449q0);
            return new d(1, bytes.length, bytes);
        }

        /* JADX INFO: renamed from: b */
        public static d m75673b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C14461a.f79431Y[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d10 : dArr) {
                byteBufferWrap.putDouble(d10);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: c */
        public static d m75674c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C14461a.f79431Y[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: d */
        public static d m75675d(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C14461a.f79431Y[10] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f79500a);
                byteBufferWrap.putInt((int) fVar.f79501b);
            }
            return new d(10, fVarArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: e */
        public static d m75676e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C14461a.f79449q0);
            return new d(2, bytes.length, bytes);
        }

        /* JADX INFO: renamed from: f */
        public static d m75677f(long j10, ByteOrder byteOrder) {
            return m75678g(new long[]{j10}, byteOrder);
        }

        /* JADX INFO: renamed from: g */
        public static d m75678g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C14461a.f79431Y[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: h */
        public static d m75679h(f fVar, ByteOrder byteOrder) {
            return m75680i(new f[]{fVar}, byteOrder);
        }

        /* JADX INFO: renamed from: i */
        public static d m75680i(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C14461a.f79431Y[5] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f79500a);
                byteBufferWrap.putInt((int) fVar.f79501b);
            }
            return new d(5, fVarArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: j */
        public static d m75681j(int i10, ByteOrder byteOrder) {
            return m75682k(new int[]{i10}, byteOrder);
        }

        /* JADX INFO: renamed from: k */
        public static d m75682k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C14461a.f79431Y[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: l */
        public double m75683l(ByteOrder byteOrder) throws Throwable {
            Object objM75686o = m75686o(byteOrder);
            if (objM75686o == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM75686o instanceof String) {
                return Double.parseDouble((String) objM75686o);
            }
            if (objM75686o instanceof long[]) {
                long[] jArr = (long[]) objM75686o;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM75686o instanceof int[]) {
                int[] iArr = (int[]) objM75686o;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM75686o instanceof double[]) {
                double[] dArr = (double[]) objM75686o;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM75686o instanceof f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f[] fVarArr = (f[]) objM75686o;
            if (fVarArr.length == 1) {
                return fVarArr[0].m75690a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: m */
        public int m75684m(ByteOrder byteOrder) throws Throwable {
            Object objM75686o = m75686o(byteOrder);
            if (objM75686o == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM75686o instanceof String) {
                return Integer.parseInt((String) objM75686o);
            }
            if (objM75686o instanceof long[]) {
                long[] jArr = (long[]) objM75686o;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM75686o instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM75686o;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: n */
        public String m75685n(ByteOrder byteOrder) throws Throwable {
            Object objM75686o = m75686o(byteOrder);
            if (objM75686o == null) {
                return null;
            }
            if (objM75686o instanceof String) {
                return (String) objM75686o;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objM75686o instanceof long[]) {
                long[] jArr = (long[]) objM75686o;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(SystemInfoUtil.COMMA);
                    }
                }
                return sb2.toString();
            }
            if (objM75686o instanceof int[]) {
                int[] iArr = (int[]) objM75686o;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(SystemInfoUtil.COMMA);
                    }
                }
                return sb2.toString();
            }
            if (objM75686o instanceof double[]) {
                double[] dArr = (double[]) objM75686o;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(SystemInfoUtil.COMMA);
                    }
                }
                return sb2.toString();
            }
            if (!(objM75686o instanceof f[])) {
                return null;
            }
            f[] fVarArr = (f[]) objM75686o;
            while (i10 < fVarArr.length) {
                sb2.append(fVarArr[i10].f79500a);
                sb2.append('/');
                sb2.append(fVarArr[i10].f79501b);
                i10++;
                if (i10 != fVarArr.length) {
                    sb2.append(SystemInfoUtil.COMMA);
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:108:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:? A[SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:18:0x0031 */
        /* JADX INFO: renamed from: o */
        public Object m75686o(ByteOrder byteOrder) throws Throwable {
            Throwable th2;
            IOException iOException;
            b bVar;
            InputStream inputStream;
            byte b10;
            byte b11;
            Object str;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.f79495d);
                    try {
                        bVar.m75664m(byteOrder);
                        int length = 0;
                        switch (this.f79492a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.f79495d;
                                if (bArr.length == 1 && (b10 = bArr[0]) >= 0 && b10 <= 1) {
                                    str = new String(new char[]{(char) (b10 + 48)});
                                    break;
                                } else {
                                    String str2 = new String(bArr, C14461a.f79449q0);
                                    try {
                                        bVar.close();
                                        return str2;
                                    } catch (IOException e10) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                        return str2;
                                    }
                                }
                                break;
                            case 2:
                            case 7:
                                if (this.f79493b >= C14461a.f79432Z.length) {
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= C14461a.f79432Z.length) {
                                            length = C14461a.f79432Z.length;
                                        } else if (this.f79495d[i10] == C14461a.f79432Z[i10]) {
                                            i10++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                while (length < this.f79493b && (b11 = this.f79495d[length]) != 0) {
                                    if (b11 >= 32) {
                                        sb2.append((char) b11);
                                    } else {
                                        sb2.append('?');
                                    }
                                    length++;
                                }
                                str = sb2.toString();
                                break;
                            case 3:
                                int[] iArr = new int[this.f79493b];
                                while (true) {
                                    str = iArr;
                                    if (length < this.f79493b) {
                                        iArr[length] = bVar.readUnsignedShort();
                                        length++;
                                    }
                                }
                                break;
                            case 4:
                                long[] jArr = new long[this.f79493b];
                                while (true) {
                                    str = jArr;
                                    if (length < this.f79493b) {
                                        jArr[length] = bVar.m75663l();
                                        length++;
                                    }
                                }
                                break;
                            case 5:
                                f[] fVarArr = new f[this.f79493b];
                                while (true) {
                                    str = fVarArr;
                                    if (length < this.f79493b) {
                                        fVarArr[length] = new f(bVar.m75663l(), bVar.m75663l(), null);
                                        length++;
                                    }
                                }
                                break;
                            case 8:
                                int[] iArr2 = new int[this.f79493b];
                                while (true) {
                                    str = iArr2;
                                    if (length < this.f79493b) {
                                        iArr2[length] = bVar.readShort();
                                        length++;
                                    }
                                }
                                break;
                            case 9:
                                int[] iArr3 = new int[this.f79493b];
                                while (true) {
                                    str = iArr3;
                                    if (length < this.f79493b) {
                                        iArr3[length] = bVar.readInt();
                                        length++;
                                    }
                                }
                                break;
                            case 10:
                                f[] fVarArr2 = new f[this.f79493b];
                                while (true) {
                                    str = fVarArr2;
                                    if (length < this.f79493b) {
                                        fVarArr2[length] = new f(bVar.readInt(), bVar.readInt(), null);
                                        length++;
                                    }
                                }
                                break;
                            case 11:
                                double[] dArr = new double[this.f79493b];
                                while (true) {
                                    str = dArr;
                                    if (length < this.f79493b) {
                                        dArr[length] = bVar.readFloat();
                                        length++;
                                    }
                                }
                                break;
                            case 12:
                                double[] dArr2 = new double[this.f79493b];
                                while (true) {
                                    str = dArr2;
                                    if (length < this.f79493b) {
                                        dArr2[length] = bVar.readDouble();
                                        length++;
                                    }
                                }
                                break;
                            default:
                                try {
                                    bVar.close();
                                    return null;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                    return null;
                                }
                        }
                        try {
                            bVar.close();
                            return str;
                        } catch (IOException e12) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                            return str;
                        }
                    } catch (IOException e13) {
                        iOException = e13;
                        Log.w("ExifInterface", "IOException occurred during reading a value", iOException);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e14) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        throw th2;
                    }
                    try {
                        inputStream2.close();
                        throw th2;
                    } catch (IOException e15) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                        throw th2;
                    }
                }
            } catch (IOException e16) {
                iOException = e16;
                bVar = null;
            } catch (Throwable th4) {
                th2 = th4;
                if (inputStream2 != null) {
                    throw th2;
                }
                inputStream2.close();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: p */
        public int m75687p() {
            return C14461a.f79431Y[this.f79492a] * this.f79493b;
        }

        public String toString() {
            return "(" + C14461a.f79430X[this.f79492a] + ", data length:" + this.f79495d.length + ")";
        }

        public d(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }
    }

    /* JADX INFO: renamed from: i2.a$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final int f79496a;

        /* JADX INFO: renamed from: b */
        public final String f79497b;

        /* JADX INFO: renamed from: c */
        public final int f79498c;

        /* JADX INFO: renamed from: d */
        public final int f79499d;

        public e(String str, int i10, int i11) {
            this.f79497b = str;
            this.f79496a = i10;
            this.f79498c = i11;
            this.f79499d = -1;
        }

        /* JADX INFO: renamed from: a */
        public boolean m75688a(int i10) {
            int i11;
            int i12 = this.f79498c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f79499d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        public e(String str, int i10, int i11, int i12) {
            this.f79497b = str;
            this.f79496a = i10;
            this.f79498c = i11;
            this.f79499d = i12;
        }
    }

    /* JADX INFO: renamed from: i2.a$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public final long f79500a;

        /* JADX INFO: renamed from: b */
        public final long f79501b;

        public f(long j10, long j11) {
            if (j11 == 0) {
                this.f79500a = 0L;
                this.f79501b = 1L;
            } else {
                this.f79500a = j10;
                this.f79501b = j11;
            }
        }

        /* JADX INFO: renamed from: b */
        public static f m75689b(double d10) {
            long j10;
            long j11;
            long j12 = 1;
            if (d10 >= 9.223372036854776E18d || d10 <= -9.223372036854776E18d) {
                return new f(d10 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d10);
            long j13 = 0;
            long j14 = 1;
            double d11 = dAbs;
            long j15 = 0;
            while (true) {
                double d12 = d11 % 1.0d;
                long j16 = (long) (d11 - d12);
                j10 = j15 + (j16 * j12);
                j11 = (j16 * j13) + j14;
                d11 = 1.0d / d12;
                long j17 = j12;
                if (Math.abs(dAbs - (j10 / j11)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j14 = j13;
                j12 = j10;
                j15 = j17;
                j13 = j11;
            }
            if (d10 < 0.0d) {
                j10 = -j10;
            }
            return new f(j10, j11);
        }

        /* JADX INFO: renamed from: a */
        public double m75690a() {
            return this.f79500a / this.f79501b;
        }

        public String toString() {
            return this.f79500a + WatchConstant.FAT_FS_ROOT + this.f79501b;
        }

        public /* synthetic */ f(long j10, long j11, a aVar) {
            this(j10, j11);
        }
    }

    /* JADX INFO: renamed from: i2.a$g */
    public static class g extends b {
        public g(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f79485a.mark(Integer.MAX_VALUE);
            } else {
                C16412h0.m82600a("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
                throw null;
            }
        }

        /* JADX INFO: renamed from: D */
        public void m75691D(long j10) throws IOException {
            int i10 = this.f79486b;
            if (i10 > j10) {
                this.f79486b = 0;
                this.f79485a.reset();
            } else {
                j10 -= (long) i10;
            }
            m75665n((int) j10);
        }

        public g(byte[] bArr) throws IOException {
            super(bArr);
            this.f79485a.mark(Integer.MAX_VALUE);
        }
    }

    public C14461a(String str) throws Throwable {
        e[][] eVarArr = f79443k0;
        this.f79465f = new HashMap[eVarArr.length];
        this.f79466g = new HashSet(eVarArr.length);
        this.f79467h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            m75605G(str);
        } else {
            C3582i.m15514a("filename cannot be null");
            throw null;
        }
    }

    public C14461a(InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public C14461a(InputStream inputStream, int i10) throws IOException {
        e[][] eVarArr = f79443k0;
        this.f79465f = new HashMap[eVarArr.length];
        this.f79466g = new HashSet(eVarArr.length);
        this.f79467h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f79460a = null;
            boolean z10 = i10 == 1;
            this.f79464e = z10;
            if (z10) {
                this.f79462c = null;
                this.f79461b = null;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f79462c = (AssetManager.AssetInputStream) inputStream;
                this.f79461b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (m75592O(fileInputStream.getFD())) {
                    this.f79462c = null;
                    this.f79461b = fileInputStream.getFD();
                } else {
                    this.f79462c = null;
                    this.f79461b = null;
                }
            } else {
                this.f79462c = null;
                this.f79461b = null;
            }
            m75615T(inputStream);
            return;
        }
        C3582i.m15514a("inputStream cannot be null");
        throw null;
    }
}
