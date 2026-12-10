// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link DeleteLlmTemplateRequest} extends {@link RequestModel}
 *
 * <p>DeleteLlmTemplateRequest</p>
 */
public class DeleteLlmTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LlmTemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String llmTemplateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelTemplateId")
    private String modelTemplateId;

    private DeleteLlmTemplateRequest(Builder builder) {
        super(builder);
        this.llmTemplateId = builder.llmTemplateId;
        this.modelTemplateId = builder.modelTemplateId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteLlmTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return llmTemplateId
     */
    public String getLlmTemplateId() {
        return this.llmTemplateId;
    }

    /**
     * @return modelTemplateId
     */
    public String getModelTemplateId() {
        return this.modelTemplateId;
    }

    public static final class Builder extends Request.Builder<DeleteLlmTemplateRequest, Builder> {
        private String llmTemplateId; 
        private String modelTemplateId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteLlmTemplateRequest request) {
            super(request);
            this.llmTemplateId = request.llmTemplateId;
            this.modelTemplateId = request.modelTemplateId;
        } 

        /**
         * <p>The ID of the model to be deleted. You can call the <a href="~~ListLlmTemplates~~">ListLlmTemplates</a> operation to obtain the ID. Use the <code>LlmTemplateId</code> of the specific model, and do not use the model group ID or provider template ID.</p>
         * <p>The model must exist and be manageable by the current account. If the model has been deleted or does not exist, <code>LlmTemplate.NotFound</code> is returned. For the procedure to handle default models, see the operation description.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>llmt-xxxx</p>
         */
        public Builder llmTemplateId(String llmTemplateId) {
            this.putQueryParameter("LlmTemplateId", llmTemplateId);
            this.llmTemplateId = llmTemplateId;
            return this;
        }

        /**
         * <p>The ID of the target business group. This parameter is required when you remove an intelligent gear, and optional when you remove a Wuying directory model or intelligent routing. If specified, only model templates in the current group are matched.</p>
         * 
         * <strong>example:</strong>
         * <p>mt-xxxxxxxx</p>
         */
        public Builder modelTemplateId(String modelTemplateId) {
            this.putQueryParameter("ModelTemplateId", modelTemplateId);
            this.modelTemplateId = modelTemplateId;
            return this;
        }

        @Override
        public DeleteLlmTemplateRequest build() {
            return new DeleteLlmTemplateRequest(this);
        } 

    } 

}
