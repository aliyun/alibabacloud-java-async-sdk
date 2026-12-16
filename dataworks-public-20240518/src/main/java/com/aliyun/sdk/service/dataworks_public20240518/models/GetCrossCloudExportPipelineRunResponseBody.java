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
 * {@link GetCrossCloudExportPipelineRunResponseBody} extends {@link TeaModel}
 *
 * <p>GetCrossCloudExportPipelineRunResponseBody</p>
 */
public class GetCrossCloudExportPipelineRunResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetCrossCloudExportPipelineRunResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCrossCloudExportPipelineRunResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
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
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetCrossCloudExportPipelineRunResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business response.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the API request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetCrossCloudExportPipelineRunResponseBody build() {
            return new GetCrossCloudExportPipelineRunResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCrossCloudExportPipelineRunResponseBody} extends {@link TeaModel}
     *
     * <p>GetCrossCloudExportPipelineRunResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DownloadUrl")
        private String downloadUrl;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("ExportPipelineRunId")
        private String exportPipelineRunId;

        @com.aliyun.core.annotation.NameInMap("RequestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Data(Builder builder) {
            this.downloadUrl = builder.downloadUrl;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.exportPipelineRunId = builder.exportPipelineRunId;
            this.requestId = builder.requestId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return downloadUrl
         */
        public String getDownloadUrl() {
            return this.downloadUrl;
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
         * @return exportPipelineRunId
         */
        public String getExportPipelineRunId() {
            return this.exportPipelineRunId;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String downloadUrl; 
            private String errorCode; 
            private String errorMessage; 
            private String exportPipelineRunId; 
            private String requestId; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.downloadUrl = model.downloadUrl;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.exportPipelineRunId = model.exportPipelineRunId;
                this.requestId = model.requestId;
                this.status = model.status;
            } 

            /**
             * <p>The HTTPS download URL for the deployment package. The URL is valid for 1 hour and grants read access only to this package. After expiration, query the same export run ID again.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/package.zip">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/package.zip</a></p>
             */
            public Builder downloadUrl(String downloadUrl) {
                this.downloadUrl = downloadUrl;
                return this;
            }

            /**
             * <p>The error code returned when the task fails.</p>
             * 
             * <strong>example:</strong>
             * <p>DeploymentFailed</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The error message returned when the task fails.</p>
             * 
             * <strong>example:</strong>
             * <p>Deployment failed</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The ID of the export run in the source workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>91bcd889-589a-4b97-94d0-5ec2c204b47c</p>
             */
            public Builder exportPipelineRunId(String exportPipelineRunId) {
                this.exportPipelineRunId = exportPipelineRunId;
                return this;
            }

            /**
             * <p>The request ID.</p>
             * 
             * <strong>example:</strong>
             * <p>req-cross-cloud</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The status of the export task.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
