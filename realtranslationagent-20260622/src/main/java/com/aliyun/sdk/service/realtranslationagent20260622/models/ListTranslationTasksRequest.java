// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.realtranslationagent20260622.models;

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
 * {@link ListTranslationTasksRequest} extends {@link RequestModel}
 *
 * <p>ListTranslationTasksRequest</p>
 */
public class ListTranslationTasksRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("APIKey")
    private String APIKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 100)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OriginalFileName")
    private String originalFileName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceLanguage")
    private String sourceLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetLanguage")
    private String targetLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseNewCommercialFlow")
    private Boolean useNewCommercialFlow;

    private ListTranslationTasksRequest(Builder builder) {
        super(builder);
        this.APIKey = builder.APIKey;
        this.endTime = builder.endTime;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.originalFileName = builder.originalFileName;
        this.sourceLanguage = builder.sourceLanguage;
        this.startTime = builder.startTime;
        this.status = builder.status;
        this.targetLanguage = builder.targetLanguage;
        this.taskId = builder.taskId;
        this.useNewCommercialFlow = builder.useNewCommercialFlow;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTranslationTasksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return APIKey
     */
    public String getAPIKey() {
        return this.APIKey;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return originalFileName
     */
    public String getOriginalFileName() {
        return this.originalFileName;
    }

    /**
     * @return sourceLanguage
     */
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return targetLanguage
     */
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return useNewCommercialFlow
     */
    public Boolean getUseNewCommercialFlow() {
        return this.useNewCommercialFlow;
    }

    public static final class Builder extends Request.Builder<ListTranslationTasksRequest, Builder> {
        private String APIKey; 
        private String endTime; 
        private Integer maxResults; 
        private String nextToken; 
        private String originalFileName; 
        private String sourceLanguage; 
        private String startTime; 
        private String status; 
        private String targetLanguage; 
        private String taskId; 
        private Boolean useNewCommercialFlow; 

        private Builder() {
            super();
        } 

        private Builder(ListTranslationTasksRequest request) {
            super(request);
            this.APIKey = request.APIKey;
            this.endTime = request.endTime;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.originalFileName = request.originalFileName;
            this.sourceLanguage = request.sourceLanguage;
            this.startTime = request.startTime;
            this.status = request.status;
            this.targetLanguage = request.targetLanguage;
            this.taskId = request.taskId;
            this.useNewCommercialFlow = request.useNewCommercialFlow;
        } 

        /**
         * <p>The API key that serves as the identity for member accounts. You can obtain the API key from the Ruiyibao console.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-1***s</p>
         */
        public Builder APIKey(String APIKey) {
            this.putQueryParameter("APIKey", APIKey);
            this.APIKey = APIKey;
            return this;
        }

        /**
         * <p>The end time of the task. Format: YYYY-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-27 00:00:00</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The maximum number of results to return per query when you use the NextToken parameter for pagination.</p>
         * <p>Valid values: 1 to 100.</p>
         * <p>Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAV3MpHK1AP0pfERHZN5pu6lkCoZlXVoygoU1omMcKBVc</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The name of the source file.</p>
         * 
         * <strong>example:</strong>
         * <p>translated_a_file.pptx</p>
         */
        public Builder originalFileName(String originalFileName) {
            this.putQueryParameter("OriginalFileName", originalFileName);
            this.originalFileName = originalFileName;
            return this;
        }

        /**
         * <p>The language of the source file.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder sourceLanguage(String sourceLanguage) {
            this.putQueryParameter("SourceLanguage", sourceLanguage);
            this.sourceLanguage = sourceLanguage;
            return this;
        }

        /**
         * <p>The start time of the task. Format: YYYY-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-26 00:00:00</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The status of the task. Valid values:</p>
         * <ul>
         * <li>CANCELLED: The task is canceled.</li>
         * <li>COMPLETED: The task is completed.</li>
         * <li>FAILED: The task failed.</li>
         * <li>PROCESSING: The task is being processed.</li>
         * <li>PENDING: The task is pending.</li>
         * <li>ANALYZED: The task is analyzed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PROCESSING</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The target language.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder targetLanguage(String targetLanguage) {
            this.putQueryParameter("TargetLanguage", targetLanguage);
            this.targetLanguage = targetLanguage;
            return this;
        }

        /**
         * <p>The ID of the translation task, which is obtained from the TaskId returned by UploadTranslationFile.</p>
         * 
         * <strong>example:</strong>
         * <p>f9c35b0453b</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>Specifies whether to use the new commercial flow. If you set this parameter to true, the seat tier of the current member and the concurrent usage of each task type are returned. If you set this parameter to false or leave it empty, the original list query is used.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder useNewCommercialFlow(Boolean useNewCommercialFlow) {
            this.putQueryParameter("UseNewCommercialFlow", useNewCommercialFlow);
            this.useNewCommercialFlow = useNewCommercialFlow;
            return this;
        }

        @Override
        public ListTranslationTasksRequest build() {
            return new ListTranslationTasksRequest(this);
        } 

    } 

}
