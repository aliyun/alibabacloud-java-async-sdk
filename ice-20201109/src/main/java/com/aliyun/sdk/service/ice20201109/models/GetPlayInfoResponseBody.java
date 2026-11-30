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
 * {@link GetPlayInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetPlayInfoResponseBody</p>
 */
public class GetPlayInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MediaBase")
    private MediaBase mediaBase;

    @com.aliyun.core.annotation.NameInMap("PlayInfoList")
    private java.util.List<PlayInfoList> playInfoList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetPlayInfoResponseBody(Builder builder) {
        this.mediaBase = builder.mediaBase;
        this.playInfoList = builder.playInfoList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPlayInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mediaBase
     */
    public MediaBase getMediaBase() {
        return this.mediaBase;
    }

    /**
     * @return playInfoList
     */
    public java.util.List<PlayInfoList> getPlayInfoList() {
        return this.playInfoList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private MediaBase mediaBase; 
        private java.util.List<PlayInfoList> playInfoList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetPlayInfoResponseBody model) {
            this.mediaBase = model.mediaBase;
            this.playInfoList = model.playInfoList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The media asset information.</p>
         */
        public Builder mediaBase(MediaBase mediaBase) {
            this.mediaBase = mediaBase;
            return this;
        }

        /**
         * <p>The playback information (stream information) of the audio or video.</p>
         */
        public Builder playInfoList(java.util.List<PlayInfoList> playInfoList) {
            this.playInfoList = playInfoList;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetPlayInfoResponseBody build() {
            return new GetPlayInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetPlayInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetPlayInfoResponseBody</p>
     */
    public static class MediaBase extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CateId")
        private Long cateId;

        @com.aliyun.core.annotation.NameInMap("CoverURL")
        private String coverURL;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("MediaTags")
        private String mediaTags;

        @com.aliyun.core.annotation.NameInMap("MediaType")
        private String mediaType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private MediaBase(Builder builder) {
            this.cateId = builder.cateId;
            this.coverURL = builder.coverURL;
            this.creationTime = builder.creationTime;
            this.description = builder.description;
            this.mediaId = builder.mediaId;
            this.mediaTags = builder.mediaTags;
            this.mediaType = builder.mediaType;
            this.status = builder.status;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MediaBase create() {
            return builder().build();
        }

        /**
         * @return cateId
         */
        public Long getCateId() {
            return this.cateId;
        }

        /**
         * @return coverURL
         */
        public String getCoverURL() {
            return this.coverURL;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return mediaTags
         */
        public String getMediaTags() {
            return this.mediaTags;
        }

        /**
         * @return mediaType
         */
        public String getMediaType() {
            return this.mediaType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private Long cateId; 
            private String coverURL; 
            private String creationTime; 
            private String description; 
            private String mediaId; 
            private String mediaTags; 
            private String mediaType; 
            private String status; 
            private String title; 

            private Builder() {
            } 

            private Builder(MediaBase model) {
                this.cateId = model.cateId;
                this.coverURL = model.coverURL;
                this.creationTime = model.creationTime;
                this.description = model.description;
                this.mediaId = model.mediaId;
                this.mediaTags = model.mediaTags;
                this.mediaType = model.mediaType;
                this.status = model.status;
                this.title = model.title;
            } 

            /**
             * <p>The category ID. You can obtain the category ID by using one of the following methods:</p>
             * <ul>
             * <li>Log on to the <a href="https://ims.console.aliyun.com">IMS console</a> and choose <strong>Media Assets</strong> &gt; <strong>Categories</strong> to view the category ID.</li>
             * <li>Call the API operation for creating a category. The category ID is the value of the CateId response parameter.</li>
             * <li>Call the API operation for querying a category. The category ID is the value of the CateId response parameter.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>4220</p>
             */
            public Builder cateId(Long cateId) {
                this.cateId = cateId;
                return this;
            }

            /**
             * <p>The URL of the cover image.</p>
             * 
             * <strong>example:</strong>
             * <p>https://***.oss-cn-shanghai.aliyuncs.com/cover/281c64d6-b5fb-4c57-97cd-84da56a8b151_large_cover_url.jpg</p>
             */
            public Builder coverURL(String coverURL) {
                this.coverURL = coverURL;
                return this;
            }

            /**
             * <p>The creation time. The time is in the ISO 8601 format and includes the time zone offset.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-09-22T10:07:31+08:00</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The content description.</p>
             * 
             * <strong>example:</strong>
             * <p>desc</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The media ID.</p>
             * 
             * <strong>example:</strong>
             * <p>2eea77a61c7b4ddd95bec34a6f65b***</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The tags.</p>
             * <ul>
             * <li><p>A maximum of 16 tags are supported.</p>
             * </li>
             * <li><p>Separate multiple tags with commas.</p>
             * </li>
             * <li><p>Each tag cannot exceed 32 bytes in size.</p>
             * </li>
             * <li><p>The tags are encoded in UTF-8.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>test,ccc</p>
             */
            public Builder mediaTags(String mediaTags) {
                this.mediaTags = mediaTags;
                return this;
            }

            /**
             * <p>The media file type. Valid values:</p>
             * <p>video: Video.
             * audio: Audio only.</p>
             * 
             * <strong>example:</strong>
             * <p>video</p>
             */
            public Builder mediaType(String mediaType) {
                this.mediaType = mediaType;
                return this;
            }

            /**
             * <p>The resource status. Valid values:</p>
             * <ul>
             * <li><p>Init: The initial state. The source file is not ready.</p>
             * </li>
             * <li><p>Preparing: The source file is being prepared, such as being uploaded or edited and produced.</p>
             * </li>
             * <li><p>PrepareFail: The preparation of the source file failed, such as a failure to obtain the source file information.</p>
             * </li>
             * <li><p>Normal: The normal state. The source file is ready.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The title.</p>
             * 
             * <strong>example:</strong>
             * <p>testTitle</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public MediaBase build() {
                return new MediaBase(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetPlayInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetPlayInfoResponseBody</p>
     */
    public static class PlayInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BitDepth")
        private Integer bitDepth;

        @com.aliyun.core.annotation.NameInMap("Bitrate")
        private String bitrate;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("Definition")
        private String definition;

        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("Encrypt")
        private Long encrypt;

        @com.aliyun.core.annotation.NameInMap("EncryptType")
        private String encryptType;

        @com.aliyun.core.annotation.NameInMap("FileURL")
        private String fileURL;

        @com.aliyun.core.annotation.NameInMap("Format")
        private String format;

        @com.aliyun.core.annotation.NameInMap("Fps")
        private String fps;

        @com.aliyun.core.annotation.NameInMap("HDRType")
        private String HDRType;

        @com.aliyun.core.annotation.NameInMap("Height")
        private Long height;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("ModificationTime")
        private String modificationTime;

        @com.aliyun.core.annotation.NameInMap("NarrowBandType")
        private String narrowBandType;

        @com.aliyun.core.annotation.NameInMap("PlayURL")
        private String playURL;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("StreamTags")
        private String streamTags;

        @com.aliyun.core.annotation.NameInMap("StreamType")
        private String streamType;

        @com.aliyun.core.annotation.NameInMap("TransTemplateType")
        private String transTemplateType;

        @com.aliyun.core.annotation.NameInMap("WatermarkId")
        private String watermarkId;

        @com.aliyun.core.annotation.NameInMap("Width")
        private Long width;

        private PlayInfoList(Builder builder) {
            this.bitDepth = builder.bitDepth;
            this.bitrate = builder.bitrate;
            this.creationTime = builder.creationTime;
            this.definition = builder.definition;
            this.duration = builder.duration;
            this.encrypt = builder.encrypt;
            this.encryptType = builder.encryptType;
            this.fileURL = builder.fileURL;
            this.format = builder.format;
            this.fps = builder.fps;
            this.HDRType = builder.HDRType;
            this.height = builder.height;
            this.jobId = builder.jobId;
            this.modificationTime = builder.modificationTime;
            this.narrowBandType = builder.narrowBandType;
            this.playURL = builder.playURL;
            this.size = builder.size;
            this.status = builder.status;
            this.streamTags = builder.streamTags;
            this.streamType = builder.streamType;
            this.transTemplateType = builder.transTemplateType;
            this.watermarkId = builder.watermarkId;
            this.width = builder.width;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PlayInfoList create() {
            return builder().build();
        }

        /**
         * @return bitDepth
         */
        public Integer getBitDepth() {
            return this.bitDepth;
        }

        /**
         * @return bitrate
         */
        public String getBitrate() {
            return this.bitrate;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return definition
         */
        public String getDefinition() {
            return this.definition;
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return encrypt
         */
        public Long getEncrypt() {
            return this.encrypt;
        }

        /**
         * @return encryptType
         */
        public String getEncryptType() {
            return this.encryptType;
        }

        /**
         * @return fileURL
         */
        public String getFileURL() {
            return this.fileURL;
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        /**
         * @return fps
         */
        public String getFps() {
            return this.fps;
        }

        /**
         * @return HDRType
         */
        public String getHDRType() {
            return this.HDRType;
        }

        /**
         * @return height
         */
        public Long getHeight() {
            return this.height;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return modificationTime
         */
        public String getModificationTime() {
            return this.modificationTime;
        }

        /**
         * @return narrowBandType
         */
        public String getNarrowBandType() {
            return this.narrowBandType;
        }

        /**
         * @return playURL
         */
        public String getPlayURL() {
            return this.playURL;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return streamTags
         */
        public String getStreamTags() {
            return this.streamTags;
        }

        /**
         * @return streamType
         */
        public String getStreamType() {
            return this.streamType;
        }

        /**
         * @return transTemplateType
         */
        public String getTransTemplateType() {
            return this.transTemplateType;
        }

        /**
         * @return watermarkId
         */
        public String getWatermarkId() {
            return this.watermarkId;
        }

        /**
         * @return width
         */
        public Long getWidth() {
            return this.width;
        }

        public static final class Builder {
            private Integer bitDepth; 
            private String bitrate; 
            private String creationTime; 
            private String definition; 
            private String duration; 
            private Long encrypt; 
            private String encryptType; 
            private String fileURL; 
            private String format; 
            private String fps; 
            private String HDRType; 
            private Long height; 
            private String jobId; 
            private String modificationTime; 
            private String narrowBandType; 
            private String playURL; 
            private Long size; 
            private String status; 
            private String streamTags; 
            private String streamType; 
            private String transTemplateType; 
            private String watermarkId; 
            private Long width; 

            private Builder() {
            } 

            private Builder(PlayInfoList model) {
                this.bitDepth = model.bitDepth;
                this.bitrate = model.bitrate;
                this.creationTime = model.creationTime;
                this.definition = model.definition;
                this.duration = model.duration;
                this.encrypt = model.encrypt;
                this.encryptType = model.encryptType;
                this.fileURL = model.fileURL;
                this.format = model.format;
                this.fps = model.fps;
                this.HDRType = model.HDRType;
                this.height = model.height;
                this.jobId = model.jobId;
                this.modificationTime = model.modificationTime;
                this.narrowBandType = model.narrowBandType;
                this.playURL = model.playURL;
                this.size = model.size;
                this.status = model.status;
                this.streamTags = model.streamTags;
                this.streamType = model.streamType;
                this.transTemplateType = model.transTemplateType;
                this.watermarkId = model.watermarkId;
                this.width = model.width;
            } 

            /**
             * <p>The color bit depth.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder bitDepth(Integer bitDepth) {
                this.bitDepth = bitDepth;
                return this;
            }

            /**
             * <p>The bitrate of the media stream. Unit: Kbps.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder bitrate(String bitrate) {
                this.bitrate = bitrate;
                return this;
            }

            /**
             * <p>The creation time. The time is in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-05-10T02:28:49Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The definition of the video stream. Valid values:</p>
             * <ul>
             * <li><strong>FD</strong>: Smooth.</li>
             * <li><strong>LD</strong>: Standard definition.</li>
             * <li><strong>SD</strong>: High definition.</li>
             * <li><strong>HD</strong>: Ultra high definition.</li>
             * <li><strong>OD</strong>: Original definition.</li>
             * <li><strong>2K</strong>: 2K.</li>
             * <li><strong>4K</strong>: 4K.</li>
             * <li><strong>SQ</strong>: Standard audio quality.</li>
             * <li><strong>HQ</strong>: High audio quality.</li>
             * <li><strong>AUTO</strong>: Adaptive bitrate.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>HD</p>
             */
            public Builder definition(String definition) {
                this.definition = definition;
                return this;
            }

            /**
             * <p>The duration of the media stream. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>9.0464</p>
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>Specifies whether the media stream is encrypted. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: No.</li>
             * <li><strong>1</strong>: Yes.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder encrypt(Long encrypt) {
                this.encrypt = encrypt;
                return this;
            }

            /**
             * <p>The encryption type of the media stream. Valid values:</p>
             * <ul>
             * <li><strong>AliyunVoDEncryption</strong>: Alibaba Cloud video encryption.</li>
             * <li><strong>HLSEncryption</strong>: HLS standard encryption.</li>
             * </ul>
             * <blockquote>
             * <p>If the encryption type is <strong>AliyunVoDEncryption</strong>, the media stream can be played only by using the ApsaraVideo Player SDK.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>AliyunVoDEncryption</p>
             */
            public Builder encryptType(String encryptType) {
                this.encryptType = encryptType;
                return this;
            }

            /**
             * <p>The OSS URL of the file.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://outin-***.oss-cn-shanghai.aliyuncs.com/sv/43a68ee9-181809b6aba/43a68ee9-181809b6aba.mpeg">http://outin-***.oss-cn-shanghai.aliyuncs.com/sv/43a68ee9-181809b6aba/43a68ee9-181809b6aba.mpeg</a></p>
             */
            public Builder fileURL(String fileURL) {
                this.fileURL = fileURL;
                return this;
            }

            /**
             * <p>The format of the media stream.</p>
             * <ul>
             * <li>If the media file is a video, valid values are <strong>mp4</strong> and <strong>m3u8</strong>.</li>
             * <li>If the media file is an audio file, the value is <strong>mp3</strong>.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>mp4</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            /**
             * <p>The frame rate of the media stream. Unit: frames per second.</p>
             * 
             * <strong>example:</strong>
             * <p>25</p>
             */
            public Builder fps(String fps) {
                this.fps = fps;
                return this;
            }

            /**
             * <p>The HDR type of the media stream. Valid values:</p>
             * <ul>
             * <li>HDR</li>
             * <li>HDR10</li>
             * <li>HLG</li>
             * <li>DolbyVision</li>
             * <li>HDRVivid</li>
             * <li>SDR+</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>HDR</p>
             */
            public Builder HDRType(String HDRType) {
                this.HDRType = HDRType;
                return this;
            }

            /**
             * <p>The height of the media stream. Unit: px.</p>
             * 
             * <strong>example:</strong>
             * <p>1080</p>
             */
            public Builder height(Long height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The job ID.</p>
             * 
             * <strong>example:</strong>
             * <p>36c9d38e70bf43ed9f7f8f48d6356***</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The update time. The time is in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-05-13T11:39:41.714+08:00</p>
             */
            public Builder modificationTime(String modificationTime) {
                this.modificationTime = modificationTime;
                return this;
            }

            /**
             * <p>The Narrowband HD type. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Standard.</li>
             * <li><strong>1.0</strong>: Narrowband HD 1.0.</li>
             * <li><strong>2.0</strong>: Narrowband HD 2.0.</li>
             * </ul>
             * <p>This parameter takes effect only when the definition of the built-in transcoding template for Narrowband HD 1.0 is configured. For more information, see <a href="https://help.aliyun.com/document_detail/52839.html">Transcoding template configuration - Definition</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder narrowBandType(String narrowBandType) {
                this.narrowBandType = narrowBandType;
                return this;
            }

            /**
             * <p>The playback URL of the video stream.</p>
             * 
             * <strong>example:</strong>
             * <p>https://***.aliyuncdn.com/sv/756bee1-17f980f0945/756bee1-17f980f0945.mp4</p>
             */
            public Builder playURL(String playURL) {
                this.playURL = playURL;
                return this;
            }

            /**
             * <p>The size of the media stream. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>418112</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The status of the media stream. Valid values:</p>
             * <ul>
             * <li><strong>Normal</strong>: Normal.</li>
             * <li><strong>Invisible</strong>: Invisible.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The stream tag, which is used to identify the transcoding processing type.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;{&quot;ims.audioServiceType&quot;: &quot;AudioEnhancement&quot;}&quot;</p>
             */
            public Builder streamTags(String streamTags) {
                this.streamTags = streamTags;
                return this;
            }

            /**
             * <p>The type of the media stream. If the media stream is a video, the value is <strong>video</strong>. If the media stream is an audio file, the value is <strong>audio</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>video</p>
             */
            public Builder streamType(String streamType) {
                this.streamType = streamType;
                return this;
            }

            /**
             * <p>The transcoding templatetype. Valid values:</p>
             * <ul>
             * <li>Normal: Standard template.</li>
             * <li>AudioTranscode: Audio transcoding.</li>
             * <li>Remux: Re-encapsulation.</li>
             * <li>NarrowBandV1: Narrowband HD 1.0.</li>
             * <li>NarrowBandV2: Narrowband HD 2.0.</li>
             * <li>UHD: Audio and video enhancement (Ultra HD).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder transTemplateType(String transTemplateType) {
                this.transTemplateType = transTemplateType;
                return this;
            }

            /**
             * <p>The ID of the watermark associated with the current media stream.</p>
             * 
             * <strong>example:</strong>
             * <p>5bed88672b1e2520ead228935ed51***</p>
             */
            public Builder watermarkId(String watermarkId) {
                this.watermarkId = watermarkId;
                return this;
            }

            /**
             * <p>The width of the media stream. Unit: px.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder width(Long width) {
                this.width = width;
                return this;
            }

            public PlayInfoList build() {
                return new PlayInfoList(this);
            } 

        } 

    }
}
