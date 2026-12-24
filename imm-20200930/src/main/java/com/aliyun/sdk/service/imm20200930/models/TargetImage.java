// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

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
 * {@link TargetImage} extends {@link TeaModel}
 *
 * <p>TargetImage</p>
 */
public class TargetImage extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Animations")
    private java.util.List<Animations> animations;

    @com.aliyun.core.annotation.NameInMap("Snapshots")
    private java.util.List<Snapshots> snapshots;

    @com.aliyun.core.annotation.NameInMap("Sprites")
    private java.util.List<Sprites> sprites;

    private TargetImage(Builder builder) {
        this.animations = builder.animations;
        this.snapshots = builder.snapshots;
        this.sprites = builder.sprites;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TargetImage create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return animations
     */
    public java.util.List<Animations> getAnimations() {
        return this.animations;
    }

    /**
     * @return snapshots
     */
    public java.util.List<Snapshots> getSnapshots() {
        return this.snapshots;
    }

    /**
     * @return sprites
     */
    public java.util.List<Sprites> getSprites() {
        return this.sprites;
    }

    public static final class Builder {
        private java.util.List<Animations> animations; 
        private java.util.List<Snapshots> snapshots; 
        private java.util.List<Sprites> sprites; 

        private Builder() {
        } 

        private Builder(TargetImage model) {
            this.animations = model.animations;
            this.snapshots = model.snapshots;
            this.sprites = model.sprites;
        } 

        /**
         * <p>The list of animated image processing configurations.</p>
         */
        public Builder animations(java.util.List<Animations> animations) {
            this.animations = animations;
            return this;
        }

        /**
         * <p>The list of snapshot processing configurations.</p>
         */
        public Builder snapshots(java.util.List<Snapshots> snapshots) {
            this.snapshots = snapshots;
            return this;
        }

        /**
         * <p>The sprite processing list.</p>
         */
        public Builder sprites(java.util.List<Sprites> sprites) {
            this.sprites = sprites;
            return this;
        }

        public TargetImage build() {
            return new TargetImage(this);
        } 

    } 

    /**
     * 
     * {@link TargetImage} extends {@link TeaModel}
     *
     * <p>TargetImage</p>
     */
    public static class Animations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Format")
        @com.aliyun.core.annotation.Validation(required = true)
        private String format;

        @com.aliyun.core.annotation.NameInMap("FrameRate")
        private Double frameRate;

        @com.aliyun.core.annotation.NameInMap("Height")
        private Double height;

        @com.aliyun.core.annotation.NameInMap("Interval")
        private Double interval;

        @com.aliyun.core.annotation.NameInMap("Number")
        private Integer number;

        @com.aliyun.core.annotation.NameInMap("ScaleType")
        private String scaleType;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Double startTime;

        @com.aliyun.core.annotation.NameInMap("URI")
        @com.aliyun.core.annotation.Validation(required = true)
        private String URI;

        @com.aliyun.core.annotation.NameInMap("Width")
        private Double width;

        private Animations(Builder builder) {
            this.format = builder.format;
            this.frameRate = builder.frameRate;
            this.height = builder.height;
            this.interval = builder.interval;
            this.number = builder.number;
            this.scaleType = builder.scaleType;
            this.startTime = builder.startTime;
            this.URI = builder.URI;
            this.width = builder.width;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Animations create() {
            return builder().build();
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        /**
         * @return frameRate
         */
        public Double getFrameRate() {
            return this.frameRate;
        }

        /**
         * @return height
         */
        public Double getHeight() {
            return this.height;
        }

        /**
         * @return interval
         */
        public Double getInterval() {
            return this.interval;
        }

        /**
         * @return number
         */
        public Integer getNumber() {
            return this.number;
        }

        /**
         * @return scaleType
         */
        public String getScaleType() {
            return this.scaleType;
        }

        /**
         * @return startTime
         */
        public Double getStartTime() {
            return this.startTime;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        /**
         * @return width
         */
        public Double getWidth() {
            return this.width;
        }

        public static final class Builder {
            private String format; 
            private Double frameRate; 
            private Double height; 
            private Double interval; 
            private Integer number; 
            private String scaleType; 
            private Double startTime; 
            private String URI; 
            private Double width; 

            private Builder() {
            } 

            private Builder(Animations model) {
                this.format = model.format;
                this.frameRate = model.frameRate;
                this.height = model.height;
                this.interval = model.interval;
                this.number = model.number;
                this.scaleType = model.scaleType;
                this.startTime = model.startTime;
                this.URI = model.URI;
                this.width = model.width;
            } 

            /**
             * <p>The format of the output animated image. Valid values:</p>
             * <ul>
             * <li>gif</li>
             * <li>webp</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>gif</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            /**
             * <p>The frame rate of the animated image. You can use this parameter together with the Interval parameter to speed up or slow down the animated image.</p>
             * 
             * <strong>example:</strong>
             * <p>25</p>
             */
            public Builder frameRate(Double frameRate) {
                this.frameRate = frameRate;
                return this;
            }

            /**
             * <p>The height of the animated image. By default, the original height is retained. The meaning varies based on whether the value is an integer or a decimal:</p>
             * <ul>
             * <li>Integer: the pixel value, in pixels (px). Valid values: [1,4096].</li>
             * <li>Decimal: the ratio relative to the height of the output image resolution. Valid values: (0,1).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>960</p>
             */
            public Builder height(Double height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The frame extraction interval, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0.5</p>
             */
            public Builder interval(Double interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The number of frames to extract. A value of 0 indicates that frames are extracted until the end of the video. Default value: 0.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder number(Integer number) {
                this.number = number;
                return this;
            }

            /**
             * <p>The scaling mode. Valid values:</p>
             * <ul>
             * <li><p>stretch (default): stretches the image to fill the area.</p>
             * </li>
             * <li><p>crop: scales and crops the image.</p>
             * </li>
             * <li><p>fill: scales the image and retains black borders.</p>
             * </li>
             * <li><p>fit: scales the image without retaining black borders.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>crop</p>
             */
            public Builder scaleType(String scaleType) {
                this.scaleType = scaleType;
                return this;
            }

            /**
             * <p>The start time for extracting frames for the animated image, in seconds. Default value: 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder startTime(Double startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The OSS URL where the animated image is saved.</p>
             * <p>The URL format is oss://bucket/object, where bucket is the name of the OSS bucket that resides in the same region as the current project, and object is the full path of the file including the file name extension.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/animations</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            /**
             * <p>The width of the animated image. By default, the original width is retained. The meaning varies based on whether the value is an integer or a decimal:</p>
             * <ul>
             * <li>Integer: the pixel value, in pixels (px). Valid values: [1,4096].</li>
             * <li>Decimal: the ratio relative to the width of the output image resolution. Valid values: (0,1).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1280</p>
             */
            public Builder width(Double width) {
                this.width = width;
                return this;
            }

            public Animations build() {
                return new Animations(this);
            } 

        } 

    }
    /**
     * 
     * {@link TargetImage} extends {@link TeaModel}
     *
     * <p>TargetImage</p>
     */
    public static class Snapshots extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Format")
        @com.aliyun.core.annotation.Validation(required = true)
        private String format;

        @com.aliyun.core.annotation.NameInMap("Height")
        private Double height;

        @com.aliyun.core.annotation.NameInMap("Interval")
        private Double interval;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("Number")
        private Integer number;

        @com.aliyun.core.annotation.NameInMap("ScaleType")
        private String scaleType;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Double startTime;

        @com.aliyun.core.annotation.NameInMap("Threshold")
        private Integer threshold;

        @com.aliyun.core.annotation.NameInMap("URI")
        @com.aliyun.core.annotation.Validation(required = true)
        private String URI;

        @com.aliyun.core.annotation.NameInMap("Width")
        private Double width;

        private Snapshots(Builder builder) {
            this.format = builder.format;
            this.height = builder.height;
            this.interval = builder.interval;
            this.mode = builder.mode;
            this.number = builder.number;
            this.scaleType = builder.scaleType;
            this.startTime = builder.startTime;
            this.threshold = builder.threshold;
            this.URI = builder.URI;
            this.width = builder.width;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Snapshots create() {
            return builder().build();
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        /**
         * @return height
         */
        public Double getHeight() {
            return this.height;
        }

        /**
         * @return interval
         */
        public Double getInterval() {
            return this.interval;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return number
         */
        public Integer getNumber() {
            return this.number;
        }

        /**
         * @return scaleType
         */
        public String getScaleType() {
            return this.scaleType;
        }

        /**
         * @return startTime
         */
        public Double getStartTime() {
            return this.startTime;
        }

        /**
         * @return threshold
         */
        public Integer getThreshold() {
            return this.threshold;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        /**
         * @return width
         */
        public Double getWidth() {
            return this.width;
        }

        public static final class Builder {
            private String format; 
            private Double height; 
            private Double interval; 
            private String mode; 
            private Integer number; 
            private String scaleType; 
            private Double startTime; 
            private Integer threshold; 
            private String URI; 
            private Double width; 

            private Builder() {
            } 

            private Builder(Snapshots model) {
                this.format = model.format;
                this.height = model.height;
                this.interval = model.interval;
                this.mode = model.mode;
                this.number = model.number;
                this.scaleType = model.scaleType;
                this.startTime = model.startTime;
                this.threshold = model.threshold;
                this.URI = model.URI;
                this.width = model.width;
            } 

            /**
             * <p>The format of the snapshots. Valid values:</p>
             * <ul>
             * <li><p>jpg</p>
             * </li>
             * <li><p>png</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>jpg</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            /**
             * <p>The height of the image. By default, the height of the source video is retained. The meaning varies based on whether the value is an integer or a decimal:</p>
             * <ul>
             * <li><p>Integer: the pixel value, in pixels (px). Valid values: [1,4096].</p>
             * </li>
             * <li><p>Decimal: the ratio relative to the height of the output image resolution. Valid values: (0,1).</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>960</p>
             */
            public Builder height(Double height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The time interval for extracting video snapshots, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0.5</p>
             */
            public Builder interval(Double interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The snapshot extraction mode for sprite sub-images. Valid values:</p>
             * <ul>
             * <li>interval (default): the fixed time interval mode. The snapshot interval is determined by the Interval parameter.</li>
             * <li>keyframe: the keyframe mode. Only IDR frames in the source video are extracted. In this mode, the Interval parameter is invalid.</li>
             * <li>average: the average mode. Snapshots are extracted at uniform time intervals based on the Number parameter. In this mode, the Interval parameter is invalid.</li>
             * <li>dhash: the dhash mode. Based on the Number parameter, this mode extracts the top N frames whose content changes exceed the Threshold parameter on the basis of fixed time interval snapshot extraction.<blockquote>
             * <p>If the Number parameter is set to 0, all frames whose content changes exceed the Threshold parameter are extracted.</p>
             * </blockquote>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>interval</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The number of snapshots to extract. Default value: 0, which indicates that snapshots are extracted until the end of the video.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder number(Integer number) {
                this.number = number;
                return this;
            }

            /**
             * <p>The scaling mode. Valid values:</p>
             * <ul>
             * <li><p>stretch (default): stretches the image to fill the area.</p>
             * </li>
             * <li><p>crop: scales and crops the image.</p>
             * </li>
             * <li><p>fill: scales the image and retains black borders.</p>
             * </li>
             * <li><p>fit: scales the image without retaining black borders.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>crop</p>
             */
            public Builder scaleType(String scaleType) {
                this.scaleType = scaleType;
                return this;
            }

            /**
             * <p>The start time for extracting video snapshots, in seconds. Default value: 0, which indicates that the extraction starts from the beginning of the video.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder startTime(Double startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The snapshot extraction threshold. A larger value results in fewer extracted snapshots. Valid values: 0 to 100. Default value: 0.</p>
             * <blockquote>
             * <ul>
             * <li>This parameter is valid only when the dhash snapshot extraction mode is used.</li>
             * <li>The dhash mode is sensitive to the threshold. Set this parameter to 25 or less and adjust it based on the specific scenario.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder threshold(Integer threshold) {
                this.threshold = threshold;
                return this;
            }

            /**
             * <p>The OSS URL where the snapshots are saved.</p>
             * <p>The URL format is oss://bucket/object, where bucket is the name of the OSS bucket that resides in the same region as the current project, and object is the full path of the file including the file name extension.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/snapshots</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            /**
             * <p>The width of the image. By default, the width of the source video is retained. The meaning varies based on whether the value is an integer or a decimal:</p>
             * <ul>
             * <li><p>Integer: the pixel value, in pixels (px). Valid values: [1,4096].</p>
             * </li>
             * <li><p>Decimal: the ratio relative to the width of the output image resolution. Valid values: (0,1).</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1280</p>
             */
            public Builder width(Double width) {
                this.width = width;
                return this;
            }

            public Snapshots build() {
                return new Snapshots(this);
            } 

        } 

    }
    /**
     * 
     * {@link TargetImage} extends {@link TeaModel}
     *
     * <p>TargetImage</p>
     */
    public static class Sprites extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Format")
        @com.aliyun.core.annotation.Validation(required = true)
        private String format;

        @com.aliyun.core.annotation.NameInMap("Interval")
        private Double interval;

        @com.aliyun.core.annotation.NameInMap("Margin")
        private Integer margin;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("Number")
        private Integer number;

        @com.aliyun.core.annotation.NameInMap("Pad")
        private Integer pad;

        @com.aliyun.core.annotation.NameInMap("ScaleHeight")
        private Float scaleHeight;

        @com.aliyun.core.annotation.NameInMap("ScaleType")
        private String scaleType;

        @com.aliyun.core.annotation.NameInMap("ScaleWidth")
        private Float scaleWidth;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Double startTime;

        @com.aliyun.core.annotation.NameInMap("Threshold")
        private Integer threshold;

        @com.aliyun.core.annotation.NameInMap("TileHeight")
        private Integer tileHeight;

        @com.aliyun.core.annotation.NameInMap("TileWidth")
        private Integer tileWidth;

        @com.aliyun.core.annotation.NameInMap("URI")
        @com.aliyun.core.annotation.Validation(required = true)
        private String URI;

        private Sprites(Builder builder) {
            this.format = builder.format;
            this.interval = builder.interval;
            this.margin = builder.margin;
            this.mode = builder.mode;
            this.number = builder.number;
            this.pad = builder.pad;
            this.scaleHeight = builder.scaleHeight;
            this.scaleType = builder.scaleType;
            this.scaleWidth = builder.scaleWidth;
            this.startTime = builder.startTime;
            this.threshold = builder.threshold;
            this.tileHeight = builder.tileHeight;
            this.tileWidth = builder.tileWidth;
            this.URI = builder.URI;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sprites create() {
            return builder().build();
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        /**
         * @return interval
         */
        public Double getInterval() {
            return this.interval;
        }

        /**
         * @return margin
         */
        public Integer getMargin() {
            return this.margin;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return number
         */
        public Integer getNumber() {
            return this.number;
        }

        /**
         * @return pad
         */
        public Integer getPad() {
            return this.pad;
        }

        /**
         * @return scaleHeight
         */
        public Float getScaleHeight() {
            return this.scaleHeight;
        }

        /**
         * @return scaleType
         */
        public String getScaleType() {
            return this.scaleType;
        }

        /**
         * @return scaleWidth
         */
        public Float getScaleWidth() {
            return this.scaleWidth;
        }

        /**
         * @return startTime
         */
        public Double getStartTime() {
            return this.startTime;
        }

        /**
         * @return threshold
         */
        public Integer getThreshold() {
            return this.threshold;
        }

        /**
         * @return tileHeight
         */
        public Integer getTileHeight() {
            return this.tileHeight;
        }

        /**
         * @return tileWidth
         */
        public Integer getTileWidth() {
            return this.tileWidth;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        public static final class Builder {
            private String format; 
            private Double interval; 
            private Integer margin; 
            private String mode; 
            private Integer number; 
            private Integer pad; 
            private Float scaleHeight; 
            private String scaleType; 
            private Float scaleWidth; 
            private Double startTime; 
            private Integer threshold; 
            private Integer tileHeight; 
            private Integer tileWidth; 
            private String URI; 

            private Builder() {
            } 

            private Builder(Sprites model) {
                this.format = model.format;
                this.interval = model.interval;
                this.margin = model.margin;
                this.mode = model.mode;
                this.number = model.number;
                this.pad = model.pad;
                this.scaleHeight = model.scaleHeight;
                this.scaleType = model.scaleType;
                this.scaleWidth = model.scaleWidth;
                this.startTime = model.startTime;
                this.threshold = model.threshold;
                this.tileHeight = model.tileHeight;
                this.tileWidth = model.tileWidth;
                this.URI = model.URI;
            } 

            /**
             * <p>The format of the sprite. Valid values:</p>
             * <ul>
             * <li><p>jpg</p>
             * </li>
             * <li><p>png</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>jpg</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            /**
             * <p>The time interval for extracting video snapshots, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder interval(Double interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The margin between the sub-images and the edge of the sprite. Default value: 2.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder margin(Integer margin) {
                this.margin = margin;
                return this;
            }

            /**
             * <p>The snapshot extraction mode for sprite sub-images. Valid values:</p>
             * <ul>
             * <li>interval (default): the fixed time interval mode. The snapshot interval is determined by the Interval parameter.</li>
             * <li>keyframe: the keyframe mode. Only IDR frames in the source video are extracted. In this mode, the Interval parameter is invalid.</li>
             * <li>average: the average mode. Snapshots are extracted at uniform time intervals based on the Number parameter. In this mode, the Interval parameter is invalid.</li>
             * <li>dhash: the dhash mode. Based on the Number parameter, this mode extracts the top N frames whose content changes exceed the Threshold parameter on the basis of fixed time interval snapshot extraction.<blockquote>
             * <p>If the Number parameter is set to 0, all frames whose content changes exceed the Threshold parameter are extracted.</p>
             * </blockquote>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>interval</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The number of sub-images. Default value: 0, which indicates that snapshots are extracted until the end of the video.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder number(Integer number) {
                this.number = number;
                return this;
            }

            /**
             * <p>The spacing between sub-images. Default value: 2.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder pad(Integer pad) {
                this.pad = pad;
                return this;
            }

            /**
             * <p>The height of a single image. Default value: 1. The meaning varies based on whether the value is an integer or a decimal:</p>
             * <ul>
             * <li><p>Integer: the pixel value, in pixels (px). Valid values: (1,4096).</p>
             * </li>
             * <li><p>Decimal: the ratio relative to the height of the output video resolution. Valid values: (0,1].</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>960</p>
             */
            public Builder scaleHeight(Float scaleHeight) {
                this.scaleHeight = scaleHeight;
                return this;
            }

            /**
             * <p>The scaling mode. Valid values:</p>
             * <ul>
             * <li><p>stretch (default): stretches the image to fill the area.</p>
             * </li>
             * <li><p>crop: scales and crops the image.</p>
             * </li>
             * <li><p>fill: scales the image and retains black borders.</p>
             * </li>
             * <li><p>fit: scales the image without retaining black borders.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>crop</p>
             */
            public Builder scaleType(String scaleType) {
                this.scaleType = scaleType;
                return this;
            }

            /**
             * <p>The width of a single image. Default value: 1. The meaning varies based on whether the value is an integer or a decimal:</p>
             * <ul>
             * <li><p>Integer: the pixel value, in pixels (px). Valid values: (1,4096).</p>
             * </li>
             * <li><p>Decimal: the ratio relative to the width of the output video resolution. Valid values: (0,1].</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1280</p>
             */
            public Builder scaleWidth(Float scaleWidth) {
                this.scaleWidth = scaleWidth;
                return this;
            }

            /**
             * <p>The start time for extracting video snapshots, in seconds. Default value: 0, which indicates that the extraction starts from the beginning of the video.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder startTime(Double startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The snapshot extraction threshold. A larger value results in fewer extracted snapshots. Valid values: 0 to 100. Default value: 0.</p>
             * <blockquote>
             * <ul>
             * <li>This parameter is valid only when the dhash snapshot extraction mode is used.</li>
             * <li>The dhash mode is sensitive to the threshold. Set this parameter to 25 or less and adjust it based on the specific scenario.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder threshold(Integer threshold) {
                this.threshold = threshold;
                return this;
            }

            /**
             * <p>The number of images contained in each column. Default value: 6.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder tileHeight(Integer tileHeight) {
                this.tileHeight = tileHeight;
                return this;
            }

            /**
             * <p>The number of images contained in each row. Default value: 6.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder tileWidth(Integer tileWidth) {
                this.tileWidth = tileWidth;
                return this;
            }

            /**
             * <p>The OSS URL where the sprite is saved.</p>
             * <p>The URL format is oss://bucket/object, where bucket is the name of the OSS bucket that resides in the same region as the current project, and object is the full path of the file including the file name extension.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/sprites</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            public Sprites build() {
                return new Sprites(this);
            } 

        } 

    }
}
