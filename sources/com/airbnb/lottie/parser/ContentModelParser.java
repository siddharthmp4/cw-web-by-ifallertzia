package com.airbnb.lottie.parser;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class ContentModelParser {
    private static JsonReader.Options NAMES = JsonReader.Options.of("ty", "d");

    private ContentModelParser() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050 A[LOOP:1: B:17:0x004a->B:19:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:59:0x00df  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:65:0x0103  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109  */
    /* JADX WARN: Code duplicated, block: B:67:0x010f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0115  */
    /* JADX WARN: Code duplicated, block: B:69:0x011b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0121  */
    /* JADX WARN: Code duplicated, block: B:71:0x012c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    static ContentModel parse(JsonReader reader, LottieComposition composition) throws IOException {
        ContentModel model;
        byte b;
        String type = null;
        reader.beginObject();
        int d = 2;
        while (reader.hasNext()) {
            switch (reader.selectName(NAMES)) {
                case 0:
                    type = reader.nextString();
                    break;
                case 1:
                    d = reader.nextInt();
                    continue;
                default:
                    reader.skipName();
                    reader.skipValue();
                    continue;
            }
            if (type == null) {
                return null;
            }
            model = null;
            b = -1;
            switch (type.hashCode()) {
                case 3239:
                    if (type.equals("el")) {
                        b = 7;
                    }
                    break;
                case 3270:
                    if (type.equals("fl")) {
                        b = 3;
                    }
                    break;
                case 3295:
                    if (type.equals("gf")) {
                        b = 4;
                    }
                    break;
                case 3307:
                    if (type.equals("gr")) {
                        b = 0;
                    }
                    break;
                case 3308:
                    if (type.equals("gs")) {
                        b = 2;
                    }
                    break;
                case 3488:
                    if (type.equals("mm")) {
                        b = Ascii.VT;
                    }
                    break;
                case 3633:
                    if (type.equals("rc")) {
                        b = 8;
                    }
                    break;
                case 3646:
                    if (type.equals("rp")) {
                        b = Ascii.FF;
                    }
                    break;
                case 3669:
                    if (type.equals("sh")) {
                        b = 6;
                    }
                    break;
                case 3679:
                    if (type.equals("sr")) {
                        b = 10;
                    }
                    break;
                case 3681:
                    if (type.equals(CmcdConfiguration.KEY_STREAM_TYPE)) {
                        b = 1;
                    }
                    break;
                case 3705:
                    if (type.equals("tm")) {
                        b = 9;
                    }
                    break;
                case 3710:
                    if (type.equals("tr")) {
                        b = 5;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    model = ShapeGroupParser.parse(reader, composition);
                    break;
                case 1:
                    model = ShapeStrokeParser.parse(reader, composition);
                    break;
                case 2:
                    model = GradientStrokeParser.parse(reader, composition);
                    break;
                case 3:
                    model = ShapeFillParser.parse(reader, composition);
                    break;
                case 4:
                    model = GradientFillParser.parse(reader, composition);
                    break;
                case 5:
                    model = AnimatableTransformParser.parse(reader, composition);
                    break;
                case 6:
                    model = ShapePathParser.parse(reader, composition);
                    break;
                case 7:
                    model = CircleShapeParser.parse(reader, composition, d);
                    break;
                case 8:
                    model = RectangleShapeParser.parse(reader, composition);
                    break;
                case 9:
                    model = ShapeTrimPathParser.parse(reader, composition);
                    break;
                case 10:
                    model = PolystarShapeParser.parse(reader, composition);
                    break;
                case 11:
                    model = MergePathsParser.parse(reader);
                    composition.addWarning("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                    break;
                case 12:
                    model = RepeaterParser.parse(reader, composition);
                    break;
                default:
                    Logger.warning("Unknown shape type " + type);
                    break;
            }
            while (reader.hasNext()) {
                reader.skipValue();
            }
            reader.endObject();
            return model;
        }
        if (type == null) {
            return null;
        }
        model = null;
        b = -1;
        switch (type.hashCode()) {
            case 3239:
                if (type.equals("el")) {
                    b = 7;
                }
                break;
            case 3270:
                if (type.equals("fl")) {
                    b = 3;
                }
                break;
            case 3295:
                if (type.equals("gf")) {
                    b = 4;
                }
                break;
            case 3307:
                if (type.equals("gr")) {
                    b = 0;
                }
                break;
            case 3308:
                if (type.equals("gs")) {
                    b = 2;
                }
                break;
            case 3488:
                if (type.equals("mm")) {
                    b = Ascii.VT;
                }
                break;
            case 3633:
                if (type.equals("rc")) {
                    b = 8;
                }
                break;
            case 3646:
                if (type.equals("rp")) {
                    b = Ascii.FF;
                }
                break;
            case 3669:
                if (type.equals("sh")) {
                    b = 6;
                }
                break;
            case 3679:
                if (type.equals("sr")) {
                    b = 10;
                }
                break;
            case 3681:
                if (type.equals(CmcdConfiguration.KEY_STREAM_TYPE)) {
                    b = 1;
                }
                break;
            case 3705:
                if (type.equals("tm")) {
                    b = 9;
                }
                break;
            case 3710:
                if (type.equals("tr")) {
                    b = 5;
                }
                break;
        }
        switch (b) {
            case 0:
                model = ShapeGroupParser.parse(reader, composition);
                break;
            case 1:
                model = ShapeStrokeParser.parse(reader, composition);
                break;
            case 2:
                model = GradientStrokeParser.parse(reader, composition);
                break;
            case 3:
                model = ShapeFillParser.parse(reader, composition);
                break;
            case 4:
                model = GradientFillParser.parse(reader, composition);
                break;
            case 5:
                model = AnimatableTransformParser.parse(reader, composition);
                break;
            case 6:
                model = ShapePathParser.parse(reader, composition);
                break;
            case 7:
                model = CircleShapeParser.parse(reader, composition, d);
                break;
            case 8:
                model = RectangleShapeParser.parse(reader, composition);
                break;
            case 9:
                model = ShapeTrimPathParser.parse(reader, composition);
                break;
            case 10:
                model = PolystarShapeParser.parse(reader, composition);
                break;
            case 11:
                model = MergePathsParser.parse(reader);
                composition.addWarning("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 12:
                model = RepeaterParser.parse(reader, composition);
                break;
            default:
                Logger.warning("Unknown shape type " + type);
                break;
        }
        while (reader.hasNext()) {
            reader.skipValue();
        }
        reader.endObject();
        return model;
    }
}
