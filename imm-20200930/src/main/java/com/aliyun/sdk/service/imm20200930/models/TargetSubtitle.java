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
 * {@link TargetSubtitle} extends {@link TeaModel}
 *
 * <p>TargetSubtitle</p>
 */
public class TargetSubtitle extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DisableSubtitle")
    private Boolean disableSubtitle;

    @com.aliyun.core.annotation.NameInMap("ExtractSubtitle")
    private ExtractSubtitle extractSubtitle;

    @com.aliyun.core.annotation.NameInMap("Stream")
    private java.util.List<Integer> stream;

    private TargetSubtitle(Builder builder) {
        this.disableSubtitle = builder.disableSubtitle;
        this.extractSubtitle = builder.extractSubtitle;
        this.stream = builder.stream;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TargetSubtitle create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return disableSubtitle
     */
    public Boolean getDisableSubtitle() {
        return this.disableSubtitle;
    }

    /**
     * @return extractSubtitle
     */
    public ExtractSubtitle getExtractSubtitle() {
        return this.extractSubtitle;
    }

    /**
     * @return stream
     */
    public java.util.List<Integer> getStream() {
        return this.stream;
    }

    public static final class Builder {
        private Boolean disableSubtitle; 
        private ExtractSubtitle extractSubtitle; 
        private java.util.List<Integer> stream; 

        private Builder() {
        } 

        private Builder(TargetSubtitle model) {
            this.disableSubtitle = model.disableSubtitle;
            this.extractSubtitle = model.extractSubtitle;
            this.stream = model.stream;
        } 

        /**
         * <p>Specifies whether to disable subtitle processing. Valid values:</p>
         * <ul>
         * <li>true: Disables subtitle processing. Subtitles will not be included in the output file.</li>
         * <li>false: Does not disable subtitle processing. Default value.</li>
         * </ul>
         * <blockquote>
         * <p>When the API operation is GenerateVideoPlaylist and subtitles are generated, this field is required and must be set to false.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder disableSubtitle(Boolean disableSubtitle) {
            this.disableSubtitle = disableSubtitle;
            return this;
        }

        /**
         * <p>The subtitle extraction configuration.</p>
         * <blockquote>
         * <p>When the API operation is GenerateVideoPlaylist, this field is not supported.</p>
         * </blockquote>
         */
        public Builder extractSubtitle(ExtractSubtitle extractSubtitle) {
            this.extractSubtitle = extractSubtitle;
            return this;
        }

        /**
         * <p>The list of subtitle stream index numbers in the source file to be processed. An empty value (default) or an index number greater than 100 indicates that all subtitle streams are processed.</p>
         * <ul>
         * <li>Example: <code>[0,1]</code> processes the subtitle streams with index numbers 0 and 1; <code>[1]</code> processes the subtitle stream with index number 1; <code>[101]</code> processes all subtitle streams.</li>
         * </ul>
         * <blockquote>
         * <p>Only subtitle streams with existing index numbers are processed. If a subtitle stream corresponding to an index number does not exist, the index number is ignored.</p>
         * </blockquote>
         */
        public Builder stream(java.util.List<Integer> stream) {
            this.stream = stream;
            return this;
        }

        public TargetSubtitle build() {
            return new TargetSubtitle(this);
        } 

    } 

    /**
     * 
     * {@link TargetSubtitle} extends {@link TeaModel}
     *
     * <p>TargetSubtitle</p>
     */
    public static class ExtractSubtitle extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Format")
        private String format;

        @com.aliyun.core.annotation.NameInMap("URI")
        private String URI;

        private ExtractSubtitle(Builder builder) {
            this.format = builder.format;
            this.URI = builder.URI;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExtractSubtitle create() {
            return builder().build();
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        public static final class Builder {
            private String format; 
            private String URI; 

            private Builder() {
            } 

            private Builder(ExtractSubtitle model) {
                this.format = model.format;
                this.URI = model.URI;
            } 

            /**
             * <p>The output format for subtitle extraction. Valid values:</p>
             * <ul>
             * <li>ass</li>
             * <li>srt</li>
             * <li>webvtt</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>webvtt</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            /**
             * <p>The OSS URL prefix for saving extracted subtitles.
             * The URL format is oss://bucket/object, where bucket is the name of the OSS bucket that resides in the same region as the current project, and object is the full path of the file including the file name extension.</p>
             * <ul>
             * <li>Example: If the URI is oss://examplebucket/outputSubtitle, multiple OSS files with URLs in the format of oss://examplebucket/outputSubtitle_${index}.${ext} are generated, where ${ext} is the file name extension of the subtitle file, and ${index} is the 0-based sequence number of the generated subtitle file corresponding to the subtitle stream of the source video.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/extractsubtitle</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            public ExtractSubtitle build() {
                return new ExtractSubtitle(this);
            } 

        } 

    }
}
