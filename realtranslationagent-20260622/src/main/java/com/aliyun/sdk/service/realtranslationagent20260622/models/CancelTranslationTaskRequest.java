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
 * {@link CancelTranslationTaskRequest} extends {@link RequestModel}
 *
 * <p>CancelTranslationTaskRequest</p>
 */
public class CancelTranslationTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("APIKey")
    private String APIKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    private CancelTranslationTaskRequest(Builder builder) {
        super(builder);
        this.APIKey = builder.APIKey;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CancelTranslationTaskRequest create() {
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
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder extends Request.Builder<CancelTranslationTaskRequest, Builder> {
        private String APIKey; 
        private String taskId; 

        private Builder() {
            super();
        } 

        private Builder(CancelTranslationTaskRequest request) {
            super(request);
            this.APIKey = request.APIKey;
            this.taskId = request.taskId;
        } 

        /**
         * <p>The API key, the identity of member accounts. You can obtain it from the RuiYiBao console.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-5****7</p>
         */
        public Builder APIKey(String APIKey) {
            this.putQueryParameter("APIKey", APIKey);
            this.APIKey = APIKey;
            return this;
        }

        /**
         * <p>The task ID.</p>
         * <ul>
         * <li>The TaskId is returned after a task is submitted by calling SubmitTranslationTask.</li>
         * <li>Only running tasks can be canceled.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f9c35b0453b</p>
         */
        public Builder taskId(String taskId) {
            this.putBodyParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        @Override
        public CancelTranslationTaskRequest build() {
            return new CancelTranslationTaskRequest(this);
        } 

    } 

}
