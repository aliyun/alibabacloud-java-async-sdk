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
 * {@link GetAlertRuleTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>GetAlertRuleTemplateResponseBody</p>
 */
public class GetAlertRuleTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private AlertRuleTemplate data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetAlertRuleTemplateResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAlertRuleTemplateResponseBody create() {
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

        private Builder(GetAlertRuleTemplateResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the queried alert rule template.</p>
         */
        public Builder data(AlertRuleTemplate data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>A83F1C42-6B5E-4D19-9F02-78C0A1B3D5E7</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAlertRuleTemplateResponseBody build() {
            return new GetAlertRuleTemplateResponseBody(this);
        } 

    } 

}
