// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bailian20231229.models;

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
 * {@link CreatePromptTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>CreatePromptTemplateResponseBody</p>
 */
public class CreatePromptTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("promptTemplateId")
    private String promptTemplateId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CreatePromptTemplateResponseBody(Builder builder) {
        this.promptTemplateId = builder.promptTemplateId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreatePromptTemplateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return promptTemplateId
     */
    public String getPromptTemplateId() {
        return this.promptTemplateId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String promptTemplateId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreatePromptTemplateResponseBody model) {
            this.promptTemplateId = model.promptTemplateId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The prompt template ID.</p>
         * 
         * <strong>example:</strong>
         * <p>6e49109bfeb94a39bb268f4e483ccxxx</p>
         */
        public Builder promptTemplateId(String promptTemplateId) {
            this.promptTemplateId = promptTemplateId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>FE9B6CBF-47E6-5D76-9C5D-B814DD5ABxxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreatePromptTemplateResponseBody build() {
            return new CreatePromptTemplateResponseBody(this);
        } 

    } 

}
