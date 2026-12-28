// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link MediaConvertJobFeature} extends {@link TeaModel}
 *
 * <p>MediaConvertJobFeature</p>
 */
public class MediaConvertJobFeature extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Clip")
    private Clip clip;

    @com.aliyun.core.annotation.NameInMap("Metadata")
    private java.util.Map<String, String> metadata;

    @com.aliyun.core.annotation.NameInMap("Watermarks")
    private java.util.List<Watermarks> watermarks;

    private MediaConvertJobFeature(Builder builder) {
        this.clip = builder.clip;
        this.metadata = builder.metadata;
        this.watermarks = builder.watermarks;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MediaConvertJobFeature create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clip
     */
    public Clip getClip() {
        return this.clip;
    }

    /**
     * @return metadata
     */
    public java.util.Map<String, String> getMetadata() {
        return this.metadata;
    }

    /**
     * @return watermarks
     */
    public java.util.List<Watermarks> getWatermarks() {
        return this.watermarks;
    }

    public static final class Builder {
        private Clip clip; 
        private java.util.Map<String, String> metadata; 
        private java.util.List<Watermarks> watermarks; 

        private Builder() {
        } 

        private Builder(MediaConvertJobFeature model) {
            this.clip = model.clip;
            this.metadata = model.metadata;
            this.watermarks = model.watermarks;
        } 

        /**
         * <p>Clip settings.</p>
         */
        public Builder clip(Clip clip) {
            this.clip = clip;
            return this;
        }

        /**
         * <p>Specifies the metadata for the output video container format, provided as JSON key-value pairs. Example: <code>{&quot;key1&quot;:&quot;value1&quot;,&quot;key2&quot;:&quot;value2&quot;}</code>.</p>
         * <ul>
         * <li><p>Maximum key length: 64 characters.</p>
         * </li>
         * <li><p>Maximum value length: 512 characters.</p>
         * </li>
         * </ul>
         * <p>You can add a maximum of four metadata key-value pairs.</p>
         */
        public Builder metadata(java.util.Map<String, String> metadata) {
            this.metadata = metadata;
            return this;
        }

        /**
         * <p>A list of watermark settings to overlay on the video. If specified, these settings override the corresponding parameters in the specified watermark template.</p>
         * <ul>
         * <li>You can add a maximum of four watermarks per transcoding job.</li>
         * </ul>
         */
        public Builder watermarks(java.util.List<Watermarks> watermarks) {
            this.watermarks = watermarks;
            return this;
        }

        public MediaConvertJobFeature build() {
            return new MediaConvertJobFeature(this);
        } 

    } 

    /**
     * 
     * {@link MediaConvertJobFeature} extends {@link TeaModel}
     *
     * <p>MediaConvertJobFeature</p>
     */
    public static class TimeSpan extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("End")
        private String end;

        @com.aliyun.core.annotation.NameInMap("Seek")
        private String seek;

        private TimeSpan(Builder builder) {
            this.duration = builder.duration;
            this.end = builder.end;
            this.seek = builder.seek;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimeSpan create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return end
         */
        public String getEnd() {
            return this.end;
        }

        /**
         * @return seek
         */
        public String getSeek() {
            return this.seek;
        }

        public static final class Builder {
            private String duration; 
            private String end; 
            private String seek; 

            private Builder() {
            } 

            private Builder(TimeSpan model) {
                this.duration = model.duration;
                this.end = model.end;
                this.seek = model.seek;
            } 

            /**
             * <p>Specifies the duration of the clip, relative to the <code>Seek</code> time. By default, the clip extends to the end of the video. You can specify either <code>Duration</code> or <code>End</code>, but not both. If <code>End</code> is specified, <code>Duration</code> is ignored.</p>
             * <ul>
             * <li><p>Format: <code>hh:mm:ss[.SSS]</code> or <code>sssss[.SSS]</code>.</p>
             * </li>
             * <li><p>Value range: <code>[00:00:00.000, 23:59:59.999]</code> or <code>[0.000, 86399.999]</code>.</p>
             * </li>
             * <li><p>Example: <code>00:01:59.999</code> or <code>180.30</code>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>60.0</p>
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>Specifies the end time of the clip. You can specify either <code>End</code> or <code>Duration</code>, but not both. If <code>End</code> is specified, <code>Duration</code> is ignored.</p>
             * <ul>
             * <li><p>Format: <code>hh:mm:ss[.SSS]</code> or <code>sssss[.SSS]</code>.</p>
             * </li>
             * <li><p>Value range: <code>[00:00:00.000, 23:59:59.999]</code> or <code>[0.000, 86399.999]</code>.</p>
             * </li>
             * <li><p>Example: <code>00:01:59.999</code> or <code>180.30</code>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder end(String end) {
                this.end = end;
                return this;
            }

            /**
             * <p>Specifies the start time of the clip. If this parameter is not set, the clip starts from the beginning of the video.</p>
             * <ul>
             * <li><p>Format: <code>hh:mm:ss[.SSS]</code> or <code>sssss[.SSS]</code>.</p>
             * </li>
             * <li><p>Value range: <code>[00:00:00.000, 23:59:59.999]</code> or <code>[0.000, 86399.999]</code>.</p>
             * </li>
             * <li><p>Example: <code>00:01:59.999</code> or <code>180.30</code>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>180.30</p>
             */
            public Builder seek(String seek) {
                this.seek = seek;
                return this;
            }

            public TimeSpan build() {
                return new TimeSpan(this);
            } 

        } 

    }
    /**
     * 
     * {@link MediaConvertJobFeature} extends {@link TeaModel}
     *
     * <p>MediaConvertJobFeature</p>
     */
    public static class Clip extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConfigToClipFirstPart")
        private String configToClipFirstPart;

        @com.aliyun.core.annotation.NameInMap("TimeSpan")
        private TimeSpan timeSpan;

        private Clip(Builder builder) {
            this.configToClipFirstPart = builder.configToClipFirstPart;
            this.timeSpan = builder.timeSpan;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Clip create() {
            return builder().build();
        }

        /**
         * @return configToClipFirstPart
         */
        public String getConfigToClipFirstPart() {
            return this.configToClipFirstPart;
        }

        /**
         * @return timeSpan
         */
        public TimeSpan getTimeSpan() {
            return this.timeSpan;
        }

        public static final class Builder {
            private String configToClipFirstPart; 
            private TimeSpan timeSpan; 

            private Builder() {
            } 

            private Builder(Clip model) {
                this.configToClipFirstPart = model.configToClipFirstPart;
                this.timeSpan = model.timeSpan;
            } 

            /**
             * <p>Specifies whether to clip the first segment before concatenation.</p>
             * <ul>
             * <li><p><code>true</code>: The system clips the first segment before concatenation and transcoding.</p>
             * </li>
             * <li><p><code>false</code>: The system first concatenates and transcodes the segments, and then clips the resulting video.</p>
             * </li>
             * <li><p>Default value: <code>false</code>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder configToClipFirstPart(String configToClipFirstPart) {
                this.configToClipFirstPart = configToClipFirstPart;
                return this;
            }

            /**
             * <p>The time span for the clip.</p>
             */
            public Builder timeSpan(TimeSpan timeSpan) {
                this.timeSpan = timeSpan;
                return this;
            }

            public Clip build() {
                return new Clip(this);
            } 

        } 

    }
    /**
     * 
     * {@link MediaConvertJobFeature} extends {@link TeaModel}
     *
     * <p>MediaConvertJobFeature</p>
     */
    public static class Watermarks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Adaptive")
        private String adaptive;

        @com.aliyun.core.annotation.NameInMap("BorderColor")
        private String borderColor;

        @com.aliyun.core.annotation.NameInMap("BorderWidth")
        private String borderWidth;

        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("FontAlpha")
        private String fontAlpha;

        @com.aliyun.core.annotation.NameInMap("FontColor")
        private String fontColor;

        @com.aliyun.core.annotation.NameInMap("FontName")
        private String fontName;

        @com.aliyun.core.annotation.NameInMap("FontSize")
        private String fontSize;

        @com.aliyun.core.annotation.NameInMap("Height")
        private String height;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Width")
        private String width;

        @com.aliyun.core.annotation.NameInMap("X")
        private String x;

        @com.aliyun.core.annotation.NameInMap("Y")
        private String y;

        private Watermarks(Builder builder) {
            this.adaptive = builder.adaptive;
            this.borderColor = builder.borderColor;
            this.borderWidth = builder.borderWidth;
            this.content = builder.content;
            this.fontAlpha = builder.fontAlpha;
            this.fontColor = builder.fontColor;
            this.fontName = builder.fontName;
            this.fontSize = builder.fontSize;
            this.height = builder.height;
            this.templateId = builder.templateId;
            this.type = builder.type;
            this.width = builder.width;
            this.x = builder.x;
            this.y = builder.y;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Watermarks create() {
            return builder().build();
        }

        /**
         * @return adaptive
         */
        public String getAdaptive() {
            return this.adaptive;
        }

        /**
         * @return borderColor
         */
        public String getBorderColor() {
            return this.borderColor;
        }

        /**
         * @return borderWidth
         */
        public String getBorderWidth() {
            return this.borderWidth;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return fontAlpha
         */
        public String getFontAlpha() {
            return this.fontAlpha;
        }

        /**
         * @return fontColor
         */
        public String getFontColor() {
            return this.fontColor;
        }

        /**
         * @return fontName
         */
        public String getFontName() {
            return this.fontName;
        }

        /**
         * @return fontSize
         */
        public String getFontSize() {
            return this.fontSize;
        }

        /**
         * @return height
         */
        public String getHeight() {
            return this.height;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return width
         */
        public String getWidth() {
            return this.width;
        }

        /**
         * @return x
         */
        public String getX() {
            return this.x;
        }

        /**
         * @return y
         */
        public String getY() {
            return this.y;
        }

        public static final class Builder {
            private String adaptive; 
            private String borderColor; 
            private String borderWidth; 
            private String content; 
            private String fontAlpha; 
            private String fontColor; 
            private String fontName; 
            private String fontSize; 
            private String height; 
            private String templateId; 
            private String type; 
            private String width; 
            private String x; 
            private String y; 

            private Builder() {
            } 

            private Builder(Watermarks model) {
                this.adaptive = model.adaptive;
                this.borderColor = model.borderColor;
                this.borderWidth = model.borderWidth;
                this.content = model.content;
                this.fontAlpha = model.fontAlpha;
                this.fontColor = model.fontColor;
                this.fontName = model.fontName;
                this.fontSize = model.fontSize;
                this.height = model.height;
                this.templateId = model.templateId;
                this.type = model.type;
                this.width = model.width;
                this.x = model.x;
                this.y = model.y;
            } 

            /**
             * <p>Specifies whether the font size of the text watermark adapts to the output video resolution.</p>
             * <ul>
             * <li><p><code>true</code>: The font size is adaptive.</p>
             * </li>
             * <li><p><code>false</code>: The font size is fixed.</p>
             * </li>
             * <li><p>Default value: <code>false</code>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder adaptive(String adaptive) {
                this.adaptive = adaptive;
                return this;
            }

            /**
             * <p>The border color of the text watermark.</p>
             * <ul>
             * <li>Default value: <code>black</code>.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Black</p>
             */
            public Builder borderColor(String borderColor) {
                this.borderColor = borderColor;
                return this;
            }

            /**
             * <p>The border width of the text watermark.</p>
             * <ul>
             * <li><p>Unit: pixels.</p>
             * </li>
             * <li><p>Value range: [0, 4096].</p>
             * </li>
             * <li><p>Default value: <code>0</code>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder borderWidth(String borderWidth) {
                this.borderWidth = borderWidth;
                return this;
            }

            /**
             * <p>The content of the text watermark.</p>
             * 
             * <strong>example:</strong>
             * <p>TextWatarmark</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The opacity of the font.</p>
             * <ul>
             * <li><p>Value range: (0, 1].</p>
             * </li>
             * <li><p>Default value: <code>1.0</code>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder fontAlpha(String fontAlpha) {
                this.fontAlpha = fontAlpha;
                return this;
            }

            /**
             * <p>The font color of the text watermark.</p>
             * <ul>
             * <li>Default value: <code>black</code>.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>black</p>
             */
            public Builder fontColor(String fontColor) {
                this.fontColor = fontColor;
                return this;
            }

            /**
             * <p>The font name for the text watermark.</p>
             * <ul>
             * <li>Default value: <code>SimSun</code>.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SimSum</p>
             */
            public Builder fontName(String fontName) {
                this.fontName = fontName;
                return this;
            }

            /**
             * <p>The font size of the text watermark.</p>
             * <ul>
             * <li><p>Value range: (4, 120).</p>
             * </li>
             * <li><p>Default value: <code>16</code>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>16</p>
             */
            public Builder fontSize(String fontSize) {
                this.fontSize = fontSize;
                return this;
            }

            /**
             * <p>The height of the watermark. If specified, this value overrides the corresponding parameter in the watermark template. You can specify the value in two ways:</p>
             * <ul>
             * <li><p>As an integer, representing the height in pixels.</p>
             * <ul>
             * <li><p>Unit: pixels.</p>
             * </li>
             * <li><p>Value range: [8, 4096].</p>
             * </li>
             * </ul>
             * </li>
             * <li><p>As a decimal, representing the ratio of the height to the height of the output video.</p>
             * <ul>
             * <li><p>Value range: (0, 1).</p>
             * </li>
             * <li><p>Supports up to four decimal places, such as <code>0.9999</code>. The system truncates additional digits.</p>
             * </li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder height(String height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The ID of the watermark template.</p>
             * 
             * <strong>example:</strong>
             * <p>962e1332fa2d4e12bdfb76dd1402fcfa</p>
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            /**
             * <p>The type of the watermark.</p>
             * <ul>
             * <li><p><code>Text</code>: A text watermark. You must also set the text watermark parameters.</p>
             * </li>
             * <li><p><code>Image</code>: An image watermark. You must also set the image watermark parameters.</p>
             * </li>
             * </ul>
             * <p>Default value: The system automatically determines the type based on the watermark template.</p>
             * 
             * <strong>example:</strong>
             * <p>Image</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The width of the watermark. If specified, this value overrides the corresponding parameter in the watermark template. You can specify the value in two ways:</p>
             * <ul>
             * <li><p>As an integer, representing the width in pixels.</p>
             * <ul>
             * <li><p>Unit: pixels.</p>
             * </li>
             * <li><p>Value range: [8, 4096].</p>
             * </li>
             * </ul>
             * </li>
             * <li><p>As a decimal, representing the ratio of the width to the width of the output video.</p>
             * <ul>
             * <li><p>Value range: (0, 1).</p>
             * </li>
             * <li><p>Supports up to four decimal places, such as <code>0.9999</code>. The system truncates additional digits.</p>
             * </li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder width(String width) {
                this.width = width;
                return this;
            }

            /**
             * <p>The horizontal offset of the watermark relative to the output video. If specified, this value overrides the corresponding parameter in the watermark template. You can specify the value in two ways:</p>
             * <ul>
             * <li><p>As an integer, representing the offset in pixels.</p>
             * <ul>
             * <li><p>Unit: pixels.</p>
             * </li>
             * <li><p>Value range: [8, 4096].</p>
             * </li>
             * </ul>
             * </li>
             * <li><p>As a decimal, representing the ratio of the offset to the width of the output video.</p>
             * <ul>
             * <li><p>Value range: (0, 1).</p>
             * </li>
             * <li><p>Supports up to four decimal places, such as <code>0.9999</code>. The system truncates additional digits.</p>
             * </li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0.08</p>
             */
            public Builder x(String x) {
                this.x = x;
                return this;
            }

            /**
             * <p>The vertical offset of the watermark relative to the output video. If specified, this value overrides the corresponding parameter in the watermark template. You can specify the value in two ways:</p>
             * <ul>
             * <li><p>As an integer, representing the offset in pixels.</p>
             * <ul>
             * <li><p>Unit: pixels.</p>
             * </li>
             * <li><p>Value range: [8, 4096].</p>
             * </li>
             * </ul>
             * </li>
             * <li><p>As a decimal, representing the ratio of the offset to the height of the output video.</p>
             * <ul>
             * <li><p>Value range: (0, 1).</p>
             * </li>
             * <li><p>Supports up to four decimal places, such as <code>0.9999</code>. The system truncates additional digits.</p>
             * </li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0.08</p>
             */
            public Builder y(String y) {
                this.y = y;
                return this;
            }

            public Watermarks build() {
                return new Watermarks(this);
            } 

        } 

    }
}
