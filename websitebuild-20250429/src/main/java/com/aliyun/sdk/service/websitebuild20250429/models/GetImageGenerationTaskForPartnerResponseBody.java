// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link GetImageGenerationTaskForPartnerResponseBody} extends {@link TeaModel}
 *
 * <p>GetImageGenerationTaskForPartnerResponseBody</p>
 */
public class GetImageGenerationTaskForPartnerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("AllowRetry")
    private Boolean allowRetry;

    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.NameInMap("DynamicCode")
    private String dynamicCode;

    @com.aliyun.core.annotation.NameInMap("DynamicMessage")
    private String dynamicMessage;

    @com.aliyun.core.annotation.NameInMap("ErrorArgs")
    private java.util.List<?> errorArgs;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RootErrorCode")
    private String rootErrorCode;

    @com.aliyun.core.annotation.NameInMap("RootErrorMsg")
    private String rootErrorMsg;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Synchro")
    private Boolean synchro;

    private GetImageGenerationTaskForPartnerResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.allowRetry = builder.allowRetry;
        this.appName = builder.appName;
        this.dynamicCode = builder.dynamicCode;
        this.dynamicMessage = builder.dynamicMessage;
        this.errorArgs = builder.errorArgs;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.module = builder.module;
        this.requestId = builder.requestId;
        this.rootErrorCode = builder.rootErrorCode;
        this.rootErrorMsg = builder.rootErrorMsg;
        this.success = builder.success;
        this.synchro = builder.synchro;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetImageGenerationTaskForPartnerResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return allowRetry
     */
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return dynamicCode
     */
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    /**
     * @return dynamicMessage
     */
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    /**
     * @return errorArgs
     */
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return module
     */
    public Module getModule() {
        return this.module;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return rootErrorCode
     */
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    /**
     * @return rootErrorMsg
     */
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return synchro
     */
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private Boolean allowRetry; 
        private String appName; 
        private String dynamicCode; 
        private String dynamicMessage; 
        private java.util.List<?> errorArgs; 
        private String errorCode; 
        private String errorMsg; 
        private Module module; 
        private String requestId; 
        private String rootErrorCode; 
        private String rootErrorMsg; 
        private Boolean success; 
        private Boolean synchro; 

        private Builder() {
        } 

        private Builder(GetImageGenerationTaskForPartnerResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.allowRetry = model.allowRetry;
            this.appName = model.appName;
            this.dynamicCode = model.dynamicCode;
            this.dynamicMessage = model.dynamicMessage;
            this.errorArgs = model.errorArgs;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.module = model.module;
            this.requestId = model.requestId;
            this.rootErrorCode = model.rootErrorCode;
            this.rootErrorMsg = model.rootErrorMsg;
            this.success = model.success;
            this.synchro = model.synchro;
        } 

        /**
         * <p>The detailed cause of access denial. This field is returned only in scenarios such as RAM authentication failures.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>Specifies whether the caller is allowed to retry the current request.</p>
         */
        public Builder allowRetry(Boolean allowRetry) {
            this.allowRetry = allowRetry;
            return this;
        }

        /**
         * <p>The name of the application that generated the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>msea-app-builder</p>
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * <p>The dynamic error code returned by the platform, which is used to supplement the specific error description.</p>
         * 
         * <strong>example:</strong>
         * <p>ERROR-oo1</p>
         */
        public Builder dynamicCode(String dynamicCode) {
            this.dynamicCode = dynamicCode;
            return this;
        }

        /**
         * <p>The dynamic error message, which is used to replace parameter placeholders in the error message.</p>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM_ERROR</p>
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * <p>The list of error parameters returned, which is used to describe the parameters involved in the error.</p>
         */
        public Builder errorArgs(java.util.List<?> errorArgs) {
            this.errorArgs = errorArgs;
            return this;
        }

        /**
         * <p>The error code returned when the request fails. This field is empty when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>PartnerImage.TaskNotFound</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails. This field is empty when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>The image generation task does not exist</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The business response data, which includes the task ID, execution status, statistics, and successful image results.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used to locate and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The root cause error code, which is used to troubleshoot downstream or internal service exceptions.</p>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM.ERROR</p>
         */
        public Builder rootErrorCode(String rootErrorCode) {
            this.rootErrorCode = rootErrorCode;
            return this;
        }

        /**
         * <p>The root cause error message, which is used to troubleshoot downstream or internal service exceptions.</p>
         * 
         * <strong>example:</strong>
         * <p>System exception</p>
         */
        public Builder rootErrorMsg(String rootErrorMsg) {
            this.rootErrorMsg = rootErrorMsg;
            return this;
        }

        /**
         * <p>Specifies whether the current query request is successful. A success only indicates that the query operation is successful. For the status and result of the task itself, refer to the Module field.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The synchronization processing identifier compatible with the legacy result structure. It does not indicate that the image generation task synchronization is complete.</p>
         */
        public Builder synchro(Boolean synchro) {
            this.synchro = synchro;
            return this;
        }

        public GetImageGenerationTaskForPartnerResponseBody build() {
            return new GetImageGenerationTaskForPartnerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetImageGenerationTaskForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageGenerationTaskForPartnerResponseBody</p>
     */
    public static class Results extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ImageUrl")
        private String imageUrl;

        @com.aliyun.core.annotation.NameInMap("Index")
        private Integer index;

        private Results(Builder builder) {
            this.imageUrl = builder.imageUrl;
            this.index = builder.index;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Results create() {
            return builder().build();
        }

        /**
         * @return imageUrl
         */
        public String getImageUrl() {
            return this.imageUrl;
        }

        /**
         * @return index
         */
        public Integer getIndex() {
            return this.index;
        }

        public static final class Builder {
            private String imageUrl; 
            private Integer index; 

            private Builder() {
            } 

            private Builder(Results model) {
                this.imageUrl = model.imageUrl;
                this.index = model.index;
            } 

            /**
             * <p>The image result URL. For non-site scenarios, it is the CDN URL of the partner shared image library. For site scenarios, the original image link of the model is returned by default, which may have an expiration time. The caller should download and save it promptly, as queries do not refresh the link. After the server-side Diamond material switch is enabled, it is the URL of the site material center.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://image.example.com/partner/95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7.png">https://image.example.com/partner/95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7.png</a></p>
             */
            public Builder imageUrl(String imageUrl) {
                this.imageUrl = imageUrl;
                return this;
            }

            /**
             * <p>The original input index starting from 0. Failed items are not renumbered after being filtered out.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder index(Integer index) {
                this.index = index;
                return this;
            }

            public Results build() {
                return new Results(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetImageGenerationTaskForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageGenerationTaskForPartnerResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FailedCount")
        private Integer failedCount;

        @com.aliyun.core.annotation.NameInMap("GeneratedCount")
        private Integer generatedCount;

        @com.aliyun.core.annotation.NameInMap("PendingCount")
        private Integer pendingCount;

        @com.aliyun.core.annotation.NameInMap("Results")
        private java.util.List<Results> results;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SuccessCount")
        private Integer successCount;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Module(Builder builder) {
            this.failedCount = builder.failedCount;
            this.generatedCount = builder.generatedCount;
            this.pendingCount = builder.pendingCount;
            this.results = builder.results;
            this.status = builder.status;
            this.successCount = builder.successCount;
            this.taskId = builder.taskId;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return failedCount
         */
        public Integer getFailedCount() {
            return this.failedCount;
        }

        /**
         * @return generatedCount
         */
        public Integer getGeneratedCount() {
            return this.generatedCount;
        }

        /**
         * @return pendingCount
         */
        public Integer getPendingCount() {
            return this.pendingCount;
        }

        /**
         * @return results
         */
        public java.util.List<Results> getResults() {
            return this.results;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return successCount
         */
        public Integer getSuccessCount() {
            return this.successCount;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer failedCount; 
            private Integer generatedCount; 
            private Integer pendingCount; 
            private java.util.List<Results> results; 
            private String status; 
            private Integer successCount; 
            private String taskId; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.failedCount = model.failedCount;
                this.generatedCount = model.generatedCount;
                this.pendingCount = model.pendingCount;
                this.results = model.results;
                this.status = model.status;
                this.successCount = model.successCount;
                this.taskId = model.taskId;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of explicitly failed items, including items that failed to save after generation.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder failedCount(Integer failedCount) {
                this.failedCount = failedCount;
                return this;
            }

            /**
             * <p>The number of images successfully generated by the model, which may be greater than SuccessCount. When metering is required, a save failure after successful generation may still consume inspiration points. This field does not indicate that the deduction is completed.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder generatedCount(Integer generatedCount) {
                this.generatedCount = generatedCount;
                return this;
            }

            /**
             * <p>The number of unfinished items. It is 0 in the final state.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder pendingCount(Integer pendingCount) {
                this.pendingCount = pendingCount;
                return this;
            }

            /**
             * <p>The list of successful images only, sorted in ascending order by the original Index. It is an empty list when there are no successful items. For sites, the original image URL of the model is returned by default, and only successfully saved items are returned after the material switch is enabled. No placeholders are used for failed items.</p>
             */
            public Builder results(java.util.List<Results> results) {
                this.results = results;
                return this;
            }

            /**
             * <p>The task status. Valid values:</p>
             * <ul>
             * <li>PENDING: Not started.</li>
             * <li>RUNNING: Executing.</li>
             * <li>SUCCEEDED: All completed according to the result policy.</li>
             * <li>PARTIALLY_SUCCEEDED: All finished but partially failed.</li>
             * <li>FAILED: All finished with no successful items.
             * A failed task can still be queried successfully.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PARTIALLY_SUCCEEDED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The number of images generated and completed according to the result policy, which is consistent with the length of the Results list. For sites, the original image is returned by default, and saving is required only when the material switch is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder successCount(Integer successCount) {
                this.successCount = successCount;
                return this;
            }

            /**
             * <p>The UUID of the accepted task.</p>
             * 
             * <strong>example:</strong>
             * <p>95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The total number of accepted images, ranging from 1 to 10. It equals the sum of the number of successful, failed, and pending images.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
