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
 * {@link GetSubtitleUploadCredentialRequest} extends {@link RequestModel}
 *
 * <p>GetSubtitleUploadCredentialRequest</p>
 */
public class GetSubtitleUploadCredentialRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("APIKey")
    private String APIKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    private GetSubtitleUploadCredentialRequest(Builder builder) {
        super(builder);
        this.APIKey = builder.APIKey;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSubtitleUploadCredentialRequest create() {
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

    public static final class Builder extends Request.Builder<GetSubtitleUploadCredentialRequest, Builder> {
        private String APIKey; 
        private String taskId; 

        private Builder() {
            super();
        } 

        private Builder(GetSubtitleUploadCredentialRequest request) {
            super(request);
            this.APIKey = request.APIKey;
            this.taskId = request.taskId;
        } 

        /**
         * <p>The API key that serves as the identity of member accounts. You can obtain it from the Ruiyibao console.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-2***s</p>
         */
        public Builder APIKey(String APIKey) {
            this.putQueryParameter("APIKey", APIKey);
            this.APIKey = APIKey;
            return this;
        }

        /**
         * <p>The task ID.</p>
         * <ul>
         * <li>TaskId is returned after you submit a SubmitTranslationTask task.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>hNO356bunWkIigoz</p>
         */
        public Builder taskId(String taskId) {
            this.putBodyParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        @Override
        public GetSubtitleUploadCredentialRequest build() {
            return new GetSubtitleUploadCredentialRequest(this);
        } 

    } 

}
