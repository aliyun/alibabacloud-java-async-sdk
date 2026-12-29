// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpUpdateTemplateRuleStatusResponseBody} extends {@link TeaModel}
 *
 * <p>SddpUpdateTemplateRuleStatusResponseBody</p>
 */
public class SddpUpdateTemplateRuleStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private SddpUpdateTemplateRuleStatusResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpUpdateTemplateRuleStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(SddpUpdateTemplateRuleStatusResponseBody model) {
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The unique identifier of the request. You can use this ID to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the switch update and rule publishing for the model are successful. A value of true indicates success.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SddpUpdateTemplateRuleStatusResponseBody build() {
            return new SddpUpdateTemplateRuleStatusResponseBody(this);
        } 

    } 

}
