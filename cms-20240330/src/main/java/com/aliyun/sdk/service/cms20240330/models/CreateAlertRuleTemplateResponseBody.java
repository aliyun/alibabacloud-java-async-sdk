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
 * {@link CreateAlertRuleTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAlertRuleTemplateResponseBody</p>
 */
public class CreateAlertRuleTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private AlertRuleTemplate data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CreateAlertRuleTemplateResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAlertRuleTemplateResponseBody create() {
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

        private Builder(CreateAlertRuleTemplateResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The alert rule template information returned upon successful creation.</p>
         */
        public Builder data(AlertRuleTemplate data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>A73C8D61-5B24-4FA1-9C62-0B3D5478E21F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateAlertRuleTemplateResponseBody build() {
            return new CreateAlertRuleTemplateResponseBody(this);
        } 

    } 

}
