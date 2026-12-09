package com.airbnb.lottie.parser;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class AnimatableTextPropertiesParser {
    private static JsonReader.Options PROPERTIES_NAMES = JsonReader.Options.of(CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
    private static JsonReader.Options ANIMATABLE_PROPERTIES_NAMES = JsonReader.Options.of("fc", "sc", "sw", "t");

    private AnimatableTextPropertiesParser() {
    }

    public static AnimatableTextProperties parse(JsonReader reader, LottieComposition composition) throws IOException {
        AnimatableTextProperties anim = null;
        reader.beginObject();
        while (reader.hasNext()) {
            switch (reader.selectName(PROPERTIES_NAMES)) {
                case 0:
                    anim = parseAnimatableTextProperties(reader, composition);
                    break;
                default:
                    reader.skipName();
                    reader.skipValue();
                    break;
            }
        }
        reader.endObject();
        if (anim == null) {
            AnimatableTextProperties anim2 = new AnimatableTextProperties(null, null, null, null);
            return anim2;
        }
        return anim;
    }

    private static AnimatableTextProperties parseAnimatableTextProperties(JsonReader reader, LottieComposition composition) throws IOException {
        AnimatableColorValue color = null;
        AnimatableColorValue stroke = null;
        AnimatableFloatValue strokeWidth = null;
        AnimatableFloatValue tracking = null;
        reader.beginObject();
        while (reader.hasNext()) {
            switch (reader.selectName(ANIMATABLE_PROPERTIES_NAMES)) {
                case 0:
                    color = AnimatableValueParser.parseColor(reader, composition);
                    break;
                case 1:
                    stroke = AnimatableValueParser.parseColor(reader, composition);
                    break;
                case 2:
                    strokeWidth = AnimatableValueParser.parseFloat(reader, composition);
                    break;
                case 3:
                    tracking = AnimatableValueParser.parseFloat(reader, composition);
                    break;
                default:
                    reader.skipName();
                    reader.skipValue();
                    break;
            }
        }
        reader.endObject();
        return new AnimatableTextProperties(color, stroke, strokeWidth, tracking);
    }
}
