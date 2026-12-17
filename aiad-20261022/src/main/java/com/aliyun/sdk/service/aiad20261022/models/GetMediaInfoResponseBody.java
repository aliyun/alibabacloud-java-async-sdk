// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link GetMediaInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetMediaInfoResponseBody</p>
 */
public class GetMediaInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MediaInfo")
    private MediaInfo mediaInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private GetMediaInfoResponseBody(Builder builder) {
        this.mediaInfo = builder.mediaInfo;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMediaInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mediaInfo
     */
    public MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private MediaInfo mediaInfo; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetMediaInfoResponseBody model) {
            this.mediaInfo = model.mediaInfo;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The details of the media asset.</p>
         */
        public Builder mediaInfo(MediaInfo mediaInfo) {
            this.mediaInfo = mediaInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>A799AB26-A957-53AB-8ECE-3EE8365A9759</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. The value is <code>true</code> if the request is successful.</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetMediaInfoResponseBody build() {
            return new GetMediaInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMediaInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetMediaInfoResponseBody</p>
     */
    public static class Watermark extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CoverUrl")
        private String coverUrl;

        @com.aliyun.core.annotation.NameInMap("DisplayErrorMessage")
        private String displayErrorMessage;

        @com.aliyun.core.annotation.NameInMap("DurationMs")
        private Long durationMs;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("FileSize")
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("FileUrl")
        private String fileUrl;

        @com.aliyun.core.annotation.NameInMap("Height")
        private Long height;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("MediaType")
        private String mediaType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("Width")
        private Long width;

        private Watermark(Builder builder) {
            this.coverUrl = builder.coverUrl;
            this.displayErrorMessage = builder.displayErrorMessage;
            this.durationMs = builder.durationMs;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.fileName = builder.fileName;
            this.fileSize = builder.fileSize;
            this.fileUrl = builder.fileUrl;
            this.height = builder.height;
            this.mediaId = builder.mediaId;
            this.mediaType = builder.mediaType;
            this.status = builder.status;
            this.title = builder.title;
            this.width = builder.width;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Watermark create() {
            return builder().build();
        }

        /**
         * @return coverUrl
         */
        public String getCoverUrl() {
            return this.coverUrl;
        }

        /**
         * @return displayErrorMessage
         */
        public String getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        /**
         * @return durationMs
         */
        public Long getDurationMs() {
            return this.durationMs;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return fileSize
         */
        public Long getFileSize() {
            return this.fileSize;
        }

        /**
         * @return fileUrl
         */
        public String getFileUrl() {
            return this.fileUrl;
        }

        /**
         * @return height
         */
        public Long getHeight() {
            return this.height;
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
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

        /**
         * @return width
         */
        public Long getWidth() {
            return this.width;
        }

        public static final class Builder {
            private String coverUrl; 
            private String displayErrorMessage; 
            private Long durationMs; 
            private String errorCode; 
            private String errorMessage; 
            private String fileName; 
            private Long fileSize; 
            private String fileUrl; 
            private Long height; 
            private String mediaId; 
            private String mediaType; 
            private String status; 
            private String title; 
            private Long width; 

            private Builder() {
            } 

            private Builder(Watermark model) {
                this.coverUrl = model.coverUrl;
                this.displayErrorMessage = model.displayErrorMessage;
                this.durationMs = model.durationMs;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.fileName = model.fileName;
                this.fileSize = model.fileSize;
                this.fileUrl = model.fileUrl;
                this.height = model.height;
                this.mediaId = model.mediaId;
                this.mediaType = model.mediaType;
                this.status = model.status;
                this.title = model.title;
                this.width = model.width;
            } 

            /**
             * <p>The cover URL of the watermarked media asset. This may be omitted.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/previews/fe3b2ee26aa271f1b3b1861cdce01201/cover.jpg">https://cdn.example.com/previews/fe3b2ee26aa271f1b3b1861cdce01201/cover.jpg</a></p>
             */
            public Builder coverUrl(String coverUrl) {
                this.coverUrl = coverUrl;
                return this;
            }

            /**
             * <p>The display error message for watermark failure.</p>
             * 
             * <strong>example:</strong>
             * <p>Resource not found</p>
             */
            public Builder displayErrorMessage(String displayErrorMessage) {
                this.displayErrorMessage = displayErrorMessage;
                return this;
            }

            /**
             * <p>The duration, in milliseconds. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
             * 
             * <strong>example:</strong>
             * <p>5000</p>
             */
            public Builder durationMs(Long durationMs) {
                this.durationMs = durationMs;
                return this;
            }

            /**
             * <p>The common error code for watermark failure. This is returned only when the processing fails.</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceNotFound</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The common English error message for watermark failure.</p>
             * 
             * <strong>example:</strong>
             * <p>The requested resource was not found</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The file name of the watermarked media asset.</p>
             * 
             * <strong>example:</strong>
             * <p>travel-cup.png</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The size of the file, in bytes. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
             * 
             * <strong>example:</strong>
             * <p>245760</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The temporary access URL of the watermarked file. This is returned only when the file is available. Query it again after it expires.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/assets/2030/01/07/08/image/fe3b2ee26aa271f1b3b1861cdce01201.png">https://cdn.example.com/assets/2030/01/07/08/image/fe3b2ee26aa271f1b3b1861cdce01201.png</a></p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>The height in pixels. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder height(Long height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The ID of the watermarked media asset. This is returned only when the watermark task is successful and both the original and watermarked media assets are available.</p>
             * 
             * <strong>example:</strong>
             * <p>fe3b2ee26aa271f1b3b1861cdce01201</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The media type of the watermarked version.</p>
             * 
             * <strong>example:</strong>
             * <p>image</p>
             */
            public Builder mediaType(String mediaType) {
                this.mediaType = mediaType;
                return this;
            }

            /**
             * <p>The watermark processing status. PROCESSING indicates that the watermark is being processed. SUCCESS indicates that the watermark is ready. FAILED indicates that the processing failed.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The display title of the watermarked media asset.</p>
             * 
             * <strong>example:</strong>
             * <p>New travel mug product display</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The width in pixels. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder width(Long width) {
                this.width = width;
                return this;
            }

            public Watermark build() {
                return new Watermark(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMediaInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetMediaInfoResponseBody</p>
     */
    public static class MediaInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CoverUrl")
        private String coverUrl;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private Long creationTime;

        @com.aliyun.core.annotation.NameInMap("DurationMs")
        private Long durationMs;

        @com.aliyun.core.annotation.NameInMap("DynamicMetadata")
        private java.util.Map<String, String> dynamicMetadata;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("FileSize")
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("FileUrl")
        private String fileUrl;

        @com.aliyun.core.annotation.NameInMap("Height")
        private Long height;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("MediaType")
        private String mediaType;

        @com.aliyun.core.annotation.NameInMap("SourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("Watermark")
        private Watermark watermark;

        @com.aliyun.core.annotation.NameInMap("Width")
        private Long width;

        private MediaInfo(Builder builder) {
            this.coverUrl = builder.coverUrl;
            this.creationTime = builder.creationTime;
            this.durationMs = builder.durationMs;
            this.dynamicMetadata = builder.dynamicMetadata;
            this.fileName = builder.fileName;
            this.fileSize = builder.fileSize;
            this.fileUrl = builder.fileUrl;
            this.height = builder.height;
            this.mediaId = builder.mediaId;
            this.mediaType = builder.mediaType;
            this.sourceType = builder.sourceType;
            this.status = builder.status;
            this.title = builder.title;
            this.watermark = builder.watermark;
            this.width = builder.width;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MediaInfo create() {
            return builder().build();
        }

        /**
         * @return coverUrl
         */
        public String getCoverUrl() {
            return this.coverUrl;
        }

        /**
         * @return creationTime
         */
        public Long getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return durationMs
         */
        public Long getDurationMs() {
            return this.durationMs;
        }

        /**
         * @return dynamicMetadata
         */
        public java.util.Map<String, String> getDynamicMetadata() {
            return this.dynamicMetadata;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return fileSize
         */
        public Long getFileSize() {
            return this.fileSize;
        }

        /**
         * @return fileUrl
         */
        public String getFileUrl() {
            return this.fileUrl;
        }

        /**
         * @return height
         */
        public Long getHeight() {
            return this.height;
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return mediaType
         */
        public String getMediaType() {
            return this.mediaType;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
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

        /**
         * @return watermark
         */
        public Watermark getWatermark() {
            return this.watermark;
        }

        /**
         * @return width
         */
        public Long getWidth() {
            return this.width;
        }

        public static final class Builder {
            private String coverUrl; 
            private Long creationTime; 
            private Long durationMs; 
            private java.util.Map<String, String> dynamicMetadata; 
            private String fileName; 
            private Long fileSize; 
            private String fileUrl; 
            private Long height; 
            private String mediaId; 
            private String mediaType; 
            private String sourceType; 
            private String status; 
            private String title; 
            private Watermark watermark; 
            private Long width; 

            private Builder() {
            } 

            private Builder(MediaInfo model) {
                this.coverUrl = model.coverUrl;
                this.creationTime = model.creationTime;
                this.durationMs = model.durationMs;
                this.dynamicMetadata = model.dynamicMetadata;
                this.fileName = model.fileName;
                this.fileSize = model.fileSize;
                this.fileUrl = model.fileUrl;
                this.height = model.height;
                this.mediaId = model.mediaId;
                this.mediaType = model.mediaType;
                this.sourceType = model.sourceType;
                this.status = model.status;
                this.title = model.title;
                this.watermark = model.watermark;
                this.width = model.width;
            } 

            /**
             * <p>The temporary access URL of the cover image.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/previews/d493ec9b612371f1b3e6bb9d5492a201/cover.jpg">https://cdn.example.com/previews/d493ec9b612371f1b3e6bb9d5492a201/cover.jpg</a></p>
             */
            public Builder coverUrl(String coverUrl) {
                this.coverUrl = coverUrl;
                return this;
            }

            /**
             * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1894003200000</p>
             */
            public Builder creationTime(Long creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The duration of the media or inspiration, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>5000</p>
             */
            public Builder durationMs(Long durationMs) {
                this.durationMs = durationMs;
                return this;
            }

            /**
             * <p>The additional attributes of the media asset.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder dynamicMetadata(java.util.Map<String, String> dynamicMetadata) {
                this.dynamicMetadata = dynamicMetadata;
                return this;
            }

            /**
             * <p>The file name. In the media asset query result, this is the downloadable name.</p>
             * 
             * <strong>example:</strong>
             * <p>travel-cup.png</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The size of the file, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>245760</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The temporary access URL of the file. Do not treat this as a permanent URL. Query it again after it expires.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png">https://cdn.example.com/assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png</a></p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>The height in pixels. This value may be empty if media probing is not completed.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder height(Long height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The business ID of the media asset.</p>
             * 
             * <strong>example:</strong>
             * <p>d493ec9b612371f1b3e6bb9d5492a201</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The media type, such as <code>image</code> or <code>video</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>image</p>
             */
            public Builder mediaType(String mediaType) {
                this.mediaType = mediaType;
                return this;
            }

            /**
             * <p>The source type. Valid values are defined by the corresponding module.</p>
             * 
             * <strong>example:</strong>
             * <p>LocalUpload</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The current status.</p>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The display title. The file name extension is not included when the media asset is renamed.</p>
             * 
             * <strong>example:</strong>
             * <p>New travel mug product display</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The watermark processing status and available watermark version information. This is provided when watermark information is available. The outer <code>MediaId</code> identifies the original media asset.</p>
             */
            public Builder watermark(Watermark watermark) {
                this.watermark = watermark;
                return this;
            }

            /**
             * <p>The width in pixels. This value may be empty if media probing is not completed.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder width(Long width) {
                this.width = width;
                return this;
            }

            public MediaInfo build() {
                return new MediaInfo(this);
            } 

        } 

    }
}
