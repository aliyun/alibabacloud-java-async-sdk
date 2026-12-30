// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link UpdateAlertRuleTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateAlertRuleTemplateResponseBody</p>
 */
public class UpdateAlertRuleTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private AlertRuleTemplate data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateAlertRuleTemplateResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAlertRuleTemplateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public AlertRuleTemplate getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private AlertRuleTemplate data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(UpdateAlertRuleTemplateResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The updated alert rule template.</p>
         */
        public Builder data(AlertRuleTemplate data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>a553bbf8-4899-4532-820a-b2836567659d</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateAlertRuleTemplateResponseBody build() {
            return new UpdateAlertRuleTemplateResponseBody(this);
        } 

    } 

}
