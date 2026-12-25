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
 * {@link GetAlertRuleTemplateArmsCountResponseBody} extends {@link TeaModel}
 *
 * <p>GetAlertRuleTemplateArmsCountResponseBody</p>
 */
public class GetAlertRuleTemplateArmsCountResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Integer data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetAlertRuleTemplateArmsCountResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAlertRuleTemplateArmsCountResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Integer getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAlertRuleTemplateArmsCountResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The total number of alert rule templates in the queried ARMS region for the current account. If no matching templates are found, <code>0</code> is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder data(Integer data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>8b6ae2c4-1f9d-4ab0-83d7-2ecb1ab5f762</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAlertRuleTemplateArmsCountResponseBody build() {
            return new GetAlertRuleTemplateArmsCountResponseBody(this);
        } 

    } 

}
