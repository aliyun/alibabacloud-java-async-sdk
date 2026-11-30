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
         * <p>未能返回详情的媒资 ID 列表。</p>
         */
        public Builder ignoredList(java.util.List<String> ignoredList) {
            this.ignoredList = ignoredList;
            return this;
        }

        /**
         * <p>媒资详情列表。</p>
         */
        public Builder mediaInfos(java.util.List<MediaInfos> mediaInfos) {
            this.mediaInfos = mediaInfos;
            return this;
        }

        /**
         * <p>本次请求标识。</p>
         * <p>This parameter is required.</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>成功响应固定为 true</p>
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
             * <p>水印媒资封面地址，可能省略。</p>
             */
            public Builder coverUrl(String coverUrl) {
                this.coverUrl = coverUrl;
                return this;
            }

            /**
             * <p>水印失败的展示错误信息。</p>
             */
            public Builder displayErrorMessage(String displayErrorMessage) {
                this.displayErrorMessage = displayErrorMessage;
                return this;
            }

            /**
             * <p>时长，毫秒。水印媒资可用且对应信息存在时返回。</p>
             */
            public Builder durationMs(Long durationMs) {
                this.durationMs = durationMs;
                return this;
            }

            /**
             * <p>水印失败的公共错误码，仅失败时返回。</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>水印失败的公共英文错误信息。</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>水印媒资文件名。</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>文件大小，字节。水印媒资可用且对应信息存在时返回。</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>水印文件临时访问地址，仅可用时返回，失效后重新查询。</p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>像素高度。水印媒资可用且对应信息存在时返回。</p>
             */
            public Builder height(Long height) {
                this.height = height;
                return this;
            }

            /**
             * <p>水印媒资 ID；仅水印任务成功且原始/水印媒资均可用时返回。</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>水印媒资类型，使用媒资服务的返回值。</p>
             */
            public Builder mediaType(String mediaType) {
                this.mediaType = mediaType;
                return this;
            }

            /**
             * <p>水印交付状态：PROCESSING 处理中、SUCCESS 可用、FAILED 失败；与外层原始媒资状态独立。</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>水印媒资展示标题。</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>像素宽度。水印媒资可用且对应信息存在时返回。</p>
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
             * <p>封面临时访问地址。</p>
             */
            public Builder coverUrl(String coverUrl) {
                this.coverUrl = coverUrl;
                return this;
            }

            /**
             * <p>创建时间，Unix 毫秒时间戳。 单位毫秒（宽高不在此列）。</p>
             */
            public Builder creationTime(Long creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>媒体或灵感时长，毫秒。 单位毫秒（宽高不在此列）。</p>
             */
            public Builder durationMs(Long durationMs) {
                this.durationMs = durationMs;
                return this;
            }

            /**
             * <p>可见动态元数据；默认仅允许的产品字段，不是任意内部元数据。</p>
             */
            public Builder dynamicMetadata(java.util.Map<String, String> dynamicMetadata) {
                this.dynamicMetadata = dynamicMetadata;
                return this;
            }

            /**
             * <p>文件名；媒资查询结果中为可下载名称。</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>文件大小，字节。</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>文件临时访问地址；不要视为永久 URL，失效后重新查询。</p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>像素高度；尚未探测完成时可能为空。</p>
             */
            public Builder height(Long height) {
                this.height = height;
                return this;
            }

            /**
             * <p>媒资业务 ID。</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>媒体类型；模型配置使用 image/video，媒资返回值以实际上游为准。</p>
             */
            public Builder mediaType(String mediaType) {
                this.mediaType = mediaType;
                return this;
            }

            /**
             * <p>来源类型；取值按对应模块定义。</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>状态；不同模块的枚举见状态说明。</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>展示标题；媒资改名时不带扩展名。</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>独立水印处理信息。POP 保留外层原始媒资并附带本对象；水印功能关闭或没有映射记录时省略。本对象的成功或失败不改变原任务计费结算。</p>
             */
            public Builder watermark(Watermark watermark) {
                this.watermark = watermark;
                return this;
            }

            /**
             * <p>像素宽度；尚未探测完成时可能为空。</p>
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
