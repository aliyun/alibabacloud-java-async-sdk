// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link GetReferenceFileResponseBody} extends {@link TeaModel}
 *
 * <p>GetReferenceFileResponseBody</p>
 */
public class GetReferenceFileResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetReferenceFileResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetReferenceFileResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetReferenceFileResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The BFF response code. The string <code>200</code> indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The metadata of the reference file.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;FileName&quot;:&quot;knowledge.md&quot;,&quot;UploadingStatus&quot;:&quot;Uploaded&quot;}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The BFF request result description. This parameter may be empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0000-ABCD-1234</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetReferenceFileResponseBody build() {
            return new GetReferenceFileResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetReferenceFileResponseBody} extends {@link TeaModel}
     *
     * <p>GetReferenceFileResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ContentUrl")
        private String contentUrl;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("FileSize")
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("ModifyTime")
        private Long modifyTime;

        @com.aliyun.core.annotation.NameInMap("ObjectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("UploadingStatus")
        private String uploadingStatus;

        private Data(Builder builder) {
            this.contentUrl = builder.contentUrl;
            this.createTime = builder.createTime;
            this.fileName = builder.fileName;
            this.fileSize = builder.fileSize;
            this.modifyTime = builder.modifyTime;
            this.objectId = builder.objectId;
            this.projectId = builder.projectId;
            this.regionId = builder.regionId;
            this.uploadingStatus = builder.uploadingStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return contentUrl
         */
        public String getContentUrl() {
            return this.contentUrl;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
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
         * @return modifyTime
         */
        public Long getModifyTime() {
            return this.modifyTime;
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return uploadingStatus
         */
        public String getUploadingStatus() {
            return this.uploadingStatus;
        }

        public static final class Builder {
            private String contentUrl; 
            private Long createTime; 
            private String fileName; 
            private Long fileSize; 
            private Long modifyTime; 
            private String objectId; 
            private Long projectId; 
            private String regionId; 
            private String uploadingStatus; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.contentUrl = model.contentUrl;
                this.createTime = model.createTime;
                this.fileName = model.fileName;
                this.fileSize = model.fileSize;
                this.modifyTime = model.modifyTime;
                this.objectId = model.objectId;
                this.projectId = model.projectId;
                this.regionId = model.regionId;
                this.uploadingStatus = model.uploadingStatus;
            } 

            /**
             * <p>The temporary HTTPS download URL returned in the details query. The URL is valid for 5 minutes. This parameter may be empty if the file is not uploaded successfully.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/knowledge.md">https://example.com/knowledge.md</a></p>
             */
            public Builder contentUrl(String contentUrl) {
                this.contentUrl = contentUrl;
                return this;
            }

            /**
             * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1794787200000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The name of the reference file within the object, excluding the directory path.</p>
             * 
             * <strong>example:</strong>
             * <p>knowledge.md</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The actual size of the file in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The modification time. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1794787200000</p>
             */
            public Builder modifyTime(Long modifyTime) {
                this.modifyTime = modifyTime;
                return this;
            }

            /**
             * <p>The ID of the node or workflow.</p>
             * 
             * <strong>example:</strong>
             * <p>node-id</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>23620</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The upload status. Valid values: Uploading (in progress), Uploaded (succeeded), and Failed (failed).</p>
             * 
             * <strong>example:</strong>
             * <p>Uploaded</p>
             */
            public Builder uploadingStatus(String uploadingStatus) {
                this.uploadingStatus = uploadingStatus;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
