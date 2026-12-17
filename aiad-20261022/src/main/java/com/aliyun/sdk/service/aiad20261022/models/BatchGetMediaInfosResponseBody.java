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
 * {@link BatchGetMediaInfosResponseBody} extends {@link TeaModel}
 *
 * <p>BatchGetMediaInfosResponseBody</p>
 */
public class BatchGetMediaInfosResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("IgnoredList")
    private java.util.List<String> ignoredList;

    @com.aliyun.core.annotation.NameInMap("MediaInfos")
    private java.util.List<MediaInfos> mediaInfos;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private BatchGetMediaInfosResponseBody(Builder builder) {
        this.ignoredList = builder.ignoredList;
        this.mediaInfos = builder.mediaInfos;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchGetMediaInfosResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ignoredList
     */
    public java.util.List<String> getIgnoredList() {
        return this.ignoredList;
    }

    /**
     * @return mediaInfos
     */
    public java.util.List<MediaInfos> getMediaInfos() {
        return this.mediaInfos;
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
        private java.util.List<String> ignoredList; 
        private java.util.List<MediaInfos> mediaInfos; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(BatchGetMediaInfosResponseBody model) {
            this.ignoredList = model.ignoredList;
            this.mediaInfos = model.mediaInfos;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The IDs of the media assets whose details are not returned in this request. The request can still be successful even if some IDs appear in this list.</p>
         */
        public Builder ignoredList(java.util.List<String> ignoredList) {
            this.ignoredList = ignoredList;
            return this;
        }

        /**
         * <p>The media assets whose details can be returned, arranged in the relative order of the request. If the same visible media asset is requested multiple times, the corresponding duplicates appear in the result.</p>
         */
        public Builder mediaInfos(java.util.List<MediaInfos> mediaInfos) {
            this.mediaInfos = mediaInfos;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7C05EDF2-AC7B-5CD7-85D6-B8D8AD10A1D4</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the query is successful. If the value is true, some media assets may still be listed in IgnoredList.</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public BatchGetMediaInfosResponseBody build() {
            return new BatchGetMediaInfosResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BatchGetMediaInfosResponseBody} extends {@link TeaModel}
     *
     * <p>BatchGetMediaInfosResponseBody</p>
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
             * <p><a href="https://cdn.example.com/previews/fe3b2ee26aa271f1b3b1861cdce06002.jpg">https://cdn.example.com/previews/fe3b2ee26aa271f1b3b1861cdce06002.jpg</a></p>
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
             * <p>The duration of the watermarked version in milliseconds. This is returned when the watermark is available and the duration is obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>5000</p>
             */
            public Builder durationMs(Long durationMs) {
                this.durationMs = durationMs;
                return this;
            }

            /**
             * <p>The common error code for watermark failure. This is returned only when the watermark processing fails.</p>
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
             * <p>The recommended download file name for the watermarked version. This is returned when the watermarked version is available.</p>
             * 
             * <strong>example:</strong>
             * <p>Travel Mug New Product Display.mp4</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The file size in bytes. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
             * 
             * <strong>example:</strong>
             * <p>2814080</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The temporary access URL of the watermarked file. This is returned only when it is available. Query it again after it expires.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/assets/fe3b2ee26aa271f1b3b1861cdce06002.mp4">https://cdn.example.com/assets/fe3b2ee26aa271f1b3b1861cdce06002.mp4</a></p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>The height in pixels. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
             * 
             * <strong>example:</strong>
             * <p>720</p>
             */
            public Builder height(Long height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The ID of the watermarked media asset. This is returned only when the watermark task is successful and both the original and watermarked media assets are available.</p>
             * 
             * <strong>example:</strong>
             * <p>fe3b2ee26aa271f1b3b1861cdce06002</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The media type of the watermarked version.</p>
             * 
             * <strong>example:</strong>
             * <p>video</p>
             */
            public Builder mediaType(String mediaType) {
                this.mediaType = mediaType;
                return this;
            }

            /**
             * <p>The watermark status. <code>PROCESSING</code> indicates that the watermark is being processed, <code>SUCCESS</code> indicates that the watermark is available, and <code>FAILED</code> indicates that the watermark processing failed.</p>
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
             * <p>Travel Mug New Product Display</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The width in pixels. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
             * 
             * <strong>example:</strong>
             * <p>1280</p>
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
     * {@link BatchGetMediaInfosResponseBody} extends {@link TeaModel}
     *
     * <p>BatchGetMediaInfosResponseBody</p>
     */
    public static class MediaInfos extends TeaModel {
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

        private MediaInfos(Builder builder) {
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

        public static MediaInfos create() {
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

            private Builder(MediaInfos model) {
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
             * <p>The temporary access URL of the media asset cover. This is provided when the media asset status is Normal and a cover exists.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/previews/d493ec9b612371f1b3e6bb9d54926602.jpg">https://cdn.example.com/previews/d493ec9b612371f1b3e6bb9d54926602.jpg</a></p>
             */
            public Builder coverUrl(String coverUrl) {
                this.coverUrl = coverUrl;
                return this;
            }

            /**
             * <p>The creation time. It is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1894003200000</p>
             */
            public Builder creationTime(Long creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The duration of the media asset in milliseconds. This can be empty if no duration is available.</p>
             * 
             * <strong>example:</strong>
             * <p>5000</p>
             */
            public Builder durationMs(Long durationMs) {
                this.durationMs = durationMs;
                return this;
            }

            /**
             * <p>The additional attributes of the media asset. You can read the asset type through MediaAssetType, such as Image or Video. If this attribute is missing, treat it as a null value.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder dynamicMetadata(java.util.Map<String, String> dynamicMetadata) {
                this.dynamicMetadata = dynamicMetadata;
                return this;
            }

            /**
             * <p>The recommended file name for downloading, which usually consists of the display title and the file extension.</p>
             * 
             * <strong>example:</strong>
             * <p>Travel Mug New Product Display.mp4</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The file size in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>2949120</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The temporary access URL of the media asset file. This is provided only when the media asset status is Normal and an available URL exists. You can query it again after the URL expires.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/assets/d493ec9b612371f1b3e6bb9d54926602.mp4">https://cdn.example.com/assets/d493ec9b612371f1b3e6bb9d54926602.mp4</a></p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>The height in pixels. This may be empty if detection is not completed.</p>
             * 
             * <strong>example:</strong>
             * <p>720</p>
             */
            public Builder height(Long height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The business ID of the media asset.</p>
             * 
             * <strong>example:</strong>
             * <p>d493ec9b612371f1b3e6bb9d54926602</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The media type, such as <code>image</code> or <code>video</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>video</p>
             */
            public Builder mediaType(String mediaType) {
                this.mediaType = mediaType;
                return this;
            }

            /**
             * <p>The source of the media asset. For example, LocalUpload indicates local upload, RemoteImport indicates import by URL, and Generation indicates output from a generation task.</p>
             * 
             * <strong>example:</strong>
             * <p>Generation</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The current status of the media asset. For example, Normal indicates normal, Uploading indicates uploading, Processing indicates processing, and Blocked indicates restricted. For returned media assets that are not in the Normal status, the file URL, cover URL, and watermark information are unavailable.</p>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The display title. The extension is not included when the media asset is renamed.</p>
             * 
             * <strong>example:</strong>
             * <p>Travel Mug New Product Display</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>Returned when the original media asset is available and watermark processing information exists. If the status is PROCESSING, you can query it later. If the status is SUCCESS, you can read the watermarked version. If the status is FAILED, you can view the error message.</p>
             */
            public Builder watermark(Watermark watermark) {
                this.watermark = watermark;
                return this;
            }

            /**
             * <p>The width in pixels. This may be empty if detection is not completed.</p>
             * 
             * <strong>example:</strong>
             * <p>1280</p>
             */
            public Builder width(Long width) {
                this.width = width;
                return this;
            }

            public MediaInfos build() {
                return new MediaInfos(this);
            } 

        } 

    }
}
