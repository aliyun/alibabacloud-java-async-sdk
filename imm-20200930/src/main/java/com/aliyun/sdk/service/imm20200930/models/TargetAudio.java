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
 * {@link TargetAudio} extends {@link TeaModel}
 *
 * <p>TargetAudio</p>
 */
public class TargetAudio extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DisableAudio")
    private Boolean disableAudio;

    @com.aliyun.core.annotation.NameInMap("FilterAudio")
    private FilterAudio filterAudio;

    @com.aliyun.core.annotation.NameInMap("Stream")
    private java.util.List<Long> stream;

    @com.aliyun.core.annotation.NameInMap("TranscodeAudio")
    private TranscodeAudio transcodeAudio;

    private TargetAudio(Builder builder) {
        this.disableAudio = builder.disableAudio;
        this.filterAudio = builder.filterAudio;
        this.stream = builder.stream;
        this.transcodeAudio = builder.transcodeAudio;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TargetAudio create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return disableAudio
     */
    public Boolean getDisableAudio() {
        return this.disableAudio;
    }

    /**
     * @return filterAudio
     */
    public FilterAudio getFilterAudio() {
        return this.filterAudio;
    }

    /**
     * @return stream
     */
    public java.util.List<Long> getStream() {
        return this.stream;
    }

    /**
     * @return transcodeAudio
     */
    public TranscodeAudio getTranscodeAudio() {
        return this.transcodeAudio;
    }

    public static final class Builder {
        private Boolean disableAudio; 
        private FilterAudio filterAudio; 
        private java.util.List<Long> stream; 
        private TranscodeAudio transcodeAudio; 

        private Builder() {
        } 

        private Builder(TargetAudio model) {
            this.disableAudio = model.disableAudio;
            this.filterAudio = model.filterAudio;
            this.stream = model.stream;
            this.transcodeAudio = model.transcodeAudio;
        } 

        /**
         * <p>Specifies whether to disable audio processing. Valid values:</p>
         * <ul>
         * <li>true: Disables audio processing. The output file does not contain an audio stream.</li>
         * <li>false: Does not disable audio processing.
         * Default value: false.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder disableAudio(Boolean disableAudio) {
            this.disableAudio = disableAudio;
            return this;
        }

        /**
         * <p>The audio processing parameters. This parameter is invalid when the <strong>TranscodeAudio</strong> parameter is empty or <strong>TranscodeAudio.Codec</strong> is set to copy.</p>
         * <blockquote>
         * <p>This parameter is not supported when the API is GenerateVideoPlaylist.</p>
         * </blockquote>
         */
        public Builder filterAudio(FilterAudio filterAudio) {
            this.filterAudio = filterAudio;
            return this;
        }

        /**
         * <p>The list of audio stream index numbers in the source file to be processed. An empty value indicates that the audio stream with the smallest index number (the first audio stream) is processed. This is the default value. An index number greater than 100 indicates that all audio streams are processed.</p>
         * <ul>
         * <li>Example: <code>[0,1]</code> processes the audio streams with index numbers 0 and 1. <code>[1]</code> processes the audio stream with index number 1. <code>[101]</code> processes all audio streams.</li>
         * </ul>
         * <blockquote>
         * <p>Only audio streams with existing index numbers are processed. If the audio stream corresponding to an index number does not exist, the index number is ignored.</p>
         * </blockquote>
         */
        public Builder stream(java.util.List<Long> stream) {
            this.stream = stream;
            return this;
        }

        /**
         * <p>The audio transcoding parameters. An empty value indicates that audio processing is disabled and the output file does not contain an audio stream.</p>
         * <blockquote>
         * <p>Do not disable audio processing by setting this parameter to an empty value.</p>
         * </blockquote>
         */
        public Builder transcodeAudio(TranscodeAudio transcodeAudio) {
            this.transcodeAudio = transcodeAudio;
            return this;
        }

        public TargetAudio build() {
            return new TargetAudio(this);
        } 

    } 

    /**
     * 
     * {@link TargetAudio} extends {@link TeaModel}
     *
     * <p>TargetAudio</p>
     */
    public static class FilterAudio extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Mixing")
        private Boolean mixing;

        private FilterAudio(Builder builder) {
            this.mixing = builder.mixing;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FilterAudio create() {
            return builder().build();
        }

        /**
         * @return mixing
         */
        public Boolean getMixing() {
            return this.mixing;
        }

        public static final class Builder {
            private Boolean mixing; 

            private Builder() {
            } 

            private Builder(FilterAudio model) {
                this.mixing = model.mixing;
            } 

            /**
             * <p>Specifies whether to mix all audio tracks into a single track. Valid values:</p>
             * <ul>
             * <li><p>false: No.</p>
             * </li>
             * <li><p>true: Yes.
             * Default value: false.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder mixing(Boolean mixing) {
                this.mixing = mixing;
                return this;
            }

            public FilterAudio build() {
                return new FilterAudio(this);
            } 

        } 

    }
    /**
     * 
     * {@link TargetAudio} extends {@link TeaModel}
     *
     * <p>TargetAudio</p>
     */
    public static class TranscodeAudio extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bitrate")
        private Integer bitrate;

        @com.aliyun.core.annotation.NameInMap("BitrateOption")
        private String bitrateOption;

        @com.aliyun.core.annotation.NameInMap("BitsPerSample")
        private Integer bitsPerSample;

        @com.aliyun.core.annotation.NameInMap("Channel")
        private Integer channel;

        @com.aliyun.core.annotation.NameInMap("Codec")
        private String codec;

        @com.aliyun.core.annotation.NameInMap("Quality")
        private Integer quality;

        @com.aliyun.core.annotation.NameInMap("SampleRate")
        private Integer sampleRate;

        @com.aliyun.core.annotation.NameInMap("SampleRateOption")
        private String sampleRateOption;

        private TranscodeAudio(Builder builder) {
            this.bitrate = builder.bitrate;
            this.bitrateOption = builder.bitrateOption;
            this.bitsPerSample = builder.bitsPerSample;
            this.channel = builder.channel;
            this.codec = builder.codec;
            this.quality = builder.quality;
            this.sampleRate = builder.sampleRate;
            this.sampleRateOption = builder.sampleRateOption;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TranscodeAudio create() {
            return builder().build();
        }

        /**
         * @return bitrate
         */
        public Integer getBitrate() {
            return this.bitrate;
        }

        /**
         * @return bitrateOption
         */
        public String getBitrateOption() {
            return this.bitrateOption;
        }

        /**
         * @return bitsPerSample
         */
        public Integer getBitsPerSample() {
            return this.bitsPerSample;
        }

        /**
         * @return channel
         */
        public Integer getChannel() {
            return this.channel;
        }

        /**
         * @return codec
         */
        public String getCodec() {
            return this.codec;
        }

        /**
         * @return quality
         */
        public Integer getQuality() {
            return this.quality;
        }

        /**
         * @return sampleRate
         */
        public Integer getSampleRate() {
            return this.sampleRate;
        }

        /**
         * @return sampleRateOption
         */
        public String getSampleRateOption() {
            return this.sampleRateOption;
        }

        public static final class Builder {
            private Integer bitrate; 
            private String bitrateOption; 
            private Integer bitsPerSample; 
            private Integer channel; 
            private String codec; 
            private Integer quality; 
            private Integer sampleRate; 
            private String sampleRateOption; 

            private Builder() {
            } 

            private Builder(TranscodeAudio model) {
                this.bitrate = model.bitrate;
                this.bitrateOption = model.bitrateOption;
                this.bitsPerSample = model.bitsPerSample;
                this.channel = model.channel;
                this.codec = model.codec;
                this.quality = model.quality;
                this.sampleRate = model.sampleRate;
                this.sampleRateOption = model.sampleRateOption;
            } 

            /**
             * <p>The audio bitrate. This parameter is mutually exclusive with the <strong>Quality</strong> parameter. Unit: bits per second (bps). Valid values: 1000 to 10000000.</p>
             * 
             * <strong>example:</strong>
             * <p>64000</p>
             */
            public Builder bitrate(Integer bitrate) {
                this.bitrate = bitrate;
                return this;
            }

            /**
             * <p>The audio bitrate option. Valid values:</p>
             * <ul>
             * <li>fixed: Always uses the specified target audio bitrate.</li>
             * <li>adaptive: Uses the source audio bitrate if it is lower than the specified target audio bitrate.</li>
             * <li>fall: Returns a failure if the source audio bitrate is lower than the specified target audio bitrate.</li>
             * </ul>
             * <p>Default value:</p>
             * <ul>
             * <li>When the API is CreateMediaConvert, the default value is fixed.</li>
             * <li>When the API is GenerateVideoPlaylist, the default value is adaptive.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter must be set together with the <strong>Bitrate</strong> parameter.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>fixed</p>
             */
            public Builder bitrateOption(String bitrateOption) {
                this.bitrateOption = bitrateOption;
                return this;
            }

            /**
             * <p>The audio sampling bit depth. Valid values: 16 and 24.</p>
             * <blockquote>
             * <p>Notice: This parameter is valid only when <strong>Codec</strong> is set to flac.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>16</p>
             */
            public Builder bitsPerSample(Integer bitsPerSample) {
                this.bitsPerSample = bitsPerSample;
                return this;
            }

            /**
             * <p>The number of audio channels. By default, the number of channels in the source audio is retained. Valid values: 1 to 8.</p>
             * <blockquote>
             * <p>The number of supported channels varies by format. mp3 supports only mono and stereo. ac3 supports up to 6 channels (5.1). amr supports only mono.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder channel(Integer channel) {
                this.channel = channel;
                return this;
            }

            /**
             * <p>The audio encoding format. Valid values:</p>
             * <ul>
             * <li>When the API is CreateMediaConvert: copy (default), mp3, vorbis, aac, flac, ac3, opus, and amr.</li>
             * <li>When the API is GenerateVideoPlaylist: aac (default).</li>
             * </ul>
             * <blockquote>
             * <p>When this parameter is set to copy, the audio streams to be processed are directly copied to the output file. In this case, the other parameters under <strong>TranscodeAudio</strong> are invalid. The copy value cannot be used for audio concatenation and is typically used in remuxing scenarios.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>aac</p>
             */
            public Builder codec(String codec) {
                this.codec = codec;
                return this;
            }

            /**
             * <p>The audio quality. This parameter is mutually exclusive with the <strong>Bitrate</strong> parameter. Valid values: 0 to 100. A larger value indicates higher quality.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder quality(Integer quality) {
                this.quality = quality;
                return this;
            }

            /**
             * <p>The audio sampling rate. Unit: Hz. By default, the sampling rate of the source audio is retained. Valid values: 8000, 12025, 12000, 16000, 22050, 24000, 32000, 44100, 48000, 64000, 88200, and 96000.</p>
             * <blockquote>
             * <p>The supported sampling rates vary by format. mp3 supports only 48 kHz and below. opus supports 8 kHz, 12 kHz, 16 kHz, 24 kHz, and 48 kHz. ac3 supports 32 kHz, 44.1 kHz, and 48 kHz. amr supports only 8 kHz and 16 kHz.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>12050</p>
             */
            public Builder sampleRate(Integer sampleRate) {
                this.sampleRate = sampleRate;
                return this;
            }

            /**
             * <p>The audio sampling rate option. Valid values:</p>
             * <ul>
             * <li>fixed: Always uses the specified target audio sampling rate.</li>
             * <li>adaptive: Uses the source audio sampling rate if it is lower than the specified target audio sampling rate.</li>
             * <li>fall: Returns a failure if the source audio sampling rate is lower than the specified target audio sampling rate.</li>
             * </ul>
             * <p>Default value:</p>
             * <ul>
             * <li>When the API is CreateMediaConvert, the default value is fixed.</li>
             * <li>When the API is GenerateVideoPlaylist, the default value is adaptive.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter must be set together with the <strong>SampleRate</strong> parameter.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>fixed</p>
             */
            public Builder sampleRateOption(String sampleRateOption) {
                this.sampleRateOption = sampleRateOption;
                return this;
            }

            public TranscodeAudio build() {
                return new TranscodeAudio(this);
            } 

        } 

    }
}
